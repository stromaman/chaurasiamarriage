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
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.ProfileListAdapter2;
import com.chaurasiamarriage.Adapter.ProfileListAdapter3;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.DailyRecommendationModel;
import com.chaurasiamarriage.Model.request.JustJoinedModel;
import com.chaurasiamarriage.Model.request.MatchOfTheDayModel;
import com.chaurasiamarriage.Model.request.NearbyUserListModel;
import com.chaurasiamarriage.Model.request.PaidMembersListModel;
import com.chaurasiamarriage.Model.request.ProfileVisitorsModel;
import com.chaurasiamarriage.Model.request.ProfilesViewedModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.chaurasiamarriage.Utils.Utils;



import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileListActivity extends AppCompatActivity {
    String type;
    ProgressBar loader;
    RecyclerView recyclerView;
    TextView matchCount;
    RelativeLayout notFound;
    NestedScrollView scroll;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_list);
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
        notFound = findViewById(R.id.notfound_lay);
        notFound.setVisibility(View.GONE);
        scroll = findViewById(R.id.scroll);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ProfileListActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        type = getIntent().getStringExtra("type");
        if(type.equals("Match Of The Day")){
            MatchOfTheDaysApi();
        }else if(type.equals("Daily Recommendation")){
            DailyRecommendation();
        }else if(type.equals("Just Joined")){
            JustJoined();
        }else if(type.equals("Profiles Viewed")){
            ProfileVisitors();
        }else if(type.equals("Profiles Visited")){
            ProfileViewed();
        }else if(type.equals("eAdvantage Matches")){
            MembershipList();
        }else if(type.equals("Nearby Matches")){
            String str = Utils.getGPSLocation(ProfileListActivity.this);
            try {
                Log.e("Location", str);
                String parts[] = str.split(",");
                String city = parts[0];
                String state = parts[1];
                NearbyMatchesApi(city, state);
            }catch (Exception e){
                Toast.makeText(getApplicationContext(), "Unable to fetch location", Toast.LENGTH_SHORT).show();
            }
        }else{}
    }

    private void NearbyMatchesApi(String city, String state) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<NearbyUserListModel> call = serviceApi.NearByList(preferences.getToken(), state, city, preferences.getGender());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<NearbyUserListModel>() {
                @Override
                public void onResponse(Call<NearbyUserListModel> call, Response<NearbyUserListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter2 Adapter = new ProfileListAdapter2(getApplicationContext(),response.body().getLocationSearch(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getLocationSearch().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getLocationSearch().size()+" "+type);
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<NearbyUserListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    private void MatchOfTheDaysApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<MatchOfTheDayModel> call = serviceApi.MatchOfTheDay(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<MatchOfTheDayModel>() {
                @Override
                public void onResponse(Call<MatchOfTheDayModel> call, Response<MatchOfTheDayModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter2 Adapter = new ProfileListAdapter2(getApplicationContext(),response.body().getMatchofthedayResp(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getMatchofthedayResp().size()+" "+type);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getMatchofthedayResp().size()+" "+type);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<MatchOfTheDayModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void DailyRecommendation() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<DailyRecommendationModel> call = serviceApi.DailyRecommendation(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<DailyRecommendationModel>() {
                @Override
                public void onResponse(Call<DailyRecommendationModel> call, Response<DailyRecommendationModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter2 Adapter = new ProfileListAdapter2(getApplicationContext(),response.body().getDailyrecommendationResp(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);
                            loader.setVisibility(View.GONE);

                            matchCount.setText(response.body().getDailyrecommendationResp().size()+" "+type);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            matchCount.setText(response.body().getDailyrecommendationResp().size()+" "+type);
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DailyRecommendationModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    private void JustJoined() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<JustJoinedModel> call = serviceApi.JustJoined(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<JustJoinedModel>() {
                @Override
                public void onResponse(Call<JustJoinedModel> call, Response<JustJoinedModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter2 Adapter = new ProfileListAdapter2(getApplicationContext(),response.body().getJustjoinedResp(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            matchCount.setText(response.body().getJustjoinedResp().size()+" "+type);
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            matchCount.setText(response.body().getJustjoinedResp().size()+" "+type);
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<JustJoinedModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ProfileVisitors() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileVisitorsModel> call = serviceApi.ProfileVisitors(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileVisitorsModel>() {
                @Override
                public void onResponse(Call<ProfileVisitorsModel> call, Response<ProfileVisitorsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter2 Adapter = new ProfileListAdapter2(getApplicationContext(),response.body().getVisitedResp(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getVisitedResp().size()+" "+type);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            matchCount.setText(response.body().getVisitedResp().size()+" "+type);
                            // Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileVisitorsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    private void MembershipList() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<PaidMembersListModel> call = serviceApi.membershipList(preferences.getToken(), preferences.getGender());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<PaidMembersListModel>() {
                @Override
                public void onResponse(Call<PaidMembersListModel> call, Response<PaidMembersListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            ProfileListAdapter3 Adapter = new ProfileListAdapter3(getApplicationContext(),response.body().getMemberships(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getMemberships().size()+" "+type);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            matchCount.setText(response.body().getMemberships().size()+" "+type);
                            // Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<PaidMembersListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }



    ProfileListAdapter2 adapterViewed;
    private void ProfileViewed() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfilesViewedModel> call = serviceApi.ProfileViewed(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfilesViewedModel>() {
                @Override
                public void onResponse(Call<ProfilesViewedModel> call, Response<ProfilesViewedModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            adapterViewed = new ProfileListAdapter2(getApplicationContext(),response.body().getViewedyouResp(), ProfileListActivity.this);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            recyclerView.setAdapter(adapterViewed);

                            matchCount.setText(response.body().getViewedyouResp().size()+" "+type);
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            matchCount.setText(response.body().getViewedyouResp().size()+" "+type);
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfilesViewedModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    public void RejectUser(String id) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.rejectUser(preferences.getToken(), id, "ignore");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            notFound.setVisibility(View.VISIBLE);
                            scroll.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    notFound.setVisibility(View.VISIBLE);
                    scroll.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    public void callBackPressed(View view){
        onBackPressed();
    }
}