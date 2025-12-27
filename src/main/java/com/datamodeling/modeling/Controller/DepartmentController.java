package com.datamodeling.modeling.Controller;

import com.datamodeling.modeling.Model.Department;
import com.datamodeling.modeling.Service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public Department create(@RequestBody Department department) {
        return departmentService.create(department);
    }

    @GetMapping
    public List<Department> GetAll()    {
        return departmentService.findAll();
    }

//    @PutMapping
//    public Department update(
//            @PathVariable long id,
//            @RequestBody Department department) {
//        return departmentService.update(id, department);
//    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> update(
            @PathVariable long id,
            @RequestBody Department department) {

        Department updated = departmentService.update(id, department);
        return ResponseEntity.ok(updated);
    }

//    @DeleteMapping
//    public String delete(@PathVariable long id) {
//        departmentService.delete(id);
//        return "Department deleted";
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable long id) {
        boolean deleted = departmentService.delete(id);
        return ResponseEntity.ok("Department deleted successfully");
    }


}
