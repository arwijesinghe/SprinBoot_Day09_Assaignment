package com.datamodeling.modeling.Service;

import com.datamodeling.modeling.Model.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class DepartmentServiceImpl implements DepartmentService{

    private List<Department> departments = new ArrayList<>();
    private long idCounter = 1;



    @Override
    public Department create(Department department) {
        department.setId(idCounter++);
        departments.add(department);
        return department;
    }

    @Override
    public List<Department> findAll() {
        return departments;
    }

    @Override
    public Department update(long id, Department department) {
        for(Department d:departments){
            if(d.getId()==id){
                d.setName(department.getName());
                d.setAddress(department.getAddress());
                return d;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id) {
        return departments.removeIf(d -> d.getId() == id);
    }

}
