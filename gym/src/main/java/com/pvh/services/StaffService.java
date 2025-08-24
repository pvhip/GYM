/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pvh.services;

import com.pvh.pojo.Staff;
import java.util.List;
import java.util.Map;

/**
 *
 * @author admin
 */
public interface StaffService {

    List<Staff> getStaffs(Map<String, String> params);

    List<Staff> getAllStaffs();
    
    List<Staff> getAllSort(String sortField, String sortDir);


    Staff getStaffById(Integer id);

    Staff addOrUpdateStaff(Staff s);

    boolean deleteStaff(Integer id);
}