package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ForgotPass extends AppCompatActivity {

    private Button btnXacNhan;
    private TextView emailTextView;
    private EditText emailEditText;
    private ImageView crossmail;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_pass);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnXacNhan = findViewById(R.id.btn_xacnhan);
        emailTextView = findViewById(R.id.textemailerror);
        crossmail = findViewById(R.id.cross6);
        emailEditText = findViewById(R.id.etEmail);

        btnXacNhan.setEnabled(false);
        btnXacNhan.setAlpha(0.5f);

        emailEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String email = s.toString().trim();

                if (EMAIL_PATTERN.matcher(email).matches()) {
                    emailTextView.setVisibility(View.GONE);
                    crossmail.setVisibility(View.GONE);
                } else if (email.isEmpty()) {
                    emailTextView.setText("Vui lòng nhập Email");
                    emailTextView.setVisibility(View.VISIBLE);
                    emailTextView.setTextColor(Color.RED);
                    crossmail.setVisibility(View.VISIBLE);
                } else {
                    emailTextView.setText("Vui lòng nhập Email hợp lệ");
                    emailTextView.setVisibility(View.VISIBLE);
                    emailTextView.setTextColor(Color.RED);
                    crossmail.setVisibility(View.VISIBLE);
                }

                checkAllConditions();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnXacNhan.setOnClickListener(v -> handleForgotPassword());
    }

    private void checkAllConditions() {
        String email = emailEditText.getText().toString().trim();
        boolean isEmailValid = EMAIL_PATTERN.matcher(email).matches();

        if (isEmailValid) {
            btnXacNhan.setEnabled(true);
            btnXacNhan.setAlpha(1.0f);
        } else {
            btnXacNhan.setEnabled(false);
            btnXacNhan.setAlpha(0.5f);
        }
    }

    private void handleForgotPassword() {
        String email = emailEditText.getText().toString().trim();

        if (email.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập email", Toast.LENGTH_SHORT).show();
            return;
        }

        ApiService.apiService.forgotPassword(email).enqueue(new Callback<ForgotPassResponse>() {
            @Override
            public void onResponse(Call<ForgotPassResponse> call, Response<ForgotPassResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ForgotPassResponse forgotPassResponse = response.body();
                    if (forgotPassResponse.isSuccess()) {
                        Toast.makeText(ForgotPass.this, "Đã gửi email đặt lại mật khẩu!", Toast.LENGTH_SHORT).show();
                        // Quay trở lại màn hình đăng nhập nếu gửi email đặt lại mật khẩu thành công
                        Intent intent = new Intent(ForgotPass.this, Login.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(ForgotPass.this, "Không thể gửi email. Vui lòng thử lại!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(ForgotPass.this, "Không thể gửi email. Vui lòng thử lại sau!", Toast.LENGTH_SHORT).show();
                }
            }


            @Override
            public void onFailure(Call<ForgotPassResponse> call, Throwable t) {
                Toast.makeText(ForgotPass.this, "Không thể gửi email: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
