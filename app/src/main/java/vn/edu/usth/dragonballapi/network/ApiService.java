package vn.edu.usth.dragonballapi.network;

import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.CharacterResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;


public interface ApiService {

    // Endpoint để lấy danh sách nhân vật (có phân trang)
    // Ví dụ: https://www.dragonball-api.com/api/characters?page=1&limit=58
    @GET("characters")
    Call<CharacterResponse> getCharacters(@Query("page") int page, @Query("limit") int limit);

    // Endpoint để lấy thông tin chi tiết một nhân vật
    // Ví dụ: https://www.dragonball-api.com/api/characters/1
    @GET("characters/{id}")
    Call<Character> getCharacterById(@Path("id") int characterId);

    @GET("characters")
    Call<List<Character>> searchCharactersByName(@Query("name") String name);
}
