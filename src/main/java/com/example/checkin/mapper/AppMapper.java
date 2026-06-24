package com.example.checkin.mapper;

import com.example.checkin.model.*;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface AppMapper {
 @Select("select * from user where username=#{username}") AppUser findUser(String username);
 @Select("select * from course order by cno") List<Course> courses();
 @Insert("insert into course(cno,cname,cpno,ccredit) values(#{cno},#{cname},#{cpno},#{ccredit})") void addCourse(Course c);
 @Update("update course set cname=#{cname}, cpno=#{cpno}, ccredit=#{ccredit} where cno=#{cno}") void updateCourse(Course c);
 @Delete("delete from course where cno=#{cno}") void deleteCourse(String cno);
 @Select("select * from classroom order by building,room_no") List<Classroom> classrooms();
 @Select("select c.* from classroom c join teaching_session t on c.room_id=t.room_id where t.session_id=#{sessionId}") Classroom sessionRoom(Long sessionId);
 @Select("select * from checkin_record where session_id=#{sessionId}") List<CheckinRecord> records(Long sessionId);
 @Insert("insert into checkin_record(session_id,sno,seat_row,seat_col,ip_address,checkin_time,status) values(#{sessionId},#{sno},#{seatRow},#{seatCol},#{ipAddress},#{checkinTime},#{status})") void insertRecord(CheckinRecord r);
 @Select("select count(*) from checkin_record where session_id=#{sessionId} and sno=#{sno}") int hasChecked(@Param("sessionId") Long sessionId,@Param("sno") String sno);
 @Select("select session_id from teaching_session order by start_time desc limit 1") Long latestSession();
 @Select("select status,count(*) total from checkin_record group by status") List<java.util.Map<String,Object>> statistics();
}
