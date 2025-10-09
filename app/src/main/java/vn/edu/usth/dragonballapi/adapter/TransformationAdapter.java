package vn.edu.usth.dragonballapi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import vn.edu.usth.dragonballapi.R;
import vn.edu.usth.dragonballapi.model.Transformation;
import java.util.List;

public class TransformationAdapter extends RecyclerView.Adapter<TransformationAdapter.ViewHolder> {

    private Context context;
    private List<Transformation> transformationList;

    public TransformationAdapter(Context context, List<Transformation> transformationList) {
        this.context = context;
        this.transformationList = transformationList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_transformation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transformation transformation = transformationList.get(position);

        holder.name.setText(transformation.getName());
        holder.ki.setText("Ki: " + transformation.getKi());
        Glide.with(context)
                .load(transformation.getImage())
                .into(holder.image);
    }

    @Override
    public int getItemCount() {
        return transformationList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, ki;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.transformation_image);
            name = itemView.findViewById(R.id.transformation_name);
            ki = itemView.findViewById(R.id.transformation_ki);
        }
    }
}
