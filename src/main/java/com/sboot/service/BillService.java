////package com.sboot.service;
////
////import java.io.*;
////import java.util.ArrayList;
////import java.util.List;
////import java.util.Map;
////import java.util.Optional;
////import java.util.stream.Stream;
////
////import org.apache.pdfbox.io.IOUtils;
////import org.json.JSONArray;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.HttpStatus;
////import org.springframework.http.ResponseEntity;
////import org.springframework.stereotype.Service;
////
////import com.itextpdf.text.*;
////import com.itextpdf.text.pdf.PdfPCell;
////import com.itextpdf.text.pdf.PdfPTable;
////import com.itextpdf.text.pdf.PdfWriter;
////import com.sboot.Dao.BillDao;
////import com.sboot.Dao.CustomerDao;
////import com.sboot.entity.Bill;
////import com.sboot.entity.Customer;
////import com.sboot.utils.ImsUtils;
////
////@Service
////public class BillService {
////	
////	@Autowired 
////	BillDao billDao;
////	
////	@Autowired
////	CustomerDao customerDao;
////
////	public ResponseEntity<String> generateReport(Map<String, Object> requestMap) {
////		try {
////			String fileName;
////			if(validateRequestMap(requestMap)) {
////				if(requestMap.containsKey("isGenerate") && !(Boolean) requestMap.get("isGenerate")) {
////					fileName = (String) requestMap.get("billNumber");
////				}else {
////					fileName = ImsUtils.getBillNumber();
////					requestMap.put("billNumber", fileName);
////					insertBill(requestMap);
////				}
////				
////				String data = "Name: "+requestMap.get("customerName") +"\n"+ "Contact Number: "+requestMap.get("customerNumber") +"\n"
////								+ "Email: "+requestMap.get("customerEmail") +"\n"+ "Payment Method: "+requestMap.get("paymentMethod");
////				
////				Document document = new Document();
////				PdfWriter.getInstance(document,new FileOutputStream("C:\\Users\\KSM1HYD\\Desktop\\IMS\\Bills"+"\\"+fileName+".pdf"));
////				
////				document.open();
////				setRectangleInPdf(document);
////				
////				//heading
////				Paragraph chunk = new Paragraph("Inventry Management System", getFont("Header"));
////				chunk.setAlignment(Element.ALIGN_CENTER);
////				document.add(chunk);
////				
////				//data in pdf
////				Paragraph paragraph = new Paragraph(data + "\n \n",getFont("Data"));
////				document.add(paragraph);
////				
////				PdfPTable table = new PdfPTable(5);
////				table.setWidthPercentage(100);
////				addTableHeader(table);
////				
////				JSONArray jsonArray = ImsUtils.getJsonArrayFromString((String)requestMap.get("productDetails"));
////				for(int i=0;i< jsonArray.length();i++) {
////					addRows(table,ImsUtils.getMapFromJson(jsonArray.getString(i)));    //add row 
////				}
////				document.add(table);
////				
////				Paragraph footer = new Paragraph("Total : "+requestMap.get("totalAmount")+"\n"
////						+"Thanks for shoping",getFont("Data"));
////				document.add(footer);
////				document.close();
////				return new ResponseEntity<>("{\"BillNumber\":\"" + fileName + "\"}",HttpStatus.OK);
////				
////			}
////			return ResponseEntity.badRequest().body("Required Data not found");
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		return ResponseEntity.internalServerError().body("Internal Server Error");
////	}
////
//////.................................................
////	
////	
////	private boolean validateRequestMap(Map<String, Object> requestMap) {
////		return requestMap.containsKey("customerName")&&
////				requestMap.containsKey("customerNumber")&&
////				requestMap.containsKey("customerEmail")&&
////				requestMap.containsKey("productDetails")&&
////				requestMap.containsKey("totalAmount");
////	}
////	
////	
////	private void insertBill(Map<String, Object> requestMap) {
////		try {
////			Bill bill = new Bill();
////			bill.setBillNumber((String) requestMap.get("billNumber"));
//////			bill.setCustomerName((String) requestMap.get("customerName"));
//////			bill.setCustomerEmail((String) requestMap.get("customerEmail"));
//////			bill.setCustomerNumber((String) requestMap.get("customerNumber"));
////			String customerName = (String) requestMap.get("customerName");
////	        Customer customer = customerDao.findByCustomerName(customerName)
////	                .orElseThrow(() -> new RuntimeException("Customer not found"));
////	        bill.setCustomerName(customer);
////			bill.setPaymentMethod((String) requestMap.get("paymentMethod"));
////			bill.setTotal(Double.parseDouble((String) requestMap.get("totalAmount")));
////			bill.setProductDetails((String) requestMap.get("productDetails"));
////	//		bill.setCreatedBy(jwtFilter.getCurrentUser());   .......................... to add when authentication will be added
////			billDao.save(bill);
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		
////	}
////	
//////.......... how report looks............	
////	
////
////	private void setRectangleInPdf(Document document) throws DocumentException {
////		System.out.println("Inside setRectangularPdf");
////		Rectangle rect = new Rectangle(577,825,18,15);
////		rect.enableBorderSide(1);
////		rect.enableBorderSide(2);
////		rect.enableBorderSide(4);
////		rect.enableBorderSide(8);
////		rect.setBorderColor(BaseColor.BLACK);
////		rect.setBorderWidth(1);
////		document.add(rect);
////		}
////	
//////..........................	
////	
////	private Font getFont(String type) {
////		switch(type) {
////			case"Header":
////				Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE,18,BaseColor.BLACK);
////				headerFont.setStyle(Font.BOLD);
////				return headerFont;
////				
////			case"Data":	
////				Font dataFont = FontFactory.getFont(FontFactory.TIMES_ROMAN,11,BaseColor.BLACK);
////				dataFont.setStyle(Font.BOLD);
////				return dataFont;
////			default:
////				return new Font();		
////		}
////	}
//////.........................
////	
////	private void addTableHeader(PdfPTable table) {
////		Stream.of("Name","Category","Quantity","Price","Total")
////		.forEach(columnTitle ->{
////			PdfPCell header = new PdfPCell();
////			header.setBackgroundColor(BaseColor.LIGHT_GRAY);
////			header.setBorderWidth(2);
////			header.setPhrase(new Phrase(columnTitle));
////			header.setBackgroundColor(BaseColor.YELLOW);
////			header.setHorizontalAlignment(Element.ALIGN_CENTER);
////			header.setVerticalAlignment(Element.ALIGN_CENTER);
////			table.addCell(header);
////		});	
////	}
////	
//////.........add row into table..................
////	
////
////	private void addRows(PdfPTable table, Map<String, Object> data) {
////		table.addCell((String) data.get("name"));
////		table.addCell((String) data.get("category"));
////		table.addCell((String) data.get("quantity"));
////		table.addCell(Double.toString((Double) data.get("price")));
////		table.addCell(Double.toString((Double) data.get("total")));
////		
////		}
////
//////..........................................
////	
////
////	public ResponseEntity<List<Bill>> getBills() {
////		List<Bill> list = new ArrayList<>();
////		list = billDao.getAllBills();
////		return new ResponseEntity<>(list,HttpStatus.OK);
////	}
////
//////............................
////	
////	public ResponseEntity<byte[]> getPdf(Map<String,Object> requestMap){
////		System.out.println("requestMap:"+ requestMap);
////		try {
////			byte[] byteArray = new byte[0];
////			if(!requestMap.containsKey("billNumber") && validateRequestMap(requestMap)) 
////				return new ResponseEntity<>(byteArray,HttpStatus.BAD_REQUEST);
////			String filePath = "C:\\Users\\KSM1HYD\\Desktop\\IMS\\Bills"+"\\"+(String) requestMap.get("billNumber")+".pdf";
////			if(ImsUtils.isFileExist(filePath)) {
////				byteArray = getByteArray(filePath);
////				return new ResponseEntity<>(byteArray, HttpStatus.OK);
////			}else {
////				requestMap.put("isGenerate", false);
////				generateReport(requestMap);
////				byteArray= getByteArray(filePath);
////				return new ResponseEntity<>(byteArray,HttpStatus.OK);
////			}
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		return null;
////	}
////
////	private byte[] getByteArray(String filePath) throws Exception{
////		File initialFile = new File(filePath);
////		InputStream targetStream = new FileInputStream(initialFile);
////		byte[] byteArray = IOUtils.toByteArray(targetStream);
////		targetStream.close();
////		return byteArray;
////	}
////
//////......delete bill............
////	public ResponseEntity<String> deleteBill(Integer billId){
////		try {
////			Optional optional = billDao.findById(billId);
////			if(!optional.isEmpty()) {
////				billDao.deleteById(billId);
////				return ResponseEntity.ok().body("Bill deleted Successfully");
////			}
////			return ResponseEntity.ok().body("Bill id does not exist");
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		return ResponseEntity.internalServerError().body("Some thing went wrong");
////	}
////
////
////
////
////
////
////
////
////
////
////
////
////	
////	
////}
//package com.sboot.service;
//
//import java.io.*;
//import java.util.*;
//import java.util.List;
//import java.util.stream.Stream;
//
//import org.apache.pdfbox.io.IOUtils;
//import org.json.JSONArray;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.itextpdf.text.*;
//import com.itextpdf.text.pdf.*;
//import com.sboot.Dao.BillDao;
//import com.sboot.Dao.CustomerDao;
//import com.sboot.entity.Bill;
//import com.sboot.entity.Customer;
//import com.sboot.utils.ImsUtils;
//
//@Service
//public class BillService {
//
//    @Autowired 
//    BillDao billDao;
//
//    @Autowired
//    CustomerDao customerDao;
//
//    // configurable bill storage path
//    @Value("${bill.storage.path:C:/IMS/Bills/}")
//    private String billStoragePath;
//
//    public ResponseEntity<String> generateReport(Map<String, Object> requestMap) {
//        try {
//            String fileName;
//            if(validateRequestMap(requestMap)) {
//                if(requestMap.containsKey("isGenerate") && !(Boolean) requestMap.get("isGenerate")) {
//                    fileName = (String) requestMap.get("billNumber");
//                } else {
//                    fileName = ImsUtils.getBillNumber();
//                    requestMap.put("billNumber", fileName);
//                    insertBill(requestMap);
//                }
//
//                String data = "Name: " + requestMap.get("customerName") + "\n" +
//                              "Contact Number: " + requestMap.get("customerNumber") + "\n" +
//                              "Email: " + requestMap.get("customerEmail") + "\n" +
//                              "Payment Method: " + requestMap.get("paymentMethod");
//
//                Document document = new Document();
//                PdfWriter.getInstance(document,new FileOutputStream(billStoragePath + fileName + ".pdf"));
//
//                document.open();
//                setRectangleInPdf(document);
//
//                Paragraph chunk = new Paragraph("Inventory Management System", getFont("Header"));
//                chunk.setAlignment(Element.ALIGN_CENTER);
//                document.add(chunk);
//
//                Paragraph paragraph = new Paragraph(data + "\n\n", getFont("Data"));
//                document.add(paragraph);
//
//                PdfPTable table = new PdfPTable(5);
//                table.setWidthPercentage(100);
//                addTableHeader(table);
//
//                JSONArray jsonArray = ImsUtils.getJsonArrayFromString((String) requestMap.get("productDetails"));
//                for(int i=0;i< jsonArray.length();i++) {
//                    addRows(table, ImsUtils.getMapFromJson(jsonArray.getString(i)));
//                }
//                document.add(table);
//
//                Paragraph footer = new Paragraph("Total : " + requestMap.get("totalAmount") + "\nThanks for shopping", getFont("Data"));
//                document.add(footer);
//                document.close();
//
//                return new ResponseEntity<>("{\"BillNumber\":\"" + fileName + "\"}", HttpStatus.OK);
//            }
//            return ResponseEntity.badRequest().body("Required Data not found");
//        } catch(Exception ex) {
//            ex.printStackTrace();
//        }
//        return ResponseEntity.internalServerError().body("Internal Server Error");
//    }
//
//    private boolean validateRequestMap(Map<String, Object> requestMap) {
//        return requestMap.containsKey("customerName") &&
//               requestMap.containsKey("customerNumber") &&
//               requestMap.containsKey("customerEmail") &&
//               requestMap.containsKey("productDetails") &&
//               requestMap.containsKey("totalAmount");
//    }
//
//    private void insertBill(Map<String, Object> requestMap) {
//        try {
//            Bill bill = new Bill();
//            bill.setBillNumber((String) requestMap.get("billNumber"));
//
//            String customerName = (String) requestMap.get("customerName");
//            Customer customer = customerDao.findByCustomerName(customerName)
//                    .orElseThrow(() -> new RuntimeException("Customer not found"));
//            bill.setCustomer(customer);
//
//            bill.setPaymentMethod((String) requestMap.get("paymentMethod"));
//            bill.setTotal(Double.parseDouble(requestMap.get("totalAmount").toString()));
//            bill.setProductDetails((String) requestMap.get("productDetails"));
//
//            billDao.save(bill);
//        } catch(Exception ex) {
//            ex.printStackTrace();
//        }
//    }
//
//    private void setRectangleInPdf(Document document) throws DocumentException {
//        Rectangle rect = new Rectangle(577,825,18,15);
//        rect.enableBorderSide(1);
//        rect.enableBorderSide(2);
//        rect.enableBorderSide(4);
//        rect.enableBorderSide(8);
//        rect.setBorderColor(BaseColor.BLACK);
//        rect.setBorderWidth(1);
//        document.add(rect);
//    }
//
//    private Font getFont(String type) {
//        switch(type) {
//            case "Header":
//                Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE,18,BaseColor.BLACK);
//                headerFont.setStyle(Font.BOLD);
//                return headerFont;
//            case "Data":
//                Font dataFont = FontFactory.getFont(FontFactory.TIMES_ROMAN,11,BaseColor.BLACK);
//                dataFont.setStyle(Font.BOLD);
//                return dataFont;
//            default:
//                return new Font();
//        }
//    }
//
//    private void addTableHeader(PdfPTable table) {
//        Stream.of("Name","Category","Quantity","Price","Total")
//        .forEach(columnTitle -> {
//            PdfPCell header = new PdfPCell();
//            header.setBorderWidth(2);
//            header.setPhrase(new Phrase(columnTitle));
//            header.setBackgroundColor(BaseColor.YELLOW);
//            header.setHorizontalAlignment(Element.ALIGN_CENTER);
//            header.setVerticalAlignment(Element.ALIGN_CENTER);
//            table.addCell(header);
//        });
//    }
//
//    private void addRows(PdfPTable table, Map<String, Object> data) {
//        table.addCell(String.valueOf(data.get("name")));
//        table.addCell(String.valueOf(data.get("category")));
//        table.addCell(String.valueOf(data.get("quantity")));
//        table.addCell(String.valueOf(data.get("price")));
//        table.addCell(String.valueOf(data.get("total")));
//    }
//
//    public ResponseEntity<List<Bill>> getBills() {
//        List<Bill> list = billDao.getAllBills();
//        return new ResponseEntity<>(list,HttpStatus.OK);
//    }
//
//    public ResponseEntity<byte[]> getPdf(Map<String,Object> requestMap){
//        try {
//            byte[] byteArray = new byte[0];
//            if(!requestMap.containsKey("billNumber") && validateRequestMap(requestMap)) 
//                return new ResponseEntity<>(byteArray,HttpStatus.BAD_REQUEST);
//
//            String filePath = billStoragePath + (String) requestMap.get("billNumber") + ".pdf";
//            if(ImsUtils.isFileExist(filePath)) {
//                byteArray = getByteArray(filePath);
//                return new ResponseEntity<>(byteArray, HttpStatus.OK);
//            } else {
//                requestMap.put("isGenerate", false);
//                generateReport(requestMap);
//                byteArray= getByteArray(filePath);
//                return new ResponseEntity<>(byteArray,HttpStatus.OK);
//            }
//        } catch(Exception ex) {
//            ex.printStackTrace();
//        }
//        return null;
//    }
//
//    private byte[] getByteArray(String filePath) throws Exception{
//        File initialFile = new File(filePath);
//        InputStream targetStream = new FileInputStream(initialFile);
//        byte[] byteArray = IOUtils.toByteArray(targetStream);
//        targetStream.close();
//        return byteArray;
//    }
//
//    public ResponseEntity<String> deleteBill(Integer billId){
//        try {
//            Optional<Bill> optional = billDao.findById(billId);
//            if(optional.isPresent()) {
//                billDao.deleteById(billId);
//                return ResponseEntity.ok().body("Bill deleted Successfully");
//            }
//            return ResponseEntity.ok().body("Bill id does not exist");
//        } catch(Exception ex) {
//            ex.printStackTrace();
//        }
//        return ResponseEntity.internalServerError().body("Something went wrong");
//    }
//}
//
//................................................................

