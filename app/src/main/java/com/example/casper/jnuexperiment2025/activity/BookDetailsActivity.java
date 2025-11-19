package com.example.casper.jnuexperiment2025.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.casper.jnuexperiment2025.R;
import com.example.casper.jnuexperiment2025.dataop.Book;
import com.example.casper.jnuexperiment2025.fragment.BookListFragment;

public class BookDetailsActivity extends AppCompatActivity {

    // 在BookDetailsActivity中定义相同的常量
    public static final int OPERATION_ADD = 0;
    public static final int OPERATION_UPDATE = 1;

    private EditText editTextBookName, editTextBookPrice;
    private int operationType;
    private Book currentBook;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_details);

        // 初始化视图组件
        editTextBookName = findViewById(R.id.edit_text_book_name);
        editTextBookPrice = findViewById(R.id.edit_text_book_price);
        Button buttonSave = findViewById(R.id.button_save);

        // 获取操作类型和数据
        Intent intent = getIntent();
        operationType = intent.getIntExtra("operation_type", -1);
        position = intent.getIntExtra("position", -1);

        // 使用当前类中定义的常量
        if (operationType == OPERATION_UPDATE) {
            currentBook = (Book) intent.getSerializableExtra("book");
            if (currentBook != null) {
                editTextBookName.setText(currentBook.getTitle());
                editTextBookPrice.setText(String.valueOf(currentBook.getPrice()));
            }
            setTitle("更新书籍");
        } else {
            setTitle("添加书籍");
        }

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveBookData();
            }
        });
    }

    private void saveBookData() {
        String bookName = editTextBookName.getText().toString().trim();
        String priceStr = editTextBookPrice.getText().toString().trim();

        if (bookName.isEmpty()) {
            editTextBookName.setError("请输入书名");
            return;
        }

        if (priceStr.isEmpty()) {
            editTextBookPrice.setError("请输入价格");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            editTextBookPrice.setError("请输入有效的价格");
            return;
        }

        // 创建新的Book对象
        int coverResId;
        if (currentBook != null && operationType == OPERATION_UPDATE) {
            // 更新时保持原有封面
            coverResId = currentBook.getCoverResourceId();
        } else {
            // 添加时使用默认图片
            coverResId = R.drawable.book_no_name;
        }

        Book book = new Book(bookName, coverResId, price);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("book", book);
        resultIntent.putExtra("operation_type", operationType);

        if (operationType == OPERATION_ADD) {
            resultIntent.putExtra("insert_position", getIntent().getIntExtra("insert_position", -1));
        } else if (operationType == OPERATION_UPDATE) {
            resultIntent.putExtra("position", position);
        }

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}