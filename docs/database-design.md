# 数据库设计

数据库脚本位于 `src/main/resources/schema.sql`，包含 user、student、course、classroom、teaching_session、checkin_record、sc 七张表。

- `user`：保存登录账号、BCrypt 密码、角色和学生关联 ID。
- `student`：学生基础资料。
- `course`：课程与先修课信息。
- `classroom`：教学楼、教室编号和座位布局行列数。
- `teaching_session`：课程、教室、教师和上课时间。
- `checkin_record`：学号、座位、IP、签到时间、签到状态；限制同一学生和同一座位在同一教学场次只能签到一次。
- `sc`：选课成绩和签到成绩。
