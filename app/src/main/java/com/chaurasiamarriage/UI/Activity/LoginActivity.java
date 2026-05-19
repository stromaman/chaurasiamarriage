package com.chaurasiamarriage.UI.Activity;



import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;


import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.ChaurasiaMarriageApplication;
import com.chaurasiamarriage.Firebase.MemoryData;
import com.chaurasiamarriage.Message.MessagesList;
import com.chaurasiamarriage.Model.request.LoginDetailModel;
import com.chaurasiamarriage.Model.request.VerifyMobileModel;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private RelativeLayout loginLayout, verifylayout;
    private EditText name, email, mobile, password, phoneCheck;
    private ElasticImageView nextBtn, submit;
    private TextView nameSetting, termsAndCondition, contactVisiblity1, contactVisiblity2, contactVisiblity3;
    String name_visiblity="1", contact_visiblity="1";
    private CheckBox checkBox;
    private ProgressBar loader;
    private final List<MessagesList> messagesLists = new ArrayList<>();
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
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
        loginLayout = findViewById(R.id.login_details);
        verifylayout = findViewById(R.id.verify);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        mobile = findViewById(R.id.phone);
        password = findViewById(R.id.password);
        nameSetting = findViewById(R.id.name_setting);
        termsAndCondition = findViewById(R.id.terms_conditions);
        contactVisiblity1 = findViewById(R.id.contact_visiblity1);
        contactVisiblity2 = findViewById(R.id.contact_visiblity2);
        contactVisiblity3 = findViewById(R.id.contact_visiblity3);
        nextBtn = findViewById(R.id.next_btn);
        phoneCheck = findViewById(R.id.phone_check);
        submit = findViewById(R.id.submit);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        checkBox = findViewById(R.id.agree_checkbox);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                LoginActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        nameSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NameDialog();
            }
        });

        contactVisiblity1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVisiblity1.setBackgroundResource(R.drawable.card_round_selected);
                contactVisiblity2.setBackgroundResource(R.drawable.card_round);
                contactVisiblity3.setBackgroundResource(R.drawable.card_round);
                contact_visiblity = "1";
            }
        });
        contactVisiblity2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVisiblity1.setBackgroundResource(R.drawable.card_round);
                contactVisiblity2.setBackgroundResource(R.drawable.card_round_selected);
                contactVisiblity3.setBackgroundResource(R.drawable.card_round);
                contact_visiblity = "2";
            }
        });
        contactVisiblity3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                contactVisiblity1.setBackgroundResource(R.drawable.card_round);
                contactVisiblity2.setBackgroundResource(R.drawable.card_round);
                contactVisiblity3.setBackgroundResource(R.drawable.card_round_selected);
                contact_visiblity = "3";
            }
        });

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // goToVerify();

                if (TextUtils.isEmpty(name.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Enter your name", Toast.LENGTH_SHORT).show();
                }else if (!isValidMail(email.getText().toString().trim())) {
                    email.setError("please enter a valid email address");
                }else if (TextUtils.isEmpty(password.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "Enter your Password", Toast.LENGTH_SHORT).show();
                }else if (!isValidMobile(mobile.getText().toString().trim())) {
                    Toast.makeText(getApplicationContext(), "please enter a valid 10 digit mobile number", Toast.LENGTH_SHORT).show();
                } else if (mobile.getText().toString().trim().length()<10) {
                    Toast.makeText(getApplicationContext(), "please enter a valid 10 digit mobile number", Toast.LENGTH_SHORT).show();
                }else if (mobile.getText().toString().trim().length()>10) {
                    Toast.makeText(getApplicationContext(), "please enter a valid 10  digit mobile mobile number", Toast.LENGTH_SHORT).show();
                }else if(!checkBox.isChecked()){
                    Toast.makeText(getApplicationContext(), "agree to terms and condition", Toast.LENGTH_SHORT).show();
                } else{
                    LoginDetailApi();
                }
            }
        });

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                VerifyMobileApi();

