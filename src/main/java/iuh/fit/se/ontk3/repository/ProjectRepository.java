package iuh.fit.se.ontk3.repository;

import iuh.fit.se.ontk3.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByDepartmentId(Long departmentId);

    List<Project> findByStatus(String status);
}
