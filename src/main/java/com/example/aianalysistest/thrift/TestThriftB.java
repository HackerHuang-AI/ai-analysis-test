package com.example.aianalysistest.thrift;


import com.example.aianalysistest.annotation.ThriftMethod;
import com.example.aianalysistest.annotation.ThriftService;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.thrift
 * @ClassName: TestThriftB
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@ThriftService
public interface TestThriftB {

    @ThriftMethod
    public void testB1();

    @ThriftMethod
    public void testB2();

    @ThriftMethod
    public void testB3();
}
