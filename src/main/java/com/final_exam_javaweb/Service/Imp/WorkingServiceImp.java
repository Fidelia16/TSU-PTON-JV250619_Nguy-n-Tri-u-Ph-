package com.final_exam_javaweb.Service.Imp;

import com.final_exam_javaweb.Model.working_management;
import com.final_exam_javaweb.Repository.WorkingRepository;
import com.final_exam_javaweb.Service.WorkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkingServiceImp implements WorkingService {
    @Autowired
    WorkingRepository workingRepo;
    @Override
    public List<working_management> findAll() {
        return workingRepo.findAll();
    }

    @Override
    public working_management findById(int id) {
        return workingRepo.findById(id);
    }

    @Override
    public boolean create(working_management working_management) {
        return workingRepo.create(working_management);
    }

    @Override
    public boolean update(working_management working_management) {
        return workingRepo.update(working_management);
    }

    @Override
    public boolean delete(int id) {
        return workingRepo.delete(id);
    }

    @Override
    public List<working_management> findByName(String keyword) {
        List<working_management> workingManagements= workingRepo.findAll();
        return workingManagements.stream().filter(p->p.getWorkingName().toLowerCase().
                contains(keyword.toLowerCase())).
                collect(Collectors.toList());
    }
}
