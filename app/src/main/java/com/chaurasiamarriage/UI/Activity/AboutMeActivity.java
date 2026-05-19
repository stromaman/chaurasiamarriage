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
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;

import com.chaurasiamarriage.Model.request.AboutMeModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AboutMeActivity extends AppCompatActivity {
    private EditText text;
    private ProgressBar loader;
    String user_id="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_me);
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
        text = findViewById(R.id.text);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        user_id = getIntent().getStringExtra("user_id");

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                AboutMeActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();
    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void ConfirmationDialog(View view) {
        if(text.getText().toString().equals("")){
            Toast.makeText(this, "Please Enter something about yourself", Toast.LENGTH_SHORT).show();
        }else {
            AlertDialog alertDialog = new AlertDialog.Builder(AboutMeActivity.this)

                    .setTitle("All this content here will be screened before the profile is made live.")
                    .setMessage("")
                    .setPositiveButton("submit", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
//                        Intent intent = new Intent(AboutMeActivity.this, FamilyDetailsActivity.class);
//                        startActivity(intent);
                            AboutMeApi();
                        }
                    })
                    .setNegativeButton("edit", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.cancel();
                        }
                    })
                    .show();
        }
    }


    private void AboutMeApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<AboutMeModel> call = serviceApi.getAboutMe(text.getText().toString(), preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<AboutMeModel>() {
                @Override
                public void onResponse(Call<AboutMeModel> call, Response<AboutMeModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        if (user_id.equals("")) {
                            MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "7");
                            Intent intent = new Intent(AboutMeActivity.this, FamilyDetailsActivity.class);
                            intent.putExtra("user_id","");
                            startActivity(intent);
                        }else{
                            onBackPressed();
                        }
                    } else {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<AboutMeModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

}