package com.sboot.InitController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.sboot.Dao.RoleDao;
import com.sboot.Dao.UserDao;
import com.sboot.entity.Role;
import com.sboot.entity.User;



@RestController("initControllerBean")
@RequestMapping("/setup")
public class InitController {

    @Autowired
    private RoleDao roleDao;

//    @Autowired
//    private AddressRepository addressRepo;

    @Autowired
    private UserDao userDao;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/init")
    public ResponseEntity<String> initializeData() {
        // Predefined Roles
        Role adminRole = new Role(null, "ADMIN");
        Role procurementOfficerRole = new Role(2L, "PROCUREMENT_OFFICER");
        Role inventoryManagerRole=new Role(3L,"INVENTORY_MANAGER");
        Role productionManagerRole = new Role(4L, "PRODCUTION_MANAGER");
        Role prodcutionSchedulerRole=new Role(5L,"PRODCUTION_SCHEDULER");
        Role supplierRole=new Role(6L,"SUPPLIER");
        roleDao.saveAll(List.of(adminRole,  procurementOfficerRole, productionManagerRole,inventoryManagerRole,productionManagerRole,prodcutionSchedulerRole,supplierRole));

//        // Address for sample user
//        Address address = new Address(
//            1L, "123 Main St", "NY", "New York", "10001", "USA"
//        );
//        addressRepo.save(address);

        // Admin user with encrypted password
     //   if (!userDao.existsById("1HYD")) { 
        User admin = userDao.findById("1HYD").orElse(new User());
        admin.setUserId("1HYD");
        admin.setUserName("Sumit");
        admin.setUserPassword(passwordEncoder.encode("Sumit@123")); // 🔐 Hashed password
        admin.setUserEmail("Sumit@gmail.com");
//      admin.setUserFullName("Sumit Kumae");
        admin.setUserMobile("9876543210");
        admin.setUserProfileImg("Sumit.img");
        //debugong......
        System.out.println("Fetched role: " + adminRole.getRoleName());
        //...........
        Role role = roleDao.findByRoleName("ADMIN")
        	    .orElseThrow(() -> new RuntimeException("ADMIN role not found"));
        admin.setUserRole(role);
//      admin.setAddress(address);
        userDao.save(admin);

        return ResponseEntity.ok("Initial roles, address, and admin user inserted successfully.");
    }
    
}
