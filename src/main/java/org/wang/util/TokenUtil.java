package org.wang.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.wang.entity.user.User;
import org.wang.service.user.SysUserService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

@Component
public class TokenUtil {

    private String splitFlag = "###";

    private static String pwdSuffix = "&&&";

    @Autowired
    private SysUserService sysUserService;

    public void setSysUserService(SysUserService sysUserService){
        this.sysUserService = sysUserService;
    }

    public  User parseToken(String data){
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] decodedBytes = decoder.decode(data);
        String decodedString = new String(decodedBytes);
        String[] infoArray = decodedString.split(splitFlag);
        if(infoArray.length != 2){
            return null;
        }
        String name = infoArray[0];
        String password = infoArray[1];
        User user = sysUserService.getUser(name);
        if(user == null){
            return null;
        }
        //校验密码
        if(!password.equals(user.getPassword() + pwdSuffix)){
            return null;
        }
        return user;
    }

    public  String generateToken(User user){
        String password = user.getPassword() + pwdSuffix;
        String str = user.getName() + splitFlag + password;
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = encoder.encode(str.getBytes());
        return new String(bytes);
    }

    public static String getMd5Str(String data){
        try{
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] md5Bytes = md.digest(data.getBytes(StandardCharsets.UTF_8));
            // 4. 将字节数组转换为32进制表示
            return bytesToHex(md5Bytes);
        }catch (Exception e){
            return data;
        }
    }

    private static String bytesToHex(byte[] bytes) {
        // 一个字节对应两个十六进制字符
        char[] hexChars = new char[bytes.length * 2];
        // 预定义十六进制字符
        final char[] hexArray = "0123456789abcdef".toCharArray();

        for (int i = 0; i < bytes.length; i++) {
            // 取字节的高4位
            int high = (bytes[i] & 0xF0) >>> 4;
            // 取字节的低4位
            int low = bytes[i] & 0x0F;
            // 转换为对应的十六进制字符
            hexChars[i * 2] = hexArray[high];
            hexChars[i * 2 + 1] = hexArray[low];
        }
        return new String(hexChars);
    }

}
