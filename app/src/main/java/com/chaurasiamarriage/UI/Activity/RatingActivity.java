package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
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


public class RatingActivity extends AppCompatActivity {
    ProgressBar loader;
    TextView text1, text2;
    RatingBar ratingBar;
    ElasticButton submit;
    String msg="I Love It";
    boolean click = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);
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
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);
        ratingBar = findViewById(R.id.rating);
        submit = findViewById(R.id.submitBtn);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                RatingActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RatingApi();
            }
        });

        text1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text1.setBackgroundColor(getColor(R.color.light_bg));
                text2.setBackgroundColor(getColor(R.color.white));
                msg = "I Love It";
            }
        });

        text2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                text2.setBackgroundColor(getColor(R.color.light_bg));
                text1.setBackgroundColor(getColor(R.color.white));
                msg = "Needs Improvement";
            }
        });


    }

    private void RatingApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.rating(preferences.getToken(),String.valueOf(ratingBar.getRating()),msg);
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