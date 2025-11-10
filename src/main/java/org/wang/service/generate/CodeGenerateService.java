package org.wang.service.generate;

import org.wang.entity.ResultsVo;
import org.wang.entity.generate.dto.GenerateParamDto;

public interface CodeGenerateService {
    ResultsVo<?> generateCodeFile(GenerateParamDto dto);
}
