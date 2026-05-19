package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.skydoves.elasticviews.ElasticButton;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ChangePassword extends AppCompatActivity {
    private EditText existingPass , newPass, confirmPass;
    private ImageView show1, show2, show3;
    private ElasticButton changeBtn;
    boolean click1=false, click2=false, click3=false;
    private ProgressBar loader;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);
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
        existingPass = findViewById(R.id.existing_password);
        newPass = findViewById(R.id.new_password);
        confirmPass = findViewById(R.id.confirm_password);
        show1 = findViewById(R.id.show1);
        show2 = findViewById(R.id.show2);
        show3 = findViewById(R.id.show3);
        changeBtn = findViewById(R.id.changeBtn);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ChangePassword.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        show1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(click1){
                    existingPass.setTransformationMethod(null);
                    click1 = false;
                }else{
                    existingPass.setTransformationMethod(new PasswordTransformationMethod());
                    click1=true;
                }
            }
        });

        show2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(click2){
                    newPass.setTransformationMethod(null);
                    click2 = false;
                }else{
                    newPass.setTransformationMethod(new PasswordTransformationMethod());
                    click2 = true;
                }
            }
        });

        show3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(click3){
                    confirmPass.setTransformationMethod(null);
                    click3 = false;
                }else{
                    confirmPass.setTransformationMethod(new PasswordTransformationMethod());
                    click3 = true;
                }
            }
        });


        changeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(existingPass.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Enter your Existing Password", Toast.LENGTH_SHORT).show();
                }else if (TextUtils.isEmpty(newPass.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Enter your New Password", Toast.LENGTH_SHORT).show();
                }else if (TextUtils.isEmpty(confirmPass.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Confirm your New Password", Toast.LENGTH_SHORT).show();
                }else if (!newPass.getText().toString().equals(confirmPass.getText().toString())) {
                    Toast.makeText(getApplicationContext(), "Both the fields must match", Toast.LENGTH_SHORT).show();
                }else{
                    ChangePasswordApi();
                }
            }
        });

    }

    private void ChangePasswordApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.changePassword(preferences.getToken(),existingPass.getText().toString(), confirmPass.getText().toString());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        finish();

                    } else {
                        loader.setVisibility(View.GONE);

                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void callBackPressed(View view){
        onBackPressed();
    }
}