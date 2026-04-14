package com.example.aianalysistest.thrift;


import com.example.aianalysistest.annotation.ThriftMethod;
import com.example.aianalysistest.annotation.ThriftService;

/**
 * @Description:
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.thrift
 * @ClassName: TestThriftC
 * @Author: HUANGcong
 * @Date: Created in 2026/2/27
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@ThriftService
public interface TestThriftC {

    @ThriftMethod
    public void testC1();

    @ThriftMethod
    public void testC2();

    @ThriftMethod
    public void testC3();
}
