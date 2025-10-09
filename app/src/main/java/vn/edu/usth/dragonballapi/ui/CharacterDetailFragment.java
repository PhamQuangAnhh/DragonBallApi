package vn.edu.usth.dragonballapi.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import retrofit2.Callback;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;

import retrofit2.Call;
import retrofit2.Response;
import vn.edu.usth.dragonballapi.R;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.Transformation;
import vn.edu.usth.dragonballapi.network.ApiService;
import vn.edu.usth.dragonballapi.network.RetrofitClient;

import java.util.List;

public class CharacterDetailFragment extends Fragment {

    private static final String ARG_CHARACTER_ID = "character_id";
    private int characterId;

    private ApiService apiService;
    private View contentView;
    private ProgressBar progressBar;

    public static CharacterDetailFragment newInstance(int characterId) {
        CharacterDetailFragment fragment = new CharacterDetailFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_CHARACTER_ID, characterId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            characterId = getArguments().getInt(ARG_CHARACTER_ID);
        }
        apiService = RetrofitClient.getClient().create(ApiService.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_character_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        contentView = view.findViewById(R.id.content_container);
        progressBar = view.findViewById(R.id.detail_progress_bar);

        fetchCharacterDetails();
    }

    private void fetchCharacterDetails() {
        contentView.setVisibility(View.INVISIBLE);
        progressBar.setVisibility(View.VISIBLE);

        apiService.getCharacterById(characterId).enqueue(new Callback<Character>() {
            @Override
            public void onResponse(Call<Character> call, Response<Character> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    contentView.setVisibility(View.VISIBLE);
                    bindDataToViews(response.body());
                } else {
                    Toast.makeText(getContext(), "Failed to load details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Character> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(getContext(), "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void bindDataToViews(Character character) {
        View view = getView();
        if (view == null) return;

        // Ánh xạ đầy đủ các view
        ImageView imageView = view.findViewById(R.id.character_detail_image);
        TextView nameView = view.findViewById(R.id.character_detail_name);
        TextView raceGenderView = view.findViewById(R.id.character_detail_race_gender); // <-- View bị thiếu dữ liệu
        TextView affiliationView = view.findViewById(R.id.character_detail_affiliation); // <-- View bị thiếu dữ liệu
        TextView kiView = view.findViewById(R.id.character_detail_ki);
        TextView totalKiView = view.findViewById(R.id.character_detail_total_ki);

        // Gán dữ liệu
        Glide.with(this).load(character.getImage()).into(imageView);
        nameView.setText(character.getName());

        // ===============================================
        // == BỔ SUNG CÁC DÒNG GÁN DỮ LIỆU BỊ THIẾU Ở ĐÂY ==
        // ===============================================
        String raceGender = character.getRace() + " - " + character.getGender();
        raceGenderView.setText(raceGender);
        affiliationView.setText(character.getAffiliation());
        // ===============================================

        // Logic xử lý KI (giữ nguyên)
        String baseKi = character.getKi();
        if (baseKi != null && !baseKi.trim().isEmpty() && !baseKi.equalsIgnoreCase("undefined")) {
            kiView.setText(baseKi);
        } else {
            kiView.setText("0");
        }

        List<Transformation> transformations = character.getTransformations();
        if (transformations != null && !transformations.isEmpty()) {
            Transformation lastTransformation = transformations.get(transformations.size() - 1);
            String totalKi = lastTransformation.getKi();
            if (totalKi != null && !totalKi.trim().isEmpty() && !totalKi.equalsIgnoreCase("undefined")) {
                totalKiView.setText(totalKi);
            } else {
                totalKiView.setText("0");
            }
        } else {
            totalKiView.setText("0");
        }

        // Sự kiện click (giữ nguyên)
        imageView.setOnClickListener(v -> {
            if (transformations != null && !transformations.isEmpty()) {
                TransformationsBottomSheetFragment bottomSheet =
                        TransformationsBottomSheetFragment.newInstance(transformations);
                bottomSheet.show(getParentFragmentManager(), bottomSheet.getTag());
            }
        });
    }
}
