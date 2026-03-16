## 1. Trade 模块基础建设

- [x] 1.1 创建 trade 模块基础项目结构
- [x] 1.2 配置 trade 模块的 Maven/Gradle 依赖
- [x] 1.3 配置 Dubbo 注册中心（Nacos/Zookeeper）连接
- [x] 1.4 创建 trade 模块的基础包结构（controller、service、api、dal）

## 2. Trade 模块 Dubbo 接口开发

- [x] 2.1 定义 TradeApi 接口（创建交易、查询交易、取消交易）
- [x] 2.2 实现 TradeApi 接口的 Provider
- [x] 2.3 定义交易状态回调接口 TradeCallbackApi
- [ ] 2.4 实现交易状态回调接口的 Provider

## 3. Trade 模块 Controller 开发

- [x] 3.1 创建交易 REST Controller
- [x] 3.2 实现创建交易订单接口
- [x] 3.3 实现查询交易订单接口
- [x] 3.4 实现取消交易订单接口

## 4. Trade 模块 Service 开发

- [x] 4.1 实现交易流程编排服务 TradeService
- [x] 4.2 集成商品服务获取商品信息
- [x] 4.3 集成库存服务扣减库存
- [x] 4.4 集成订单服务创建订单
- [x] 4.5 集成支付服务发起支付
- [x] 4.6 实现交易状态管理

## 5. Order 模块改造

- [x] 5.1 保留 OrderApi Dubbo 接口定义
- [x] 5.2 实现 OrderApi Provider
- [ ] 5.3 移除 OrderController REST 接口
- [x] 5.4 创建 OrderService 业务服务
- [x] 5.5 实现创建订单、查询订单、取消订单、更新状态功能
- [ ] 5.6 OrderService 单元测试

## 6. Pay 模块改造

- [x] 6.1 保留 PayApi Dubbo 接口定义
- [x] 6.2 实现 PayApi Provider
- [ ] 6.3 移除 PayController REST 接口
- [x] 6.4 创建 PayService 业务服务
- [x] 6.5 实现创建支付、查询支付状态、处理支付回调
- [ ] 6.6 集成第三方支付渠道（支付宝/微信）
- [ ] 6.7 PayService 单元测试

## 7. 联调测试

- [ ] 7.1 Trade 与 Order 服务联调
- [ ] 7.2 Trade 与 Pay 服务联调
- [ ] 7.3 Trade 与 Inventory 服务联调
- [ ] 7.4 Trade 与 Product 服务联调
- [ ] 7.5 端到端交易流程测试

## 8. 上线准备

- [ ] 8.1 编写 API 文档
- [ ] 8.2 部署配置检查
- [ ] 8.3 监控告警配置
- [ ] 8.4 灰度发布
