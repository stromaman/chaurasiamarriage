package com.chaurasiamarriage.UI.Activity;



import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.ExploreProfileAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;

import com.chaurasiamarriage.Model.request.PartnerPrefSearchModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExploreProfileActivity extends AppCompatActivity {
    ImageView drawer;
    String type;
    String min_age,max_age,religion,seclist,jammatlist,castelist,min_height,max_height,mother_tongue,min_income,max_income,country,state,city,all_profileorwithphoto,manglik_status,diet,education,occupation, income_range, about_partner;
    ProgressBar loader;
    RecyclerView recyclerView;
    TextView matchCount;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore_profile);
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
        drawer = findViewById(R.id.drawer);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        recyclerView = findViewById(R.id.profiles_recycler);
        matchCount = findViewById(R.id.matchCount);
        min_age = getIntent().getStringExtra("min_age");
        max_age = getIntent().getStringExtra("max_age");
        religion = getIntent().getStringExtra("religion");
        seclist = getIntent().getStringExtra("seclist");
        jammatlist = getIntent().getStringExtra("jammatlist");
        castelist = getIntent().getStringExtra("castelist");
        min_height = getIntent().getStringExtra("min_height");
        max_height = getIntent().getStringExtra("max_height");
        mother_tongue = getIntent().getStringExtra("mother_tongue");
        min_income = getIntent().getStringExtra("min_income");
        max_income = getIntent().getStringExtra("max_income");
        country = getIntent().getStringExtra("country");
        state = getIntent().getStringExtra("state");
        city = getIntent().getStringExtra("city");
        all_profileorwithphoto = getIntent().getStringExtra("all_profileorwithphoto");
        manglik_status = getIntent().getStringExtra("manglik_status");
        diet = getIntent().getStringExtra("diet");
        education = getIntent().getStringExtra("education");
        occupation = getIntent().getStringExtra("occupation");
        type = getIntent().getStringExtra("type");
        income_range = getIntent().getStringExtra("income_range");
        about_partner = getIntent().getStringExtra("about_partner");


        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ExploreProfileActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        PartnerPrefList();


    }

    private void PartnerPrefList() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<PartnerPrefSearchModel> call = serviceApi.partnerPrefSearch(preferences.getToken(),min_age,max_age,religion,seclist,jammatlist,castelist,min_height, max_height,mother_tongue,min_income, max_income, country, state, city,all_profileorwithphoto, manglik_status,diet, education, occupation, income_range, about_partner);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<PartnerPrefSearchModel>() {
                @Override
                public void onResponse(Call<PartnerPrefSearchModel> call, Response<PartnerPrefSearchModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getSearchedResp().size() + "  Matches Found");
                            ExploreProfileAdapter Adapter = new ExploreProfileAdapter(getApplicationContext(),response.body().getSearchedResp(), ExploreProfileActivity.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            // Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            Log.d("response", ""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", ""+response.body());
                            if(response.body().getMessage().equals("User not logged in!")){
                                Intent intent = new Intent(ExploreProfileActivity.this, LoginPage.class);
                                startActivity(intent);
                            }
                            //Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<PartnerPrefSearchModel> call, Throwable t) {
                    Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    public void goToLogin(View view) {
        startActivity(new Intent(this, LoginPage.class));
    }

    public void drawerDialog() {
        final Dialog dialog;
        dialog = new Dialog(ExploreProfileActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.drawer_layout);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT);
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationReport;
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            dialog.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            dialog.getWindow().setStatusBarColor(this.getColor(R.color.black));
        }

        LinearLayout layout2 = dialog.findViewById(R.id.layout_2);
        layout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        ElasticImageView register = dialog.findViewById(R.id.register);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
                startActivity(new Intent(ExploreProfileActivity.this, CreateForActivity.class));
            }
        });

        ElasticImageView login = dialog.findViewById(R.id.login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
                startActivity(new Intent(ExploreProfileActivity.this, LoginActivity.class));
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.TOP);

    }
    public void callBackPressed(View view){
        onBackPressed();
    }
}