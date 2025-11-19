package com.example.casper.jnuexperiment2025.fragment;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.casper.jnuexperiment2025.R;
import com.example.casper.jnuexperiment2025.activity.BookDetailsActivity;
import com.example.casper.jnuexperiment2025.adapter.RecyclerViewBookAdapter;
import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.dataop.BookDataManager;
import java.util.ArrayList;
import java.util.List;

public class BookListFragment extends Fragment {

    public static final int OPERATION_ADD = 0;
    public static final int OPERATION_UPDATE = 1;

    private RecyclerViewBookAdapter adapter;
    private List<Book> bookList;
    private BookDataManager bookDataManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_list, container, false);

        // 初始化数据管理器
        bookDataManager = new BookDataManager(requireContext());

        // 设置RecyclerView
        setupRecyclerView(view);

        return view;
    }

    private void setupRecyclerView(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_my_books);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 从文件加载数据
        bookList = bookDataManager.loadBooks();

        // 如果加载的数据为空，使用默认数据
        if (bookList.isEmpty()) {
            bookList = getDefaultBooks();
            bookDataManager.saveBooks(bookList);
        }

        adapter = new RecyclerViewBookAdapter(bookList);
        recyclerView.setAdapter(adapter);

        // 为RecyclerView注册上下文菜单
        registerForContextMenu(recyclerView);
    }

    /**
     * 获取默认图书数据
     */
    private List<Book> getDefaultBooks() {
        List<Book> defaultBooks = new ArrayList<>();
        defaultBooks.add(new Book("无名之书", R.drawable.book_no_name, 29.9));
        defaultBooks.add(new Book("软件项目管理案例教程（第3版）", R.drawable.book_2, 45.0));
        defaultBooks.add(new Book("信息安全数学基础（第2版）", R.drawable.book_1, 38.5));
        return defaultBooks;
    }

    // 创建上下文菜单
    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        requireActivity().getMenuInflater().inflate(R.menu.menu_book_context, menu);
    }

    // 处理上下文菜单项点击
    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int position = adapter.getCurrentPosition();
        if (position == -1) {
            return false;
        }

        int itemId = item.getItemId();

        if (itemId == R.id.menu_add) {
            Intent addIntent = new Intent(requireContext(), BookDetailsActivity.class);
            addIntent.putExtra("operation_type", OPERATION_ADD);
            addIntent.putExtra("insert_position", position + 1);
            startActivityForResult(addIntent, 100);

        } else if (itemId == R.id.menu_update) {
            Book currentBook = adapter.getBookAt(position);
            if (currentBook != null) {
                Intent updateIntent = new Intent(requireContext(), BookDetailsActivity.class);
                updateIntent.putExtra("operation_type", OPERATION_UPDATE);
                updateIntent.putExtra("book", currentBook);
                updateIntent.putExtra("position", position);
                startActivityForResult(updateIntent, 101);
            }

        } else if (itemId == R.id.menu_delete) {
            showDeleteConfirmationDialog(position);

        } else {
            return super.onContextItemSelected(item);
        }

        return true;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == requireActivity().RESULT_OK && data != null) {
            handleBookDetailsResult(data);
        }
    }

    private void handleBookDetailsResult(Intent data) {
        int operationType = data.getIntExtra("operation_type", -1);
        Book returnedBook = (Book) data.getSerializableExtra("book");

        if (returnedBook == null) {
            Toast.makeText(requireContext(), "操作失败：未返回有效数据", Toast.LENGTH_SHORT).show();
            return;
        }

        if (operationType == OPERATION_ADD) {
            int insertPosition = data.getIntExtra("insert_position", -1);
            if (insertPosition != -1) {
                adapter.addBook(insertPosition, returnedBook);
                saveData();
                Toast.makeText(requireContext(), "添加成功", Toast.LENGTH_SHORT).show();
            }
        } else if (operationType == OPERATION_UPDATE) {
            int updatePosition = data.getIntExtra("position", -1);
            if (updatePosition != -1) {
                adapter.updateBook(updatePosition, returnedBook);
                saveData();
                Toast.makeText(requireContext(), "更新成功", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showDeleteConfirmationDialog(final int position) {
        new AlertDialog.Builder(requireContext())
                .setTitle("确认删除")
                .setMessage("确定要删除《" + adapter.getBookAt(position).getTitle() + "》吗？")
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        adapter.removeBook(position);
                        saveData();
                        Toast.makeText(requireContext(), "删除成功", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 保存数据到文件
     */
    private void saveData() {
        boolean success = bookDataManager.saveBooks(bookList);
        if (!success) {
            Toast.makeText(requireContext(), "保存数据失败", Toast.LENGTH_SHORT).show();
        }
    }
}