package org.wang.constant;

public enum TemplateTypeEnum {

    controller("Controller",".controller"),

    service("Service",".service"),

    serviceImpl("ServiceImpl",".service.impl"),

    dao("Mapper",".dao"),

    entity ("",".entity"),

    xmlMapper("Mapper",".dao");

    TemplateTypeEnum(String fileSuffix,String packageFolder){
        this.fileSuffix = fileSuffix;
        this.packageFolder = packageFolder;
    }

    public String getFileSuffix() {
        return fileSuffix;
    }

    public String getPackageFolder() {
        return packageFolder;
    }

    private String fileSuffix;

    private String packageFolder;

    public static TemplateTypeEnum getByType(String type){
        TemplateTypeEnum[] enums = TemplateTypeEnum.values();
        for(TemplateTypeEnum typeEnum : enums){
            if(typeEnum.name().equals(type)){
                return typeEnum;
            }
        }
        return null;
    }

    public static Boolean isValid(String type){
        TemplateTypeEnum typeEnum = getByType(type);
        return typeEnum != null;
    }

}
