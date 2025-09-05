package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SettingsActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Switch switchNightMode;
    private Button btnLogout;
    private TextView tvEmail;
    private TextView tvUsername;
    private LinearLayout layoutLanguage;
    private TextView tvCurrentLanguage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Đọc ngôn ngữ từ SharedPreferences và áp dụng
        applySavedLanguage();

        setContentView(R.layout.activity_settings);

        // Ánh xạ các view từ file XML
        btnBack = findViewById(R.id.btnBack);
        switchNightMode = findViewById(R.id.switch_night_mode);
        btnLogout = findViewById(R.id.btnLogout);
        tvEmail = findViewById(R.id.tvEmail);
        tvUsername = findViewById(R.id.tvUsername);
        layoutLanguage = findViewById(R.id.layoutLanguage);
        tvCurrentLanguage = findViewById(R.id.tvCurrentLanguage);

        // Lấy thông tin email từ SharedPreferences
        SharedPreferences userPrefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String userEmail = userPrefs.getString("UserEmail", null);

        if (userEmail != null) {
            // Gọi API để lấy thông tin username dựa trên email
            fetchUserInfo(userEmail);
        } else {
            tvEmail.setText("Email không xác định");
            tvUsername.setText("Tên người dùng không xác định");
        }

        // Xử lý sự kiện cho nút Back
        btnBack.setOnClickListener(v -> finish());

        // Đọc trạng thái chế độ ban đêm từ SharedPreferences
        SharedPreferences settingsPrefs = getSharedPreferences("Settings", MODE_PRIVATE);
        boolean isNightMode = settingsPrefs.getBoolean("NightMode", false);
        switchNightMode.setChecked(isNightMode);

        // Áp dụng chế độ ban đêm nếu cần
        if (isNightMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        // Xử lý sự kiện cho Switch Night Mode
        switchNightMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = settingsPrefs.edit();
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                Toast.makeText(SettingsActivity.this, "Đã bật chế độ ban đêm", Toast.LENGTH_SHORT).show();
                editor.putBoolean("NightMode", true);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                Toast.makeText(SettingsActivity.this, "Đã tắt chế độ ban đêm", Toast.LENGTH_SHORT).show();
                editor.putBoolean("NightMode", false);
            }
            editor.apply();
        });

        // Xử lý sự kiện cho nút Logout
        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor userEditor = userPrefs.edit();
            userEditor.clear();
            userEditor.apply();

            Toast.makeText(SettingsActivity.this, "Bạn đã đăng xuất", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(SettingsActivity.this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Xử lý sự kiện cho phần Ngôn ngữ
        layoutLanguage.setOnClickListener(v -> {
            showLanguageSelectionDialog();
        });

        // Hiển thị ngôn ngữ hiện tại
        String currentLanguage = Locale.getDefault().getDisplayLanguage();
        tvCurrentLanguage.setText(currentLanguage);
    }

    private void fetchUserInfo(String email) {
        ApiService.apiService.getUsernameByEmail(email).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    UserResponse userResponse = response.body();
                    if (userResponse.isSuccess()) {
                        // Hiển thị thông tin email và username
                        tvEmail.setText(userResponse.getEmail());
                        tvUsername.setText(userResponse.getUsername());
                    } else {
                        tvEmail.setText("Email không xác định");
                        tvUsername.setText("Tên người dùng không xác định");
                        Toast.makeText(SettingsActivity.this, userResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    tvEmail.setText("Email không xác định");
                    tvUsername.setText("Tên người dùng không xác định");
                    Toast.makeText(SettingsActivity.this, "Lỗi khi lấy thông tin người dùng", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                tvEmail.setText("Email không xác định");
                tvUsername.setText("Tên người dùng không xác định");
                Toast.makeText(SettingsActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("SETTINGS_ERROR", "onFailure: ", t);
            }
        });
    }

    private void showLanguageSelectionDialog() {
        String[] languages = {"Tiếng Việt", "English"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chọn ngôn ngữ");
        builder.setItems(languages, (dialog, which) -> {
            String selectedLanguage = which == 0 ? "vi" : "en";
            setLocale(selectedLanguage);

            // Lưu lựa chọn ngôn ngữ vào SharedPreferences
            SharedPreferences languagePrefs = getSharedPreferences("Settings", MODE_PRIVATE);
            SharedPreferences.Editor editor = languagePrefs.edit();
            editor.putString("Language", selectedLanguage);
            editor.apply();

            Toast.makeText(this, "Ngôn ngữ đã được thay đổi", Toast.LENGTH_SHORT).show();

            // Làm mới Activity để áp dụng ngôn ngữ mới
            recreate();
        });
        builder.show();
    }

    private void setLocale(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
    }

    private void applySavedLanguage() {
        SharedPreferences languagePrefs = getSharedPreferences("Settings", MODE_PRIVATE);
        String savedLanguage = languagePrefs.getString("Language", Locale.getDefault().getLanguage());
        setLocale(savedLanguage);
    }
}
