# 课程可视化签到系统

基于 Java Swing + Spring Boot + MyBatis 的课程可视化签到系统，覆盖学生按座位签到、教师课程管理、管理员基础数据维护和签到统计等作业要求。

## 技术栈
- JDK 8+
- Java Swing 桌面界面
- Spring Boot 2.7、MyBatis、HikariCP
- MySQL（默认配置使用 H2 MySQL 兼容模式便于演示）
- BCrypt 密码加密

## 运行
```bash
mvn spring-boot:run
```
默认账号密码均为 `123456`：`admin`、`teacher`、`2024001`。

## 功能
- 登录后按角色进入系统。
- 学生可查询课程并点击教室座位完成签到。
- 教师/管理员可查看课程、添加示例课程、查看座位签到状态。
- 统计页按签到状态汇总记录。
