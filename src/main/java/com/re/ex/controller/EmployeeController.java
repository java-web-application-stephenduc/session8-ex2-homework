package com.re.ex.controller;

import com.re.ex.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

        @GetMapping("/hr/add-employee")
        public String addEmployee(Model model) {
            model.addAttribute("employee", new EmployeeDto());
            return "ex2/employee-form";
        }

        @PostMapping("/hr/add-employee")
        public String saveEmployee(
                @Valid @ModelAttribute("employee") EmployeeDto employee,
                BindingResult bindingResult) {

            if (bindingResult.hasErrors()) {
                // Spring sẽ tự động giữ đối tượng 'employee' và các lỗi trong BindingResult
                // để Thymeleaf có thể truy cập và hiển thị.
                return "ex2/employee-form";
            }

            // Logic Service...
            return "redirect:/hr/success";
        }
}
