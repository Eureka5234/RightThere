package com.example.casper.jnuexperiment2025;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecyclerViewBookAdapter extends RecyclerView.Adapter<RecyclerViewBookAdapter.BookViewHolder> {

    private List<Book> bookList;
    private int currentPosition = -1; // 记录当前长按的位置

    // ViewHolder内部类 - 负责管理每个item的视图组件
    public static class BookViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageViewBookCover;
        public TextView textViewBookName;

        public BookViewHolder(View itemView) {
            super(itemView);
            // 绑定布局中的视图组件
            imageViewBookCover = itemView.findViewById(R.id.image_view_book_cover);
            textViewBookName = itemView.findViewById(R.id.text_view_book_name);

            // 移除了 OnCreateContextMenuListener 实现
            // ContextMenu 现在只在 Activity 中处理
        }
    }

    // 构造函数 - 接收数据列表
    public RecyclerViewBookAdapter(List<Book> bookList) {
        this.bookList = bookList;
    }

    // 创建新的ViewHolder（当RecyclerView需要新视图时调用）
    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载item布局文件
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    // 绑定数据到ViewHolder（当RecyclerView显示数据时调用）
    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        // 获取当前位置的Book对象
        Book currentBook = bookList.get(position);

        // 设置书籍封面图片
        holder.imageViewBookCover.setImageResource(currentBook.getCoverResourceId());
        // 设置书籍名称文本
        holder.textViewBookName.setText(currentBook.getTitle());

        // 设置长按监听器，记录当前位置
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                setCurrentPosition(holder.getAdapterPosition());
                return false; // 返回false，允许继续触发ContextMenu
            }
        });
    }

    // 返回数据项的总数
    @Override
    public int getItemCount() {
        return bookList.size();
    }

    // 获取当前长按位置
    public int getCurrentPosition() {
        return currentPosition;
    }

    // 设置当前长按位置
    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    // 获取指定位置的Book对象
    public Book getBookAt(int position) {
        if (position >= 0 && position < bookList.size()) {
            return bookList.get(position);
        }
        return null;
    }

    // 添加书籍到指定位置
    public void addBook(int position, Book book) {
        if (position < 0) position = 0;
        if (position > bookList.size()) position = bookList.size();

        bookList.add(position, book);
        notifyItemInserted(position); // 局部刷新 - 插入
    }

    // 更新指定位置的书籍
    public void updateBook(int position, Book book) {
        if (position >= 0 && position < bookList.size()) {
            bookList.set(position, book);
            notifyItemChanged(position); // 局部刷新 - 更新
        }
    }

    // 删除指定位置的书籍
    public void removeBook(int position) {
        if (position >= 0 && position < bookList.size()) {
            bookList.remove(position);
            notifyItemRemoved(position); // 局部刷新 - 删除
        }
    }
}