package vn.edu.usth.dragonballapi.model;

import com.google.gson.annotations.SerializedName;

public class Character {
    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    @SerializedName("ki")
    private String ki;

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

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getKi() { return ki; }
    public String getRace() { return race; }
    public String getGender() { return gender; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getAffiliation() { return affiliation; }
    public Planet getOriginPlanet() { return originPlanet; }
}