package com.sboot.service;

import com.sboot.entity.Bill;
import com.sboot.entity.CustomerOrder;
import com.sboot.Dao.BillDao;
import com.sboot.Dao.CustomerOrderDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.List;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@Service
public class BillService {

    @Autowired
    private BillDao billDao;

    @Autowired
    private CustomerOrderDao orderDao;

    @Autowired
    private JavaMailSender mailSender;

    /**
     * Generate Bill from OrderId
     */
    public ResponseEntity<String> generateReport(Long orderId, String paymentMethod) {
        try {
            CustomerOrder order = orderDao.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            Bill bill = new Bill();
            bill.setBillNumber("BILL-" + System.currentTimeMillis());
            bill.setCustomer(order.getCustomer());
            bill.setOrder(order);
            bill.setPaymentMethod(paymentMethod);
            bill.setTotal(order.getAmount());
            bill.setProductDetails("Products: " + order.getItems().size());
            bill.setCreatedBy(order.getUser() != null ? order.getUser().getUserName() : "SYSTEM");

            billDao.save(bill);

            return ResponseEntity.ok("Bill generated successfully with Bill No: " + bill.getBillNumber());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error generating bill: " + e.getMessage());
        }
    }

    /**
     * Get all bills
     */
    public ResponseEntity<List<Bill>> getBills() {
        return ResponseEntity.ok(billDao.getAllBills());
    }

