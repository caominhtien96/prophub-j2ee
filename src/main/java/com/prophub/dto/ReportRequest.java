package com.prophub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReportRequest {

    @NotBlank(message = "Vui lòng nhập lý do báo cáo")
    @Size(min = 10, max = 500, message = "Lý do báo cáo phải từ 10 đến 500 ký tự")
    private String reason;
}
