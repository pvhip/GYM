/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pvh.controllers.api;

import com.pvh.pojo.Staff;
import com.pvh.services.StaffService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api")
public class ApiStaffController {

    @Autowired
    private StaffService staffService;

    // Lấy toàn bộ staff
    @GetMapping("/staffs-all")
    public ResponseEntity<List<Staff>> getAllStaffs() {
        return ResponseEntity.ok(this.staffService.getAllStaffs());
    }

    // Lọc staff theo params (ví dụ: name, type, facility,…)
    @GetMapping("/staffs-filter")
    public ResponseEntity<List<Staff>> getStaffsFilter(@RequestParam Map<String, String> params) {
        return ResponseEntity.ok(this.staffService.getStaffs(params));
    }

    // Sắp xếp staff
    @GetMapping("/staffs-sort")
    public ResponseEntity<List<Staff>> getStaffsSort(
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(this.staffService.getAllSort(sortField, sortDir));
    }

    // Lấy staff theo ID
    @GetMapping("/staff/{id}")
    public ResponseEntity<Staff> getStaffById(@PathVariable("id") Integer id) {
        if (id == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(this.staffService.getStaffById(id));
    }

    // Thêm mới hoặc cập nhật staff
    @PostMapping("/staff-update")
    public ResponseEntity<Staff> addOrUpdateStaff(@RequestBody Staff staff) {
        return ResponseEntity.ok(this.staffService.addOrUpdateStaff(staff));
    }

    // Xóa staff theo ID
    @DeleteMapping("/staff-delete/{id}")
    public ResponseEntity<Void> deleteStaff(@PathVariable("id") Integer id) {
        if (this.staffService.deleteStaff(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
