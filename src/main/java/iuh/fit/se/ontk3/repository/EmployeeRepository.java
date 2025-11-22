package iuh.fit.se.ontk3.repository;


import iuh.fit.se.ontk3.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);
    List<Employee> findByDepartmentId(Long departmentId);

    // Tìm danh sách employee đang tham gia 1 project cụ thể
    List<Employee> findDistinctByAssignments_Project_Id(Long projectId);

}