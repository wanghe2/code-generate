package org.wang.util.adapter;

import org.springframework.stereotype.Component;
import org.wang.constant.TemplateTypeEnum;
import org.wang.entity.generate.DataTable;

import java.util.HashMap;
import java.util.Map;

@Component
public class EntityJavaGenerator implements IGenerator{

    @Override
    public String getType() {
        return TemplateTypeEnum.entity.name();
    }

    @Override
    public String getTemplateFileName() {
        return "entity.ftl";
    }
}
