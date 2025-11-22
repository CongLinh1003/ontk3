package iuh.fit.se.ontk3.dto;

public class DepartmentEmployeeStatsDto {

    private Long departmentId;
    private String departmentName;
    private Long employeeCount;

    public DepartmentEmployeeStatsDto(Long departmentId, String departmentName, Long employeeCount) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.employeeCount = employeeCount;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Long getEmployeeCount() {
        return employeeCount;
    }
}
