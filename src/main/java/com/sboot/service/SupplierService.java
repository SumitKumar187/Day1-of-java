package com.sboot.service;

import com.sboot.entity.RawMaterial;
import com.sboot.entity.Supplier;
import com.sboot.Dao.SupplierDao;
import com.sboot.dto.RawMaterialRequest;
import com.sboot.dto.SupplierOrderRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SupplierService {

    @Autowired
    private SupplierDao supplierDao;

    // ✅ Add new supplier
    public Supplier addSupplier(Supplier supplier) {
        return supplierDao.save(supplier);
    }

    // ✅ Update supplier
    public Supplier updateSupplier(Long supplierId, Supplier updatedSupplier) {
        Supplier existingSupplier = supplierDao.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + supplierId));

        existingSupplier.setSupplierName(updatedSupplier.getSupplierName());
        existingSupplier.setSupplierNumber(updatedSupplier.getSupplierNumber());
        existingSupplier.setSupplierEmail(updatedSupplier.getSupplierEmail());
        existingSupplier.setSupplierContactPerson(updatedSupplier.getSupplierContactPerson());
        existingSupplier.setAddress(updatedSupplier.getAddress());

        return supplierDao.save(existingSupplier);
    }

    // ✅ Get all suppliers
    public List<Supplier> getAllSuppliers() {
        return supplierDao.findAll();
    }

    // ✅ Get supplier by ID
    public Supplier getSupplierById(Long id) {
        return supplierDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + id));
    }

    // ✅ Delete supplier
    public void deleteSupplier(Long id) {
        Supplier supplier = supplierDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + id));
        supplierDao.delete(supplier);
    }

public Supplier addSupplier(SupplierOrderRequest dto) {
    Supplier supplier = new Supplier();
    supplier.setSupplierName(dto.getSupplierName());
    supplier.setSupplierNumber(dto.getSupplierNumber());
    supplier.setSupplierEmail(dto.getSupplierEmail());
    supplier.setSupplierContactPerson(dto.getSupplierContactPerson());
    supplier.setAddress(dto.getAddress());

    List<RawMaterial> rawMaterials = new ArrayList<>();
    for (RawMaterialRequest rmDto : dto.getRawMaterials()) {
        RawMaterial rm = new RawMaterial();
        rm.setRwName(rmDto.getRwName());
        rm.setRwDescription(rmDto.getRwDescription());
        rm.setRwUnitPrice(rmDto.getRwUnitPrice());
        rm.setRwQuantity(rmDto.getRwQuantity());
        rm.setRwImage(rmDto.getRwImage());
        rm.setSupplier(supplier);
        rawMaterials.add(rm);
    }

    supplier.setRawMaterials(rawMaterials);
    return supplierDao.save(supplier);
	}

}
