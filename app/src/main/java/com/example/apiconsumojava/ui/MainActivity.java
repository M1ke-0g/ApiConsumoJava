package com.example.apiconsumojava.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.apiconsumojava.R;
import com.example.apiconsumojava.PostAdapter;
import com.example.apiconsumojava.api.RetrofitClient;
import com.example.apiconsumojava.modelos.Post;
import com.example.apiconsumojava.modelos.Comment;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private PostAdapter adapter;
    private List<Post> postList = new ArrayList<>();
    private SwipeRefreshLayout swipeRefreshLayout;
    private static final String TAG = "API_CONSUMO";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inicializa el adaptador con una lista vacía y configúralo en el RecyclerView
        adapter = new PostAdapter(postList);
        recyclerView.setAdapter(adapter);

        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
        swipeRefreshLayout.setOnRefreshListener(() -> {
            Log.d(TAG, "Refrescando datos...");
            fetchPosts();
        });

        fetchPosts();
    }

    private void fetchPosts() {
        swipeRefreshLayout.setRefreshing(true);
        RetrofitClient.getApiService().getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    postList.clear();
                    postList.addAll(response.body());
                    // Notifica al adaptador que los datos han cambiado
                    adapter.notifyDataSetChanged();
                } else {
                    Log.e(TAG, "Error en posts: " + response.code());
                }
                swipeRefreshLayout.setRefreshing(false);
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                Log.e(TAG, "Fallo de conexión en posts: " + t.getMessage());
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }
}