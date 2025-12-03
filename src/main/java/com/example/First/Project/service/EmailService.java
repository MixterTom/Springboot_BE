package com.example.First.Project.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.email.from}")
    private String fromEmail;

    @Value("${app.email.from-name}")
    private String fromName;

    public void sendSimpleEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            
            mailSender.send(message);
            log.info("Email sent successfully to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", to, e);
            throw new RuntimeException("Failed to send email", e);
        }
    }

    public void sendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
            
            helper.setFrom(fromEmail, fromName);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);
            
            mailSender.send(mimeMessage);
            log.info("HTML email sent successfully to: {}", to);
        } catch (MessagingException e) {
            log.error("Failed to send HTML email to: {}", to, e);
            throw new RuntimeException("Failed to send HTML email", e);
        }
    }

    public void sendRequestStatusNotification(String to, String studentName, String requestNumber, String status) {
        String subject = "Cập nhật trạng thái đơn yêu cầu - " + requestNumber;
        String content = String.format("""
            Xin chào %s,
            
            Đơn yêu cầu của bạn đã được cập nhật:
            - Số đơn: %s
            - Trạng thái: %s
            
            Vui lòng đăng nhập vào hệ thống để xem chi tiết.
            
            Trân trọng,
            Hệ thống SRMS
            """, studentName, requestNumber, status);
            
        sendSimpleEmail(to, subject, content);
    }

    public void sendApprovalNotification(String to, String approverName, String requestNumber, String studentName) {
        String subject = "Thông báo đơn yêu cầu cần duyệt - " + requestNumber;
        String content = String.format("""
            Xin chào %s,
            
            Bạn có đơn yêu cầu mới cần duyệt:
            - Số đơn: %s
            - Sinh viên: %s
            
            Vui lòng đăng nhập vào hệ thống để xử lý.
            
            Trân trọng,
            Hệ thống SRMS
            """, approverName, requestNumber, studentName);
            
        sendSimpleEmail(to, subject, content);
    }
}
