package org.wang.service;

import org.wang.entity.dto.GenerateParamDto;

public interface CodeGenerateService {

    String generateCodeFile(GenerateParamDto dto);
}
