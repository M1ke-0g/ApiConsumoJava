package com.example.apiconsumojava.data;

// app/src/main/java/.../data/Post.java
public class Post {
    private int userId;
    private int id;
    private String title;
    private String body;

    public Post() {}
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
}