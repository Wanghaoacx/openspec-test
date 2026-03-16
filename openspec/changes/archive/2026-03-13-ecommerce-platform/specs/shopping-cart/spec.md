## ADDED Requirements

### Requirement: 添加商品到购物车
系统 MUST 支持用户将商品添加到购物车。

#### Scenario: 成功添加商品
- **WHEN** 用户提交商品ID和数量添加到购物车
- **THEN** 系统创建或更新购物车记录

#### Scenario: 添加不存在的商品
- **WHEN** 用户添加不存在的商品ID到购物车
- **THEN** 系统返回错误提示"商品不存在"

#### Scenario: 添加已下架商品
- **WHEN** 用户添加已下架的商品到购物车
- **THEN** 系统返回错误提示"商品已下架"

### Requirement: 查看购物车
系统 MUST 支持用户查看购物车中的商品列表。

#### Scenario: 查看购物车
- **WHEN** 用户请求查看购物车
- **THEN** 系统返回购物车中的商品列表及数量

### Requirement: 更新购物车商品数量
系统 MUST 支持用户修改购物车中商品的数量。

#### Scenario: 成功更新数量
- **WHEN** 用户提交购物车ID和新数量
- **THEN** 系统更新商品数量

#### Scenario: 数量为0
- **WHEN** 用户将商品数量更新为0
- **THEN** 系统从购物车中移除该商品

### Requirement: 删除购物车商品
系统 MUST 支持用户删除购物车中的商品。

#### Scenario: 成功删除商品
- **WHEN** 用户请求删除购物车中的指定商品
- **THEN** 系统删除该购物车记录

#### Scenario: 清空购物车
- **WHEN** 用户请求清空购物车
- **THEN** 系统删除用户购物车中的所有商品

### Requirement: 购物车商品库存检查
系统 MUST 支持在查看购物车时检查商品库存状态。

#### Scenario: 商品库存不足
- **WHEN** 购物车中商品库存不足
- **THEN** 系统提示该商品库存不足
