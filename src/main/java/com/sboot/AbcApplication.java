//package com.sboot;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.scheduling.annotation.EnableScheduling;
//
//
//@EntityScan(basePackages = "com.sboot.entity")
//@EnableScheduling    //added this....
//@SpringBootApplication(scanBasePackages = {
//	    "com.sboot.controller",
//	    "com.sboot.service",
//	    "com.sboot.repository",
//	    "com.sboot.entity",
//	    "com.sboot.JWT"   // <-- keep only the one with SecurityConfig
//	})
//public class AbcApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(AbcApplication.class, args);
//		System.out.println("abc Working....");
//	}
//
//}


package com.sboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EntityScan(basePackages = "com.sboot.entity")
@EnableScheduling
public class AbcApplication {

    public static void main(String[] args) {
        SpringApplication.run(AbcApplication.class, args);
        System.out.println("abc Working....");
    }
}
