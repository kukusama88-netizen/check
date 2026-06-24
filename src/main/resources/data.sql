INSERT INTO student(sno,sname,ssex,sage,sdept) VALUES ('2024001','张三','男',20,'计算机学院'),('2024002','李四','女',19,'软件学院');
INSERT INTO user(username,password,role,name,ref_id) VALUES ('admin','$2a$10$JpZ7oXxlKvK/eO/sDvXX8e4/YbJS9.MSg6ibXbt9jH9JtzdasZTNW',2,'系统管理员',NULL),('teacher','$2a$10$JpZ7oXxlKvK/eO/sDvXX8e4/YbJS9.MSg6ibXbt9jH9JtzdasZTNW',1,'王老师',NULL),('2024001','$2a$10$JpZ7oXxlKvK/eO/sDvXX8e4/YbJS9.MSg6ibXbt9jH9JtzdasZTNW',0,'张三','2024001');
INSERT INTO course(cno,cname,ccredit) VALUES ('CS101','Java程序设计',3.0),('CS102','数据库原理',3.5);
INSERT INTO classroom(building,room_no,layout_rows,layout_cols) VALUES ('一教','101',6,8);
INSERT INTO teaching_session(cno,room_id,teacher_id,start_time,end_time) VALUES ('CS101',1,2,CURRENT_TIMESTAMP,CURRENT_TIMESTAMP + INTERVAL '2' HOUR);
INSERT INTO sc(sno,cno,grade,checkin_score) VALUES ('2024001','CS101',NULL,100),('2024002','CS101',NULL,100);
