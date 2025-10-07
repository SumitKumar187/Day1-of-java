////package com.sboot.controller;
////
////import java.util.*;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import com.sboot.entity.Bill;
////import com.sboot.service.BillService;
////
////@RestController
////@RequestMapping("/bill")
////public class BillController {
////	
////	@Autowired
////	BillService billService;
////	
////	@PostMapping("/generateReport")
////	public ResponseEntity<String> generateReport(@RequestBody Map<String,Object> requestMap){
////		try {
////			return billService.generateReport(requestMap);
////		}catch(Exception ex) {
////			ex.printStackTrace();
////			return ResponseEntity.internalServerError().body("Internal Server Error");
////		}	
////	}
////	
////	@GetMapping("/getBills")
////	public ResponseEntity<List<Bill>> getBills(){
////		try {
////			return billService.getBills();
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		return null;
////	}
////	
////	@PostMapping("/getPdf")
////	public ResponseEntity<byte[]> getPdf(@RequestBody Map<String,Object> requestMap){
////		try {
////			return billService.getPdf(requestMap);
////		}catch(Exception ex) {
////			ex.printStackTrace();
////		}
////		return null;
////	}
////	
////	@PostMapping("/delete/{billId}")
////	public ResponseEntity<String> deleteBill(@PathVariable Integer billId){
////		try {
////			return billService.deleteBill(billId);
////		}catch(Exception ex) {
////			ex.printStackTrace();	
////			}	
////		return ResponseEntity.internalServerError().body("Internal Server Error");
////	}
////		
////}
//package com.sboot.controller;
//
//import java.util.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import com.sboot.entity.Bill;
//import com.sboot.service.BillService;
//
//@RestController
//@RequestMapping("/bill")
//public class BillController {
//
//    @Autowired
//    BillService billService;
//
//    @PostMapping("/generateReport")
//    public ResponseEntity<String> generateReport(@RequestBody Map<String,Object> requestMap){
//        return billService.generateReport(requestMap);
//    }
//
//    @GetMapping("/getBills")
//    public ResponseEntity<List<Bill>> getBills(){
//        return billService.getBills();
//    }
//
//    @PostMapping("/getPdf")
//    public ResponseEntity<byte[]> getPdf(@RequestBody Map<String,Object> requestMap){
//        return billService.getPdf(requestMap);
//    }
//
//    @DeleteMapping("/delete/{billId}")
//    public ResponseEntity<String> deleteBill(@PathVariable Integer billId){
//        return billService.deleteBill(billId);
//    }
//}
//........................................................

package com.sboot.controller;

import com.sboot.entity.Bill;
import com.sboot.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    // ✅ Generate Bill using orderId
    @PostMapping("/generate/{orderId}")
    public ResponseEntity<String> generateReport(@PathVariable Long orderId,
                                                 @RequestParam(defaultValue = "CASH") String paymentMethod) {
        return billService.generateReport(orderId, paymentMethod);
    }

    // ✅ Get all bills
    @GetMapping("/getBills")
    public ResponseEntity<List<Bill>> getBills() {
        return billService.getBills();
    }

    // ✅ Download PDF (also emails it)
    @GetMapping("/getPdf/{orderId}")
    public ResponseEntity<byte[]> getPdf(@PathVariable Long orderId) {
        return billService.getPdf(orderId);
    }

    // ✅ Delete bill by billId
    @DeleteMapping("/delete/{billId}")
    public ResponseEntity<String> deleteBill(@PathVariable Integer billId) {
        return billService.deleteBill(billId);
    }
}
