package vn.edu.usth.dragonballapi.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CharacterResponse {

    @SerializedName("items")
    private List<Character> items;

    public List<Character> getItems() {
        return items;
    }

    public void setItems(List<Character> items) {
        this.items = items;
    }
}
