## Why

当前系统缺少一个统一的交易入口模块。订单模块(order)、支付模块(pay)直接对客暴露，缺乏统一的交易流程编排。用户下单、支付需要一个完整的交易流程来串联各业务模块，提高系统可维护性和扩展性。

## What Changes

1. 新建交易模块(trade)，作为对客的统一入口
2. 交易模块提供 REST Controller 供前端调用
3. 订单模块(order)改造为仅提供 Dubbo 接口，不再暴露 Controller
4. 支付模块(pay)改造为仅提供 Dubbo 接口，不再暴露 Controller
5. 交易模块编排订单、商品、库存、用户等模块完成交易流程

## Capabilities

### New Capabilities
- `trade-controller`: 交易模块 REST API 控制器，提供下单、交易查询等接口
- `trade-service`: 交易业务服务，负责交易流程编排
- `trade-api`: 交易模块 Dubbo 接口定义，供其他模块调用
- `order-api`: 订单模块 Dubbo 接口定义，从 Controller 改造为 Dubbo
- `pay-api`: 支付模块 Dubbo 接口定义，从 Controller 改造为 Dubbo
- `order-service`: 订单业务服务，仅通过 Dubbo 对外提供服务
- `pay-service`: 支付业务服务，仅通过 Dubbo 对外提供服务

### Modified Capabilities
- (无现有模块需要修改，这是新建模块)

## Impact

- 新增模块: trade (交易模块)
- 改造模块: order (订单模块) - 移除 Controller，保留 Dubbo 接口
- 改造模块: pay (支付模块) - 移除 Controller，保留 Dubbo 接口
- 依赖模块: product (商品模块), inventory (库存模块), user (用户模块)
