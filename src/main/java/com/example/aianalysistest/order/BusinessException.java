package com.example.aianalysistest.order;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.order
 * @ClassName: BusinessException
 * @Author: HUANGcong
 * @Date: Created in 2026/2/26
 * @Version: 1.0
 * @Modified By: HuangCong
 */
public class BusinessException extends Exception{

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
