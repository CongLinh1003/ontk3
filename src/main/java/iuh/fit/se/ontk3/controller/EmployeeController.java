package iuh.fit.se.ontk3.controller;

import iuh.fit.se.ontk3.entity.Employee;
import iuh.fit.se.ontk3.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // View danh sách
    @GetMapping
    public String listEmployees(@RequestParam(name = "departmentId", required = false) Long departmentId,
                                Model model) {
        if (departmentId != null) {
            model.addAttribute("employees",
                    employeeService.findByDepartmentId(departmentId));
            model.addAttribute("departmentId", departmentId);
        } else {
            model.addAttribute("employees", employeeService.findAll());
        }

        return "employees/list";
    }
    // View form tạo mới
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employees/create";   // dùng file create.html
    }

    // Xử lý submit tạo mới
    @PostMapping
    public String createEmployee(@Valid @ModelAttribute("employee") Employee employee,
                                 BindingResult bindingResult,
                                 Model model) {

        if (bindingResult.hasErrors()) {
            return "employees/create";
        }

        try {
            employeeService.create(employee);
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("email", "email.exists", ex.getMessage());
            return "employees/create";
        }

        return "redirect:/employees";
    }

    // View form edit
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.findById(id);
        model.addAttribute("employee", employee);
        return "employees/edit";   // dùng file edit.html
    }

    // Submit edit
    @PostMapping("/{id}")
    public String updateEmployee(@PathVariable Long id,
                                 @Valid @ModelAttribute("employee") Employee employee,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "employees/edit";
        }

        try {
            employeeService.update(id, employee);
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("email", "email.exists", ex.getMessage());
            return "employees/edit";
        }

        return "redirect:/employees";
    }

    // Xóa
    @PostMapping("/{id}/delete")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteById(id);
        return "redirect:/employees";
    }
}

