package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class VerifySignUp extends AppCompatActivity {

    private TextView countdownTextView;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_verify_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        countdownTextView = findViewById(R.id.countdownTextView);
        btnLogin = findViewById(R.id.btn_login);

        // Tạo CountDownTimer đếm ngược từ 10 giây
        new CountDownTimer(10000, 1000) {

            public void onTick(long millisUntilFinished) {
                // Cập nhật TextView với thời gian còn lại
                countdownTextView.setText(millisUntilFinished / 1000 + " giây sẽ chuyển sang đăng nhập");
            }

            public void onFinish() {
                // Khi đếm ngược kết thúc, chuyển sang Login activity
                Intent intent = new Intent(VerifySignUp.this, Login.class);
                startActivity(intent);
                finish();
            }
        }.start();

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VerifySignUp.this, Login.class);
                startActivity(intent);
                overridePendingTransition(R.transition.slide_in_right, R.transition.slide_out_left);
            }
        });
    }
}