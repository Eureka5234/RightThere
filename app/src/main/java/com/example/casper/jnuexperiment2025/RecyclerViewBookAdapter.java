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

    // ViewHolder内部类 - 负责管理每个item的视图组件
    public static class BookViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageViewBookCover;
        public TextView textViewBookName;

        public BookViewHolder(View itemView) {
            super(itemView);
            // 绑定布局中的视图组件
            imageViewBookCover = itemView.findViewById(R.id.image_view_book_cover);
            textViewBookName = itemView.findViewById(R.id.text_view_book_name);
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
    }

    // 返回数据项的总数
    @Override
    public int getItemCount() {
        return bookList.size();
    }
}
