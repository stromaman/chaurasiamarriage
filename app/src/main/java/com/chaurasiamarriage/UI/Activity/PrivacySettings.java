package com.chaurasiamarriage.UI.Activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.UpdateTimingAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.CallTimingModel;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.skydoves.elasticviews.ElasticButton;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PrivacySettings extends AppCompatActivity {
    ProgressBar loader;
    TextView mobile, contactVis1, contactVis2, contactVis3, profileVis1, profileVis2, profileVis3, vCallall, vCallone, vidCallall, vidCallone, tcallFrom, tcallTo, tvcallFrom, tvcallTo;
    String contact="", profile="", call_="", video="",time1="", time2="",time3="",time4="";
    String[] time = {"12:00 AM","01:00 AM","02:00 AM","03:00 AM","04:00 AM","05:00 AM","06:00 AM","07:00 AM","08:00 AM","09:00 AM","10:00 AM","11:00 AM","12:00 PM","01:00 PM","02:00 AM","03:00 PM","04:00 PM","05:00 PM","06:00 PM","07:00 PM","0800 PM","09:00 PM","10:00 PM","11:00 PM"};
    ElasticButton saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_settings);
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
        mobile = findViewById(R.id.mobile);
        contactVis1 = findViewById(R.id.contact_visiblity1);
        contactVis2 = findViewById(R.id.contact_visiblity2);
        contactVis3 = findViewById(R.id.contact_visiblity3);
        profileVis1 = findViewById(R.id.profile_visiblity1);
        profileVis2 = findViewById(R.id.profile_visiblity2);
        profileVis3 = findViewById(R.id.profile_visiblity3);
        vCallall = findViewById(R.id.vcall_all);
        vCallone = findViewById(R.id.vcall_one);
        vidCallall = findViewById(R.id.vidcall_all);
        vidCallone = findViewById(R.id.vidcall_one);
        tcallFrom = findViewById(R.id.call_from);
        tcallTo = findViewById(R.id.call_to);
        tvcallFrom = findViewById(R.id.vid_from);
        tvcallTo = findViewById(R.id.vid_to);
        saveBtn = findViewById(R.id.saveBtn);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                PrivacySettings.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        contactVis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVis1.setBackgroundResource(R.drawable.card_round_selected);
                contactVis2.setBackgroundResource(R.drawable.card_round);
                contactVis3.setBackgroundResource(R.drawable.card_round);
                contact = "1";
            }
        });
        contactVis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVis1.setBackgroundResource(R.drawable.card_round);
                contactVis2.setBackgroundResource(R.drawable.card_round_selected);
                contactVis3.setBackgroundResource(R.drawable.card_round);
                contact = "2";
            }
        });
        contactVis3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVis1.setBackgroundResource(R.drawable.card_round);
                contactVis2.setBackgroundResource(R.drawable.card_round);
                contactVis3.setBackgroundResource(R.drawable.card_round_selected);
                contact = "3";
            }
        });

        profileVis1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                profileVis1.setBackgroundResource(R.drawable.card_round_selected);
                profileVis2.setBackgroundResource(R.drawable.card_round);
                profileVis3.setBackgroundResource(R.drawable.card_round);
                profile = "1";
            }
        });

        profileVis2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                profileVis1.setBackgroundResource(R.drawable.card_round);
                profileVis2.setBackgroundResource(R.drawable.card_round_selected);
                profileVis3.setBackgroundResource(R.drawable.card_round);
                profile = "2";
            }
        });

        profileVis3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                profileVis1.setBackgroundResource(R.drawable.card_round);
                profileVis2.setBackgroundResource(R.drawable.card_round);
                profileVis3.setBackgroundResource(R.drawable.card_round_selected);
                profile = "3";
            }
        });

        vCallone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                vCallone.setBackgroundResource(R.drawable.card_round_selected);
                vCallall.setBackgroundResource(R.drawable.card_round);
                call_ = "one";
            }
        });

        vCallall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                vCallone.setBackgroundResource(R.drawable.card_round);
                vCallall.setBackgroundResource(R.drawable.card_round_selected);
                call_ = "all";
            }
        });

        vidCallone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                vidCallone.setBackgroundResource(R.drawable.card_round_selected);
                vidCallall.setBackgroundResource(R.drawable.card_round);
                video = "one";
            }
        });

        vidCallall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                vidCallone.setBackgroundResource(R.drawable.card_round);
                vidCallall.setBackgroundResource(R.drawable.card_round_selected);
                video = "all";
            }
        });

        tcallFrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        tcallFrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("call From");
            }
        });
        tcallTo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("call To");
            }
        });
        tvcallFrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("Video call from");
            }
        });
        tvcallTo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("Video call To");
            }
        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SaveSettingApi();
            }
        });

        ProfileDetailsApi();
    }

    BottomSheetDialog bottomTimingDialog;
    private void ShowTimingPopup(String auth) {
        bottomTimingDialog = new BottomSheetDialog(PrivacySettings.this);
        bottomTimingDialog.setContentView(R.layout.state_list_ddl);
        bottomTimingDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomTimingDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomTimingDialog.findViewById(R.id.header);
        mTxtHeaderText.setText(auth);

        RecyclerView rv = bottomTimingDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            UpdateTimingAdapter adapter = new UpdateTimingAdapter(getApplicationContext(), time, PrivacySettings.this, auth);
            rv.setAdapter(adapter);

        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomTimingDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomTimingDialog.show();
    }


    private void ProfileDetailsApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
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

                            mobile.setText("Mobile No- "+s.getMobile());
                            contact = s.getContactVisiblity();
                            if (contact.equals("1")){
                                contactVis1.setBackgroundResource(R.drawable.card_round_selected);
                                contactVis2.setBackgroundResource(R.drawable.card_round);
                                contactVis3.setBackgroundResource(R.drawable.card_round);
                            }else if (contact.equals("2")||contact.equals("0")){
                                contactVis1.setBackgroundResource(R.drawable.card_round);
                                contactVis2.setBackgroundResource(R.drawable.card_round_selected);
                                contactVis3.setBackgroundResource(R.drawable.card_round);
                            }else if (contact.equals("3")){
                                contactVis1.setBackgroundResource(R.drawable.card_round);
                                contactVis2.setBackgroundResource(R.drawable.card_round);
                                contactVis3.setBackgroundResource(R.drawable.card_round_selected);
                            }else{
                                contactVis1.setBackgroundResource(R.drawable.card_round);
                                contactVis2.setBackgroundResource(R.drawable.card_round);
                                contactVis3.setBackgroundResource(R.drawable.card_round);
                            }


                            profile = s.getNameVisiblity();
                            if (profile.equals("1")){
                                profileVis1.setBackgroundResource(R.drawable.card_round_selected);
                                profileVis2.setBackgroundResource(R.drawable.card_round);
                                profileVis3.setBackgroundResource(R.drawable.card_round);
                            }else if (profile.equals("2")){
                                profileVis1.setBackgroundResource(R.drawable.card_round);
                                profileVis2.setBackgroundResource(R.drawable.card_round_selected);
                                profileVis3.setBackgroundResource(R.drawable.card_round);
                            }else if (profile.equals("3")){
                                profileVis1.setBackgroundResource(R.drawable.card_round);
                                profileVis2.setBackgroundResource(R.drawable.card_round);
                                profileVis3.setBackgroundResource(R.drawable.card_round_selected);
                            }else{
                                profileVis1.setBackgroundResource(R.drawable.card_round);
                                profileVis2.setBackgroundResource(R.drawable.card_round);
                                profileVis3.setBackgroundResource(R.drawable.card_round);
                            }

                            if (s.getVcallAll().equals("1")){
                                vCallall.setBackgroundResource(R.drawable.card_round_selected);
                                vCallone.setBackgroundResource(R.drawable.card_round);
                                call_ = "all";
                            }else{
                                vCallall.setBackgroundResource(R.drawable.card_round);
                                vCallone.setBackgroundResource(R.drawable.card_round_selected);
                                call_ = "one";
                            }

                            if (s.getVidcallAll().equals("1")){
                                vidCallall.setBackgroundResource(R.drawable.card_round_selected);
                                vidCallone.setBackgroundResource(R.drawable.card_round);
                                video = "all";
                            }else{
                                vidCallall.setBackgroundResource(R.drawable.card_round);
                                vidCallone.setBackgroundResource(R.drawable.card_round_selected);
                                video = "one";
                            }

                            tcallFrom.setText("From- "+s.getVtimefrom());
                            time1 = s.getVtimefrom();
                            tcallTo.setText("To- "+s.getVtimeto());
                            time2 = s.getVtimeto();
                            tvcallFrom.setText("From- "+s.getVidtimeFrom());
                            time3 = s.getVidtimeFrom();
                            tvcallTo.setText("To- "+s.getVidtimeTo());
                            time4 = s.getVidtimeTo();



                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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

    private void SaveSettingApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.privacySetting(preferences.getToken(), contact, profile, call_, video);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        SaveTimingApi();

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

    private void SaveTimingApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<CallTimingModel> call = serviceApi.doCallTimingUpdate(preferences.getToken(),time1, time2, time3, time4);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<CallTimingModel>() {
                @Override
                public void onResponse(Call<CallTimingModel> call, Response<CallTimingModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        // Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        finish();

                    } else {
                        loader.setVisibility(View.GONE);

                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<CallTimingModel> call, Throwable t) {
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }




    public void OnCall1Click(String id, String name) {

        SimpleDateFormat date12Format = new SimpleDateFormat("hh:mm a");

        SimpleDateFormat date24Format = new SimpleDateFormat("HH:mm");

        try {
            Log.d("time",""+date24Format.format(date12Format.parse(name)));
            time1 = date24Format.format(date12Format.parse(name));
            //System.out.println(date24Format.format(date12Format.parse(name)));
        } catch (ParseException e) {
            e.printStackTrace();
        }

        tcallFrom.setText(time1);
        bottomTimingDialog.dismiss();
    }

    public void OnCall2Click(String id, String name) {
        SimpleDateFormat date12Format = new SimpleDateFormat("hh:mm a");

        SimpleDateFormat date24Format = new SimpleDateFormat("HH:mm");

        try {
            Log.d("time",""+date24Format.format(date12Format.parse(name)));
            time2 = date24Format.format(date12Format.parse(name));
            //System.out.println(date24Format.format(date12Format.parse(name)));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        tcallTo.setText(time2);
        bottomTimingDialog.dismiss();
    }

    public void OnVid1Click(String id, String name) {
        SimpleDateFormat date12Format = new SimpleDateFormat("hh:mm a");

        SimpleDateFormat date24Format = new SimpleDateFormat("HH:mm");

        try {
            Log.d("time",""+date24Format.format(date12Format.parse(name)));
            time3 = date24Format.format(date12Format.parse(name));
            //System.out.println(date24Format.format(date12Format.parse(name)));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        tvcallFrom.setText(time3);
        bottomTimingDialog.dismiss();
    }

    public void OnVid2Click(String id, String name) {
        SimpleDateFormat date12Format = new SimpleDateFormat("hh:mm a");

        SimpleDateFormat date24Format = new SimpleDateFormat("HH:mm");

        try {
            Log.d("time",""+date24Format.format(date12Format.parse(name)));
            time4 = date24Format.format(date12Format.parse(name));
            //System.out.println(date24Format.format(date12Format.parse(name)));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        tvcallTo.setText(time4);
        bottomTimingDialog.dismiss();
    }

    public void callBackPressed(View view){
        onBackPressed();
    }
}