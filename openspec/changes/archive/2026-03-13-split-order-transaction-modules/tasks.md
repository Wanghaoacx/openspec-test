## 1. 订单查询模块 (order-query)

- [x] 1.1 创建 order-query 模块目录结构
- [x] 1.2 实现订单列表查询功能（分页支持）
- [x] 1.3 实现订单详情查询功能
- [x] 1.4 添加权限校验（防止查询他人订单）
- [x] 1.5 编写单元测试

## 2. 交易模块 (trade)

- [x] 2.1 创建 trade 模块目录结构
- [x] 2.2 实现创建订单功能（从购物车创建）
- [x] 2.3 实现支付订单功能
- [x] 2.4 实现取消订单功能（待支付状态）
- [x] 2.5 实现订单超时自动取消功能
- [x] 2.6 编写单元测试

## 3. 订单模块重构 (order-management)

- [x] 3.1 修改 order-management 模块，移除已迁移的功能
- [x] 3.2 更新订单状态管理逻辑，响应交易模块的事件
- [x] 3.3 更新现有单元测试

## 4. API 路由整合

- [x] 4.1 配置订单查询路由：`GET /api/orders`, `GET /api/orders/:id`
- [x] 4.2 配置交易路由：`POST /api/trade/orders`, `POST /api/trade/payment`, `DELETE /api/trade/orders/:id`
- [x] 4.3 更新 API 文档
