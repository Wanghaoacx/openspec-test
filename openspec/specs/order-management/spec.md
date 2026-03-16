## ADDED Requirements

### Requirement: 创建订单
系统 MUST 支持用户创建订单，包含商品信息、收货地址、支付方式等。

#### Scenario: 成功创建订单
- **WHEN** 用户提交购物车中的商品和收货地址创建订单
- **THEN** 系统创建订单记录，状态为待支付，返回订单ID

#### Scenario: 购物车为空
- **WHEN** 用户购物车为空时尝试创建订单
- **THEN** 系统返回错误提示"购物车为空"

### Requirement: 订单查询
系统 MUST 支持用户查询自己的订单列表和订单详情。

#### Scenario: 查询订单列表
- **WHEN** 用户请求获取订单列表
- **THEN** 系统返回用户的订单列表（分页）

#### Scenario: 查询订单详情
- **WHEN** 用户请求获取指定订单ID的详情
- **THEN** 系统返回订单的完整信息

### Requirement: 订单状态管理
系统 MUST 支持订单状态流转：pending -> paid -> shipped -> delivered -> completed

#### Scenario: 支付成功更新订单状态
- **WHEN** 支付系统回调通知订单已支付
- **THEN** 系统更新订单状态为已支付

#### Scenario: 发货更新订单状态
- **WHEN** 管理员操作订单发货
- **THEN** 系统更新订单状态为已发货

#### Scenario: 确认收货更新订单状态
- **WHEN** 用户确认收货
- **THEN** 系统更新订单状态为已送达

### Requirement: 取消订单
系统 MUST 支持用户取消待支付的订单。

#### Scenario: 取消待支付订单
- **WHEN** 用户请求取消状态为待支付的订单
- **THEN** 系统更新订单状态为已取消，释放库存

#### Scenario: 取消已支付订单
- **WHEN** 用户请求取消已支付的订单
- **THEN** 系统返回错误提示"已支付订单不可取消"

### Requirement: 订单超时未支付
系统 MUST 支持订单超时自动取消。

#### Scenario: 订单超时未支付
- **WHEN** 订单创建后超过30分钟未支付
- **THEN** 系统自动取消订单，释放库存
