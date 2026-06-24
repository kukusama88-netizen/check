package com.example.checkin;
import com.example.checkin.ui.LoginFrame; import org.springframework.boot.*; import org.springframework.boot.autoconfigure.SpringBootApplication; import javax.swing.*;
@SpringBootApplication public class VisualCheckinApplication { public static void main(String[] args){ System.setProperty("java.awt.headless","false"); ConfigurableApplicationContext ctx=SpringApplication.run(VisualCheckinApplication.class,args); SwingUtilities.invokeLater(() -> ctx.getBean(LoginFrame.class).setVisible(true)); } }
