package com.chaurasiamarriage.UI.Activity;



import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.chaos.view.PinView;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.VerifyOtpModel;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OtpActivity extends AppCompatActivity {
    RelativeLayout otpLay, successLay;
    private PinView pinView;
    private TextView otpText, text, mobileNo;
    private ElasticImageView verifyBtn, next;
    String mobile, otp, putotp;
    private ProgressBar loader;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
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
        otpLay = findViewById(R.id.otp_lay);
        successLay = findViewById(R.id.success_lay);
        pinView = findViewById(R.id.pin_view);
        otpText = findViewById(R.id.otpText);
        verifyBtn = findViewById(R.id.verify_btn);
        text = findViewById(R.id.text);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        next = findViewById(R.id.imgFinal);
        mobileNo = findViewById(R.id.mobile_no);

        mobile = getIntent().getStringExtra("mobile");
        otp = getIntent().getStringExtra("otp");

        otpText.setText(otp);
        text.setText("Verification code sent to your mobile number +91 "+mobile);
        mobileNo.setText("Your Mobile Number +91 "+mobile);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                OtpActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        pinView.requestFocus();
        InputMethodManager inputMethodManager=(InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        inputMethodManager.toggleSoftInput(InputMethodManager.SHOW_FORCED,InputMethodManager.HIDE_IMPLICIT_ONLY);

        pinView.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(i==5)
                {
                    putotp = charSequence.toString();
                    verifyBtn.performClick();

                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        verifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ValidateOtpApi();
                // goSuccessPage();
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OtpActivity.this, ProfilePicActivity.class);
                startActivity(intent);
                finish();
            }
        });

    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void goSuccessPage(){
        otpLay.setVisibility(View.GONE);
        successLay.setVisibility(View.VISIBLE);
    }


    private void ValidateOtpApi() {
        MyPreferences preferences = new MyPreferences(getApplicationContext());
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<VerifyOtpModel> call = serviceApi.verifyOtp(mobile, putotp, preferences.getReg_id(),preferences.getReg_status());
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<VerifyOtpModel>() {
            @Override
            public void onResponse(Call<VerifyOtpModel> call, Response<VerifyOtpModel> response) {
                if (response.body().getStatus()) {
                    loader.setVisibility(View.GONE);
                    MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "5");
                    Toast.makeText(getApplicationContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    goSuccessPage();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<VerifyOtpModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                loader.setVisibility(View.GONE);
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }


    @Override
    public void onBackPressed() {
        if(otpLay.getVisibility()== View.VISIBLE){
            super.onBackPressed();
        }else if(successLay.getVisibility()==View.VISIBLE){
            successLay.setVisibility(View.GONE);
            otpLay.setVisibility(View.VISIBLE);
        }
    }
}