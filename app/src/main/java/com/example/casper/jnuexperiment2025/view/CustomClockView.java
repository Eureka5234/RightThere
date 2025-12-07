package com.example.casper.jnuexperiment2025.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

import com.example.casper.jnuexperiment2025.R;

import java.util.Calendar;

public class CustomClockView extends View {

    private Bitmap dialBitmap;
    private Bitmap hourHandBitmap;
    private Bitmap minuteHandBitmap;
    private Bitmap secondHandBitmap;

    private Paint paint;
    private Handler handler;
    private Runnable updateRunnable;

    private float centerX, centerY;

    public CustomClockView(Context context) {
        super(context);
        init();
    }

    public CustomClockView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        // 加载图片资源
        dialBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.clock_dial);
        hourHandBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.hour_hand);
        minuteHandBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.minute_hand);
        secondHandBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.second_hand);

        paint = new Paint();
        paint.setAntiAlias(true);

        handler = new Handler();
        updateRunnable = new Runnable() {
            @Override
            public void run() {
                invalidate(); // 请求重绘
                handler.postDelayed(this, 1000); // 每秒更新一次
            }
        };
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        centerX = w / 2f;
        centerY = h / 2f;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // 获取当前时间
        Calendar calendar = Calendar.getInstance();
        int hours = calendar.get(Calendar.HOUR);
        int minutes = calendar.get(Calendar.MINUTE);
        int seconds = calendar.get(Calendar.SECOND);

        // 计算各指针的角度（12点方向为0度，顺时针增加）
        float hourAngle = (hours + minutes / 60f) * 30f;   // 每小时30度
        float minuteAngle = minutes * 6f;                 // 每分钟6度
        float secondAngle = seconds * 6f;                 // 每秒6度

        // 绘制表盘
        if (dialBitmap != null) {
            // 居中绘制表盘
            float dialLeft = centerX - dialBitmap.getWidth() / 2f;
            float dialTop = centerY - dialBitmap.getHeight() / 2f;
            canvas.drawBitmap(dialBitmap, dialLeft, dialTop, paint);
        }

        // 绘制时针
        drawRotatedBitmap(canvas, hourHandBitmap, hourAngle);

        // 绘制分针
        drawRotatedBitmap(canvas, minuteHandBitmap, minuteAngle);

        // 绘制秒针
        drawRotatedBitmap(canvas, secondHandBitmap, secondAngle);
    }

    private void drawRotatedBitmap(Canvas canvas, Bitmap bitmap, float angle) {
        if (bitmap == null) return;

        Matrix matrix = new Matrix();

        // 将图片移动到中心点
        matrix.postTranslate(centerX - bitmap.getWidth() / 2f,
                centerY - bitmap.getHeight() / 2f);

        // 绕中心点旋转
        matrix.postRotate(angle, centerX, centerY);

        canvas.drawBitmap(bitmap, matrix, paint);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        handler.post(updateRunnable); // 开始更新时间
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        handler.removeCallbacks(updateRunnable); // 停止更新
    }
}