package com.chaurasiamarriage.chat;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.Gravity;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.MemoryData;

import com.chaurasiamarriage.Model.request.AllowCallModel;
import com.chaurasiamarriage.Model.request.FriendStatus;
import com.chaurasiamarriage.Model.request.InterestStatusModel;
import com.chaurasiamarriage.Model.request.ProfileAccessModel;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.SendImageModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.MembershipOffers;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;

import com.chaurasiamarriage.VideoCall.VideoWebView;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.skydoves.elasticviews.ElasticButton;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Chat extends AppCompatActivity {
    CircleImageView image;
    TextView name, lastSceen;
    ImageView call, videoCall, sendBtn, contactBtn, chooseImg;
    EditText messageEt;
    String user_id = "", getMobile = "", getname = "", callee_token = "", ageS, imgS, emailS, mobileS, membershipS, video_call_msg, call_msg, epin, contact_access="";
    private String chatkey = "";
    String lastMessage = "";
    private RecyclerView chatRecyclerView;
    private final List<ChatList> chatLists = new ArrayList<>();
    ChatAdapter chatAdapter;
    private boolean loadingFirstTime = true;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/");
    private ProgressBar loader;
    String interestStatus = "", acceptStatus = "", friendStatus = "";
    LinearLayout detailsLay;
    TextView detail1, detail2, interestSendText;
    ElasticButton interestBtn;
    private Bitmap bitmapImage;
    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat2);
        getSupportActionBar().hide();
        image = findViewById(R.id.image);
        name = findViewById(R.id.name);
        lastSceen = findViewById(R.id.last_seen);
        call = findViewById(R.id.call);
        videoCall = findViewById(R.id.video_call);
        sendBtn = findViewById(R.id.sendBtn);
        messageEt = findViewById(R.id.message_et);
        chatRecyclerView = findViewById(R.id.chatting_recycler);
        chatRecyclerView.setHasFixedSize(true);
        chatRecyclerView.setLayoutManager(new LinearLayoutManager(Chat.this));
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        detailsLay = findViewById(R.id.details_lay);
        detailsLay.setVisibility(View.GONE);
        detail1 = findViewById(R.id.detail1);
        detail2 = findViewById(R.id.detail2);
        interestBtn = findViewById(R.id.send_interest_btn);
        interestSendText = findViewById(R.id.interestSentTxt);
        contactBtn = findViewById(R.id.contact);
        chooseImg = findViewById(R.id.choose_img);

        user_id = getIntent().getStringExtra("user_id");
        getMobile = getIntent().getStringExtra("mobile");

        MyPreferences preferences = new MyPreferences(getApplicationContext());

        ProfileViewed();


        chatAdapter = new ChatAdapter(chatLists, Chat.this, preferences.getMobile(), Chat.this);
        Log.e("chat", "" + new Gson().toJson(chatLists));
        chatRecyclerView.setAdapter(chatAdapter);

        try {
            databaseReference.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    // generate chat key
                    if (chatkey.isEmpty()) {
                        chatkey = "1";
                        if (snapshot.hasChild("chat")) {

                            Log.e("asdsadasd", String.valueOf(snapshot.child("chat").getChildrenCount()));

                            chatkey = String.valueOf(snapshot.child("chat").getChildrenCount() + 1);
                            //    chatLists.clear();
                            for (DataSnapshot dataSnapshot1 : snapshot.getChildren()) {
                                final String getkey = dataSnapshot1.getKey();

                                if (dataSnapshot1.hasChild("user_1") && dataSnapshot1.hasChild("user_2") && dataSnapshot1.hasChild("message")) {
                                    final String getUserOne = dataSnapshot1.child("user_1").getValue(String.class);
                                    final String getUserTwo = dataSnapshot1.child("user_2").getValue(String.class);

                                    if ((getUserOne.equals(preferences.getMobile()) && getUserTwo.equals(getMobile)) || (getUserOne.equals(preferences.getMobile()) && getUserTwo.equals(getMobile))) {
                                        for (DataSnapshot chatSnapshot : dataSnapshot1.child("message").getChildren()) {
                                            final long getMessageKey = Long.parseLong(chatSnapshot.getKey());
                                            final String msg = chatSnapshot.child("msg").getValue(String.class);
                                            final String mymobile = chatSnapshot.child("mobile").getValue(String.class);
                                            final String yourmobile = chatSnapshot.child("mobile_other").getValue(String.class);
                                            lastMessage = chatSnapshot.child("msg").getValue(String.class);

                                        }
                                    }
                                }
                            }
                        }
                    } else {

                        Log.e("LogFirstElse", "true");
                    }

                    if (snapshot.hasChild("chat")) {
                        chatLists.clear();

                        /*        if (snapshot.child("chat").hasChild("message") && snapshot.child("chat").child(chatkey).hasChild("user_1") && snapshot.child("chat").child(chatkey).hasChild("user_2")) {*/
                        for (DataSnapshot messageSnapShot : snapshot.child("chat").getChildren()) {

                            chatkey = String.valueOf(snapshot.child("chat").getChildrenCount() + 1);
//                                Log.d("Countt",""+chatkey);

                            for (DataSnapshot ds : messageSnapShot.child("message").getChildren()) {
                                try {
//                                        Log.e("DataAaGya", ds.getKey().toString());
                                    final String messageTimeStamp = ds.getKey();
                                    final String getmobile = ds.child("mobile").getValue().toString();
                                    final String getmsg = ds.child("msg").getValue(String.class);
                                    final String yourmobile = ds.child("mobile_other").getValue().toString();

//                                        Log.e("MsgData", "" + getmobile + "  " + yourmobile);


                                    Long Tstp = Long.parseLong(messageTimeStamp)/1000;
                                    Date timeD = new Date(Tstp * 1000);
                                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                                    SimpleDateFormat stf = new SimpleDateFormat("hh:mm aa");
                                    String dateF = sdf.format(timeD);
                                    String tim = stf.format(timeD);


                                    if ((preferences.getMobile().equals(getmobile) && getMobile.equals(yourmobile)) || (preferences.getMobile().equals(yourmobile) && getMobile.equals(getmobile))) {

                                        Log.e("data", "" + getmsg + " " + dateF + " time: " + tim + " " + getmobile);


                                        ChatList chatList = new ChatList("" + getmobile, getname, getmsg, dateF, tim);
                                        chatLists.add(chatList);


                                        if (loadingFirstTime || Long.parseLong(messageTimeStamp) > Long.parseLong(MemoryData.getLstMsg(Chat.this, chatkey))) {
                                            MemoryData.saveLastMsg(messageTimeStamp, chatkey, Chat.this);
                                            loadingFirstTime = false;
                                            chatAdapter.updateChatList(chatLists);
                                            chatRecyclerView.scrollToPosition(chatLists.size());
                                        }

                                    }
                                    chatAdapter.notifyDataSetChanged();
                                    chatRecyclerView.scrollToPosition(chatLists.size()-1);
                                }catch(Exception e){
                                    Log.e("Exception..",e.getLocalizedMessage());
                                }
                            }

                            Object ddd =messageSnapShot.child("message").getValue();

                        }

                    } else {

                        Log.e("LogSecopndElse", "true");
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });

        }catch (Exception ex)
        {
            Log.e("ChatRefExce",ex.getLocalizedMessage());

        }


        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/users/" + getMobile + "/connections");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                try {
                    String lastOnline = snapshot.child("lastOnline").getValue().toString();
                    Timestamp timestamp = new Timestamp(Long.parseLong(lastOnline));
                    Date date = new Date(timestamp.getTime());
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
                    SimpleDateFormat simpleTimeFormat = new SimpleDateFormat("hh:mm aa", Locale.getDefault());
                    String dateF = simpleDateFormat.format(date);
                    String tim = simpleTimeFormat.format(date);

                    if (snapshot.hasChild("state")) {
                        lastSceen.setText("Online");
                        Log.d("Online", "yes");
                    } else {
                        lastSceen.setText("last seen at " + tim + " " + dateF);
                        lastSceen.setTextColor(Color.WHITE);
                        Log.d("Online", "last seen at " + tim + " " + dateF);
                    }

                } catch (Exception e) {
                    Log.e("Exception", e.getLocalizedMessage());
                    lastSceen.setVisibility(View.GONE);
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });


        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (call_msg.equals("yes")) {

                    Calling("https://adminchaurasia.brightcodeapp.com/app/call/" + epin, "Calling", epin+" is calling you");

                }
