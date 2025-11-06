package org.wang.constant;

public enum TemplateTypeEnum {

    controller("Controller","controller",".java"),

    service("Service","service",".java"),

    serviceImpl("ServiceImpl","service/impl",".java"),

    dao("Mapper","dao",".java"),

    entity ("","entity",".java"),

    xmlMapper("Mapper","mapper",".xml"),

    dto("Dto","entity/dto",".java");

    TemplateTypeEnum(String fileSuffix,String fileFolder,String fileType){
        this.fileSuffix = fileSuffix;
        this.fileFolder = fileFolder;
        this.fileType = fileType;
    }

    public String getFileSuffix() {
        return fileSuffix;
    }

    public String getFileFolder() {
        return fileFolder;
    }

    private String fileSuffix;

    private String fileFolder;

    public String getFileType() {
        return fileType;
    }

    private String fileType;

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
