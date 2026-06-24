package com.example.checkin.model;
import java.math.BigDecimal;
public class Course { private String cno,cname,cpno; private BigDecimal ccredit; public String getCno(){return cno;} public void setCno(String v){cno=v;} public String getCname(){return cname;} public void setCname(String v){cname=v;} public String getCpno(){return cpno;} public void setCpno(String v){cpno=v;} public BigDecimal getCcredit(){return ccredit;} public void setCcredit(BigDecimal v){ccredit=v;} public String toString(){return cno+" - "+cname;} }
