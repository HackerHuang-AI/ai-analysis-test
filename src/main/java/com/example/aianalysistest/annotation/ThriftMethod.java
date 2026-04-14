package com.example.aianalysistest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description: Thrift方法基础注解
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.annotation
 * @ClassName: ThriftMethod
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ThriftMethod {

    /**
     * 方法名称，默认使用方法名
     */
    String name() default "";

    /**
     * 方法描述
     */
    String description() default "";

    /**
     * 是否oneway（不等待响应）
     */
    boolean oneway() default false;

    /**
     * 超时时间（毫秒）
     */
    int timeout() default 0;

    /**
     * 是否启用压缩
     */
    boolean compressed() default false;

    /**
     * 异常声明列表
     */
    Class<? extends Throwable>[] exceptions() default {};
}

