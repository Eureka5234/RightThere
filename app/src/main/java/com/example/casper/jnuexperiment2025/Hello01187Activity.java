package com.example.casper.jnuexperiment2025;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Hello01187Activity extends AppCompatActivity {

    // 将常量改为public
    public static final int OPERATION_ADD = 0;
    public static final int OPERATION_UPDATE = 1;

    private RecyclerViewBookAdapter adapter;
    private List<Book> bookList;
    private ActivityResultLauncher<Intent> editBookLauncher;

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

        // 初始化ActivityResultLauncher
        setupActivityResultLauncher();

        // 设置RecyclerView
        setupRecyclerView();
    }

    private void setupActivityResultLauncher() {
        editBookLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            handleEditBookResult(result.getData());
                        }
                    }
                });
    }

    private void setupRecyclerView() {
        // 1. 获取RecyclerView实例
        RecyclerView recyclerView = findViewById(R.id.recycler_view_my_books);

        // 2. 设置布局管理器（决定item的排列方式）
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. 创建数据列表
        bookList = getListBooks();

        // 4. 创建适配器实例并设置给RecyclerView
        adapter = new RecyclerViewBookAdapter(bookList);
        recyclerView.setAdapter(adapter);

        // 5. 为RecyclerView注册上下文菜单
        registerForContextMenu(recyclerView);
    }

    private List<Book> getListBooks() {
        List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("无名之书", R.drawable.book_no_name, 29.9));
        bookList.add(new Book("软件项目管理案例教程（第3版）", R.drawable.book_2, 45.0));
        bookList.add(new Book("信息安全数学基础（第2版）", R.drawable.book_1, 38.5));
        return bookList;
    }

    // 创建上下文菜单
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_book_context, menu);
    }

    // 处理上下文菜单项点击
    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int position = adapter.getCurrentPosition();
        if (position == -1) {
            return false;
        }

        int itemId = item.getItemId();

        // 使用 if-else 代替 switch
        if (itemId == R.id.menu_add) {
            // 启动添加Activity，在当前位置后方插入
            Intent addIntent = new Intent(this, EditBookActivity.class);
            addIntent.putExtra("operation_type", OPERATION_ADD);
            addIntent.putExtra("insert_position", position + 1); // 在当前位置后面插入
            editBookLauncher.launch(addIntent);

        } else if (itemId == R.id.menu_update) {
            // 启动更新Activity，传递当前书籍信息
            Book currentBook = adapter.getBookAt(position);
            if (currentBook != null) {
                Intent updateIntent = new Intent(this, EditBookActivity.class);
                updateIntent.putExtra("operation_type", OPERATION_UPDATE);
                updateIntent.putExtra("book", currentBook);
                updateIntent.putExtra("position", position);
                editBookLauncher.launch(updateIntent);
            }

        } else if (itemId == R.id.menu_delete) {
            // 显示确认删除对话框
            showDeleteConfirmationDialog(position);

        } else {
            return super.onContextItemSelected(item);
        }

        return true;
    }

    private void handleEditBookResult(Intent data) {
        int operationType = data.getIntExtra("operation_type", -1);
        Book returnedBook = (Book) data.getSerializableExtra("book");

        if (returnedBook == null) {
            Toast.makeText(this, "操作失败：未返回有效数据", Toast.LENGTH_SHORT).show();
            return;
        }

        if (operationType == OPERATION_ADD) {
            int insertPosition = data.getIntExtra("insert_position", -1);
            if (insertPosition != -1) {
                adapter.addBook(insertPosition, returnedBook);
                Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show();
            }
        } else if (operationType == OPERATION_UPDATE) {
            int updatePosition = data.getIntExtra("position", -1);
            if (updatePosition != -1) {
                adapter.updateBook(updatePosition, returnedBook);
                Toast.makeText(this, "更新成功", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showDeleteConfirmationDialog(final int position) {
        new AlertDialog.Builder(this)
                .setTitle("确认删除")
                .setMessage("确定要删除《" + adapter.getBookAt(position).getTitle() + "》吗？")
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        adapter.removeBook(position);
                        Toast.makeText(Hello01187Activity.this, "删除成功", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }
}