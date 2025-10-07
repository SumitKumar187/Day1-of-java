package com.sboot.utils;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.core.io.ByteArrayResource;

import com.sboot.entity.CustomerOrder;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Component
public class EmailUtil {

//	
//	@Autowired
//	private JavaMailSender emailSender;
	
	private final JavaMailSender emailSender;

    @Autowired
    public EmailUtil(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }
	
	public void sendSimpleMessage(String to, String subject, String text, List<String> list) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("");
		message.setTo(to);
		message.setSubject(subject);
		message.setText(text);
		if(list != null && list.size()>0)
			message.setCc(getCcArray(list));
		emailSender.send(message);
		
	}
	
	private String[] getCcArray(List<String> ccList) {
		String[] cc = new String[ccList.size()];
		for(int i=0; i<ccList.size(); i++) {
			cc[i] = ccList.get(i);
		}
		return cc;
	}
		
	public void forgetMail(String to, String subject, String password) throws MessagingException{
		MimeMessage message = emailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message,true);
		helper.setFrom("");
		helper.setTo(to);
		helper.setSubject(subject);
		String htmlMsg = "<p><b>Your Credentials </b><br><br>Email: </b>"+ to +"<br><br>Password: </b>"+ password+ "<br><a href=\"http://localhost:4200/\"> Click here to login</a></p>";
		message.setContent(htmlMsg,"text/html");
		emailSender.send(message);
	}
	
//	public void sendOtpMail(String userEmail, String subject, String body) {
//	    SimpleMailMessage message = new SimpleMailMessage();
//	    String subject = "OTP for password Reset";
//	    String data = String.format(
//                "Hi %s,\n\nOTP for your account password has been successfully sent.\n\nUsername: %s\nPassword: %s\n\nPlease log in and change your password as soon as possible.\n\nRegards,\nOrderCraft Team",
//                userEmail, subject, body);
//	    
//	    message.setTo(userEmail);
//	    message.setSubject(subject);
//	    message.setText(data);
//	    
//	    emailSender.send(message);
	
	public void sendOtpEmail(String toEmail, String otp) {
	    String subject = "OTP for Password Reset";
	    String body = "Your OTP for password reset is: " + otp + "\nIt is valid for 5 minutes.";
	    sendSimpleMessage(toEmail, subject, body);
	}
	
	public void sendSimpleMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        emailSender.send(message);
	}
	
	// ✅ New: Send Order Confirmation with Bill + Payment Link
    public void sendOrderConfirmation(CustomerOrder order, byte[] pdfBill, String paymentLink) throws MessagingException {
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom("");
        helper.setTo(order.getCustomer().getCustomerEmail());
        helper.setSubject("Order Confirmation - Order ID: " + order.getCustomerOrderId());

        String emailContent = "<h2>Dear " + order.getCustomer().getCustomerName() + ",</h2>"
                + "<p>Thank you for your order!</p>"
                + "<p><b>Order ID:</b> " + order.getCustomerOrderId() + "</p>"
                + "<p><b>Total Amount:</b> $" + order.getAmount() + "</p>"
                + "<p>Please complete your payment by clicking the link below:</p>"
                + "<a href=\"" + paymentLink + "\">Pay Now</a>"
                + "<p><i>This link will expire once the payment is completed.</i></p>"
                + "<br/><p>Regards,<br/>OrderCraft Team</p>";

        helper.setText(emailContent, true);

        // Attach PDF Bill
        helper.addAttachment("Order_Bill.pdf", new ByteArrayResource(pdfBill));

        emailSender.send(message);
    }
    
    
 // ✅ New: Send Inventory Alert to Manager
    public void sendInventoryAlert(String toEmail, List<String> lowStockProducts) throws MessagingException {
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom(""); // your configured email
        helper.setTo(toEmail);
        helper.setSubject("⚠️ Inventory Alert: Low Stock Detected");

        StringBuilder htmlMsg = new StringBuilder("<h2>Inventory Alert</h2>");
        htmlMsg.append("<p>The following products are below their threshold levels:</p>");
        htmlMsg.append("<ul>");

        for (String product : lowStockProducts) {
            htmlMsg.append("<li>").append(product).append("</li>");
        }
        htmlMsg.append("</ul>");
        htmlMsg.append("<br/><p>Please take necessary action immediately.</p>");
        htmlMsg.append("<p>Regards,<br/>Inventory Management System</p>");

        helper.setText(htmlMsg.toString(), true);

        emailSender.send(message);
    }

 //............................   
	
    public void sendStockReport(String toEmail, byte[] report, String fileName) throws Exception {
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(toEmail);
        helper.setSubject("Your Stock Report");
        helper.setText("Dear user,\n\nPlease find attached your stock report.\n\nBest Regards,\nInventory Team");

        helper.addAttachment(fileName, new ByteArrayResource(report));

        emailSender.send(message);
    }
}
