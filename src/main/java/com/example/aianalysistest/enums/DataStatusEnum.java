package com.example.aianalysistest.enums;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.enums
 * @ClassName: DataStatusEnum
 * @Author: HUANGcong
 * @Date: Created in 22:31 2026/4/12
 * @Version: 1.0
 * @Modified By: HuangCong
 */
public enum DataStatusEnum {

    VALID(1, "有效"),
    INVALID(0, "无效");

    private final Integer code;
    private final String description;

    DataStatusEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static DataStatusEnum fromCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (DataStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid data status code: " + code);
    }
}
