## ADDED Requirements

### Requirement: 用户注册
系统 MUST 支持用户通过手机号或邮箱注册账号。

#### Scenario: 成功注册
- **WHEN** 用户提交有效的注册信息（用户名、密码、手机号/邮箱）
- **THEN** 系统创建用户账号，返回注册成功

#### Scenario: 用户名已存在
- **WHEN** 用户提交已存在的用户名
- **THEN** 系统返回错误提示"用户名已存在"

### Requirement: 用户登录
系统 MUST 支持用户登录，返回JWT Token。

#### Scenario: 登录成功
- **WHEN** 用户提交正确的用户名和密码
- **THEN** 系统验证成功，返回JWT Token

#### Scenario: 登录失败
- **WHEN** 用户提交错误的用户名或密码
- **THEN** 系统返回错误提示"用户名或密码错误"

### Requirement: 用户登出
系统 MUST 支持用户登出，使Token失效。

#### Scenario: 成功登出
- **WHEN** 用户请求登出
- **THEN** 系统使当前Token失效

### Requirement: 收货地址管理
系统 MUST 支持用户管理收货地址（增删改查）。

#### Scenario: 添加收货地址
- **WHEN** 用户提交收货地址信息（收货人、手机号、地址）
- **THEN** 系统创建收货地址记录

#### Scenario: 查询收货地址
- **WHEN** 用户查询自己的收货地址列表
- **THEN** 系统返回用户的收货地址列表

#### Scenario: 更新收货地址
- **WHEN** 用户更新指定的收货地址
- **THEN** 系统更新地址信息

#### Scenario: 删除收货地址
- **WHEN** 用户删除指定的收货地址
- **THEN** 系统删除地址记录

### Requirement: 设置默认收货地址
系统 MUST 支持用户设置默认收货地址。

#### Scenario: 设置默认地址
- **WHEN** 用户设置某收货地址为默认地址
- **THEN** 系统更新该地址为默认，其他地址取消默认
