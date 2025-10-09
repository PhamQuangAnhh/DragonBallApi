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
import vn.edu.usth.dragonballapi.model.Character;

import java.util.List;

public class SearchResultAdapter extends RecyclerView.Adapter<SearchResultAdapter.ViewHolder> {

    private final Context context;
    private final List<Character> characterList;
    private final OnItemClickListener listener;

    /**
     * Interface để gửi sự kiện click từ Adapter ra ngoài Activity
     */
    public interface OnItemClickListener {
        void onItemClick(Character character);
    }

    public SearchResultAdapter(Context context, List<Character> characterList, OnItemClickListener listener) {
        this.context = context;
        this.characterList = characterList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Tái sử dụng layout item_character cho đơn giản
        View view = LayoutInflater.from(context).inflate(R.layout.item_character, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Character character = characterList.get(position);

        // Gán dữ liệu vào view
        holder.nameTextView.setText(character.getName());
        Glide.with(context)
                .load(character.getImage())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.imageView);

        // Bắt sự kiện click vào một item
        holder.itemView.setOnClickListener(v -> listener.onItemClick(character));
    }

    @Override
    public int getItemCount() {
        return characterList.size();
    }

    /**
     * Lớp ViewHolder để giữ các view của một item
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView nameTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.character_image);
            nameTextView = itemView.findViewById(R.id.character_name);
        }
    }
}
