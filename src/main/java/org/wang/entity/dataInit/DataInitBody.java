package org.wang.entity.dataInit;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class DataInitBody {

    //要调用类的bean名称 ，通过spring容器获取到对象
    private String beanName;

    //要调用的类 ，全路径
    private String className;

    private String methodName;

    //方法的参数 ，必须和实际参数相对应 ，个数和顺序不能错 ，可以是空值
    private List<MethodParam> methodParams;

    @Data
    public static class MethodParam{

        //是否为列表
        private Boolean isList = false;

        //参数的类型 ，如果是具体的实体对象 ，需要写全路径 （部分类型不需要json转化 ，直接强转）
        private String classType;

        //实际的参数值 ，可以通过json转化对对应的实体类
        private String value;
    }

    /**
     * 解析实际的参数值， string 、date 做特殊解析，其他使用阿里的json组件进行解析
     * @return
     * @throws ClassNotFoundException
     */
    public List<Object> getParamValueList() throws Exception {
        if(CollectionUtils.isEmpty(methodParams)){
            return new ArrayList<>();
        }
        List<Object> params = new ArrayList<>();
        for(MethodParam param : methodParams){
            Object paramValue = null;
            if(param.getValue() == null){
                params.add(paramValue);
                continue;
            }
            paramValue =  param.isList ? praseForList(param) : paramForObject(param) ;
            params.add(paramValue);
        }
        return params;
    }



    /**
     * 针对数组进行解析
     * @param param
     * @return
     */
    private Object praseForList(MethodParam param) throws ClassNotFoundException {
        Class paramClass = Class.forName(param.getClassType());
        List list = JSONArray.parseArray(param.getValue(),paramClass);
        return list;
    }

    /**
     * 针对对象进行解析
     * @param param
     * @return
     */
    private Object paramForObject(MethodParam param) throws Exception {
        if("String".equals(param.getClassType())){
            return (String) param.getValue();
        }
        if("Date".equals(param.getClassType())){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return (Date) sdf.parse(param.getValue());
        }
        //其他类型，走json转化
        Class paramClass = Class.forName(param.getClassType());
        Object paramValue = JSON.parseObject(param.getValue(),paramClass);
        return paramValue;
    }
}
