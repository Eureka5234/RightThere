package com.example.casper.jnuexperiment2025;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Hello01187Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hello01187);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setupRecyclerView();
    }
    private void setupRecyclerView() {
        // 1. 获取RecyclerView实例
        RecyclerView recyclerView = findViewById(R.id.recycler_view_my_books);

        // 2. 设置布局管理器（决定item的排列方式）
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. 创建数据列表
        List<Book> bookList = getListBooks();

        // 4. 创建适配器实例并设置给RecyclerView
        RecyclerViewBookAdapter adapter = new RecyclerViewBookAdapter(bookList);
        recyclerView.setAdapter(adapter);
    }
    private List<Book> getListBooks() {
        List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("无名之书", R.drawable.book_no_name));
        bookList.add(new Book("软件项目管理案例教程（第3版）", R.drawable.book_2));
        bookList.add(new Book("信息安全数学基础（第2版）", R.drawable.book_1));
        // ... 添加其他书籍
        return bookList;
    }
}