//                else if (call_msg.equals("no")) {
//                    ShowbtmMembershipPopup();
//                }
                else {
                    ShowbtmCallPopup(call_msg);
                }

//                 Calling("https://admin.pranaybandhan.com/app/call/" + epin, "Calling", epin+" is calling you");
            }
        });

        videoCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (video_call_msg.equals("yes")) {

                    Calling("https://adminchaurasia.brightcodeapp.com/app/video_call/" + epin, "Video Calling", epin+" is video calling you");

                }
//                else if (video_call_msg.equals("no")) {
//                    ShowbtmMembershipPopup();
//                }
                else {
                    ShowbtmCallPopup(video_call_msg);
                }
//                Calling("https://demo.codezealtech.in/pranaybandhan/app/call/778");

            }
        });

        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(preferences.getMembership().equals("1")) {
                    final String getTextMessage = messageEt.getText().toString();
                    String timeStamp = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
                    final String CurrentTimeStamp = String.valueOf(System.currentTimeMillis());
                    chatkey = "" + (Integer.parseInt(chatkey) + 1);
                    Log.d("chat key", "" + chatkey);
                    MemoryData.saveLastMsg(CurrentTimeStamp, chatkey, Chat.this);

                    databaseReference.child("chat").child(chatkey).child("user_1").setValue(preferences.getMobile());
                    databaseReference.child("chat").child(chatkey).child("user_2").setValue(getMobile);
                    databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("msg").setValue(getTextMessage);
                    databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("mobile").setValue(preferences.getMobile());
                    databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("mobile_other").setValue(getMobile);
                    chatAdapter.notifyDataSetChanged();
                    //clear edit text empty
                    chatRecyclerView.scrollToPosition(chatLists.size() - 1);
                    messageEt.setText("");

                    Log.d("status", friendStatus + interestStatus + acceptStatus);
                    if (friendStatus.equals("sender")) {
                        if (interestStatus.equals("no")) {
                            SendInterest();
                        }
                    } else if (friendStatus.equals("receiver")) {
                        if (acceptStatus.equals("no") || acceptStatus.equals("")) {
                            acceptdeclineInterest("yes");
                        }
                    } else {
                        if (interestStatus.equals("no")) {
                            SendInterest();
                        }
                    }
                }else{
                    ShowbtmMembershipPopup();
                }
            }
        });

        interestBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (interestStatus.equals("no")) {
                    SendInterest();
                }
            }
        });

        contactBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("Contact access", contact_access);
