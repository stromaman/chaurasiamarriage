package com.chaurasiamarriage.UI.Activity.ui.home;



import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.chaurasiamarriage.Adapter.OnlineAdapter;
import com.chaurasiamarriage.Adapter.ProfileAdapter2;
import com.chaurasiamarriage.Adapter.ProfileListAdapter;
import com.chaurasiamarriage.Adapter.SliderAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.ChaurasiaMarriageApplication;
import com.chaurasiamarriage.Firebase.MemoryData;
import com.chaurasiamarriage.Firebase.OnlineUsersList;
import com.chaurasiamarriage.Model.request.BannerModel;
import com.chaurasiamarriage.Model.request.DailyRecommendationModel;
import com.chaurasiamarriage.Model.request.JustJoinedModel;
import com.chaurasiamarriage.Model.request.MatchOfTheDayModel;
import com.chaurasiamarriage.Model.request.NotificationModel;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.ProfileVisitorsModel;
import com.chaurasiamarriage.Model.request.ProfilesViewedModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.Model.request.UserCountModel;
import com.chaurasiamarriage.Model.response.SliderData;
import com.chaurasiamarriage.UI.Activity.ProfileContact;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ChatBoatActivity;
import com.chaurasiamarriage.UI.Activity.LoginPage;
import com.chaurasiamarriage.UI.Activity.NavigationActivity;
import com.chaurasiamarriage.UI.Activity.NotificationsActivity;
import com.chaurasiamarriage.UI.Activity.ProfileActivity;
import com.chaurasiamarriage.UI.Activity.ProfileListActivity;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.chaurasiamarriage.Utils.Utils;
import com.google.android.gms.tasks.Task;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.UpdateAvailability;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ServerValue;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.skydoves.elasticviews.ElasticButton;
import com.skydoves.elasticviews.ElasticImageView;
import com.smarteist.autoimageslider.SliderView;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import de.hdodenhof.circleimageview.CircleImageView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {
    private CircleImageView profileImage;
    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    ImageView  partnerPreferences, message, locationGif, bell, imageZoom;
    ElasticImageView drawer;
    CardView nupur, nupur2, deepa, deepa2, sapna, sapna2;
    private SliderView sliderView;
    private ProgressBar loader;
    private TextView name, greetingText, profileView, profileVisit, accepted, joined, profileScore;
    private RecyclerView matchOfTheDay, dailyRecommendation, justJoined, profileVisitors, profilesViewed, onlineRecycler;
    private LinearLayout viewMatchofday, viewDailyrecommendation, viewJustjoined, viewProfilesviewed, viewProfilevisited;
    CircleImageView image, profileImg;
    LinearProgressIndicator progress;
    boolean verifyNotification = false;
    RelativeLayout chatView;
    String chatkey="";
    private final List<OnlineUsersList> onlineLists = new ArrayList<>();
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/");
    OnlineAdapter onlineAdapter;
    LinearLayout onlineLayout, matchofthedayLayout, locationList;
    ElasticButton notificationCount;
    LinearLayout allInterest, allAccept, shortlisted;
    private AppUpdateManager appUpdateManager;
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        drawer = view.findViewById(R.id.drawer);
        nupur = view.findViewById(R.id.nupur);
        nupur2 = view.findViewById(R.id.nupur2);
        deepa = view.findViewById(R.id.deepa);
        deepa2 = view.findViewById(R.id.deepa2);
        sapna = view.findViewById(R.id.sapna);
        sapna2 = view.findViewById(R.id.sapna2);
        partnerPreferences = view.findViewById(R.id.person);
        message = view.findViewById(R.id.message);
        sliderView = view.findViewById(R.id.slider);
        loader = view.findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        matchOfTheDay = view.findViewById(R.id.match_of_the_day);
        dailyRecommendation = view.findViewById(R.id.daily_recommendation);
        justJoined = view.findViewById(R.id.Just_joined);
        name = view.findViewById(R.id.name);
        greetingText = view.findViewById(R.id.greeting_txt);
        profileVisitors = view.findViewById(R.id.profile_visitors);
        profilesViewed = view.findViewById(R.id.profile_viewed);
        profileView = view.findViewById(R.id.prifile_view);
        profileVisit = view.findViewById(R.id.profile_visite);
        viewMatchofday = view.findViewById(R.id.view_matchofday);
        viewDailyrecommendation = view.findViewById(R.id.view_dailyrecommendation);
        viewJustjoined = view.findViewById(R.id.view_justjoined);
        viewProfilesviewed = view.findViewById(R.id.view_profileviewed);
        viewProfilevisited = view.findViewById(R.id.view_profilevisited);
        image = view.findViewById(R.id.image);
        accepted = view.findViewById(R.id.accepted);
        joined = view.findViewById(R.id.joined);
        progress = view.findViewById(R.id.progress);
        profileScore = view.findViewById(R.id.profile_score);
        profileImg = view.findViewById(R.id.profile_img);
        chatView = view.findViewById(R.id.chatView);
        onlineRecycler = view.findViewById(R.id.online_recycler);
        onlineRecycler.setHasFixedSize(true);
        onlineRecycler.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        onlineLayout = view.findViewById(R.id.online_layout);
        matchofthedayLayout = view.findViewById(R.id.matchofthedat_layout);
        locationGif = view.findViewById(R.id.gif);
        locationList = view.findViewById(R.id.location_list);
        bell = view.findViewById(R.id.bell);
        notificationCount = view.findViewById(R.id.cart_count1);
        allInterest = view.findViewById(R.id.all_interest);
        allAccept = view.findViewById(R.id.all_accept);
        shortlisted = view.findViewById(R.id.shortlist);

        Glide.with(getContext())
                .load(R.drawable.location_gif)
                .into(locationGif);


           String loc = Utils.getGPSLocation(getContext());

        onlineAdapter = new OnlineAdapter(onlineLists, getContext());
        Log.e("chat", ""+new Gson().toJson(onlineLists));
        onlineRecycler.setAdapter(onlineAdapter);


        ArrayList<SliderData> sliderDataArrayList = new ArrayList<>();
        sliderDataArrayList.add(new SliderData(R.drawable.fiftypercent));
        sliderDataArrayList.add(new SliderData(R.drawable.all));
        sliderDataArrayList.add(new SliderData(R.drawable.fiftypercent));
        sliderDataArrayList.add(new SliderData(R.drawable.all));


        MyPreferences preferences = new MyPreferences(getContext());
        name.setText(preferences.getFull_name());
        greetingText.setText(GreetingMessage());


        firebaseStatus();


        message.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ChatBoatActivity.class);
                startActivity(intent);
            }
        });

        partnerPreferences.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ((NavigationActivity) getContext()).nextFragment(R.id.nav_gallery);
            }
        });

        drawer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((NavigationActivity) getContext()).openNavigationDrawer();
            }
        });

        nupur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileActivity.class);
                startActivity(intent);
            }
        });

        viewMatchofday.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileListActivity.class);
                intent.putExtra("type","Match Of The Day");
                startActivity(intent);
            }
        });
        viewDailyrecommendation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileListActivity.class);
                intent.putExtra("type","Daily Recommendation");
                startActivity(intent);
            }
        });
        viewJustjoined.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileListActivity.class);
                intent.putExtra("type","Just Joined");
                startActivity(intent);
            }
        });
        viewProfilesviewed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileListActivity.class);
                intent.putExtra("type","Profiles Viewed");
                startActivity(intent);
            }
        });
        viewProfilevisited.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ProfileListActivity.class);
                intent.putExtra("type","Profiles Visited");
                startActivity(intent);
            }
        });

        chatView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), ChatBoatActivity.class);
                startActivity(intent);
            }
        });

        locationList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String str = Utils.getGPSLocation(getContext());
                Log.e("loc",str);
                if (!str.equals("")) {
                    Intent intent = new Intent(getContext(), ProfileListActivity.class);
                    intent.putExtra("type", "Nearby Matches");
                    startActivity(intent);
                }else{
                    Toast.makeText(getContext(), "Unable to fetch location", Toast.LENGTH_SHORT).show();
                }
            }
        });

        bell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent  = new Intent(getContext(), NotificationsActivity.class);
                startActivity(intent);
            }
        });

        image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageDialog(Constant.IMAGE_URL+preferences.getProfile_pic());
            }
        });

        allInterest.setOnClickListener(view1 -> {
            Intent intent = new Intent(getContext(), ProfileContact.class);
            intent.putExtra("type","All Interests");
            startActivity(intent);
        });

        allAccept.setOnClickListener(view1 -> {
            Intent intent = new Intent(getContext(), ProfileContact.class);
            intent.putExtra("type","All Acceptance");
            startActivity(intent);
        });

        shortlisted.setOnClickListener(view1 -> {
            Intent intent = new Intent(getContext(), ProfileContact.class);
            intent.putExtra("type","Shortlisted");
            startActivity(intent);
        });

        Log.e("Fire Token",""+ ChaurasiaMarriageApplication.getFireToken());

        appUpdateManager = AppUpdateManagerFactory.create(getContext());
        Task<AppUpdateInfo> appUpdateInfoTask = appUpdateManager.getAppUpdateInfo();
        appUpdateInfoTask.addOnSuccessListener(appUpdateInfo -> {
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                    && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE)) {
                try {
                    appUpdateManager.startUpdateFlowForResult(appUpdateInfo, AppUpdateType.FLEXIBLE, (Activity) getContext(), 1);
                } catch (IntentSender.SendIntentException e) {
                    e.printStackTrace(); //'.google.android.play:core:1.10.3'
                }
            }
        });

        Log.e("Size of RAM Before", getMemorySizeHumanized());
        freeMemory();
        deleteCache(getContext());
        Log.e("Size of RAM After", getMemorySizeHumanized());


        BannerApi();
        UserCountApi();
        FirebaseOnlineUsers();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        MatchOfTheDaysApi();
        notificationSentApi();
        MyPreferences preferences = new MyPreferences(getContext());
        Picasso.get().load(Constant.IMAGE_URL + preferences.getProfile_pic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(image);
        Picasso.get().load(Constant.IMAGE_URL + preferences.getProfile_pic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(profileImg);

    }

    public void FirebaseOnlineUsers(){
        MyPreferences preferences = new MyPreferences(getContext());

        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/users/");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                onlineLists.clear();

                for (DataSnapshot driverSnapshot: snapshot.getChildren())
                {
                    if(driverSnapshot.child("connections").hasChild("state")){
                        try {

                            String mobile= driverSnapshot.getKey().toString();
                            String id = driverSnapshot.child("id").getValue().toString();
                            String gender = driverSnapshot.child("gender").getValue().toString();
                            String profile_pic = driverSnapshot.child("profile_pic").getValue().toString();

                            if (!preferences.getGender().equals(gender)) {
                                OnlineUsersList list = new OnlineUsersList(id, gender, profile_pic, mobile);
                                onlineLists.add(list);
                                onlineAdapter.updateOnlineList(onlineLists);
                            }

                            if(onlineLists.size()==0){
                                onlineLayout.setVisibility(View.GONE);
                            }
                            Log.e("online list...", new Gson().toJson(onlineLists).toString());
                            onlineAdapter.notifyDataSetChanged();
                        }catch (Exception e){
                            Log.e("Exception", e.getLocalizedMessage());
                        }
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }


    public void firebaseStatus(){
        MyPreferences preferences = new MyPreferences(getContext());

        final FirebaseDatabase database = FirebaseDatabase.getInstance();
        final DatabaseReference myConnectionsRef = database.getReference("users/"+preferences.getMobile()+"/connections");


        // Stores the timestamp of my last disconnect (the last time I was seen online)
        final DatabaseReference lastOnlineRef = database.getReference("/users/"+preferences.getMobile()+"/connections/lastOnline");

        final DatabaseReference connectedRef = database.getReference(".info/connected");
        connectedRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                boolean connected = snapshot.getValue(Boolean.class);
                if (connected) {
                    DatabaseReference cons = myConnectionsRef.push();
                    DatabaseReference con = database.getReference("users/"+preferences.getMobile()+"/connections/state");

                    // When this device disconnects, remove it
                    con.onDisconnect().removeValue();

                    // When I disconnect, update the last time I was seen online
                    lastOnlineRef.onDisconnect().setValue(ServerValue.TIMESTAMP);

                    // Add this device to my connections list
                    // this value could contain info about the device or a timestamp too
                    con.setValue(Boolean.TRUE);
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Log.w("TAG", "Listener was cancelled at .info/connected");
            }
        });

    }


    private void UserCountApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<UserCountModel> call = serviceApi.userCount(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<UserCountModel>() {
                @Override
                public void onResponse(Call<UserCountModel> call, Response<UserCountModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            accepted.setText(response.body().getTotalAccept()+"\nAccepted");
                            joined.setText(response.body().getTotalJoin()+"\nRecently Joined");
                            int p = Integer.parseInt(response.body().getPercent());
                            profileScore.setText("Your profile score " + p+"%");
                            progress.setProgress(p);


                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());

                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<UserCountModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void BannerApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<BannerModel> call = serviceApi.banner(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<BannerModel>() {
                @Override
                public void onResponse(Call<BannerModel> call, Response<BannerModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            SliderAdapter adapter = new SliderAdapter(getActivity(), response.body().getBanner());
                            sliderView.setAutoCycleDirection(SliderView.LAYOUT_DIRECTION_LTR);
                            sliderView.setSliderAdapter(adapter);
                            sliderView.setScrollTimeInSec(3);
                            sliderView.setAutoCycle(true);
                            sliderView.startAutoCycle();

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Intent intent = new Intent(getContext(), LoginPage.class);
                            startActivity(intent);
                            ((NavigationActivity)getContext()).finish();
                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<BannerModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void MatchOfTheDaysApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<MatchOfTheDayModel> call = serviceApi.MatchOfTheDay(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<MatchOfTheDayModel>() {
                @Override
                public void onResponse(Call<MatchOfTheDayModel> call, Response<MatchOfTheDayModel> response) {
                    if (response.body() != null) {
                        DailyRecommendation();
                        if (response.body().getStatus()) {

                            if (response.body().getMatchofthedayResp().size()==0){
                                matchofthedayLayout.setVisibility(View.GONE);
                            }else{
                                matchofthedayLayout.setVisibility(View.VISIBLE);
                            }

                            ProfileListAdapter Adapter = new ProfileListAdapter(getContext(),response.body().getMatchofthedayResp(), HomeFragment.this);
                            matchOfTheDay.setHasFixedSize(true);
                            matchOfTheDay.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                            matchOfTheDay.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
//                            Intent intent = new Intent(getContext(), LoginPage.class);
//                            startActivity(intent);
//                            ((NavigationActivity)getContext()).finish();
                            matchofthedayLayout.setVisibility(View.GONE);
//                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<MatchOfTheDayModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    matchofthedayLayout.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void DailyRecommendation() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<DailyRecommendationModel> call = serviceApi.DailyRecommendation(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<DailyRecommendationModel>() {
                @Override
                public void onResponse(Call<DailyRecommendationModel> call, Response<DailyRecommendationModel> response) {
                    if (response.body() != null) {
                        JustJoined();
                        if (response.body().getStatus()) {

                            ProfileListAdapter Adapter = new ProfileListAdapter(getContext(),response.body().getDailyrecommendationResp(), HomeFragment.this);
                            dailyRecommendation.setHasFixedSize(true);
                            dailyRecommendation.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                            dailyRecommendation.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            // Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<DailyRecommendationModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    private void JustJoined() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<JustJoinedModel> call = serviceApi.JustJoined(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<JustJoinedModel>() {
                @Override
                public void onResponse(Call<JustJoinedModel> call, Response<JustJoinedModel> response) {
                    if (response.body() != null) {
                        ProfileVisitors();
                        if (response.body().getStatus()) {

                            ProfileListAdapter Adapter = new ProfileListAdapter(getContext(),response.body().getJustjoinedResp(), HomeFragment.this);
                            justJoined.setHasFixedSize(true);
                            justJoined.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                            justJoined.setAdapter(Adapter);



                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<JustJoinedModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ProfileVisitors() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileVisitorsModel> call = serviceApi.ProfileVisitors(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileVisitorsModel>() {
                @Override
                public void onResponse(Call<ProfileVisitorsModel> call, Response<ProfileVisitorsModel> response) {
                    if (response.body() != null) {
                        ProfileViewed();
                        if (response.body().getStatus()) {

                            ProfileAdapter2 Adapter = new ProfileAdapter2(getContext(),response.body().getVisitedResp(), HomeFragment.this);
                            profileVisitors.setHasFixedSize(true);
                            profileVisitors.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                            profileVisitors.setAdapter(Adapter);
                            if (response.body().getVisitedResp()==null) {
                                profileVisit.setText(response.body().getMessage());
                            }
                            loader.setVisibility(View.GONE);



                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            profileVisit.setText(response.body().getMessage());
                            Log.d("response",""+response.body());
                            // Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileVisitorsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    ProfileAdapter2 adapterViewed;
    private void ProfileViewed() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfilesViewedModel> call = serviceApi.ProfileViewed(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfilesViewedModel>() {
                @Override
                public void onResponse(Call<ProfilesViewedModel> call, Response<ProfilesViewedModel> response) {
                    if (response.body() != null) {
                        ProfileDetailsApi();
                        if (response.body().getStatus()) {

                            adapterViewed = new ProfileAdapter2(getContext(),response.body().getViewedyouResp(), HomeFragment.this);
                            profilesViewed.setHasFixedSize(true);
                            profilesViewed.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                            profilesViewed.setAdapter(adapterViewed);

                            if (response.body().getViewedyouResp()==null) {
                                profileView.setText(response.body().getMessage());
                            }


                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            profileView.setText(response.body().getMessage());
                            Log.d("response",""+response.body());
                            //Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfilesViewedModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    private void ProfileDetailsApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileDetailsModel> call = serviceApi.doProfileDetails(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileDetailsModel>() {
                @Override
                public void onResponse(Call<ProfileDetailsModel> call, Response<ProfileDetailsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            ProfileDetailsModel.ProfileResp s = response.body().getProfileResp();

                            loader.setVisibility(View.GONE);

                            MyPreferences.getInstance(getContext()).saveMembershipStatus(s.getMembership());

                            if(s.getMembership().equals("1")){
                                ((NavigationActivity) getContext()).membershipCheck();
                            }

                            databaseReference.addValueEventListener(new ValueEventListener() {
                                @Override
                                public void onDataChange(DataSnapshot dataSnapshot) {
                                    // This method is called once with the initial value and again
                                    // whenever data at this location is updated.

                                    try {
                                        if (dataSnapshot.child("users").hasChild(preferences.getMobile())) {
                                            databaseReference.child("users").child(preferences.getMobile()).child("verified").setValue(s.getVerified());
                                            databaseReference.child("users").child(preferences.getMobile()).child("membership").setValue(s.getMembership());
                                            databaseReference.child("users").child(preferences.getMobile()).child("epin").setValue(s.getEpin());
                                            databaseReference.child("users").child(preferences.getMobile()).child("name_visiblity").setValue(s.getNameVisiblity());
                                            databaseReference.child("users").child(preferences.getMobile()).child("id").setValue(s.getId());
                                            databaseReference.child("users").child(preferences.getMobile()).child("gender").setValue(s.getGender());
                                            databaseReference.child("users").child(preferences.getMobile()).child("token").setValue(s.getToken());
                                            databaseReference.child("users").child(preferences.getMobile()).child("profile_pic").setValue(Constant.IMAGE_URL+s.getProfileImg());
                                            databaseReference.child("users").child(preferences.getMobile()).child("name").setValue(s.getFullName());
                                            databaseReference.child("users").child(preferences.getMobile()).child("email").setValue(s.getEmail());
                                            //save verified to memory
                                            MemoryData.saveVerified(s.getVerified(), getContext());
                                            //save membership to memory
                                            MemoryData.saveMembership(s.getMembership(), getContext());
                                            //save epin to memory
                                            MemoryData.saveEpin(s.getEpin(), getContext());
                                            //save name_visiblity to memory
                                            MemoryData.saveNameVisiblity(s.getNameVisiblity(), getContext());

                                            // Toast.makeText(getContext(), "Success", Toast.LENGTH_SHORT).show();
                                        }
                                    }catch(Exception e){
                                        Log.e("Exception", e.getLocalizedMessage());
                                    }

                                    // Toast.makeText(getContext(), "Success", Toast.LENGTH_SHORT).show();

                                }

                                @Override
                                public void onCancelled(DatabaseError error) {
                                    // Failed to read value
                                    Log.w("TAG", "Failed to read value.", error.toException());
                                }
                            });


                            if(!verifyNotification){
                                if(response.body().getProfileResp().getVerified().equals("0")){
                                    //show popup
                                    addImageDialog();
                                }
                            }

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileDetailsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void VerifyIdApi(String id,String number, String name) {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.verifyId(preferences.getToken(), id, number, name);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
//                        ProfileDetailsApi();
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            verifyNotification = true;
                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            profileView.setText(response.body().getMessage());
                            Log.d("response",""+response.body());
                            //Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }



    String id="";
    Dialog dialog;
    public void addImageDialog() {
        dialog = new Dialog(getContext());
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.profile_verification_layout);

        final String pan_pattern = "(([A-Za-z]{5})([0-9]{4})([a-zA-Z]))";
        final String voter_pattern = "/^([a-zA-Z]){3}([0-9]){7}?$/g";
        final String passport_pattern = "^[A-PR-WYa-pr-wy][1-9]\\\\d\\\\s?\\\\d{4}[1-9]$";
        final String driving_pattern = "^[A-Z](?:\\d[- ]*){14}$";
        final String aadhar_pattern = "^\\d{4}\\s\\d{4}\\s\\d{4}$";

        RelativeLayout lay1 = dialog.findViewById(R.id.lay_1);
        RelativeLayout lay2 = dialog.findViewById(R.id.lay_2);
        ImageView close = dialog.findViewById(R.id.close);
        ImageView back = dialog.findViewById(R.id.back);
        TextView voterId = dialog.findViewById(R.id.voter_id);
        TextView panCard = dialog.findViewById(R.id.pan_card);
        TextView passport = dialog.findViewById(R.id.passport);
        TextView drivingLicense = dialog.findViewById(R.id.driving_license);
        TextView aadharCard = dialog.findViewById(R.id.aadhar_card);
        TextView text1 = dialog.findViewById(R.id.text1);
        TextView text2 = dialog.findViewById(R.id.text2);
        TextView text3 = dialog.findViewById(R.id.text3);
        ElasticButton verifyBtn = dialog.findViewById(R.id.verify);
        EditText name = dialog.findViewById(R.id.name);
        EditText idNumber = dialog.findViewById(R.id.id_number);

        lay1.setVisibility(View.VISIBLE);
        lay2.setVisibility(View.GONE);

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lay1.setVisibility(View.VISIBLE);
                lay2.setVisibility(View.GONE);
            }
        });

        voterId.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                id = "Voter Id";
                text1.setText(id+" Verification");
                text2.setText("Your name as per "+id);
                text3.setText("Your "+id+" Number");
                lay1.setVisibility(View.GONE);
                lay2.setVisibility(View.VISIBLE);
            }
        });

        panCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                id = "PAN Card";
                text1.setText(id+" Verification");
                text2.setText("Your name as per "+id);
                text3.setText("Your "+id+" Number");
                lay1.setVisibility(View.GONE);
                lay2.setVisibility(View.VISIBLE);

            }
        });

        passport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                id = "Passport";
                text1.setText(id+" Verification");
                text2.setText("Your name as per "+id);
                text3.setText("Your "+id+" Number");
                lay1.setVisibility(View.GONE);
                lay2.setVisibility(View.VISIBLE);

            }
        });

        drivingLicense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                id = "Driving License";
                text1.setText(id+" Verification");
                text2.setText("Your name as per "+id);
                text3.setText("Your "+id+" Number");
                lay1.setVisibility(View.GONE);
                lay2.setVisibility(View.VISIBLE);
            }
        });

        aadharCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                id = "Aadhaar Card";
                text1.setText(id+" Verification");
                text2.setText("Your name as per "+id);
                text3.setText("Your "+id+" Number");
                lay1.setVisibility(View.GONE);
                lay2.setVisibility(View.VISIBLE);
            }
        });

        verifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(name.getText().toString().isEmpty()){
                    Toast.makeText(getContext(),"Enter your as per id card", Toast.LENGTH_SHORT).show();
                }else{
                    if(id.equals("PAN Card")){
                        Pattern r = Pattern.compile(pan_pattern);
                        if (!regex_matcher(r, idNumber.getText().toString().trim())) {
                            Toast.makeText(getContext(),"Invalid PAN card", Toast.LENGTH_SHORT).show();
                        }else{
                            VerifyIdApi(id, idNumber.getText().toString(), name.getText().toString());
                        }
                    }else if(id.equals("Voter Id")){
                        Pattern r = Pattern.compile(voter_pattern);
                        if (!regex_matcher(r, idNumber.getText().toString().trim())) {
                            Toast.makeText(getContext(),"Invalid VoterId card", Toast.LENGTH_SHORT).show();
                        }else{
                            VerifyIdApi(id, idNumber.getText().toString(), name.getText().toString());
                        }
                    }else if(id.equals("Passport")){
                        Pattern r = Pattern.compile(passport_pattern);
                        if (!regex_matcher(r, idNumber.getText().toString().trim())) {
                            Toast.makeText(getContext(),"Invalid Passport card", Toast.LENGTH_SHORT).show();
                        }else{
                            VerifyIdApi(id, idNumber.getText().toString(), name.getText().toString());
                        }
                    }
                    else if(id.equals("Driving License")){
                        Pattern r = Pattern.compile(driving_pattern);
                        if (!regex_matcher(r, idNumber.getText().toString().trim())) {
                            Toast.makeText(getContext(),"Invalid Driving License card", Toast.LENGTH_SHORT).show();
                        }else{
                            VerifyIdApi(id, idNumber.getText().toString(), name.getText().toString());
                        }
                    }
                    else if(id.equals("Aadhaar Card")){
                        Pattern r = Pattern.compile(aadhar_pattern);
                        /*if (!regex_matcher(r, idNumber.getText().toString().trim())) {
                            Toast.makeText(getContext(),"Invalid Aadhar card", Toast.LENGTH_SHORT).show();
                        }*/
                        if(idNumber.getText().toString().length()<12){
                            Toast.makeText(getContext(),"Please enter 12 digit Aadhaar number", Toast.LENGTH_SHORT).show();
                        }else{
                            VerifyIdApi(id, idNumber.getText().toString(), name.getText().toString());
                        }
                    }
                }
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

    }


    private void notificationSentApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<NotificationModel> call = serviceApi.notification(preferences.getToken());
            call.enqueue(new Callback<NotificationModel>() {
                @Override
                public void onResponse(Call<NotificationModel> call, Response<NotificationModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            notificationCount.setText(""+response.body().getCount());
                            Log.d("response",""+response.body());
                        } else {

                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<NotificationModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


    public String GreetingMessage() {
        Date dt = new Date();
        int hours = dt.getHours();
        int min = dt.getMinutes();

        if(hours>=1 && hours<=12){
            return "Good Morning";
        }else if(hours>=12 && hours<=16){
            return "Good Afternoon";
        }else if(hours>=16 && hours<=21){
            return "Good Evening";
        }else if(hours>=21 && hours<=24){
            return "Good Night";
        }else{
            return "";
        }
    }

    private boolean regex_matcher(Pattern pattern, String string) {
        Matcher m = pattern.matcher(string);
        return m.find() && (m.group(0) != null);
    }

    public String getMemorySizeHumanized() {
        RandomAccessFile reader;
        String load;
        DecimalFormat twoDecimalForm = new DecimalFormat("#.##");
        double totRam;
        String lastValue = "";

        try {
            reader = new RandomAccessFile("/proc/meminfo", "r");
            load = reader.readLine();
            Pattern p = Pattern.compile("(\\d+)");
            Matcher m = p.matcher(load);
            String value = "";
            while (m.find()) {
                value = m.group(1);
            }

            reader.close();

            totRam = Double.parseDouble(value);

            double mb = totRam / 1024.0;
            double gb = totRam / 1048576.0;
            double tb = totRam / 1073741824.0;

            if (tb > 1) {
                lastValue = twoDecimalForm.format(tb).concat(" TB");
            } else if (gb > 1) {
                // lastValue = twoDecimalForm.format(gb).concat(" GB");
                lastValue = twoDecimalForm.format(totRam).concat(" KB");
            } else if (mb > 1) {
                // lastValue = twoDecimalForm.format(mb).concat(" MB");
                lastValue = twoDecimalForm.format(totRam).concat(" KB");
            } else {
                lastValue = twoDecimalForm.format(totRam).concat(" KB");
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return lastValue;
    }

    public void freeMemory(){
        System.runFinalization();
        Runtime.getRuntime().gc();
        System.gc();
    }

    public static void deleteCache(Context context) {
        try {
            File dir = context.getCacheDir();
            deleteDir(dir);
        } catch (Exception e) { e.printStackTrace();}
    }

    public static boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; i++) {
                boolean success = deleteDir(new File(dir, children[i]));
                if (!success) {
                    return false;
                }
                Log.d("cache","clean"+success);
            }
            return dir.delete();
        } else if(dir!= null && dir.isFile()) {
            return dir.delete();
        } else {
            return false;
        }
    }

    public void imageDialog(String img) {
        Dialog dialog = new Dialog(getContext());
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog);

        imageZoom = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);

        Glide.with(imageZoom.getRootView()).load(img).into(imageZoom);
        scaleGestureDetector = new ScaleGestureDetector(getContext(), new ScaleListener());
        imageZoom.setOnTouchListener((view, motionEvent) -> {
            scaleGestureDetector.onTouchEvent(motionEvent);
            return true;
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.CENTER);
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            mScaleFactor *= scaleGestureDetector.getScaleFactor();
            mScaleFactor = Math.max(0.1f, Math.min(mScaleFactor, 10.0f));
            imageZoom.setScaleX(mScaleFactor);
            imageZoom.setScaleY(mScaleFactor);
            return true;
        }
    }

}