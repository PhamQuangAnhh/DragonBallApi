package vn.edu.usth.dragonballapi.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class Character implements Serializable {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("ki")
    private String ki;

    @SerializedName("maxKi")
    private String maxKi;

    @SerializedName("race")
    private String race;

    @SerializedName("gender")
    private String gender;

    @SerializedName("description")
    private String description;

    @SerializedName("image")
    private String image;

    @SerializedName("affiliation")
    private String affiliation;

    @SerializedName("originPlanet")
    private Planet originPlanet;

    @SerializedName("transformations")
    private List<Transformation> transformations;

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getKi() { return ki; }
    public String getMaxKi() { return maxKi; }
    public String getRace() { return race; }
    public String getGender() { return gender; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getAffiliation() { return affiliation; }
    public Planet getOriginPlanet() { return originPlanet; }
    public List<Transformation> getTransformations() {
        return transformations;
    }
}
