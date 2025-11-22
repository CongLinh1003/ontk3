package iuh.fit.se.ontk3.service.impl;

import iuh.fit.se.ontk3.dto.DepartmentEmployeeStatsDto;
import iuh.fit.se.ontk3.repository.DepartmentRepository;
import iuh.fit.se.ontk3.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public List<DepartmentEmployeeStatsDto> getDepartmentEmployeeStats() {
        return departmentRepository.getDepartmentEmployeeStats();
    }
}
