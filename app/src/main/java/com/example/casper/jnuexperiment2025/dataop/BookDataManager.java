package com.example.casper.jnuexperiment2025.dataop;

import android.content.Context;
import com.example.casper.jnuexperiment2025.R;
import com.example.casper.jnuexperiment2025.dataop.Book;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookDataManager {
    private static final String FILE_NAME = "books.dat";
    private Context context;

    public BookDataManager(Context context) {
        this.context = context;
    }

    /**
     * 保存图书列表到文件
     */
    public boolean saveBooks(List<Book> books) {
        try {
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(books);
            oos.close();
            fos.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 从文件加载图书列表
     */
    @SuppressWarnings("unchecked")
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            books = (List<Book>) ois.readObject();
            ois.close();
            fis.close();
        } catch (FileNotFoundException e) {
            // 文件不存在，返回默认数据
            books = getDefaultBooks();
            saveBooks(books); // 保存默认数据
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            // 发生错误时返回默认数据
            books = getDefaultBooks();
        }
        return books;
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
}
