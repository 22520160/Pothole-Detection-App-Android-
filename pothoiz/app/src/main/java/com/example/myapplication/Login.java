package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Login extends AppCompatActivity {
    private EditText etEmail, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Ánh xạ các view
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.editTextTextPassword);
        btnLogin = findViewById(R.id.btn_register);

        // Xử lý sự kiện đăng nhập
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        // Lấy dữ liệu từ các trường nhập liệu
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Kiểm tra dữ liệu nhập
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(Login.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Gửi yêu cầu đăng nhập
        User loginUser = new User(null, null, email, password);

        ApiService.apiService.login(loginUser).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();

                    // Kiểm tra nội dung trường EM
                    if ("Login successful".equals(loginResponse.getEM())) {
                        Toast.makeText(Login.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

                        // Lưu email vào SharedPreferences
                        saveLoginInfo(email);

                        // Chuyển sang màn hình chính
                        Intent intent = new Intent(Login.this, SplashScreen.class);
                        startActivity(intent);
                        finish(); // Đóng màn hình đăng nhập
                    } else {
                        // Thông báo nếu thông điệp khác "Login successful"
                        Toast.makeText(Login.this, loginResponse.getEM(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(Login.this, "Đăng nhập thất bại. Vui lòng kiểm tra lại!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(Login.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("LOGIN_ERROR", "onFailure: ", t);
            }
        });
    }

    // Phương thức lưu email vào SharedPreferences
    private void saveLoginInfo(String email) {
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("UserEmail", email); // Lưu email người dùng
        editor.apply();
    }

    // Các phương thức chuyển màn hình
    public void onTextViewClick(View view) {
        Intent intent = new Intent(Login.this, SignUp.class);
        startActivity(intent);
    }

    public void onTextViewClick1(View view) {
        Intent intent = new Intent(Login.this, ForgotPass.class);
        startActivity(intent);
    }
}
