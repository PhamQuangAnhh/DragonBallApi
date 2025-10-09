package vn.edu.usth.dragonballapi.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Transformation implements Serializable {

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("image")
    private String image;

    @SerializedName("ki")
    private String ki;

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getImage() { return image; }
    public String getKi() { return ki; }
}
