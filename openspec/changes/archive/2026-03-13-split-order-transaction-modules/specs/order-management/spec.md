## REMOVED Requirements

### Requirement: 创建订单
**Reason**: 此功能已迁移到交易模块（trade）
**Migration**: 使用交易模块的创建订单接口

### Requirement: 订单查询
**Reason**: 此功能已迁移到订单查询模块（order-query）
**Migration**: 使用订单查询模块的订单列表和订单详情接口

### Requirement: 取消订单
**Reason**: 此功能已迁移到交易模块（trade）
**Migration**: 使用交易模块的取消订单接口

### Requirement: 订单超时未支付
**Reason**: 此功能已迁移到交易模块（trade）
**Migration**: 由交易模块处理订单超时自动取消

## MODIFIED Requirements

### Requirement: 订单状态管理
系统 MUST 支持订单状态流转：pending -> paid -> shipped -> delivered -> completed。状态变更多由交易模块（trade）触发。

#### Scenario: 支付成功更新订单状态
- **WHEN** 交易模块通知订单已支付
- **THEN** 系统更新订单状态为已支付

#### Scenario: 发货更新订单状态
- **WHEN** 管理员操作订单发货
- **THEN** 系统更新订单状态为已发货

#### Scenario: 确认收货更新订单状态
- **WHEN** 用户确认收货
- **THEN** 系统更新订单状态为已送达
