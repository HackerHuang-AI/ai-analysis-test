package com.example.aianalysistest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description: Thrift服务基础注解
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.annotation
 * @ClassName: ThriftService
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ThriftService {

    /**
     * 服务名称，默认使用接口名
     */
    String name() default "";

    /**
     * 服务版本号
     */
    String version() default "";

    /**
     * 服务描述
     */
    String description() default "";

    /**
     * 服务分组
     */
    String group() default "";

    /**
     * 是否启用
     */
    boolean enabled() default true;

    /**
     * 连接超时时间（毫秒）
     */
    int connectTimeout() default 0;

    /**
     * 读取超时时间（毫秒）
     */
    int readTimeout() default 0;

    /**
     * 最大并发连接数
     */
    int maxConnections() default 0;

    /**
     * 负载均衡策略
     */
    String loadBalancer() default "round robin";

    /**
     * 重试次数
     */
    int retries() default 0;

    /**
     * 编码格式
     */
    String encoding() default "UTF-8";
}

