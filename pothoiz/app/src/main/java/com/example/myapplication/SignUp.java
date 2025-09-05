package com.example.myapplication;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.regex.Pattern;

public class SignUp extends AppCompatActivity {

    private EditText usernameEditText, emailEditText, passEditText, repeatPassEditText;
    private Button signUpButton;
    private TextView rule8letter, ruleuppercaseletter, rulesymbolornum, usernameErrorTextView, emailErrorTextView, repeatpasswordErrorTextView;
    private ImageView crossname, crossmail, cross8letter, crossuppercaseletter, crosssymbolornum, crossrepeatpassword;
    private CheckBox Check;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ các thành phần từ layout
        repeatpasswordErrorTextView = findViewById(R.id.textrepeatpassserror);
        repeatPassEditText = findViewById(R.id.editTextRepeatPassword);
        signUpButton = findViewById(R.id.btn_register);
        passEditText = findViewById(R.id.editTextTextPassword);
        rule8letter = findViewById(R.id.textleastpassword);
        ruleuppercaseletter = findViewById(R.id.textuppercase);
        rulesymbolornum = findViewById(R.id.textnumorspecialsymbol);
        usernameEditText = findViewById(R.id.etName);
        emailEditText = findViewById(R.id.etEmail);
        usernameErrorTextView = findViewById(R.id.textnameerror);
        emailErrorTextView = findViewById(R.id.textemail);
        crossname = findViewById(R.id.cross1);
        crossmail = findViewById(R.id.cross2);
        cross8letter = findViewById(R.id.cross3);
        crossuppercaseletter = findViewById(R.id.cross4);
        crosssymbolornum = findViewById(R.id.cross5);
        crossrepeatpassword = findViewById(R.id.cross6);
        Check = findViewById(R.id.checkBox);

        signUpButton.setEnabled(false);
        signUpButton.setAlpha(0.5f);

        Check.setOnCheckedChangeListener((buttonView, isChecked) -> {
            checkAllConditions(); // Re-check all conditions when checkbox state changes
        });



        // Nút Sign Up
        signUpButton.setOnClickListener(view -> handleSignUp());
    }

    private void handleSignUp() {
        // Lấy dữ liệu từ các trường
        String name = usernameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passEditText.getText().toString().trim();

        // Kiểm tra dữ liệu
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        // Gửi yêu cầu đăng ký
        User newUser = new User(name, email, password);
        ApiService.apiService.register(newUser).enqueue(new Callback<SignUpResponse>() {
            @Override
            public void onResponse(Call<SignUpResponse> call, Response<SignUpResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    SignUpResponse signUpResponse = response.body();
                    if ("true".equals(signUpResponse.getSuccess())) {
                        // Đăng ký thành công
                        Toast.makeText(SignUp.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();

                        // Chuyển sang màn hình đăng nhập
                        Intent intent = new Intent(SignUp.this, Login.class);
                        startActivity(intent);
                    } else {
                        // Đăng ký thất bại
                        Toast.makeText(SignUp.this, "Đăng ký thất bại. Vui lòng thử lại!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(SignUp.this, "Lỗi đăng ký. Vui lòng thử lại sau!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SignUpResponse> call, Throwable t) {
                Toast.makeText(SignUp.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void checkAllConditions() {
        String username = usernameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passEditText.getText().toString().trim();
        String repeatPassword = repeatPassEditText.getText().toString().trim();

        boolean isUsernameValid = !username.isEmpty() && username.length() >= 6;
        boolean isEmailValid = EMAIL_PATTERN.matcher(email).matches();
        boolean isPasswordValid = password.length() >= 6 &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*[0-9].*") &&
                password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");
        boolean isRepeatPasswordValid = repeatPassword.equals(password) && !repeatPassword.isEmpty();
        boolean isTermsChecked = Check.isChecked();

        // Kích hoạt nút nếu tất cả điều kiện được thỏa mãn
            signUpButton.setEnabled(true);
            signUpButton.setAlpha(1.0f); // Đặt độ mờ đầy đủ

    }
}
