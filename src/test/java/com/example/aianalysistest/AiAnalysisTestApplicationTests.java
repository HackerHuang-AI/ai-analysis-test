package com.example.aianalysistest;

import com.example.aianalysistest.bo.BasePageOutBO;
import com.example.aianalysistest.vo.BasePageInVO;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @Description: SpringBoot 测试类
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest
 * @ClassName: AiAnalysisTestApplicationTests
 * @Author: HUANGcong
 * @Date: Created in 2026/4/12
 * @Version: 1.0
 * @Modified By: HuangCong
 */
@SpringBootTest
class AiAnalysisTestApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void paginationRequestUsesTemplateDefaultsAndConstraints() {
        BasePageInVO request = new BasePageInVO();
        assertThat(request.getPageNo()).isEqualTo(1);
        assertThat(request.getPageSize()).isEqualTo(10);
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            assertThat(validator.validate(request)).isEmpty();
            request.setPageSize(100);
            assertThat(validator.validate(request)).isEmpty();
            request.setPageNo(0);
            request.setPageSize(101);
            assertThat(validator.validate(request)).extracting(v -> v.getMessage())
                    .containsExactlyInAnyOrder("1201102", "1201103");
        }
    }

    @Test
    void paginationResponseOmitsUnsetOptionalFieldsAndPreservesZeroAndFalse() {
        BasePageOutBO<String> page = new BasePageOutBO<>();
        page.setPageNo(1);
        page.setPageSize(10);
        page.setRecords(List.of());
        var mapper = JsonMapper.builder().build();
        var json = mapper.valueToTree(page);
        assertThat(json.size()).isEqualTo(3);
        assertThat(json.has("total")).isFalse();
        assertThat(json.has("totalPages")).isFalse();
        assertThat(json.has("hasNext")).isFalse();

        page.setTotal(0L);
        page.setTotalPages(0L);
        page.setHasNext(false);
        json = mapper.valueToTree(page);
        assertThat(json.get("total").longValue()).isZero();
        assertThat(json.get("totalPages").longValue()).isZero();
        assertThat(json.get("hasNext").booleanValue()).isFalse();
    }

}
