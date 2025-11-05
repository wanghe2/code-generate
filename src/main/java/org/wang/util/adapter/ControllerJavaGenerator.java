package org.wang.util.adapter;

import org.springframework.stereotype.Component;
import org.wang.entity.generate.DataTable;

import java.util.Map;

@Component
public class ControllerJavaGenerator implements IGenerator{

    @Override
    public String getType() {
        return null;
    }

    @Override
    public Map<String, Object> getDataModel(DataTable dataTable) {
        return null;
    }

    @Override
    public String getTemplateFileName() {
        return null;
    }
}
