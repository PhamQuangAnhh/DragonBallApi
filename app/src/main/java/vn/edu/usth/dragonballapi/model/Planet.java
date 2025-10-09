package vn.edu.usth.dragonballapi.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Planet implements Serializable {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    // Thêm các trường khác nếu bạn cần
    // ...

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
