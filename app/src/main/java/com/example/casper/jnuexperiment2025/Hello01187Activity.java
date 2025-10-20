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

public class Hello01187Activity extends AppCompatActivity {
    private String clickedNumber = "";
    private TextView textViewDisplay;

    @SuppressLint("MissingInflatedId")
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

        textViewDisplay = findViewById(R.id.textview_display);
        updateDisplay();
        setupNumberButtons();
        setupFunctionButtons();
    }

    private void setupNumberButtons(){
        int[] numberButtonIds = {
                R.id.buttonview_number_0, R.id.buttonview_number_1, R.id.buttonview_number_2,
                R.id.buttonview_number_3, R.id.buttonview_number_4, R.id.buttonview_number_5,
                R.id.buttonview_number_6, R.id.buttonview_number_7, R.id.buttonview_number_8,
                R.id.buttonview_number_9
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    Button button = (Button) v;
                    String number = button.getText().toString();

                    clickedNumber += number;
                    updateDisplay();
                }
            });
        }
    }

    private void setupFunctionButtons() {
        findViewById(R.id.buttonview_remove).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showClearConfirmationDialog();
            }
        });

        findViewById(R.id.buttonview_input).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (clickedNumber.isEmpty()) {
                    Toast.makeText(Hello01187Activity.this,
                            "You have input number: (empty)", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Hello01187Activity.this,
                            "You have input number: " + clickedNumber, Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void showClearConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("确认清除")
                .setMessage("Are you sure to clean the number?")
                .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 用户选择确定，清空数字
                        clickedNumber = "";
                        updateDisplay();
                        Toast.makeText(Hello01187Activity.this, "数字已清除", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 用户选择取消，不进行任何操作
                        dialog.dismiss();
                    }
                })
                .create()
                .show();
    }

    private void updateDisplay() {
        if (clickedNumber.isEmpty()) {
            textViewDisplay.setText("请输入数字");
        } else {
            textViewDisplay.setText(clickedNumber);
        }
    }
}