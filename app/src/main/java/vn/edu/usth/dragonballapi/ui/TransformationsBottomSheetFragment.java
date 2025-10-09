package vn.edu.usth.dragonballapi.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import vn.edu.usth.dragonballapi.R;
import vn.edu.usth.dragonballapi.adapter.TransformationAdapter;
import vn.edu.usth.dragonballapi.model.Transformation;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TransformationsBottomSheetFragment extends BottomSheetDialogFragment {

    private static final String ARG_TRANSFORMATIONS = "transformations";
    private List<Transformation> transformationList;

    // Phương thức để tạo fragment và truyền dữ liệu vào
    public static TransformationsBottomSheetFragment newInstance(List<Transformation> transformations) {
        TransformationsBottomSheetFragment fragment = new TransformationsBottomSheetFragment();
        Bundle args = new Bundle();
        // Cần ép kiểu List thành Serializable
        args.putSerializable(ARG_TRANSFORMATIONS, (Serializable) transformations);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            transformationList = (List<Transformation>) getArguments().getSerializable(ARG_TRANSFORMATIONS);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Sử dụng layout có sẵn của RecyclerView, hoặc bạn có thể tạo layout riêng
        View view = inflater.inflate(R.layout.bottom_sheet_transformations, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.transformations_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        TransformationAdapter adapter = new TransformationAdapter(getContext(), transformationList);
        recyclerView.setAdapter(adapter);

        return view;
    }
}
