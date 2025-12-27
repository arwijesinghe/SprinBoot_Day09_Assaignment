package com.datamodeling.modeling.Service;

import com.datamodeling.modeling.Model.Department;

import java.util.List;

public interface DepartmentService{

    Department create(Department department);
    List<Department> findAll();
    Department update(long id, Department department);
    boolean delete(long id);
}
