package vn.edu.usth.dragonballapi;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import vn.edu.usth.dragonballapi.adapter.SearchResultAdapter;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.network.ApiService;
import vn.edu.usth.dragonballapi.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// SearchActivity cần implements listener của adapter để nhận sự kiện click
public class SearchActivity extends AppCompatActivity implements SearchResultAdapter.OnItemClickListener {

    // Khai báo các thành phần UI và dữ liệu
    private SearchView searchView;
    private RecyclerView recyclerView;
    private SearchResultAdapter adapter;
    private List<Character> resultsList;
    private ProgressBar progressBar;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Ánh xạ các view từ layout XML
        searchView = findViewById(R.id.search_view);
        recyclerView = findViewById(R.id.search_results_recycler_view);
        progressBar = findViewById(R.id.search_progress_bar);

        // Khởi tạo ApiService để gọi API
        apiService = RetrofitClient.getClient().create(ApiService.class);

        // Cấu hình cho RecyclerView
        resultsList = new ArrayList<>();
        adapter = new SearchResultAdapter(this, resultsList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Thiết lập listener cho SearchView
        setupSearchView();
    }

    private void setupSearchView() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            // Phương thức này được gọi khi người dùng nhấn nút tìm kiếm trên bàn phím
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Ẩn bàn phím
                searchView.clearFocus();
                // Thực hiện tìm kiếm
                performSearch(query);
                return true; // Đã xử lý sự kiện
            }

            // Phương thức này được gọi mỗi khi text trong ô tìm kiếm thay đổi
            @Override
            public boolean onQueryTextChange(String newText) {
                // Chúng ta không làm gì ở đây để tránh gọi API liên tục
                return false; // Chưa xử lý sự kiện
            }
        });
    }

    private void performSearch(String name) {
        if (name == null || name.trim().isEmpty()) {
            Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show();
            return;
        }

        // Hiển thị ProgressBar và xóa kết quả cũ
        progressBar.setVisibility(View.VISIBLE);
        resultsList.clear();
        adapter.notifyDataSetChanged();

        // Gọi API để tìm kiếm nhân vật
        Call<List<Character>> call = apiService.searchCharactersByName(name.trim());
        call.enqueue(new Callback<List<Character>>() {
            @Override
            public void onResponse(Call<List<Character>> call, Response<List<Character>> response) {
                // Ẩn ProgressBar khi có kết quả
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isEmpty()) {
                        Toast.makeText(SearchActivity.this, "No characters found", Toast.LENGTH_SHORT).show();
                    } else {
                        // Thêm kết quả vào danh sách và cập nhật RecyclerView
                        resultsList.addAll(response.body());
                        adapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(SearchActivity.this, "Error fetching data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Character>> call, Throwable t) {
                // Ẩn ProgressBar và thông báo lỗi nếu có sự cố mạng
                progressBar.setVisibility(View.GONE);
                Toast.makeText(SearchActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Phương thức này được kế thừa từ SearchResultAdapter.OnItemClickListener.
     * Nó sẽ được gọi khi người dùng click vào một nhân vật trong danh sách kết quả.
     */
    @Override
    public void onItemClick(Character character) {
        // Tạo một Intent để chứa dữ liệu trả về
        Intent resultIntent = new Intent();
        // Đặt ID của nhân vật được chọn vào Intent
        resultIntent.putExtra("SELECTED_CHARACTER_ID", character.getId());
        // Đặt kết quả là OK và gửi Intent về cho MainActivity
        setResult(Activity.RESULT_OK, resultIntent);
        // Đóng SearchActivity
        finish();
    }
}
