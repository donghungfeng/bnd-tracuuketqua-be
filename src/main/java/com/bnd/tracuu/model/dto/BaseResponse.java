package com.bnd.tracuu.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BaseResponse<T> {
    private int code;        // 0 = OK, khác 0 = lỗi nghiệp vụ
    private String message;  // mô tả
    private T result;        // dữ liệu trả về
}
