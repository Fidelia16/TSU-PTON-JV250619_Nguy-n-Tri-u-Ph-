package com.final_exam_javaweb.Repository;

import java.util.List;
import com.final_exam_javaweb.Model.working_management;

public interface WorkingRepository {
    List<working_management> findAll();
    boolean create(working_management working_management);
    boolean update(working_management working_management);
    boolean delete(int id);
    working_management findById(int id);
}