//                if (contact_access.equals("no")) {
//                    //  ShowbtmMembershipPopup();
//                    ShowbtmPopup(imgS, getname, ageS, mobileS, emailS);
//                }
                 if (contact_access.equals("yes")) {
                    ShowbtmPopup(imgS, getname, ageS, mobileS, emailS);
                }else if (contact_access.equals("")){
                    ShowbtmPopup(imgS, getname, ageS, "phone number hidden", emailS);
                }
            }
        });

        chooseImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(preferences.getMembership().equals("1")) {
                    ChooseImage();
                }else{
                    ShowbtmMembershipPopup();
                }
            }
        });

    }


    private void ProfileViewed() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileDetailsModel> call = serviceApi.getSelectedProfileDetails(preferences.getToken(), user_id);
            call.enqueue(new Callback<ProfileDetailsModel>() {
                @Override
                public void onResponse(Call<ProfileDetailsModel> call, Response<ProfileDetailsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {


                            ProfileDetailsModel.ProfileResp s = response.body().getProfileResp();

                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .error(R.drawable.blank)
                                    .into(image);

                            imgS = s.getProfileImg();
                            emailS = s.getEmail();
                            membershipS = s.getMembership();

                            epin = s.getEpin();

                            if (s.getNameVisiblity().equals("1") || s.getNameVisiblity().equals("3")) {
                                String upperString = s.getFullName().substring(0, 1).toUpperCase() + s.getFullName().substring(1);
                                name.setText(upperString + "(" + s.getEpin() + ")");
                                getname = name.getText().toString();
                            } else {
                                name.setText(s.getEpin());
                                getname = name.getText().toString();
                            }

                            String aTime = s.getDob();

                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                            try {
                                Calendar cal = Calendar.getInstance();
                                cal.setTime(sdf.parse(aTime));

                                Calendar today = Calendar.getInstance();

                                int age = today.get(Calendar.YEAR) - cal.get(Calendar.YEAR);

                                if (today.get(Calendar.DAY_OF_YEAR) < cal.get(Calendar.DAY_OF_YEAR)) {
                                    age--;
                                }

                                Integer ageInt = new Integer(age);
                                ageS = ageInt.toString();

                                //Log.i("TAG", "time = " + ageS);
                                String d1 = "H-" + s.getHeightName() + ", " + ageS + " Years\n" + s.getReligionId() + ", " + s.getCasteId() + " " + s.getSubcasteId() + " " + s.getSectId() + " " + s.getJammatId() + "\n" + s.getCityName() + "\n" + s.getMotherToungeId();
                                detail1.setText(d1);
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }

                            String d2 = s.getOccupationId() + "\n" + s.getIncomeId() + "\n" + s.getHighEduId() + "\n" + s.getMartialStatusId();
                            detail2.setText(d2);
                            callee_token = s.getToken();

                            InterestStatus();
                            profileAccess();
                            friendStatus();
                            AllowCall(callee_token);


                            Log.d("response", "" + response.body());
                        } else {

                            Log.d("response", "" + response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileDetailsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();

                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    private void InterestStatus() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestStatusModel> call = serviceApi.InterestStatus(preferences.getToken(), user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestStatusModel>() {
                @Override
                public void onResponse(Call<InterestStatusModel> call, Response<InterestStatusModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);

                            interestStatus = response.body().getIsInterest();
                            acceptStatus = response.body().getIsAccept();
                            if (interestStatus.equals("no")) {
                                interestBtn.setVisibility(View.VISIBLE);
                                interestSendText.setVisibility(View.GONE);
                            } else if (interestStatus.equals("yes")) {
                                interestBtn.setVisibility(View.GONE);
                                interestSendText.setVisibility(View.VISIBLE);
                            }

                            if (response.body().getIsAccept().equals("yes")) {
                                detailsLay.setVisibility(View.GONE);
                            } else {
                                detailsLay.setVisibility(View.VISIBLE);
                            }

                            Log.d("response", "" + response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", "" + response.body());

                            // Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestStatusModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);

                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    private void SendInterest() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.sendInterest(preferences.getToken(), callee_token, "Yes");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            InterestStatus();
                            friendStatus();
                            Log.d("response", "" + response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", "" + response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    private void friendStatus() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<FriendStatus> call = serviceApi.friendStatus(preferences.getToken(), callee_token);

            call.enqueue(new Callback<FriendStatus>() {
                @Override
                public void onResponse(Call<FriendStatus> call, Response<FriendStatus> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            friendStatus = response.body().getMessage();
//                            if (response.body().getMessage().equals("sender")){
//                                sendLay.setVisibility(View.VISIBLE);
//                                receiveLay.setVisibility(View.GONE);
//                            }else if (response.body().getMessage().equals("receiver")){
//                                sendLay.setVisibility(View.GONE);
//                                receiveLay.setVisibility(View.VISIBLE);
//                            }else if (response.body().getMessage().equals("not_sent")){
//                                sendLay.setVisibility(View.VISIBLE);
//                                receiveLay.setVisibility(View.GONE);
//                            }else{}
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            Log.d("response",""+response.body());
                        } else {

                            Log.d("response",""+response.body());
                            // Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<FriendStatus> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);

                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void acceptdeclineInterest(String s) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.acceptDeclineInterest(callee_token,preferences.getToken(), s);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            InterestStatus();
                            friendStatus();
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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

    private void AllowCall(String profile_token) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<AllowCallModel> call = serviceApi.allowCall(preferences.getToken(), profile_token);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<AllowCallModel>() {
                @Override
                public void onResponse(Call<AllowCallModel> call, Response<AllowCallModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            video_call_msg = response.body().getVideoCall();
                            call_msg = response.body().getVoiceCall();

                            Log.d("response", "" + response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", "" + response.body());
                            video_call_msg = response.body().getVideoCall();
                            call_msg = response.body().getVoiceCall();
//                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<AllowCallModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);

                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    private void profileAccess() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileAccessModel> call = serviceApi.profileAccess(preferences.getToken(), user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileAccessModel>() {
                @Override
                public void onResponse(Call<ProfileAccessModel> call, Response<ProfileAccessModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            ProfileAccessModel.Access s = response.body().getAccess();
                            contact_access = s.getContact();

                            if (s.getContact().equals("yes")) {
                                mobileS = getMobile;
                            } else if (s.getContact().equals("no")) {
                                mobileS = "phone number hidden";
                            }

                            Log.d("response", "" + response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            contact_access = "no";
                            mobileS = "phone number hidden";
                            Log.d("response", "" + response.body());
                            //Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileAccessModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);

                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    BottomSheetDialog bottomContactDialog;

    private void ShowbtmPopup(String image, String name, String age, String mobile, String email) {
        bottomContactDialog = new BottomSheetDialog(Chat.this);
        bottomContactDialog.setContentView(R.layout.contact_bottom_sheet);
        bottomContactDialog.getWindow().findViewById(R.id.contantView);
        bottomContactDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        CircleImageView btmImage = bottomContactDialog.findViewById(R.id.image);
        TextView btmName = bottomContactDialog.findViewById(R.id.name);
        TextView btmAge = bottomContactDialog.findViewById(R.id.age);
        TextView btmMobile = bottomContactDialog.findViewById(R.id.mobile_no);
        TextView btmEmail = bottomContactDialog.findViewById(R.id.email);

        Picasso.get().load(Constant.IMAGE_URL + image).fit().centerCrop()
                .error(R.drawable.blank)
                .into(btmImage);

        btmName.setText(name);
        btmAge.setText(age + "yrs");
        btmMobile.setText(mobile);
        btmEmail.setText(email);

        bottomContactDialog.show();
    }

    BottomSheetDialog bottomMembershipDialog;

    private void ShowbtmMembershipPopup() {
        bottomMembershipDialog = new BottomSheetDialog(Chat.this);
        bottomMembershipDialog.setContentView(R.layout.bottom_membership_dialog);
        bottomMembershipDialog.getWindow().findViewById(R.id.contantView);
        bottomMembershipDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        ElasticButton upgradeMembership = bottomMembershipDialog.findViewById(R.id.upgrade_membership);

        upgradeMembership.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MembershipOffers.class);
                startActivity(intent);
            }
        });


        bottomMembershipDialog.show();
    }

    BottomSheetDialog bottomCallDialog;

    private void ShowbtmCallPopup(String message) {
        bottomCallDialog = new BottomSheetDialog(Chat.this);
        bottomCallDialog.setContentView(R.layout.bottom_callmsg_dialog);
        bottomCallDialog.getWindow().findViewById(R.id.contantView);
        bottomCallDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView close = bottomCallDialog.findViewById(R.id.close);
        TextView msg = bottomCallDialog.findViewById(R.id.msg);

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomCallDialog.dismiss();
            }
        });

        msg.setText(message);

        bottomCallDialog.show();
    }

    private void Calling(String url, String type, String msg) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.calling(preferences.getToken(), callee_token, type, msg, url);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);

                            Intent intent = new Intent(Chat.this, VideoWebView.class);
                            intent.putExtra("url", url);
                            Log.e("url", url);
                            startActivity(intent);

                            Log.d("response", "" + response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", "" + response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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
        } catch (Exception e) {
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void callBackPressed(View view) {
        onBackPressed();
    }

    private void ChooseImage() {
        ImagePicker.Companion.with(Chat.this)

                .saveDir(new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "" + getResources().getString(R.string.app_name)))
                .crop()                    //Crop image(Optional), Check Customization for more option
                .compress(300)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(400, 550)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {
            Uri returnUri = data.getData();
            File file = new File(getRealPathFromUri(returnUri));


            if (file != null) {
                MyPreferences preferences = new MyPreferences(Chat.this);

                uploadFile(returnUri, preferences.getToken());
            }

            try {
                bitmapImage = MediaStore.Images.Media.getBitmap(getApplicationContext().getContentResolver(), returnUri);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void uploadFile(Uri fileUri, String desc) {

        //creating a file
        File filePARCEL = new File(getRealPathFromUri(fileUri));

        MultipartBody.Part propertyStartRideImage = null;

        if (filePARCEL != null) {

            RequestBody propertyImage = RequestBody.create(MediaType.parse("image/*"), filePARCEL.getAbsoluteFile());
            propertyStartRideImage = MultipartBody.Part.createFormData("img",
                    filePARCEL.getName(),
                    propertyImage);
        } else {
            RequestBody attachmentEmpty = RequestBody.create(MediaType.parse("text/plain"), "");
            propertyStartRideImage = MultipartBody.Part.createFormData("img", "", attachmentEmpty);
        }

        MyPreferences preferences = new MyPreferences(getApplicationContext());
        ServiceApi api = ApiClient.getClient().create(ServiceApi.class);
        Call<SendImageModel> call = api.sendImage(RequestBody.create(MediaType.parse("multipart/form-data"), desc), propertyStartRideImage);
        loader.setVisibility(View.VISIBLE);

        call.enqueue(new Callback<SendImageModel>() {
            @Override
            public void onResponse(Call<SendImageModel> call, Response<SendImageModel> response) {
                if (response.body() != null) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);

                        final String getTxtMessage = "img:" + response.body().getImage();
                        final String CurrentTimeStamp = String.valueOf(System.currentTimeMillis());
                        chatkey = "" + (Integer.parseInt(chatkey) + 1);
                        Log.e("chat key", "" + chatkey);
                        MemoryData.saveLastMsg(CurrentTimeStamp, chatkey, Chat.this);

                        databaseReference.child("chat").child(chatkey).child("user_1").setValue(preferences.getMobile());
                        databaseReference.child("chat").child(chatkey).child("user_2").setValue(getMobile);
                        databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("msg").setValue(getTxtMessage);
                        databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("mobile").setValue(preferences.getMobile());
                        databaseReference.child("chat").child(chatkey).child("message").child(CurrentTimeStamp).child("mobile_other").setValue(getMobile);
                        chatAdapter.notifyDataSetChanged();
                        //clear edit text empty
                        chatRecyclerView.scrollToPosition(chatLists.size());
                        messageEt.setText("");

                        Log.d("status", friendStatus + interestStatus + acceptStatus);
                        if (friendStatus.equals("sender")) {
                            if (interestStatus.equals("no")) {
                                SendInterest();
                            }
                        } else if (friendStatus.equals("receiver")) {
                            if (acceptStatus.equals("no") || acceptStatus.equals("")) {
                                acceptdeclineInterest("yes");
                            }
                        } else {
                            if (interestStatus.equals("no")) {
                                SendInterest();
                            }
                        }


                    } else {
                        loader.setVisibility(View.GONE);

                    }
                }
            }

            @Override
            public void onFailure(Call<SendImageModel> call, Throwable t) {
                loader.setVisibility(View.GONE);
                call.cancel();
            }
        });

    }

    public String getRealPathFromUri(final Uri uri) { // function for file path from uri,
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT && DocumentsContract.isDocumentUri(getApplicationContext(), uri)) {
            // ExternalStorageProvider
            if (isExternalStorageDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            }
            // DownloadsProvider
            else if (isDownloadsDocument(uri)) {

                final String id = DocumentsContract.getDocumentId(uri);
                final Uri contentUri = ContentUris.withAppendedId(
                        Uri.parse("content://downloads/public_downloads"), Long.valueOf(id));

                return getDataColumn(getApplicationContext(), contentUri, null, null);
            }
            // MediaProvider
            else if (isMediaDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                Uri contentUri = null;
                if ("image".equals(type)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(type)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(type)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }

                final String selection = "_id=?";
                final String[] selectionArgs = new String[]{
                        split[1]
                };

                return getDataColumn(getApplicationContext(), contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {

            // Return the remote address
            if (isGooglePhotosUri(uri))
                return uri.getLastPathSegment();

            return getDataColumn(getApplicationContext(), uri, null, null);
        }
        // File
        else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }

        return null;
    }


    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is ExternalStorageProvider.
     */
    private static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is DownloadsProvider.
     */
    private static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is MediaProvider.
     */
    private static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Photos.
     */
    private static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Drive.
     */
    private static boolean isGoogleDriveUri(Uri uri) {
        return "com.google.android.apps.docs.storage".equals(uri.getAuthority()) ||
                "com.google.android.apps.docs.storage.legacy".equals(uri.getAuthority());
    }

    private static boolean isWhatsAppUri(Uri uri) {
        return "com.whatsapp.provider.media".equals(uri.getAuthority());
    }


    /**
     * Get the value of the data column for this Uri. This is useful for
     * MediaStore Uris, and other file-based ContentProviders.
     *
     * @param context       The context.
     * @param uri           The Uri to query.
     * @param selection     (Optional) Filter used in the query.
     * @param selectionArgs (Optional) Selection arguments used in the query.
     * @return The value of the _data column, which is typically a file path.
     */
    private static String getDataColumn(Context context, Uri uri, String selection,
                                        String[] selectionArgs) {

        Cursor cursor = null;
        final String column = "_data";
        final String[] projection = {
                column
        };

        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs,
                    null);
            if (cursor != null && cursor.moveToFirst()) {
                final int index = cursor.getColumnIndexOrThrow(column);
                String value = cursor.getString(index);
                if (value.startsWith("content://") || !value.startsWith("/") && !value.startsWith("file://")) {
                    return null;
                }

                return value;
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return null;
    }
    ImageView imaged;
    public void imageDialog(String img) {
        Dialog dialog = new Dialog(Chat.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog);

        imaged = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);

        Glide.with(imaged.getRootView()).load(img).into(imaged);
        scaleGestureDetector = new ScaleGestureDetector(getApplicationContext(), new ScaleListener());
        imaged.setOnTouchListener((view, motionEvent) -> {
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
            imaged.setScaleX(mScaleFactor);
            imaged.setScaleY(mScaleFactor);
            return true;
        }
    }


}