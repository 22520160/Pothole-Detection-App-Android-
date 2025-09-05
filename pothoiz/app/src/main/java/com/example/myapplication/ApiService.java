package com.example.myapplication;

import java.util.List;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    // Lấy danh sách người dùng
    @GET("v1/api/user")
    Call<List<User>> getUsers();

    // Đăng nhập
    @POST("v1/api/login")
    Call<LoginResponse> login(@Body User user);

    // Đăng ký
    @POST("v1/api/register")
    Call<SignUpResponse> register(@Body User user);

    // Quên mật khẩu
    @FormUrlEncoded
    @POST("v1/api/forgot-password")
    Call<ForgotPassResponse> forgotPassword(@Field("email") String email);

    // Lấy username dựa trên email
    @GET("v1/api/username")
    Call<UserResponse> getUsernameByEmail(@Query("email") String email);

    // Cập nhật thông tin người dùng
    @POST("v1/api/update-user")
    Call<ProfileResponse> updateUser(@Body User user);

    // Khởi tạo Retrofit
    Retrofit retrofit = new Retrofit.Builder()
            //.baseUrl("http://207.148.100.152:9000/auth/")
            .baseUrl("https://api-pothoiz.onrender.com/")
            .addConverterFactory(GsonConverterFactory.create()) // Converter cho JSON
            .build();

    // Tạo instance của ApiService
    ApiService apiService = retrofit.create(ApiService.class);
}

