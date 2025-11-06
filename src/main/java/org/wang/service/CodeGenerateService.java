package org.wang.service;

import org.wang.entity.generate.dto.GenerateParamDto;

public interface CodeGenerateService {

    String generateCodeFile(GenerateParamDto dto);
}
