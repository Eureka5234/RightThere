package com.example.casper.jnuexperiment2025.activity;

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
import com.example.casper.jnuexperiment2025.adapter.RecyclerViewBookAdapter;
import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.dataop.BookDataManager;
import com.example.casper.jnuexperiment2025.R;
import java.util.List;

public class Hello01187Activity extends AppCompatActivity {

    public static final int OPERATION_ADD = 0;
    public static final int OPERATION_UPDATE = 1;

    private RecyclerViewBookAdapter adapter;
    private List<Book> bookList;
    private ActivityResultLauncher<Intent> bookDetailsLauncher;
    private BookDataManager bookDataManager;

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

        // 初始化数据管理器
        bookDataManager = new BookDataManager(this);

        // 初始化ActivityResultLauncher
        setupActivityResultLauncher();

        // 设置RecyclerView
        setupRecyclerView();
    }

    private void setupActivityResultLauncher() {
        bookDetailsLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            handleBookDetailsResult(result.getData());
                        }
                    }
                });
    }

    private void setupRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recycler_view_my_books);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 从文件加载数据
        bookList = bookDataManager.loadBooks();

        adapter = new RecyclerViewBookAdapter(bookList);
        recyclerView.setAdapter(adapter);

        // 为RecyclerView注册上下文菜单
        registerForContextMenu(recyclerView);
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

        if (itemId == R.id.menu_add) {
            Intent addIntent = new Intent(this, BookDetailsActivity.class);
            addIntent.putExtra("operation_type", OPERATION_ADD);
            addIntent.putExtra("insert_position", position + 1);
            bookDetailsLauncher.launch(addIntent);

        } else if (itemId == R.id.menu_update) {
            Book currentBook = adapter.getBookAt(position);
            if (currentBook != null) {
                Intent updateIntent = new Intent(this, BookDetailsActivity.class);
                updateIntent.putExtra("operation_type", OPERATION_UPDATE);
                updateIntent.putExtra("book", currentBook);
                updateIntent.putExtra("position", position);
                bookDetailsLauncher.launch(updateIntent);
            }

        } else if (itemId == R.id.menu_delete) {
            showDeleteConfirmationDialog(position);

        } else {
            return super.onContextItemSelected(item);
        }

        return true;
    }

    private void handleBookDetailsResult(Intent data) {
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
                saveData();
                Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show();
            }
        } else if (operationType == OPERATION_UPDATE) {
            int updatePosition = data.getIntExtra("position", -1);
            if (updatePosition != -1) {
                adapter.updateBook(updatePosition, returnedBook);
                saveData();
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
                        saveData();
                        Toast.makeText(Hello01187Activity.this, "删除成功", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 保存数据到文件
     */
    private void saveData() {
        // 从适配器获取当前数据列表
        boolean success = bookDataManager.saveBooks(bookList);
        if (!success) {
            Toast.makeText(this, "保存数据失败", Toast.LENGTH_SHORT).show();
        }
    }
}