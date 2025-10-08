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

public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder> {

    private Context context;
    private List<Character> characterList;
    private OnItemClickListener listener;

    // Interface để xử lý sự kiện click
    public interface OnItemClickListener {
        void onItemClick(int characterId);
    }

    public CharacterAdapter(Context context, List<Character> characterList, OnItemClickListener listener) {
        this.context = context;
        this.characterList = characterList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CharacterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Tạo view cho mỗi item từ layout xml
        View view = LayoutInflater.from(context).inflate(R.layout.item_character, parent, false);
        return new CharacterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CharacterViewHolder holder, int position) {
        // Lấy dữ liệu từ danh sách và gán vào view
        Character currentCharacter = characterList.get(position);

        holder.nameTextView.setText(currentCharacter.getName());
        // Dùng Glide để tải ảnh
        Glide.with(context)
                .load(currentCharacter.getImage())
                .placeholder(R.drawable.ic_launcher_background) // Ảnh tạm thời khi đang tải
                .into(holder.imageView);

        // Bắt sự kiện click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(currentCharacter.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return characterList.size();
    }

    // Lớp ViewHolder để giữ các view của mỗi item
    public static class CharacterViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView nameTextView;

        public CharacterViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.character_image);
            nameTextView = itemView.findViewById(R.id.character_name);
        }
    }
}
