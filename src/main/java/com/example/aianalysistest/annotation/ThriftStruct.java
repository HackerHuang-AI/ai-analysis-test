package com.example.aianalysistest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description: Thrift结构体基础注解
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.annotation
 * @ClassName: ThriftStruct
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ThriftStruct {

    /**
     * 结构体名称，默认使用类名
     */
    String name() default "";

    /**
     * 结构体描述
     */
    String description() default "";

    /**
     * 结构体版本号
     */
    int version() default 0;

    /**
     * 是否保留未知字段
     */
    boolean preserveUnknownFields() default false;

    /**
     * 序列化顺序
     */
    int ordinal() default 0;
}

