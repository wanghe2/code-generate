package org.wang.controller.api;

import freemarker.template.TemplateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.wang.entity.dto.GenerateParamDto;
import org.wang.service.CodeGenerateService;

import java.io.IOException;

@RestController
@RequestMapping("/generate")
public class GeneratorController {

    @Autowired
    private CodeGenerateService codeGenerateService;

    @GetMapping("generateController")
    public String generateController(GenerateParamDto params) throws IOException, TemplateException {
        if(!StringUtils.hasText(params.getTableName())){
            return "表名称为空";
        }
        String isSuccess = codeGenerateService.generateCodeFile(params);
        return isSuccess;
    }
}
