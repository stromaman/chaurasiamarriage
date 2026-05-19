package com.chaurasiamarriage.UI.Activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.chaurasiamarriage.Adapter.ProfileContactAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.AcceptedListModel;
import com.chaurasiamarriage.Model.request.DeclinedListModel;
import com.chaurasiamarriage.Model.request.InterestListModel;
import com.chaurasiamarriage.Model.request.InterestReceivedListModel;
import com.chaurasiamarriage.Model.request.InterestSendListModel;
import com.chaurasiamarriage.Model.request.RejectListModel;
import com.chaurasiamarriage.Model.request.ShortlistedListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileContact extends AppCompatActivity {
    String type;
    ProgressBar loader;
    RecyclerView recyclerView;
    TextView matchCount;
    NestedScrollView scroll;
    RelativeLayout notFound;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_contact);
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
        recyclerView = findViewById(R.id.profiles_recycler);
        matchCount = findViewById(R.id.matchCount);
        scroll = findViewById(R.id.scroll);
        notFound = findViewById(R.id.notfound_lay);
        notFound.setVisibility(View.GONE);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ProfileContact.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        type = getIntent().getStringExtra("type");
        if(type.equals("Interest Received")){
            InterestReceivedApi();
        }else if(type.equals("Interest Sent")){
            InterestSentApi();
        }else if(type.equals("All Acceptance")){
            AcceptListApi();
        }else if(type.equals("Declined requests")){
            DeclinedListApi();
        }else if(type.equals("Blocked/Ignored")){
            RejectBlockedListApi();
        }else if(type.equals("All Interests")){
            AllInterest();
        }
        else if(type.equals("Shortlisted")){
            ShortListedApi();
        }else{}


    }

    private void InterestSentApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestSendListModel> call = serviceApi.InterestSentList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestSendListModel>() {
                @Override
                public void onResponse(Call<InterestSendListModel> call, Response<InterestSendListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getRequests(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getRequests().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getRequests().size()+" "+type);
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestSendListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void InterestReceivedApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestReceivedListModel> call = serviceApi.InterestReceiveList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestReceivedListModel>() {
                @Override
                public void onResponse(Call<InterestReceivedListModel> call, Response<InterestReceivedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getReceivedList(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getReceivedList().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getReceivedList().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestReceivedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ShortListedApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ShortlistedListModel> call = serviceApi.ShortlistedList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ShortlistedListModel>() {
                @Override
                public void onResponse(Call<ShortlistedListModel> call, Response<ShortlistedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getShortlist(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getShortlist().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getShortlist().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ShortlistedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void DeclinedListApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<DeclinedListModel> call = serviceApi.cancelledList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<DeclinedListModel>() {
                @Override
                public void onResponse(Call<DeclinedListModel> call, Response<DeclinedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getCancelledInterest(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getCancelledInterest().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getCancelledInterest().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DeclinedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void AcceptListApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<AcceptedListModel> call = serviceApi.AcceptedList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<AcceptedListModel>() {
                @Override
                public void onResponse(Call<AcceptedListModel> call, Response<AcceptedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getAcceptList(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getAcceptList().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getAcceptList().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<AcceptedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void RejectBlockedListApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<RejectListModel> call = serviceApi.rejectList(preferences.getToken(),"");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<RejectListModel>() {
                @Override
                public void onResponse(Call<RejectListModel> call, Response<RejectListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getRejectList(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getRejectList().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getRejectList().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<RejectListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void AllInterest() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestListModel> call = serviceApi.allInterestList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestListModel>() {
                @Override
                public void onResponse(Call<InterestListModel> call, Response<InterestListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileContactAdapter Adapter = new ProfileContactAdapter(getApplicationContext(),response.body().getSendList(), ProfileContact.this, type);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getSendList().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestListModel> call, Throwable t) {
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
}