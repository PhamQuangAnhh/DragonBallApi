package vn.edu.usth.dragonballapi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import vn.edu.usth.dragonballapi.adapter.CharacterAdapter;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.CharacterResponse;
import vn.edu.usth.dragonballapi.network.ApiService;
import vn.edu.usth.dragonballapi.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements CharacterAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private CharacterAdapter adapter;
    private List<Character> characterList;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        progressBar = findViewById(R.id.progress_bar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        characterList = new ArrayList<>();
        // this ở đây là MainActivity vì nó đã implement OnItemClickListener
        adapter = new CharacterAdapter(this, characterList, this);
        recyclerView.setAdapter(adapter);

        // Khởi tạo ApiService
        apiService = RetrofitClient.getClient().create(ApiService.class);

        // Gọi API để lấy dữ liệu
        fetchCharacters();
    }

    private void fetchCharacters() {
        progressBar.setVisibility(View.VISIBLE);

        // API này có phân trang, ở đây tôi lấy trang 1 và giới hạn 58 nhân vật
        Call<CharacterResponse> call = apiService.getCharacters(1, 58);

        call.enqueue(new Callback<CharacterResponse>() {
            @Override
            public void onResponse(Call<CharacterResponse> call, Response<CharacterResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null && response.body().getItems() != null) {
                    characterList.clear();
                    characterList.addAll(response.body().getItems());
                    adapter.notifyDataSetChanged(); // Cập nhật lại RecyclerView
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

    // Xử lý sự kiện khi nhấn vào một nhân vật
    @Override
    public void onItemClick(int characterId) {
        // TODO: Mở màn hình chi tiết và truyền ID nhân vật
        // Chúng ta sẽ làm điều này ở bước tiếp theo
        Toast.makeText(this, "Clicked on Character ID: " + characterId, Toast.LENGTH_SHORT).show();
    }
}
