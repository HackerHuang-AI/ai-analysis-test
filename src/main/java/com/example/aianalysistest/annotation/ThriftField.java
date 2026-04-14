package com.example.aianalysistest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description: Thrift字段基础注解
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.annotation
 * @ClassName: ThriftField
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ThriftField {

    /**
     * 字段编号（必填）
     */
    int id();

    /**
     * 字段名称，默认使用变量名
     */
    String name() default "";

    /**
     * 字段描述
     */
    String description() default "";

    /**
     * 字段类型（Thrift类型枚举）
     */
    ThriftType type() default ThriftType.STRING;

    /**
     * 是否 required（必填）
     */
    boolean required() default false;

    /**
     * 是否可选
     */
    boolean optional() default false;

    /**
     * 默认值
     */
    String defaultValue() default "";

    /**
     * 序列化顺序
     */
    int ordinal() default 0;

    /**
     * 是否跳过序列化
     */
    boolean skipSerialization() default false;

    /**
     * 是否跳过反序列化
     */
    boolean skipDeserialization() default false;

    /**
     * Thrift类型枚举
     */
    enum ThriftType {
        BOOL,
        BYTE,
        DOUBLE,
        I16,
        I32,
        I64,
        STRING,
        STRUCT,
        MAP,
        SET,
        LIST,
        ENUM,
        UTF8,
        UTF16,
        VOID,
        STOP
    }
}

