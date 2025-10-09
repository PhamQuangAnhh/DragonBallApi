package vn.edu.usth.dragonballapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import vn.edu.usth.dragonballapi.adapter.CharacterPagerAdapter;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.CharacterResponse;
import vn.edu.usth.dragonballapi.network.ApiService;
import vn.edu.usth.dragonballapi.network.RetrofitClient;

public class MainActivity extends AppCompatActivity {

    private static final int SEARCH_REQUEST_CODE = 1; // Mã yêu cầu để nhận diện kết quả từ SearchActivity

    private ViewPager2 viewPager;
    private CharacterPagerAdapter adapter;
    private List<Character> characterList;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Ánh xạ các view
        viewPager = findViewById(R.id.view_pager);
        progressBar = findViewById(R.id.progress_bar);

        // Khởi tạo
        characterList = new ArrayList<>();
        apiService = RetrofitClient.getClient().create(ApiService.class);

        // Tải danh sách nhân vật từ API
        fetchCharacters();
    }

    private void fetchCharacters() {
        progressBar.setVisibility(View.VISIBLE);
        // Lấy toàn bộ nhân vật
        Call<CharacterResponse> call = apiService.getCharacters(1, 58);

        call.enqueue(new Callback<CharacterResponse>() {
            @Override
            public void onResponse(Call<CharacterResponse> call, Response<CharacterResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    characterList.clear();
                    characterList.addAll(response.body().getItems());

                    // Sau khi có dữ liệu, khởi tạo và gán adapter cho ViewPager2
                    adapter = new CharacterPagerAdapter(MainActivity.this, characterList);
                    viewPager.setAdapter(adapter);

                    viewPager.setOffscreenPageLimit(2);

                } else {
                    Toast.makeText(MainActivity.this, "Could not fetch data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CharacterResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Phương thức này được gọi để tạo menu trên thanh công cụ (Toolbar)
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    /**
     * Phương thức này được gọi khi một item trên menu được chọn
     */
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Kiểm tra xem item được chọn có phải là icon tìm kiếm không
        if (item.getItemId() == R.id.action_search) {
            // Tạo Intent để mở SearchActivity
            Intent intent = new Intent(this, SearchActivity.class);
            // Mở Activity và chờ kết quả trả về
            startActivityForResult(intent, SEARCH_REQUEST_CODE);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Phương thức này được gọi khi SearchActivity đóng và trả kết quả về
     */
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Kiểm tra xem đây có phải là kết quả từ SearchActivity không
        if (requestCode == SEARCH_REQUEST_CODE && resultCode == Activity.RESULT_OK && data != null) {
            // Lấy ID của nhân vật đã được chọn từ Intent
            int characterId = data.getIntExtra("SELECTED_CHARACTER_ID", -1);
            if (characterId != -1) {
                // Tìm và lướt đến nhân vật đó
                navigateToCharacter(characterId);
            }
        }
    }

    /**
     * Tìm vị trí của nhân vật trong danh sách dựa vào ID và điều hướng ViewPager2 đến đó
     */
    private void navigateToCharacter(int characterId) {
        // Duyệt qua danh sách nhân vật đã tải về
        for (int i = 0; i < characterList.size(); i++) {
            // Nếu tìm thấy nhân vật có ID trùng khớp
            if (characterList.get(i).getId() == characterId) {
                // Di chuyển ViewPager2 đến vị trí (page) của nhân vật đó
                viewPager.setCurrentItem(i, true); // 'true' để có hiệu ứng lướt mượt
                return; // Thoát khỏi vòng lặp khi đã tìm thấy
            }
        }
        // Thông báo nếu không tìm thấy (trường hợp hiếm gặp)
        Toast.makeText(this, "Character not found in the list", Toast.LENGTH_SHORT).show();
    }
}
