package vn.edu.usth.dragonballapi.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import vn.edu.usth.dragonballapi.model.Character;
import vn.edu.usth.dragonballapi.ui.CharacterDetailFragment;
import java.util.List;

public class CharacterPagerAdapter extends FragmentStateAdapter {

    private List<Character> characterList;

    public CharacterPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Character> characterList) {
        super(fragmentActivity);
        this.characterList = characterList;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // THAY ĐỔI: Lấy ID và truyền vào Fragment
        int characterId = characterList.get(position).getId();
        return CharacterDetailFragment.newInstance(characterId);
    }


    @Override
    public int getItemCount() {
        return characterList.size();
    }
}
