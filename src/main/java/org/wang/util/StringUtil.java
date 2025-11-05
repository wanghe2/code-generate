package org.wang.util;

import org.springframework.util.StringUtils;

public class StringUtil {

    /**
     * 驼峰式命名法
     * @param s
     * @return
     */
    public static String toCamelCase(String s) {
        if (s == null) {
            return null;
        }

        s = s.toLowerCase();

        StringBuilder sb = new StringBuilder(s.length());

        boolean upperCase = false;
        for (int i = 0; i < s.length(); i++) {
            // 找字符
            char c = s.charAt(i);
            // 如果是下划线
            if (c == '_') {
                // 将大写设置为true
                upperCase = true;
            } else if (upperCase) {
                // 下次转换首字母
                sb.append(Character.toUpperCase(c));
                // 将大写设置为false
                upperCase = false;
            } else {
                // 追加
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 驼峰转下划线
     * @param s
     * @return
     */
    public static String toUnderScoreCaseString(String s) {
        if (s == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        //前置字符是否大写
        boolean preCharIsUpperCase = true;
        //当前字符是否大写
        boolean curreCharIsUpperCase = true;
        String[] a = s.split("_");

        boolean upperCase = false;
        for (String s1 : a) {
            if(sb.length()==0){
                sb.append(s.toLowerCase());
            }else{
                sb.append(s.substring(0, 1).toUpperCase());
                sb.append(s.substring(1).toLowerCase());
            }
        }

        return sb.toString();
    }

    /**
     * 首字母大写
     * @param data
     * @return
     */
    public static String capitalizeInitial(String data){
        if(!StringUtils.hasText(data)){
            return data;
        }
        return data.substring(0, 1).toUpperCase() + data.substring(1);
    }

    /**
     * 首字母小写
     * @param data
     * @return
     */
    public static String lowerCaseInitial(String data){
        if(!StringUtils.hasText(data)){
            return data;
        }
        return data.substring(0, 1).toLowerCase() + data.substring(1);
    }

}
