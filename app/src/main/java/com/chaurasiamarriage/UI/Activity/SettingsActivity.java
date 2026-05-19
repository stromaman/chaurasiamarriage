package com.chaurasiamarriage.UI.Activity;



import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import com.skydoves.elasticviews.ElasticButton;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SettingsActivity extends AppCompatActivity {
    TextView changePassword, deleteProfile, hideProfile, privacySetting;
    private ProgressBar loader;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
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
        changePassword = findViewById(R.id.change_password);
        deleteProfile = findViewById(R.id.delete_profile);
        hideProfile = findViewById(R.id.hide_profile);
        privacySetting = findViewById(R.id.privacy_setting);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                SettingsActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        deleteProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DeleteProfileDialog();
            }
        });

        changePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SettingsActivity.this, ChangePassword.class);
                startActivity(intent);
            }
        });

        privacySetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SettingsActivity.this, PrivacySettings.class);
                startActivity(intent);
            }
        });

        hideProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowbtmPopup();
            }
        });
    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void LogoutDialog(View view) {
        AlertDialog alertDialog = new AlertDialog.Builder(SettingsActivity.this)

                .setTitle("Are you sure to Logout Application")
                .setMessage("")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        logoutApi();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                })
                .show();
    }


    public void logoutApi(){
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.logout(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        loader.setVisibility(View.GONE);
                        MyPreferences preferences = new MyPreferences(SettingsActivity.this);
                        preferences.logout();
//                        PranayBandhanApplication pranayBandhanApplication = new PranayBandhanApplication();
//                        pranayBandhanApplication.logout();
                        Intent intent = new Intent(SettingsActivity.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();

                    } else {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    loader.setVisibility(View.GONE);
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void DeleteProfileDialog() {
        AlertDialog alertDialog = new AlertDialog.Builder(SettingsActivity.this)

                .setTitle("Are you sure you want to Delete Profile")
                .setMessage("")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        DeleteProfileApi();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                })
                .show();
    }

    BottomSheetDialog bottomHideProfileDialog;
    String day="";
    private void ShowbtmPopup() {
        bottomHideProfileDialog = new BottomSheetDialog(SettingsActivity.this);
        bottomHideProfileDialog.setContentView(R.layout.hide_profile_lay);
        bottomHideProfileDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomHideProfileDialog.getWindow().setTransitionBackgroundFadeDuration(10000);


        RadioGroup radioGroup = bottomHideProfileDialog.findViewById(R.id.radiogroup);
        ElasticButton saveBtn = bottomHideProfileDialog.findViewById(R.id.saveBtn);

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.day7) {
                    day = "7";
                } else if (radioGroup.getCheckedRadioButtonId() == R.id.day15) {
                    day = "15";
                }else if (radioGroup.getCheckedRadioButtonId() == R.id.day30) {
                    day = "30";
                } else {
                }
                Log.d("day", "" + day);
            }
        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(day.equals("")){
                    Toast.makeText(getApplicationContext(), "Select no. of days", Toast.LENGTH_SHORT).show();
                }else{
                    HideProfileApi();
                }
            }
        });

        bottomHideProfileDialog.show();
    }


    private void DeleteProfileApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.deleteProfile(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        MyPreferences preferences = new MyPreferences(SettingsActivity.this);
                        preferences.logout();
                        Intent intent = new Intent(SettingsActivity.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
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

    private void HideProfileApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.hideProfile(preferences.getToken(),day);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        bottomHideProfileDialog.dismiss();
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


}