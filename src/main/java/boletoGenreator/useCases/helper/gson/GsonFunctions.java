package boletoGenreator.useCases.helper.gson;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.reflect.TypeToken;

public class GsonFunctions {
    
    public static <T> List<T> organizeBankBillet(String array, Class<T> objectType){

        if(array == null || array.isEmpty() || "[null]".equals(array)){
            return null;
        }

        Gson objectMapper = new GsonBuilder()
        .registerTypeAdapter( LocalDateTime.class, (JsonDeserializer<LocalDateTime>)
            (json, type, context) -> LocalDateTime.parse(json.getAsString()))
        .create();

        try {
            Type listType = TypeToken.getParameterized(List.class, objectType).getType();

            return objectMapper.fromJson(array, listType);
            
        } catch (Exception e) {
            throw new RuntimeException("Fail to pick the bank Billets of the contract;");
        }
    } 

}
