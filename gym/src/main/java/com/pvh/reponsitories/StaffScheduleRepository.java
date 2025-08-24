/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pvh.reponsitories;

import com.pvh.pojo.StaffSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 *
 * @author admin
 */
public interface StaffScheduleRepository extends JpaRepository<StaffSchedule, Integer>, JpaSpecificationExecutor<StaffSchedule>{
    
}
