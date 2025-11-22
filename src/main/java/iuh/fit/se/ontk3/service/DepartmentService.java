package iuh.fit.se.ontk3.service;

import iuh.fit.se.ontk3.dto.DepartmentEmployeeStatsDto;

import java.util.List;

public interface DepartmentService {

    List<DepartmentEmployeeStatsDto> getDepartmentEmployeeStats();
}
