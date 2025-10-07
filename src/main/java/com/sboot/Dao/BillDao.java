//package com.sboot.Dao;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.sboot.entity.Bill;
//
//@Repository
//public interface BillDao extends JpaRepository<Bill,Integer>{
//
//	List<Bill> getAllBills();
//}
//..........................................

package com.sboot.Dao;

import com.sboot.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BillDao extends JpaRepository<Bill, Integer> {

    @Query(name = "Bill.getAllBills")
    List<Bill> getAllBills();

    Bill findByOrder_CustomerOrderId(Long orderId);
}
