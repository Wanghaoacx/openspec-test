## Context

当前系统存在订单(order)、支付(pay)、商品(product)、库存(inventory)、用户(user)等业务模块，但缺乏一个统一的交易入口。当前订单和支付模块直接暴露 REST Controller 给前端调用，这种架构存在以下问题：

1. 缺乏统一的交易流程编排
2. 订单和支付逻辑分散，难以维护
3. 各模块直接对客，职责边界不清晰
4. 扩展新交易场景困难

需要新增交易模块(trade)作为对客的统一入口，负责交易流程编排。

## Goals / Non-Goals

**Goals:**
- 新建交易模块(trade)，作为对客的统一入口
- 交易模块提供 REST Controller 供前端调用
- 订单模块(order)改造为仅提供 Dubbo 接口
- 支付模块(pay)改造为仅提供 Dubbo 接口
- 实现完整的下单交易流程：用户 -> 交易模块 -> 订单/支付/商品/库存/用户模块

**Non-Goals:**
- 不改造商品(product)、库存(inventory)、用户(user)模块的现有架构
- 不涉及退款、售后等复杂交易场景
- 不实现多商家、平台交易等高级功能

## Decisions

### 1. 模块架构决策

**决策**: 采用前后端分离架构，trade 模块作为 BFF (Backend for Frontend)

**理由**:
- 前端只需要对接交易模块，不需要了解后端多个模块的复杂性
- 交易流程的聚合在服务端完成，减少前端调用次数
- 便于后续交易流程的调整和扩展

**备选**: 前端直接调用各模块 API - 否決：前端需要处理模块间依赖，增加复杂度

### 2. 接口暴露策略

**决策**: trade 模块暴露 REST Controller，order/pay 模块仅暴露 Dubbo 接口

**理由**:
- 统一对客入口，便于做统一的认证、限流、日志
- 内部模块通过 Dubbo 调用，性能更高
- 便于后续切换为微服务架构

### 3. 模块依赖关系

**决策**: trade -> order/pay -> product/inventory/user

**理由**:
- 交易模块负责流程编排和聚合
- 订单和支付模块负责具体业务逻辑
- 商品、库存、用户模块提供基础能力

## Risks / Trade-offs

| 风险 | 影响 | 缓解措施 |
|------|------|----------|
| 订单/支付模块改造影响现有服务 | 中 | 逐步迁移，先保留双接口 |
| Dubbo 接口性能问题 | 低 | 异步调用优化 |
| 分布式事务一致性 | 中 | 使用 TCC 或 Saga 模式 |
| 新模块增加系统复杂度 | 低 | 清晰的模块边界和文档 |

## Migration Plan

### 阶段一：创建 trade 模块
1. 创建 trade 模块基础结构
2. 定义 trade-api Dubbo 接口
3. 实现 trade-service 基础服务

### 阶段二：改造 order 模块
1. 将 order Controller 迁移至 trade 模块
2. 保留 order-api Dubbo 接口
3. 验证功能正常后移除 order Controller

### 阶段三：改造 pay 模块
1. 将 pay Controller 迁移至 trade 模块
2. 保留 pay-api Dubbo 接口
3. 验证功能正常后移除 pay Controller

### 阶段四：联调测试
1. 端到端交易流程测试
2. 性能测试
3. 上线部署

## Open Questions

1. 交易模块是否需要支持分布式事务？(当前设计假设使用 TCC 或 Saga)
2. 订单模块原有的 API 是否需要完全迁移还是保留部分？
3. 是否需要引入交易防重放机制？
