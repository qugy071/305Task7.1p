package com.example.lostfoundapp.data;

public class Advert {
    private int id;
    private String postType;
    private String name;
    private String phone;
    private String description;
    private String advertDate;
    private String location;
    private String category;
    private String imageUri;
    private String createdAt;

    public Advert() {
    }

    public Advert(int id, String postType, String name, String phone, String description,
                  String advertDate, String location, String category, String imageUri,
                  String createdAt) {
        this.id = id;
        this.postType = postType;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.advertDate = advertDate;
        this.location = location;
        this.category = category;
        this.imageUri = imageUri;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPostType() {
        return postType;
    }

    public void setPostType(String postType) {
        this.postType = postType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdvertDate() {
        return advertDate;
    }

    public void setAdvertDate(String advertDate) {
        this.advertDate = advertDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImageUri() {
        return imageUri;
    }

    public void setImageUri(String imageUri) {
        this.imageUri = imageUri;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