//                Intent intent = new Intent(LoginActivity.this, OtpActivity.class);
//                intent.putExtra("mobile", mobile.getText().toString());
//                startActivity(intent);
            }
        });
    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void goToVerify(){
        loginLayout.setVisibility(View.GONE);
        verifylayout.setVisibility(View.VISIBLE);
        phoneCheck.setText(mobile.getText().toString());
    }

    public void goToOtp(View view){
        Intent intent = new Intent(LoginActivity.this, OtpActivity.class);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
        if(loginLayout.getVisibility()== View.VISIBLE){
            super.onBackPressed();
        }else if(verifylayout.getVisibility()==View.VISIBLE){
            verifylayout.setVisibility(View.GONE);
            loginLayout.setVisibility(View.VISIBLE);
        }
    }


    Dialog dialog;
    public void NameDialog() {
        dialog = new Dialog(LoginActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.name_dialog);

        RadioGroup radioGroup = dialog.findViewById(R.id.radiogroup);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.show) {
                    name_visiblity = "1";
                    dialog.dismiss();
                }else if (radioGroup.getCheckedRadioButtonId() == R.id.dont_show) {
                    name_visiblity = "2";
                    dialog.dismiss();
                }else{}
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

    }




    private void LoginDetailApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<LoginDetailModel> call = serviceApi.doLoginDetail("ciA0ZL26g59r2mSP1xHIJn:APA91bHtRT9PNEoW7xuxiRk1wzJDSRSKNDFjq1C7uZ8se4Bi9OH3_0grZbJFqHPgFFx46sZaAQksM02r0SKLyliz3w7CxYoGH_4tMSN17sMpnBNnWE8iit4TqiSkt2BAWr-tUqjVsjmb",preferences.getReg_id(), "4", name.getText().toString(), email.getText().toString(), password.getText().toString(), name_visiblity, mobile.getText().toString(), contact_visiblity,"");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<LoginDetailModel>() {
                @Override
                public void onResponse(Call<LoginDetailModel> call, Response<LoginDetailModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        MyPreferences.getInstance(getApplicationContext()).saveToken(response.body().getRegisterf4Resp().getToken());
                        MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "4");
                        MyPreferences.getInstance(getApplicationContext()).saveMobile(response.body().getRegisterf4Resp().getMobile());
                        Constant.MY_TOKEN = response.body().getRegisterf4Resp().getToken();
                        goToVerify();
                         addfirebasevalue(response.body().getRegisterf4Resp().getId(), response.body().getRegisterf4Resp().getGender(), response.body().getRegisterf4Resp().getToken());
                        //  createSendbirdUser(name.getText().toString(), response.body().getRegisterf4Resp().getToken());

                    } else {
                        loader.setVisibility(View.GONE);
                        mobile.setError(""+response.body().getMessage());
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<LoginDetailModel> call, Throwable t) {
                    //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

   /* private void createSendbirdUser(String name, String userid){
        try {
            SendbirdCreateRequest aa = new SendbirdCreateRequest();
            aa.setNickname(name);
            aa.setUserId(userid);
            aa.setProfileUrl("");
            aa.setIssueAccessToken(true);
            aa.setSessionTokenExpiresAt(Long.parseLong("1694649027"));
            aa.setMetadata(null);

            ServiceApi serviceApi = SendBirdApiClient.getClient().create(ServiceApi.class);
            Call<SendbirdCreteResponse> call = serviceApi.createSendbirdUser(aa);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendbirdCreteResponse>() {
                @Override
                public void onResponse(Call<SendbirdCreteResponse> call, Response<SendbirdCreteResponse> response) {
                    Log.d("Access token", ""+response.body().getAccessToken());
                    MyPreferences.getInstance(getApplicationContext()).saveAccessToken(""+response.body().getAccessToken());
                   // addSendbirdDeviceToken();
                   // Toast.makeText(getApplicationContext(), ""+response.body().getAccessToken(), Toast.LENGTH_SHORT).show();

                }

                @Override
                public void onFailure(Call<SendbirdCreteResponse> call, Throwable t) {
                    //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }*/

  /*  private void addSendbirdDeviceToken(){
        try {
            SendbirdDeviceTokenRequest aa = new SendbirdDeviceTokenRequest();
            aa.setGcmRegToken(PranayBandhanApplication.getFireToken());

            ServiceApi serviceApi = SendBirdApiClient.getClient2().create(ServiceApi.class);
            Call<SendbirdDeviceTokenResponse> call = serviceApi.addSendbirdDeviceToken(aa);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendbirdDeviceTokenResponse>() {
                @Override
                public void onResponse(Call<SendbirdDeviceTokenResponse> call, Response<SendbirdDeviceTokenResponse> response) {
                    Log.d("response", ""+response.body());
                    Log.d("response", ""+response.body().getToken());

                }

                @Override
                public void onFailure(Call<SendbirdDeviceTokenResponse> call, Throwable t) {
                    //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }*/

    private void addfirebasevalue(String id, String gender, String token){
        // Read from the database
        final String nameTxt = name.getText().toString();
        final String mobileTxt = mobile.getText().toString();
        final String emailTxt = email.getText().toString();

        try {
            databaseReference.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // This method is called once with the initial value and again
                    // whenever data at this location is updated.
//                String value = dataSnapshot.getValue(String.class);
                    Log.d("TAG", "Value is: ");
                    if (dataSnapshot.child("users").hasChild(mobileTxt)) {
                        //Toast.makeText(LoginActivity.this, "Mobile already exists", Toast.LENGTH_SHORT).show();
                    } else {
                        databaseReference.child("users").child(mobileTxt).child("email").setValue(emailTxt);
                        databaseReference.child("users").child(mobileTxt).child("name").setValue(nameTxt);
                        databaseReference.child("users").child(mobileTxt).child("profile_pic").setValue("");
                        databaseReference.child("users").child(mobileTxt).child("verified").setValue("0");
                        databaseReference.child("users").child(mobileTxt).child("membership").setValue("0");
                        databaseReference.child("users").child(mobileTxt).child("epin").setValue("");
                        databaseReference.child("users").child(mobileTxt).child("id").setValue(id);
                        databaseReference.child("users").child(mobileTxt).child("gender").setValue(gender);
                        databaseReference.child("users").child(mobileTxt).child("token").setValue(token);
                        //1->yes, 2->no,3->yes
                        databaseReference.child("users").child(mobileTxt).child("name_visiblity").setValue("1");
                        //save mobile to memory
                        MemoryData.saveData(mobileTxt, LoginActivity.this);

                        //save name to memory
                        MemoryData.saveName(nameTxt, LoginActivity.this);

                        //save pic to memory
                        MemoryData.savePic("", LoginActivity.this);
                        //save verified to memory
                        MemoryData.saveVerified("0", LoginActivity.this);

                        //save membership to memory
                        MemoryData.saveMembership("0", LoginActivity.this);

                        //save epin to memory
                        MemoryData.saveEpin("", LoginActivity.this);

                        //save name_visiblity to memory
                        MemoryData.saveNameVisiblity("1", LoginActivity.this);

                        MessagesList messagesList = new MessagesList(nameTxt, mobileTxt, "",0,"");
                        messagesLists.add(messagesList);


                        databaseReference.child("chat").addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {

                                for(DataSnapshot dataSnapshot1 : snapshot.getChildren()){
                                    final String getkey = dataSnapshot1.getKey();

                                    if(dataSnapshot1.hasChild("user_1")&&dataSnapshot1.hasChild("user_2")&&dataSnapshot1.hasChild("message")) {
                                        final String getUserOne = dataSnapshot1.child("user_1").getValue(String.class);
                                        final String getUserTwo = dataSnapshot1.child("user_2").getValue(String.class);

                                    }
                                }

                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });

                        Toast.makeText(LoginActivity.this, "Success", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    // Failed to read value
                    Log.w("TAG", "Failed to read value.", error.toException());
                }
            });

        }catch (Exception exception)
        {
            Log.e("FirExcep",exception.getLocalizedMessage());

        }
    }

    private void VerifyMobileApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<VerifyMobileModel> call = serviceApi.verifyMobile(mobile.getText().toString());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<VerifyMobileModel>() {
                @Override
                public void onResponse(Call<VerifyMobileModel> call, Response<VerifyMobileModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(LoginActivity.this, OtpActivity.class);
                        intent.putExtra("mobile", mobile.getText().toString());
                        intent.putExtra("otp", response.body().getRegisterf5Resp());
                        startActivity(intent);
                    } else {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<VerifyMobileModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }


    private boolean isValidMail(String email) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private boolean isValidMobile(String phone) {
        return android.util.Patterns.PHONE.matcher(phone).matches();
    }
}