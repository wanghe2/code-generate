package org.wang.constant;

public enum TemplateTypeEnum {

    controller,

    service,
    serviceImpl,

    dao,

    entity ,

    mapper;

    public static Boolean isValid(String type){
        TemplateTypeEnum[] enums = TemplateTypeEnum.values();
        for(TemplateTypeEnum typeEnum : enums){
            if(typeEnum.name().equals(type)){
                return true;
            }
        }
        return false;
    }

}
