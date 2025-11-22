package iuh.fit.se.ontk3.controller;

import iuh.fit.se.ontk3.dto.DepartmentEmployeeStatsDto;
import iuh.fit.se.ontk3.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ReportController {

    private final DepartmentService departmentService;

    public ReportController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/reports/department-employee")
    public String showDepartmentEmployeeStats(Model model) {
        List<DepartmentEmployeeStatsDto> stats =
                departmentService.getDepartmentEmployeeStats();
        model.addAttribute("stats", stats);
        return "reports/department_employee_stats";
    }
}
