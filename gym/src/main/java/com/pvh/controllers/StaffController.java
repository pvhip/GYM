/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pvh.controllers;

import com.pvh.pojo.Staff;
import com.pvh.services.StaffService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author admin
 */
@Controller
public class StaffController {
    
    @Autowired
    private StaffService staffService;

    @GetMapping("/staffs")
    public String listAdmins(Model model) {
        model.addAttribute("staffs", this.staffService.getAllStaffs());
        return "accounts";
    }

    @GetMapping("/staff/{id}")
    public String getAdmin(@PathVariable("id") Integer id, Model model) {
        if (id != null) {
            model.addAttribute("staff", this.staffService.getStaffById(id));
        }
        return "accounts";
    }

    @GetMapping("/staff/add")
    public String convertAdminForm(@RequestParam(name = "id", required = false) Integer id, Model model) {
        model.addAttribute("account", (id != null) ? this.staffService.getStaffById(id) : new Staff());
        model.addAttribute("formAction", "/staff-update");
        model.addAttribute("role", "staff");

        return "account-add";
    }
    @GetMapping("/staffs-sort")
    public ResponseEntity<List<Staff>> getStaffsSort(
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return ResponseEntity.ok(this.staffService.getAllSort(sortField, sortDir));
    }


    @PostMapping("/staff-update")
    public String updateAdmin(@ModelAttribute(value = "staff") Staff p, BindingResult result,
            Model model) {
        if (this.staffService.addOrUpdateStaff(p) != null) {
            return "redirect:/accounts";
        }
        return "account-add";
    }

    @DeleteMapping("/staff-delete/{id}")
    public String destroyAdmin(@PathVariable("id") Integer id, Model model) {
        if (id != null) {
            this.staffService.deleteStaff(id);
        }
        return "redirect:/accounts";
    }
}
