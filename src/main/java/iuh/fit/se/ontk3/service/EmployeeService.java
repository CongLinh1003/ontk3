package iuh.fit.se.ontk3.service;

import iuh.fit.se.ontk3.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();
    List<Employee> findByDepartmentId(Long departmentId);
    Employee findById(Long id);

    Employee create(Employee employee);

    Employee update(Long id, Employee employee);

    void deleteById(Long id);
}
