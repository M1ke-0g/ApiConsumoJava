package com.example.apiconsumojava.api;

// app/src/main/java/.../api/ApiService.java
import com.example.apiconsumojava.modelos.Comment;
import com.example.apiconsumojava.modelos.Post;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("posts")
    Call<List<Post>> getPosts(); // Endpoint 1

    @GET("comments")
    Call<List<Comment>> getComments(); // Endpoint 2
}