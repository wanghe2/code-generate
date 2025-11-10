package org.wang.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.wang.entity.ResultsVo;
import org.wang.entity.generate.dto.GenerateParamDto;
import org.wang.service.generate.CodeGenerateService;

@RestController
@RequestMapping("/generate")
public class GeneratorController {

    @Autowired
    private CodeGenerateService codeGenerateService;

    @PostMapping("generateCode")
    public ResultsVo<?> generateCode(@RequestBody GenerateParamDto params){
        if(!StringUtils.hasText(params.getTableName())){
            return ResultsVo.fail("表名为空");
        }
        ResultsVo<?> res = codeGenerateService.generateCodeFile(params);
        return res;
    }
}
