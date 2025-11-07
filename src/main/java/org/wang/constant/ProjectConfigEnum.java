package org.wang.constant;

public enum ProjectConfigEnum {

    默认("0","org.wang","entity","ResultsVo","ResultsVo"),

    活动平台后台管理("1","com.xdf.activity","entity","ResultsVo","ResultsVo"),

    活动平台小程序("2","com.xdf.activityapi","pojo","ResultVo","ResultVo");

    ProjectConfigEnum(String prjCode,String rootPackagePath,String entityPath,String resultVoPath,String resultVoName){
        this.prjCode = prjCode;
        this.rootPackagePath = rootPackagePath;
        this.entityPath = entityPath;
        this.resultVoPath = resultVoPath;
        this.resultVoName = resultVoName;
    }

    private String prjCode;

    private String rootPackagePath;

    private String entityPath;

    private String resultVoPath;

    private String resultVoName;


    /**
     * 根据项目代号获取相应项目配置
     * @param prjCode
     * @return
     */
    public static ProjectConfigEnum getByProjectCode(String prjCode){
        ProjectConfigEnum[] projectConfigs = ProjectConfigEnum.values();
        for(ProjectConfigEnum projectConfig : projectConfigs){
            if(projectConfig.prjCode.equals(prjCode)){
                return projectConfig;
            }
        }
        return ProjectConfigEnum.默认;
    }

    public String getRootPackagePath() {
        return rootPackagePath;
    }

    public String getResultVoPath() {
        return resultVoPath;
    }

    public String getResultVoName() {
        return resultVoName;
    }

    public String getEntityPath() {
        return entityPath;
    }

    public String getPrjCode() {
        return prjCode;
    }
}
