package com.wipro.inventorysys.service;

import com.wipro.inventorysys.dto.SupplierDTO;
import com.wipro.inventorysys.entity.Supplier;
import com.wipro.inventorysys.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepo;

    public SupplierService(SupplierRepository supplierRepo) {
        this.supplierRepo = supplierRepo;
    }

    public List<SupplierDTO> getAllSuppliers() {
        return supplierRepo.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public SupplierDTO getSupplierById(Long id) {
        return supplierRepo.findById(id).map(this::convertToDTO).orElse(null);
    }

    public SupplierDTO createSupplier(SupplierDTO dto) {
        Supplier supplier = new Supplier();
        supplier.setName(dto.getName());
        supplier.setContact(dto.getContact());
        return convertToDTO(supplierRepo.save(supplier));
    }

    public void deleteSupplier(Long id) {
        supplierRepo.deleteById(id);
    }

    private SupplierDTO convertToDTO(Supplier supplier) {
        SupplierDTO dto = new SupplierDTO();
        dto.setId(supplier.getId());
        dto.setName(supplier.getName());
        dto.setContact(supplier.getContact());
        return dto;
    }
    
    public SupplierDTO updateSupplier(Long id, SupplierDTO dto) {
        Supplier s = supplierRepo.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + id));
        s.setName(dto.getName());
        s.setContact(dto.getContact());
        return convertToDTO(supplierRepo.save(s));
    }
}
