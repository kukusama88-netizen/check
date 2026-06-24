# 系统设计说明书

系统采用 MVC 分层：Swing 窗口负责视图和交互，Service 负责业务校验，MyBatis Mapper 负责持久化。Spring Boot 管理对象生命周期和数据源连接池。

- `ui`：`LoginFrame`、`MainFrame` 实现登录、课程列表、座位矩阵和统计界面。
- `service`：`AuthService` 执行 BCrypt 密码验证；`CheckinService` 执行重复签到校验、IP 记录和统计汇总。
- `mapper`：`AppMapper` 集中声明 CRUD SQL。
- `model`：实体类映射数据库表字段。

异常通过 Service 抛出明确中文消息，UI 使用对话框提示用户。
