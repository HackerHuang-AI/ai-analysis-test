package com.example.aianalysistest.thrift;


import com.example.aianalysistest.annotation.ThriftMethod;
import com.example.aianalysistest.annotation.ThriftService;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.thrift
 * @ClassName: TestThriftA
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@ThriftService
public interface TestThriftA {

    @ThriftMethod
    public void testA1();

    @ThriftMethod
    public void testA2();

    @ThriftMethod
    public void testA4();

    @ThriftMethod
    public void testA3(Integer a, String b);
}
