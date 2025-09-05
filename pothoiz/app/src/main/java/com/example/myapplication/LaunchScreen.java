package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class LaunchScreen extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launch_screen); // Đây là file XML màn hình khởi động

        // Chờ trong khoảng 2 giây (2000 ms), sau đó chuyển sang màn hình đăng nhập
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(LaunchScreen.this, Authentication.class);
            startActivity(intent);
            finish(); // Đóng SplashActivity để người dùng không thể quay lại
        }, 2000); // Thời gian chờ
    }
}
