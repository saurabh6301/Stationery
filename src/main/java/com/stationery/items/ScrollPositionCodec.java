package com.stationery.items;

import org.springframework.data.domain.KeysetScrollPosition;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
@Component
public class ScrollPositionCodec {

    // Encode ScrollPosition to Base64 string
    public String encode(ScrollPosition scrollPosition){
        if(scrollPosition == null || scrollPosition.isInitial()){
            return null;
        }
        {
            if (scrollPosition instanceof KeysetScrollPosition keysetScrollPosition){
                Map<String,Object> keys = keysetScrollPosition.getKeys();
                StringBuilder sb =new StringBuilder();
                keys.forEach((key, value) ->{
                    if(sb.length()>0) sb.append(",");
                    sb.append(key).append("=").append(value);
                });
                return Base64.getEncoder().encodeToString(sb.toString().getBytes());
            }
            return null;
        }
    }
    // Decode Base64 string to ScrollPosition
    public  ScrollPosition decode(String encodedScrollPosition){
        if(encodedScrollPosition== null){
            return ScrollPosition.keyset();
        }
        try{
           String decoded = new String(Base64.getDecoder().decode(encodedScrollPosition));
           Map<String , Object> keys = new HashMap<>();
           String[] pairs = decoded.split(",");
           for(String pair : pairs){
               String[] keyValue = pair.split("=");
               if (keyValue.length == 2) {
                   String key= keyValue[0];
                   String value = keyValue[1];
                   // try to parse as Long first , then as String
                   try{
                       keys.put(key , Long.parseLong(value));
                   }
                   catch (NumberFormatException e){
                       keys.put(key , value);
                   }
               }
           }
           return ScrollPosition.forward(keys);
        }
        catch (Exception e){
            return ScrollPosition.keyset();
        }
    }

}
