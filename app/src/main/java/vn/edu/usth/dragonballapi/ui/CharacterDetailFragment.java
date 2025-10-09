package vn.edu.usth.dragonballapi.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import vn.edu.usth.dragonballapi.R;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.model.Transformation;

import java.util.List;

public class CharacterDetailFragment extends Fragment {

    private static final String ARG_CHARACTER = "character";
    private Character character;

    public static CharacterDetailFragment newInstance(Character character) {
        CharacterDetailFragment fragment = new CharacterDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_CHARACTER, character);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                character = getArguments().getSerializable(ARG_CHARACTER, Character.class);
            } else {
                character = (Character) getArguments().getSerializable(ARG_CHARACTER);
            }
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_character_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Ánh xạ các view
        ImageView imageView = view.findViewById(R.id.character_detail_image);
        TextView nameView = view.findViewById(R.id.character_detail_name);
        TextView raceGenderView = view.findViewById(R.id.character_detail_race_gender);
        TextView kiView = view.findViewById(R.id.character_detail_ki);
        TextView affiliationView = view.findViewById(R.id.character_detail_affiliation);
        TextView totalKiLabelView = view.findViewById(R.id.character_detail_total_ki_label);
        TextView totalKiView = view.findViewById(R.id.character_detail_total_ki);

        // THAY ĐỔI: Xóa các dòng liên quan đến descriptionView và infoContainer listener

        if (character != null) {
            // Gán dữ liệu cơ bản
            Glide.with(this).load(character.getImage()).into(imageView);
            nameView.setText(character.getName());
            String raceGender = character.getRace() + " - " + character.getGender();
            raceGenderView.setText(raceGender);
            affiliationView.setText(character.getAffiliation());

            String baseKi = character.getKi();
            if (baseKi != null && !baseKi.trim().isEmpty() && !baseKi.equalsIgnoreCase("undefined")) {
                kiView.setText(baseKi);
            } else {
                kiView.setText("0");
            }

            totalKiLabelView.setVisibility(View.VISIBLE);
            totalKiView.setVisibility(View.VISIBLE);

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
        }
    }
}
