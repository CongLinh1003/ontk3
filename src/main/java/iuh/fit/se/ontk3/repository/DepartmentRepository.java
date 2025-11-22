package iuh.fit.se.ontk3.repository;

import iuh.fit.se.ontk3.dto.DepartmentEmployeeStatsDto;
import iuh.fit.se.ontk3.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    @Query("""
           SELECT new iuh.fit.se.ontk3.dto.DepartmentEmployeeStatsDto(
               d.id,
               d.name,
               COUNT(e.id)
           )
           FROM Department d
           LEFT JOIN d.employees e
           GROUP BY d.id, d.name
           ORDER BY d.name
           """)
    List<DepartmentEmployeeStatsDto> getDepartmentEmployeeStats();
    Optional<Department> findByCode(String code);
}
