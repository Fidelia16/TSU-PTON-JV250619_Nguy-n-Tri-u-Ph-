package com.final_exam_javaweb.Service;

import com.final_exam_javaweb.Model.working_management;

import java.util.List;

public interface WorkingService {
    List<working_management> findAll();
    working_management findById(int id);
    boolean create(working_management working_management);
    boolean update(working_management working_management);
    boolean delete(int id);
    List<working_management> findByName(String keyword);
}
