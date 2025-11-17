package com.example.casper.jnuexperiment2025.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.R;
import java.util.List;

public class RecyclerViewBookAdapter extends RecyclerView.Adapter<RecyclerViewBookAdapter.BookViewHolder> {

    private List<Book> bookList;
    private int currentPosition = -1;

    public static class BookViewHolder extends RecyclerView.ViewHolder {
        public ImageView imageViewBookCover;
        public TextView textViewBookName;
        public TextView textViewBookPrice;

        public BookViewHolder(View itemView) {
            super(itemView);
            imageViewBookCover = itemView.findViewById(R.id.image_view_book_cover);
            textViewBookName = itemView.findViewById(R.id.text_view_book_name);
            textViewBookPrice = itemView.findViewById(R.id.text_view_book_price);
        }
    }

    public RecyclerViewBookAdapter(List<Book> bookList) {
        this.bookList = bookList;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book currentBook = bookList.get(position);
        holder.imageViewBookCover.setImageResource(currentBook.getCoverResourceId());
        holder.textViewBookName.setText(currentBook.getTitle());
        holder.textViewBookPrice.setText(String.format("¥%.2f", currentBook.getPrice()));

        holder.itemView.setOnLongClickListener(v -> {
            setCurrentPosition(holder.getAdapterPosition());
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    public Book getBookAt(int position) {
        if (position >= 0 && position < bookList.size()) {
            return bookList.get(position);
        }
        return null;
    }

    public void addBook(int position, Book book) {
        if (position < 0) position = 0;
        if (position > bookList.size()) position = bookList.size();

        bookList.add(position, book);
        notifyItemInserted(position);
    }

    public void updateBook(int position, Book book) {
        if (position >= 0 && position < bookList.size()) {
            bookList.set(position, book);
            notifyItemChanged(position);
        }
    }

    public void removeBook(int position) {
        if (position >= 0 && position < bookList.size()) {
            bookList.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
        notifyDataSetChanged();
    }
}