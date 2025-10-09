package vn.edu.usth.dragonballapi;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import vn.edu.usth.dragonballapi.adapter.CharacterPagerAdapter;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.CharacterResponse;
import vn.edu.usth.dragonballapi.network.ApiService;
import vn.edu.usth.dragonballapi.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private CharacterPagerAdapter adapter;
    private List<Character> characterList;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        progressBar = findViewById(R.id.progress_bar);

        characterList = new ArrayList<>();
        apiService = RetrofitClient.getClient().create(ApiService.class);

        fetchCharacters();
    }

    private void fetchCharacters() {
        progressBar.setVisibility(View.VISIBLE);
        Call<CharacterResponse> call = apiService.getCharacters(1, 58);

        call.enqueue(new Callback<CharacterResponse>() {
            @Override
            public void onResponse(Call<CharacterResponse> call, Response<CharacterResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    characterList.clear();
                    characterList.addAll(response.body().getItems());
                    // Khởi tạo adapter và gán cho ViewPager2
                    adapter = new CharacterPagerAdapter(MainActivity.this, characterList);
                    viewPager.setAdapter(adapter);
                } else {
                    Toast.makeText(MainActivity.this, "Không thể lấy dữ liệu", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CharacterResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "Lỗi: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
