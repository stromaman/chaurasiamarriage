package com.chaurasiamarriage.UI.Activity;


import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.chaurasiamarriage.Adapter.SimilarProfileAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.FriendStatus;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.Model.request.InterestStatusModel;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.SearchByIdModel;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.Model.request.SimilarInterestModel;
import com.chaurasiamarriage.Model.response.LifeStyleResponse;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.chaurasiamarriage.chat.Chat;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import com.skydoves.elasticviews.ElasticButton;
import com.squareup.picasso.Picasso;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import de.hdodenhof.circleimageview.CircleImageView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {
    TextView mTxtSendRequest, shortlist, mTxtCancelRequest, mTxtAccept, mTxtDecline, text, lastSeen, upgradeMembership;
    LinearLayout sendInterestLay, CancelInterestLay, acceptLay, declineLay;
    LinearLayout sendLay, receiveLay;
    private ProgressBar loader;
    String strname = "", tokenreceiver="";
    String user_id="", type="", word = "", action = "", getMobile;
    CircleImageView circleImage;
    ImageView profileImage, imageZoom;
    RelativeLayout profileLay, notFoundLay, emptyLay;
    /*  TextView name1, name2, name3, nameKey, height, detail1, detail2, aboutMe, fatherOccupation, motherOccupation, brotherMarried, sisterMarried, familyBasedin, education, employedIn, occupation, earning, dob, livingin, maritalStatus, familyBackground, kundli, managedBy;*/

    TextView name1, name2, name3, nameKey, height, detail1, detail2, aboutMe, familyBackground, familyIncome, fatherOccupation, motherOccupation, brotherSister, gotra, livingin, familyBasedin, education, employedIn, occupation, earning, dob, kundli, maritalStatus, managedBy;
    TextView habbits, assets, bloodGroup, interests, hobbies, languageknown;
    LinearLayout lifestyle;
    LinearLayout familyLay;
    Drawable star;
    int tintColor;
    ImageView moreOption, bell;
    RecyclerView similarRecycler;
    ElasticButton photoRequest;
    ImageView verifiedImage;
    ElasticButton chatbtn;
    LinearLayout chatLay1,chatLay2;
    RelativeLayout gallery;
    TextView galleryCount;

    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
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
        mTxtSendRequest = findViewById(R.id.txtSendRequest);
        shortlist = findViewById(R.id.shortlist);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        circleImage = findViewById(R.id.profile_image2);
        profileImage = findViewById(R.id.profile_image1);
        name1 = findViewById(R.id.name1);
        name2 = findViewById(R.id.name2);
        name3 = findViewById(R.id.name3);
        nameKey = findViewById(R.id.name_key);
        height = findViewById(R.id.height);
        detail1 = findViewById(R.id.detail1);
        detail2 = findViewById(R.id.detail2);
        aboutMe = findViewById(R.id.about_me);
        fatherOccupation = findViewById(R.id.father_occupation);
        motherOccupation = findViewById(R.id.mother_occupation);
        lastSeen = findViewById(R.id.last_seen);
        familyLay = findViewById(R.id.family_lay);
        bell = findViewById(R.id.bell);
        gallery = findViewById(R.id.gallery);
        gallery.setVisibility(View.GONE);
        galleryCount = findViewById(R.id.gallery_count);
        lifestyle = findViewById(R.id.lifestyle);
        lifestyle.setVisibility(View.GONE);
        habbits = findViewById(R.id.habbits);
        assets = findViewById(R.id.assets);
        bloodGroup = findViewById(R.id.blood_group);
        interests = findViewById(R.id.interests);
        hobbies = findViewById(R.id.hobbies);
        languageknown = findViewById(R.id.languages_known);

        brotherSister = findViewById(R.id.brother_sister);
        gotra = findViewById(R.id.gothra);
        familyIncome = findViewById(R.id.family_income);
        familyBasedin = findViewById(R.id.family_basedin);
        education = findViewById(R.id.degree1);
        employedIn = findViewById(R.id.employed_in);
        occupation = findViewById(R.id.occupation);
        earning = findViewById(R.id.earning);
        dob = findViewById(R.id.dob);
        livingin = findViewById(R.id.living_in);
        maritalStatus = findViewById(R.id.marital_status);
        familyBackground = findViewById(R.id.family_background);
        kundli = findViewById(R.id.kundli);
        managedBy = findViewById(R.id.managed_by);
        profileLay = findViewById(R.id.profile_lay);
        profileLay.setVisibility(View.GONE);
        notFoundLay = findViewById(R.id.notfound_lay);
        notFoundLay.setVisibility(View.GONE);
        emptyLay = findViewById(R.id.empty_lay);
        emptyLay.setVisibility(View.VISIBLE);
        sendInterestLay = findViewById(R.id.send_interest_lay);
        CancelInterestLay = findViewById(R.id.cancel_interest_lay);
        mTxtCancelRequest = findViewById(R.id.txtCancelRequest);
        sendLay = findViewById(R.id.send_lay);
        receiveLay = findViewById(R.id.receive_lay);
        mTxtAccept = findViewById(R.id.txtAcceptRequest);
        mTxtDecline = findViewById(R.id.txtDeclineRequest);
        acceptLay = findViewById(R.id.accept_lay);
        declineLay = findViewById(R.id.decline_lay);
        moreOption = findViewById(R.id.more_option);
        similarRecycler = findViewById(R.id.similar_recycler);
        text = findViewById(R.id.text);
        photoRequest = findViewById(R.id.photo_request);
        photoRequest.setVisibility(View.GONE);
        verifiedImage = findViewById(R.id.verified_img);
        chatbtn = findViewById(R.id.chatbtn);
        chatLay1= findViewById(R.id.chat_lay);
        chatLay2 = findViewById(R.id.chat_lay2);
        upgradeMembership = findViewById(R.id.upgrade_membership);

        star = getApplicationContext().getResources().getDrawable( R.drawable.ic_baseline_star_24 );
        tintColor = ContextCompat.getColor(getApplicationContext(), R.color.yellow);
        user_id = getIntent().getStringExtra("user_id");
        type = getIntent().getStringExtra("type");
        word = getIntent().getStringExtra("word");
        action = getIntent().getStringExtra("action");

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ProfileActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        if(type.equals("search")){
            sendLay.setVisibility(View.VISIBLE);
            receiveLay.setVisibility(View.GONE);
            ProfileSearch();
        }else if(type.equals("id")){
            ProfileViewed();
            GalleryApi(user_id);
            if (action.equals("Interest Sent")){
                sendLay.setVisibility(View.VISIBLE);
                receiveLay.setVisibility(View.GONE);
            }else if (action.equals("Interest Received")){
                sendLay.setVisibility(View.GONE);
                receiveLay.setVisibility(View.VISIBLE);
            }else if (action.equals("All Acceptance")){
                sendLay.setVisibility(View.GONE);
                receiveLay.setVisibility(View.VISIBLE);
            }else if (action.equals("Declined requests")){
                sendLay.setVisibility(View.VISIBLE);
                receiveLay.setVisibility(View.GONE);
            }
            else if (action.equals("Blocked/Ignored")){
                sendLay.setVisibility(View.GONE);
                receiveLay.setVisibility(View.GONE);
            }
            else if (action.equals("Shortlisted")){
                sendLay.setVisibility(View.VISIBLE);
                receiveLay.setVisibility(View.GONE);
            }
            else if (action.equals("All Interests")){
                sendLay.setVisibility(View.VISIBLE);
                receiveLay.setVisibility(View.GONE);
            }else{
                sendLay.setVisibility(View.VISIBLE);
                receiveLay.setVisibility(View.GONE);
            }

        }else{}



        mTxtSendRequest.setOnClickListener(view -> {
            SendInterest();
        });

        mTxtCancelRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                declineInterest();
            }
        });
        mTxtAccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acceptdeclineInterest("yes");
            }
        });
        mTxtDecline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                acceptdeclineInterest("no");
            }
        });
        shortlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (shortlist.getText().toString().equals("Shortlist")) {
                    ShortlistApi();
                }else if (shortlist.getText().toString().equals("ShortListed")){

                }

            }
        });

        moreOption.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.Q)
            @Override
            public void onClick(View view) {
                moreoption();
            }
        });

        photoRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PhotoRequestApi();
            }
        });

        upgradeMembership.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProfileActivity.this, MembershipOffers.class);
                startActivity(intent);
            }
        });

        bell.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent  = new Intent(getApplicationContext(), NotificationsActivity.class);
                startActivity(intent);
            }
        });


        gallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent  = new Intent(getApplicationContext(), ShowGalleryActivity.class);
                intent.putExtra("user_id", user_id);
                startActivity(intent);
            }
        });




    }

    public void imageDialog(String img) {
        Dialog dialog = new Dialog(ProfileActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog);

        imageZoom = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);

        Glide.with(imageZoom.getRootView()).load(img).into(imageZoom);
        scaleGestureDetector = new ScaleGestureDetector(ProfileActivity.this, new ScaleListener());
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


    public void getLastSeen(String getMobile){
      //  DatabaseReference ref = FirebaseDatabase.getInstance().getReferenceFromUrl("https://pranay-bandhan-default-rtdb.firebaseio.com/users/"+getMobile+"/connections");

//        ref.addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                try{
//                    String lastOnline = snapshot.child("lastOnline").getValue().toString();
//                    Timestamp timestamp = new Timestamp(Long.parseLong(lastOnline));
//                    Date date = new Date(timestamp.getTime());
//                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
//                    SimpleDateFormat simpleTimeFormat = new SimpleDateFormat("hh:mm aa", Locale.getDefault());
//                    String dateF = simpleDateFormat.format(date);
//                    String tim = simpleTimeFormat.format(date);
//
//                    if (snapshot.hasChild("state")) {
//                        lastSeen.setText("Online");
//                        Log.d("Online","yes");
//                    }else{
//                        lastSeen.setText("last seen at " + tim + " " + dateF);
//                        // lastSeen.setTextColor(Color.BLACK);
//                        Log.d("Online","last seen at " + tim + " " + dateF);
//                    }
//
//                }catch (Exception e){
//                    Log.e("Exception", e.getLocalizedMessage());
//                    lastSeen.setVisibility(View.GONE);
//                }
//
//            }
//
//            @Override
//            public void onCancelled(@NonNull DatabaseError error) {
//
//            }
//        });
    }

    public  void  ShowPopup()
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater layoutInflater = getLayoutInflater();
        View customView = layoutInflater.inflate(R.layout.send_intrest_layout, null, false);
        builder.setView(customView);

        TextView name = customView.findViewById(R.id.name);
        TextView interestMsg = customView.findViewById(R.id.interest_msg);
        TextView message = customView.findViewById(R.id.message);
        ElasticButton close = customView.findViewById(R.id.close);

        name.setText(strname);
        interestMsg.setText("Interest has been sent to "+ strname);
        message.setText("write a message to " + strname+ "\n along with your interest");
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });


        builder.create();
        builder.show();
    }

    public  void  ShortlistPopup()
    {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater layoutInflater = getLayoutInflater();
        View customView = layoutInflater.inflate(R.layout.shortlist_profile_layout, null);
        builder.setView(customView);

        TextView name = customView.findViewById(R.id.name);
        TextView interestMsg = customView.findViewById(R.id.shortlist_txt);
        TextView message = customView.findViewById(R.id.msg);

        name.setText(strname);
        interestMsg.setText(strname+"\nHas been shortlisted ");
        message.setText("write a message to "+strname+" along with your interest ");

        builder.create();
        builder.show();
    }

    private void ProfileViewed() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileDetailsModel> call = serviceApi.getSelectedProfileDetails(preferences.getToken(), user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileDetailsModel>() {
                @Override
                public void onResponse(Call<ProfileDetailsModel> call, Response<ProfileDetailsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            profileLay.setVisibility(View.VISIBLE);
                            emptyLay.setVisibility(View.GONE);
                            notFoundLay.setVisibility(View.GONE);


                            ProfileDetailsModel.ProfileResp s = response.body().getProfileResp();

                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .error(R.drawable.blank)
                                    .into(circleImage);

                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .error(R.drawable.blank)
                                    .into(profileImage);

                            if (s.getProfileImg() == null || s.getProfileImg().equals("/assets/app_img/blank.png") || s.getProfileImg().equals("\\/assets\\/app_img\\/blank.png") || s.getProfileImg().equals("/assets/app_img/womanblank.jpg") || s.getProfileImg().equals("\\/assets\\/app_img\\/womanblank.jpg")) {

                            }else{
                                profileImage.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        imageDialog(Constant.IMAGE_URL+s.getProfileImg());
                                    }
                                });

                                circleImage.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        imageDialog(Constant.IMAGE_URL+s.getProfileImg());
                                    }
                                });
                            }

                            try {

                                if (s.getProfileImg() == null || s.getProfileImg().equals("/assets/app_img/blank.png") || s.getProfileImg().equals("\\/assets\\/app_img\\/blank.png") || s.getProfileImg().equals("/assets/app_img/womanblank.jpg") || s.getProfileImg().equals("\\/assets\\/app_img\\/womanblank.jpg")) {
                                    photoRequest.setVisibility(View.VISIBLE);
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
                                    String ageS = ageInt.toString();

                                    //Log.i("TAG", "time = " + ageS);
                                    String d1 = "H-" + s.getHeightName() + ", " + ageS + " Years\n" + s.getReligionId() + ", " + s.getCasteId() + " " + s.getSubcasteId() + " " + s.getSectId() + " " + s.getJammatId() + "\n" + s.getCityName() + "\n" + s.getMotherToungeId();
                                    detail1.setText(d1);
                                } catch (ParseException e) {
                                    e.printStackTrace();
                                }

                                if (s.getNameVisiblity().equals("1") || s.getNameVisiblity().equals("3")) {
                                    name1.setText(s.getFullName());
                                    name2.setText(s.getFullName());
                                    name3.setText(s.getFullName());
                                    nameKey.setText(s.getEpin());
                                    strname = s.getFullName() + "(" + s.getEpin() + ")";
                                } else {
                                    name1.setText(s.getEpin());
                                    name2.setText(s.getEpin());
                                    name3.setText(s.getEpin());
                                    nameKey.setText(s.getEpin());
                                    nameKey.setVisibility(View.GONE);
                                    strname = s.getEpin();

                                    if(s.getEpin()==null||s.getEpin().equals("")){
                                        name1.setText(s.getFullName());
                                        name2.setText(s.getFullName());
                                        name3.setText(s.getFullName());
                                    }
                                }




                                height.setText(s.getHeightName());
                                String d2 = s.getOccupationId() + "\n" + s.getIncomeId() + "\n" + s.getHighEduId() + "\n" + s.getMartialStatusId();
                                detail2.setText(d2);
                                aboutMe.setText(s.getAbout());

                                if (s.getFamilyStatus() == null) {
                                    familyLay.setVisibility(View.GONE);
                                }

                                String family = s.getFamilyStatus() + "," + s.getFamilyType() + "," + s.getFamilyValue();
                                familyBackground.setText(family.replace("null", ""));

                                familyIncome.setText(s.getFamilyIncome());
                                fatherOccupation.setText(s.getFatherOccupation());
                                motherOccupation.setText(s.getMotherOccupation());
                                gotra.setText(s.getGotra());

                                String siblings = "";

                                livingin.setText(s.getCityName());


                                if (s.getTotalBrother() == null) {
                                    siblings = siblings + "No Brothers" + "\n";
                                } else {
                                    siblings = siblings + s.getTotalBrother() + " Brother of which married " + s.getBrotherMarried() + "\n";
                                }

                                if (s.getTotalSister() == null) {
                                    siblings = siblings + "No Sisters";
                                } else {
                                    siblings = siblings + s.getTotalSister() + " Sister of which married " + s.getSisterMarried();
                                }

                                brotherSister.setText(siblings);

                                familyBasedin.setText(s.getFdCity() + ", " + s.getFdState() + ", " + s.getFdCountry());


                                education.setText(s.getHighEduId() + "\n" + s.getOtherDeg());
                                employedIn.setText(s.getEmployeedId());
                                occupation.setText(s.getOccupationId());
                                earning.setText(s.getIncomeId());
                                dob.setText(s.getDob());
                                String married = s.getMartialStatusId();
                                if (s.getHaveChildrenId().equals("")) {
                                    married = married + "\n" + s.getHaveChildrenId();
                                } else {
                                    married = married + "\n" + s.getHaveChildrenId() + " Child";
                                }
                                maritalStatus.setText(married);
                                kundli.setText(s.getManglikId() + "\nGotra: " + s.getGotra() + "\nHoroscope match is " + s.getHoroscopeId());
                                tokenreceiver = s.getToken();
                                if (s.getVerified().equals("0")) {
                                    verifiedImage.setVisibility(View.GONE);
                                } else if (s.getVerified().equals("1")) {
                                    verifiedImage.setVisibility(View.VISIBLE);
                                }
                                managedBy.setText(s.getRegFor());
                                getMobile = s.getMobile();


                            }catch(Exception e){e.printStackTrace();}

                            InterestStatus();
                            getLastSeen(s.getMobile());
                            SimilarInterestApi(s.getOccupationId(), s.getGender(), s.getIncomeId());
                            friendStatus();
                            LifeStyleApi(s.getToken());
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            profileLay.setVisibility(View.GONE);
                            emptyLay.setVisibility(View.GONE);
                            notFoundLay.setVisibility(View.VISIBLE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileDetailsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    profileLay.setVisibility(View.GONE);
                    emptyLay.setVisibility(View.GONE);
                    notFoundLay.setVisibility(View.VISIBLE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ProfileSearch() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SearchByIdModel> call = serviceApi.getSearchById(word,word, preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SearchByIdModel>() {
                @Override
                public void onResponse(Call<SearchByIdModel> call, Response<SearchByIdModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            profileLay.setVisibility(View.VISIBLE);
                            emptyLay.setVisibility(View.GONE);
                            notFoundLay.setVisibility(View.GONE);


                            SearchByIdModel.SearchProfile s = response.body().getSearchProfile();
                            user_id = s.getId();
                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .error(R.drawable.blank)
                                    .into(circleImage);

                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .error(R.drawable.blank)
                                    .into(profileImage);

                            if (s.getProfileImg() == null || s.getProfileImg().equals("/assets/app_img/blank.png") || s.getProfileImg().equals("\\/assets\\/app_img\\/blank.png") || s.getProfileImg().equals("/assets/app_img/womanblank.jpg") || s.getProfileImg().equals("\\/assets\\/app_img\\/womanblank.jpg")) {

                            }else{
                                profileImage.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        imageDialog(Constant.IMAGE_URL+s.getProfileImg());
                                    }
                                });

                                circleImage.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        imageDialog(Constant.IMAGE_URL+s.getProfileImg());
                                    }
                                });
                            }

                            try {
                                if (s.getProfileImg().equals("/assets/app_img/blank.png") || s.getProfileImg().equals("\\/assets\\/app_img\\/blank.png") || s.getProfileImg().equals("/assets/app_img/womanblank.jpg") || s.getProfileImg().equals("\\/assets\\/app_img\\/womanblank.jpg")) {
                                    photoRequest.setVisibility(View.VISIBLE);
                                }
                                GalleryApi(s.getId());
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
                                    String ageS = ageInt.toString();

                                    //Log.i("TAG", "time = " + ageS);
                                    String d1 = "H-" + s.getHeightName() + ", " + ageS + " Years\n" + s.getReligionId() + ", " + s.getCasteId() + " " + s.getSubcasteId() + " " + s.getSectId() + " " + s.getJammatId() + "\n" + s.getCityName() + "\n" + s.getMotherToungeId();
                                    detail1.setText(d1);
                                } catch (ParseException e) {
                                    e.printStackTrace();
                                }
                                String upperString = s.getFullName().substring(0, 1).toUpperCase() + s.getFullName().substring(1);
                                if (s.getNameVisiblity().equals("1") || s.getNameVisiblity().equals("3")) {
                                    name1.setText(upperString);
                                    name2.setText(upperString);
                                    name3.setText(upperString);
                                    nameKey.setText(s.getEpin());
                                } else {
                                    name1.setText(s.getEpin());
                                    name2.setText(s.getEpin());
                                    name3.setText(s.getEpin());
                                    nameKey.setText(s.getEpin());
                                    nameKey.setVisibility(View.GONE);

                                    if(s.getEpin()==null||s.getEpin().equals("")){
                                        name1.setText(s.getFullName());
                                        name2.setText(s.getFullName());
                                        name3.setText(s.getFullName());
                                    }
                                }



                                if (s.getFamilyStatus() == null) {
                                    familyLay.setVisibility(View.GONE);
                                }

                                height.setText(s.getHeightName());
                                String d2 = s.getOccupationId() + "\n" + s.getIncomeId() + "\n" + s.getHighEduId() + "\n" + s.getMartialStatusId();
                                detail2.setText(d2);
                                aboutMe.setText(s.getAbout());
                                familyBackground.setText(s.getFamilyStatus() + "," + s.getFamilyType() + "," + s.getFamilyValue());
                                familyIncome.setText(s.getFamilyIncome());
                                fatherOccupation.setText(s.getFatherOccupation());
                                motherOccupation.setText(s.getMotherOccupation());
                                gotra.setText(s.getGotra());

                                String siblings = "";

                                livingin.setText(s.getCityName());


                                if (s.getTotalBrother() == null) {
                                    siblings = siblings + "No Brothers" + "\n";
                                } else {
                                    siblings = siblings + s.getTotalBrother() + " Brother of which married " + s.getBrotherMarried() + "\n";
                                }

                                if (s.getTotalSister() == null) {
                                    siblings = siblings + "No Sisters";
                                } else {
                                    siblings = siblings + s.getTotalSister() + " Sister of which married " + s.getSisterMarried();
                                }

                                brotherSister.setText(siblings);

                                familyBasedin.setText(s.getFdCity() + ", " + s.getFdState() + ", " + s.getFdCountry());


                                education.setText(s.getHighEduId() + "\n" + s.getOtherDeg());
                                employedIn.setText(s.getEmployeedId());
                                occupation.setText(s.getOccupationId());
                                earning.setText(s.getIncomeId());
                                dob.setText(s.getDob());
                                String married = s.getMartialStatusId();
                                if (s.getHaveChildrenId().equals("")) {
                                    married = married + "\n" + s.getHaveChildrenId();
                                } else {
                                    married = married + "\n" + s.getHaveChildrenId() + " Child";
                                }
                                maritalStatus.setText(married);
                                kundli.setText(s.getManglikId() + "\nGotra: " + s.getGotra() + "\nHoroscope match is " + s.getHoroscopeId());
                                tokenreceiver = s.getToken();
                                getMobile = s.getMobile();
                                if (s.getVerified().equals("0")) {
                                    verifiedImage.setVisibility(View.GONE);
                                } else if (s.getVerified().equals("1")) {
                                    verifiedImage.setVisibility(View.VISIBLE);
                                }
                                managedBy.setText(s.getRegFor());
                                getLastSeen(s.getMobile());
                            }catch(Exception e){e.printStackTrace();}

                            InterestStatus();
                            loader.setVisibility(View.GONE);
                            getLastSeen(s.getMobile());
                            friendStatus();
                            LifeStyleApi(s.getToken());

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            profileLay.setVisibility(View.GONE);
                            emptyLay.setVisibility(View.GONE);
                            notFoundLay.setVisibility(View.VISIBLE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<SearchByIdModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    profileLay.setVisibility(View.GONE);
                    emptyLay.setVisibility(View.GONE);
                    notFoundLay.setVisibility(View.VISIBLE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void SendInterest() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.sendInterest(preferences.getToken(), tokenreceiver, "Yes");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            ShowPopup();
                            InterestStatus();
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

    private void declineInterest() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.declineInterest(preferences.getToken(), tokenreceiver);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            InterestStatus();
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
                            if (response.body().getIsInterest().equals("no")){
                                sendInterestLay.setVisibility(View.VISIBLE);
                                CancelInterestLay.setVisibility(View.GONE);
                            }else if (response.body().getIsInterest().equals("yes")){
                                sendInterestLay.setVisibility(View.GONE);
                                CancelInterestLay.setVisibility(View.VISIBLE);
                            }
                            if (response.body().getIsAccept().equals("yes")){
                                acceptLay.setVisibility(View.GONE);
                                declineLay.setVisibility(View.VISIBLE);
                            }else  if (response.body().getIsAccept().equals("no")){
                                acceptLay.setVisibility(View.VISIBLE);
                                declineLay.setVisibility(View.GONE);
                            }else {
                                acceptLay.setVisibility(View.VISIBLE);
                                declineLay.setVisibility(View.VISIBLE);
                            }

                            if (response.body().getIsShortlist().equals("yes")){
                                star = DrawableCompat.wrap(star);
                                DrawableCompat.setTint(star.mutate(), tintColor);
                                shortlist.setCompoundDrawablesWithIntrinsicBounds(star,null,null,null);
                                shortlist.setText("ShortListed");
                                shortlist.setTextColor(Color.YELLOW);
                            }else{}

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            acceptLay.setVisibility(View.VISIBLE);
                            declineLay.setVisibility(View.VISIBLE);
                            sendInterestLay.setVisibility(View.VISIBLE);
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
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void acceptdeclineInterest(String s) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.acceptDeclineInterest(tokenreceiver,preferences.getToken(), s);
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

    private void ShortlistApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.shortlist(preferences.getToken(), user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            ShortlistPopup();
                            InterestStatus();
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

    public void RejectUser(String type) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.rejectUser(preferences.getToken(), user_id, type);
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

    private void SimilarInterestApi(String occupation, String gender, String salary) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SimilarInterestModel> call = serviceApi.SimilarList(preferences.getToken(),tokenreceiver, salary, occupation, gender);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SimilarInterestModel>() {
                @Override
                public void onResponse(Call<SimilarInterestModel> call, Response<SimilarInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            SimilarProfileAdapter Adapter = new SimilarProfileAdapter(getApplicationContext(),response.body().getSimilarList(), ProfileActivity.this, type);
                            similarRecycler.setHasFixedSize(true);
                            similarRecycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));
                            similarRecycler.setAdapter(Adapter);


                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            text.setText("No Similar Profile found");
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<SimilarInterestModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void PhotoRequestApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.photoRequest(preferences.getToken(), tokenreceiver);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            photoRequest.setVisibility(View.GONE);
                            loader.setVisibility(View.GONE);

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


    private void friendStatus() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<FriendStatus> call = serviceApi.friendStatus(preferences.getToken(), tokenreceiver);

            call.enqueue(new Callback<FriendStatus>() {
                @Override
                public void onResponse(Call<FriendStatus> call, Response<FriendStatus> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            if (response.body().getMessage().equals("sender")){
                                sendLay.setVisibility(View.VISIBLE);
                                receiveLay.setVisibility(View.GONE);
                            }else if (response.body().getMessage().equals("receiver")){
                                sendLay.setVisibility(View.GONE);
                                receiveLay.setVisibility(View.VISIBLE);
                            }else if (response.body().getMessage().equals("not_sent")){
                                sendLay.setVisibility(View.VISIBLE);
                                receiveLay.setVisibility(View.GONE);
                            }else{}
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

    private void GalleryApi(String id) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<GalleryListModel> call = serviceApi.galleryList(id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GalleryListModel>() {
                @Override
                public void onResponse(Call<GalleryListModel> call, Response<GalleryListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            if(response.body().getImages().size()==0){
                                gallery.setVisibility(View.INVISIBLE);
                            }else{
                                galleryCount.setText(response.body().getImages().size()+"");
                                gallery.setVisibility(View.VISIBLE);
                            }

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());

                        }
                    }
                }

                @Override
                public void onFailure(Call<GalleryListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }


//    public void goToChat(View view){
//        if(MyPreferences.getInstance(getApplicationContext()).getMembership().equals("1")){
//            Intent intent = new Intent(getApplicationContext(), Chat.class);
//            intent.putExtra("user_id",user_id);
//            intent.putExtra("mobile",getMobile);
//            startActivity(intent);
//        }else{
//            Intent intent = new Intent(ProfileActivity.this, MembershipOffers.class);
//            startActivity(intent);
//        }
//
//    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    @RequiresApi(api = Build.VERSION_CODES.Q)
    public void moreoption(){
        try {
            PopupMenu popup = new PopupMenu(getApplicationContext(), moreOption);
            //Inflating the Popup using xml file
            popup.getMenuInflater().inflate(R.menu.customer_list_call, popup.getMenu());
            popup.setForceShowIcon(true);

            //registering popup with OnMenuItemClickListener
            popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                public boolean onMenuItemClick(MenuItem item) {
//                    SweetToast.error(NotificationActivity.this, "Please check your Wi-Fi or Data Connection ");
                    switch (item.getItemId()) {
                        case R.id.block:

                            RejectUser("block");

                            return true;
                        case R.id.spam:
                            RejectUser("report");
                            return true;
                        default:
                            return false;
                    }
                }
            });

            popup.show();//showing popup menu
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void LifeStyleApi(String token) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<LifeStyleResponse> call = serviceApi.getLifeStyle(token);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<LifeStyleResponse>() {
                @Override
                public void onResponse(Call<LifeStyleResponse> call, Response<LifeStyleResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            LifeStyleResponse.LifestyleResp s = response.body().getLifestyleResp();
                            lifestyle.setVisibility(View.VISIBLE);
                            loader.setVisibility(View.GONE);
                            String hbt = "";
                            if(s.getDietaryHabits()!=null && !s.getDietaryHabits().equals("")){
                                hbt = hbt+s.getDietaryHabits();
                            }
                            if(s.getDrinkingHabits()!=null && !s.getDrinkingHabits().equals("")){hbt = hbt+" ,Drinking-"+s.getDrinkingHabits();}
                            if(s.getSmokingHabits()!=null && !s.getSmokingHabits().equals("")){hbt = hbt+" ,Smoking-"+s.getSmokingHabits();}

                            habbits.setText("Habbits: "+hbt);
                            String ast="";
                            if(s.getOwnahouse().equals("1")){
                                ast = ast + "Owns a House";
                            }
                            if(s.getOwanacar().equals("1")){
                                ast = ast + " ,Owns a car";
                            }
                            assets.setText("Assets:  "+ast);
                            if(s.getBloodGroup()!=null && !s.getBloodGroup().equals("")){
                                bloodGroup.setText("Blood Group:  "+s.getBloodGroup());
                            }

                            if(s.getLangSpeak()!=null && !s.getLangSpeak().equals("")) {
                                languageknown.setText("Languages Known:  "+s.getLangSpeak().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }

                            if (s.getHobbies()!=null && !s.getHobbies().equals("")) {
                                hobbies.setText("Hobbies:  "+s.getHobbies().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            }
                            if (s.getInterests()!=null && !s.getInterests().equals("")) {
                                interests.setText("Interests:  "+s.getInterests().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            }

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            lifestyle.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<LifeStyleResponse> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }
}