package com.example.myapplication;

import android.content.Intent;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.Dashboard;

import java.util.Random;

public class SplashScreen extends AppCompatActivity {

    private static int splash_screen = 5000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Lấy danh sách văn bản từ strings.xml
        String[] quotes = getResources().getStringArray(R.array.splash_quotes);

        // Chọn ngẫu nhiên một văn bản
        Random random = new Random();
        String randomQuote = quotes[random.nextInt(quotes.length)];

        // Hiển thị văn bản trong TextView
        TextView splashText = findViewById(R.id.splashText);
        ImageView image = findViewById(R.id.imageView6);
        splashText.setText(randomQuote);

        // Áp dụng hoạt ảnh
        splashText.startAnimation(AnimationUtils.loadAnimation(this, R.anim.bottom_animation));

        // Hiển thị GIF (API 28+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HandlerThread handlerThread = new HandlerThread("GIFDecodingThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());

            handler.post(() -> {
                try {
                    ImageDecoder.Source source = ImageDecoder.createSource(getResources(), R.drawable.carriding);
                    AnimatedImageDrawable gifDrawable = (AnimatedImageDrawable) ImageDecoder.decodeDrawable(source);

                    runOnUiThread(() -> {
                        image.setImageDrawable(gifDrawable);
                        gifDrawable.start(); // Bắt đầu phát GIF
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } else {
            // Xử lý cho API thấp hơn (API < 28)
            image.setImageResource(R.drawable.carriding); // Ví dụ: Hình ảnh tĩnh
        }

        // Chuyển sang Dashboard sau một khoảng thời gian
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashScreen.this, Dashboard.class);
            startActivity(intent);
            finish();
        }, splash_screen);
    }
}