    /**
     * Download Bill as PDF + send to customer email
     */
    public ResponseEntity<byte[]> getPdf(Long orderId) {
        try {
            Bill bill = billDao.findByOrder_CustomerOrderId(orderId);

            if (bill == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            // Header
            document.add(new Paragraph("INVOICE", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20)));
            document.add(new Paragraph("Bill Number: " + bill.getBillNumber()));
            document.add(new Paragraph("Date: " + LocalDateTime.now()));
            document.add(new Paragraph(" "));

            // Customer Info
            document.add(new Paragraph("Customer Name: " + bill.getCustomer().getCustomerName()));
            document.add(new Paragraph("Email: " + bill.getCustomer().getCustomerEmail()));
            document.add(new Paragraph("Phone: " + bill.getCustomer().getCustomerNumber()));
            document.add(new Paragraph(" "));

            // Order Info
            PdfPTable table = new PdfPTable(3);
            table.addCell("Product");
            table.addCell("Qty");
            table.addCell("Price");

            bill.getOrder().getItems().forEach(item -> {
                table.addCell(item.getProduct().getProductName());
                table.addCell(String.valueOf(item.getQuantity()));
                table.addCell(String.valueOf(item.getCoiCost()));
            });

            document.add(table);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total: " + bill.getTotal(),
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
            document.close();

            byte[] pdfBytes = out.toByteArray();

            // 📧 Send Email with PDF
            sendBillEmail(bill.getCustomer().getCustomerEmail(), pdfBytes, bill.getBillNumber());

            // Return response for download
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", bill.getBillNumber() + ".pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    /**
     * Delete bill
     */
    public ResponseEntity<String> deleteBill(Integer billId) {
        if (!billDao.existsById(billId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bill not found");
        }
        billDao.deleteById(billId);
        return ResponseEntity.ok("Bill deleted successfully");
    }

    /**
     * Utility method to send email with PDF
     */
    private void sendBillEmail(String to, byte[] pdfBytes, String billNumber) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject("Your Bill - " + billNumber);
        helper.setText("Dear Customer,\n\nPlease find attached your bill.\n\nThanks!");

        ByteArrayResource pdfAttachment = new ByteArrayResource(pdfBytes);
        helper.addAttachment(billNumber + ".pdf", pdfAttachment);

        mailSender.send(message);
    }
}
