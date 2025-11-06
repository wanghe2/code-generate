package ${projectConfig.rootPackagePath}.service.${baseFolder};

import com.github.pagehelper.PageInfo;

import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${projectConfig.resultVoPath};
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.${entityName};
import ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder}.dto.${entityName}Dto;

public interface ${entityName}Service {

    PageInfo<${entityName}> getList(${entityName}Dto dto);

    ${projectConfig.resultVoName}<?> save(${entityName} ${instanceName});

    ${projectConfig.resultVoName}<?> updateStatus(${entityName} ${instanceName});

    ${projectConfig.resultVoName}<?> deleteById(Integer id);

    ${entityName} queryById(Integer id);

}