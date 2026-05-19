package com.chaurasiamarriage.UI.Activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.ChaurasiaMarriageApplication;

import com.chaurasiamarriage.Model.request.LoginModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.skydoves.elasticviews.ElasticButton;
import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginPage extends AppCompatActivity {
    private EditText phone, password;
    private ElasticButton nextBtn;
    private ProgressBar loader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);
        getSupportActionBar().hide();
        getWindow().setStatusBarColor(Color.parseColor("#8c2b72")); // Your custom color for the status bar

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            // For API 23 and above, use WindowInsetsControllerCompat
            WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
            controller.setAppearanceLightStatusBars(false); // Set to false for white icons
        } else {
            // For older APIs, remove FLAG_LIGHT_STATUS_BAR to show white icons
            int flags = getWindow().getDecorView().getSystemUiVisibility();
            flags &= ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR; // Remove LIGHT_STATUS_BAR flag for white icons
            getWindow().getDecorView().setSystemUiVisibility(flags);
        }
        phone = findViewById(R.id.phone);
        password = findViewById(R.id.password);
        nextBtn = findViewById(R.id.next_btn);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

//        ChaurasiaMarriageApplication chaurasiaMarriageApplication = new ChaurasiaMarriageApplication();
//        ChaurasiaMarriageApplication.getFireToken();
//        Log.d("fire_token",ChaurasiaMarriageApplication.getFireToken());
//
//        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
//                LoginPage.this,
//                getLifecycle()
//        );
//        DialogPropertiesSignal properties = builder.getDialogProperties();
//
//        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
//        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
//        builder.build();

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(password.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Enter your Password", Toast.LENGTH_SHORT).show();
                }/*else if (!isValidMobile(phone.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "please enter a valid mobile number", Toast.LENGTH_SHORT).show();
                }*/else{
                    LoginApi();
                }
            }
        });
    }


//    private void LoginApi() {
//        try {
//            MyPreferences preferences = new MyPreferences(getApplicationContext());
//            ChaurasiaMarriageApplication chaurasiaMarriageApplication = new ChaurasiaMarriageApplication();
//            if(ChaurasiaMarriageApplication.getFireToken().equals(null)) {
//                chaurasiaMarriageApplication.onCreate();
//            }
//            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
//            Call<LoginModel> call = serviceApi.doLogin(phone.getText().toString(),password.getText().toString(), "ciA0ZL26g59r2mSP1xHIJn:APA91bHtRT9PNEoW7xuxiRk1wzJDSRSKNDFjq1C7uZ8se4Bi9OH3_0grZbJFqHPgFFx46sZaAQksM02r0SKLyliz3w7CxYoGH_4tMSN17sMpnBNnWE8iit4TqiSkt2BAWr-tUqjVsjmb");
//            loader.setVisibility(View.VISIBLE);
//            call.enqueue(new Callback<LoginModel>() {
//                @Override
//                public void onResponse(Call<LoginModel> call, Response<LoginModel> response) {
//                    if (response.body() != null) {
//                        if (response.body().getStatus()) {
//                            loader.setVisibility(View.GONE);
//                            LoginModel.LoginResponse s = response.body().getLoginResponse();
//                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
//                            MyPreferences.getInstance(getApplicationContext()).saveToken(response.body().getLoginResponse().getToken());
//                            MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "8");
//                            MyPreferences.getInstance(getApplicationContext()).saveLogin(s.getFullName(),s.getEmail(),s.getRegFor(), s.getNameVisiblity(), s.getGender(), s.getMobile(), s.getContactVisiblity(), s.getHeight(), s.getCountryName(), s.getStateName(), s.getCityName(),s.getAbout(), s.getId(), s.getEpin());
//                            Constant.REG_FOR = response.body().getLoginResponse().getRegFor();
//                            MyPreferences.getInstance(getApplicationContext()).saveImage(response.body().getLoginResponse().getProfileImg());
//
//                            Constant.MY_TOKEN = response.body().getLoginResponse().getToken();
//
//                            Intent intent = new Intent(LoginPage.this, NavigationActivity.class);
//                            startActivity(intent);
//                            finishAffinity();
//                            Log.d("response", ""+response.body());
//                        } else {
//                            loader.setVisibility(View.GONE);
//                            Log.d("response", ""+response.body());
//                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
//                        }
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<LoginModel> call, Throwable t) {
//                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
//                    loader.setVisibility(View.GONE);
//                    Log.d("Error", t.getLocalizedMessage());
//                }
//            });
//        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
//    }

    private void LoginApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<LoginModel> call = serviceApi.doLogin(phone.getText().toString(),password.getText().toString(), "ciA0ZL26g59r2mSP1xHIJn:APA91bHtRT9PNEoW7xuxiRk1wzJDSRSKNDFjq1C7uZ8se4Bi9OH3_0grZbJFqHPgFFx46sZaAQksM02r0SKLyliz3w7CxYoGH_4tMSN17sMpnBNnWE8iit4TqiSkt2BAWr-tUqjVsjmb");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<LoginModel>() {
                @Override
                public void onResponse(Call<LoginModel> call, Response<LoginModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            LoginModel.LoginResponse s = response.body().getLoginResponse();
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                             MyPreferences.getInstance(getApplicationContext()).saveToken(response.body().getLoginResponse().getToken());
                             MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "8");
                            MyPreferences.getInstance(getApplicationContext()).saveLogin(s.getFullName(),s.getEmail(),s.getRegFor(), s.getNameVisiblity(), s.getGender(), s.getMobile(), s.getContactVisiblity(), s.getHeight(), s.getCountryName(), s.getStateName(), s.getCityName(),s.getAbout(), s.getId(), s.getEpin());
                            Constant.REG_FOR = response.body().getLoginResponse().getRegFor();
                            MyPreferences.getInstance(getApplicationContext()).saveImage(response.body().getLoginResponse().getProfileImg());

                            Constant.MY_TOKEN = response.body().getLoginResponse().getToken();

                            Intent intent = new Intent(LoginPage.this, NavigationActivity.class);
                            startActivity(intent);
                            finishAffinity();
                            Log.d("response", ""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", ""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<LoginModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void goToNavigation(View view){
        Intent intent = new Intent(LoginPage.this,NavigationActivity.class);
        startActivity(intent);
    }

    public void goToRegister(View view) {
        startActivity(new Intent(this, CreateForActivity.class));
    }

    public void goToForgotPassword(View view) {
        startActivity(new Intent(this, ForgotPassword.class));
    }

    private boolean isValidMobile(String phone) {
        return android.util.Patterns.PHONE.matcher(phone).matches();
    }
}