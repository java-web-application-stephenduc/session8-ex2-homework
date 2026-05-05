package com.re.ex.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmployeeDto {

    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 18, message = "Nhân viên phải từ 18 tuổi trở lên")
    private Integer age;

    // Các trường khác...
}
