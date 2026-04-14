package com.example.aianalysistest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description: Thrift枚举基础注解
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.annotation
 * @ClassName: ThriftEnum
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ThriftEnum {

    /**
     * 枚举名称，默认使用类名
     */
    String name() default "";

    /**
     * 枚举描述
     */
    String description() default "";

    /**
     * 是否使用 names() 方法
     */
    boolean useNames() default true;

    /**
     * 是否使用 valueOf() 方法
     */
    boolean useValueOf() default true;

    /**
     * 枚举值类型
     */
    ThriftEnumType enumType() default ThriftEnumType.I32;

    /**
     * 未知值处理策略
     */
    UnknownValue unknownValue() default UnknownValue.THROW_EXCEPTION;

    /**
     * 枚举值类型
     */
    enum ThriftEnumType {
        BYTE,
        I16,
        I32,
        I64,
        STRING
    }

    /**
     * 未知值处理策略
     */
    enum UnknownValue {
        /**
         * 抛出异常
         */
        THROW_EXCEPTION,

        /**
         * 返回null
         */
        RETURN_NULL,

        /**
         * 返回默认值
         */
        RETURN_DEFAULT
    }
}

