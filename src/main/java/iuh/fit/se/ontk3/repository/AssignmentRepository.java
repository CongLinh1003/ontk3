package iuh.fit.se.ontk3.repository;

import iuh.fit.se.ontk3.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByEmployeeId(Long employeeId);

    List<Assignment> findByProjectId(Long projectId);

    List<Assignment> findByProjectIdAndRole(Long projectId, String role);
}
