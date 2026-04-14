package com.example.aianalysistest.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.common
 * @ClassName: Result
 * @Author: HUANGcong
 * @Date: Created in 22:42 2026/4/12
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    
    // 状态码 00 成功 01 失败
    private String code;
    
    // 提示信息
    private String message;
    
    // 数据
    private T data;
    
    public static <T> Result<T> success() {
        return new Result<>("00", "操作成功", null);
    }
    
    public static <T> Result<T> success(T data) {
        return new Result<>("00", "操作成功", data);
    }
    
    public static <T> Result<T> success(String message, T data) {
        return new Result<>("00", message, data);
    }
    
    public static <T> Result<T> error() {
        return new Result<>("01", "操作失败", null);
    }
    
    public static <T> Result<T> error(String message) {
        return new Result<>("01", message, null);
    }
    
    public static <T> Result<T> error(String code, String message) {
        return new Result<>(code, message, null);
    }
    
    public boolean isSuccess() {
        return this.code != null && this.code == "00";
    }
}
