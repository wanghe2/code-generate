package ${projectConfig.rootPackagePath}.${projectConfig.entityPath}.${baseFolder};

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

<#list impClassList as importClass>
import ${importClass};
</#list>

@TableName("${tableName}")
@Data
public class ${entityName} {

<#list fieldList as field>
    <#if field.propertyName = "id">
    @TableId(type = IdType.AUTO)
    </#if>
    <#if field.annotation?? && field.annotation != '' >
    @ApiModelProperty("${field.annotation}")
    </#if>
    private ${field.propertyType} ${field.propertyName};

</#list>
}
