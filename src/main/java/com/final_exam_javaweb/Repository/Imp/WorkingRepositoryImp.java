package com.final_exam_javaweb.Repository.Imp;

import com.final_exam_javaweb.Model.working_management;
import com.final_exam_javaweb.Repository.WorkingRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class WorkingRepositoryImp implements WorkingRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<working_management> findAll() {
        return entityManager.createQuery("from working_management", working_management.class).getResultList();
    }

    @Transactional
    @Override
    public boolean create(working_management working_management) {
        try {
            entityManager.persist(working_management);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean update(working_management working_management) {
        try {
            entityManager.merge(working_management);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean delete(int id) {
        try {
            working_management workingManagement= findById(id);
            entityManager.remove(workingManagement);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public working_management findById(int id) {
        return entityManager.createQuery("from working_management where id=:id",
                        working_management.class).
                setParameter("id", id).getSingleResult();
    }
}
