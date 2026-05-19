package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.AreaAdapter;
import com.chaurasiamarriage.Adapter.CountryAdapter;
import com.chaurasiamarriage.Adapter.HeightAdapter;
import com.chaurasiamarriage.Adapter.StateListAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.AreaRequestModel;
import com.chaurasiamarriage.Model.request.CountryRequest;
import com.chaurasiamarriage.Model.request.HeightModel;
import com.chaurasiamarriage.Model.request.RegistrationModel1;
import com.chaurasiamarriage.Model.request.StateRequest;
import com.chaurasiamarriage.Model.response.Area;
import com.chaurasiamarriage.Model.response.Country;
import com.chaurasiamarriage.Model.response.State;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterationActivity extends AppCompatActivity {
    LinearLayout personalInformation, educationDetail, socialDetail, familyDetail;
    TextView mTxtState, mTxtCity, country, dob, height;
    EditText pincode;
    ElasticImageView nextBtn;
    private RadioGroup radioGroup;
    private ProgressBar loader;
    List<Country> mCountryList;
    List<State> mStateList;
    List<Area> mListArea;
    List<HeightModel.HightlistResp> mHeightList;
    CountryAdapter countryListAdapter;
    StateListAdapter stateListAdapter;
    AreaAdapter cityAdapter;
    RadioButton male, female;
    String stateId = "", cityId = "", country_id = "", create_for="", height_id = "", gender_id="", dob_id="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registeration);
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
        personalInformation = findViewById(R.id.personal_information);
        educationDetail = findViewById(R.id.education_details);
        socialDetail = findViewById(R.id.social_details);
        familyDetail = findViewById(R.id.family_details);
        nextBtn = findViewById(R.id.next_btn);
        country = findViewById(R.id.country);
        dob = findViewById(R.id.dob);
        height = findViewById(R.id.height);
        pincode = findViewById(R.id.txtPincode);
        radioGroup = findViewById(R.id.radiogroup);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        male = findViewById(R.id.male);
        female = findViewById(R.id.female);

        create_for = getIntent().getStringExtra("create_for");

        if(create_for.equals("son")){
            male.setVisibility(View.VISIBLE);
            female.setVisibility(View.GONE);
        }else if(create_for.equals("daughter")){
            male.setVisibility(View.GONE);
            female.setVisibility(View.VISIBLE);
        }else if(create_for.equals("brother")){
            male.setVisibility(View.VISIBLE);
            female.setVisibility(View.GONE);
        }else if(create_for.equals("sister")){
            male.setVisibility(View.GONE);
            female.setVisibility(View.VISIBLE);
        }else{
            male.setVisibility(View.VISIBLE);
            female.setVisibility(View.VISIBLE);
        }



        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                RegisterationActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();
        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        builder.build();


        getHeightList();


        mTxtState = findViewById(R.id.txtState);
        mTxtState.setFocusable(true);
        mTxtState.setOnClickListener(view -> {
            if (!country_id.equals("")) {
                ShowStatPopup();
            } else {
                Toast.makeText(getApplicationContext(), "Select Country", Toast.LENGTH_SHORT).show();
            }
        });


        mTxtCity = findViewById(R.id.txtCity);
        mTxtCity.setFocusable(true);
        mTxtCity.setOnClickListener(view -> {
            if (stateId.equals("")) {
                Toast.makeText(getApplicationContext(), "Select State", Toast.LENGTH_SHORT).show();
            } else if (country_id.equals("")) {
                Toast.makeText(getApplicationContext(), "Select Country", Toast.LENGTH_SHORT).show();
            } else {
                ShowCityPopup();
            }
        });

        country.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowCountryPopup();
            }
        });

        Bundle b = getIntent().getExtras();
        if (b != null) {
            // getStateList(country_id);
            getCountryList();
        } else {
            Toast.makeText(getApplicationContext(), "Select Country", Toast.LENGTH_SHORT).show();
        }

        dob.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectdate();
            }
        });

        height.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowHeightPopup();
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.female) {
                    gender_id = "female";
                } else if (radioGroup.getCheckedRadioButtonId() == R.id.male) {
                    gender_id = "male";
                } else {

                }
                Log.d("gender", "" + gender_id);
            }
        });

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Intent intent = new Intent(RegisterationActivity.this, RegistrationActivity2.class);
//                startActivity(intent);

                if(gender_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Gender", Toast.LENGTH_SHORT).show();
                }else if(height_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Height", Toast.LENGTH_SHORT).show();
                }else if(country_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Country", Toast.LENGTH_SHORT).show();
                }else if(stateId.equals("")){
                    Toast.makeText(getApplicationContext(), "Select State", Toast.LENGTH_SHORT).show();
                }else if(cityId.equals("")){
                    Toast.makeText(getApplicationContext(), "Select City", Toast.LENGTH_SHORT).show();
                }else if(pincode.getText().toString().length()!=6){
                    Toast.makeText(getApplicationContext(), "Enter a valid pincode", Toast.LENGTH_SHORT).show();
                }else if(dob_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Enter a Date of Birth", Toast.LENGTH_SHORT).show();
                }else{
                    RegistrationApi1();
                }

            }
        });
    }

    BottomSheetDialog bottomCityDialog;
    private void ShowCityPopup() {
        bottomCityDialog = new BottomSheetDialog(RegisterationActivity.this);
        bottomCityDialog.setContentView(R.layout.state_list_ddl);
        bottomCityDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomCityDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomCityDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select City");

        RecyclerView rv = bottomCityDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            // if(mListArea.size()!=0) {
            cityAdapter = new AreaAdapter(getApplicationContext(), mListArea, RegisterationActivity.this);
            rv.setAdapter(cityAdapter);
            //}

            EditText mTxtSearch = bottomCityDialog.findViewById(R.id.search_list);
            mTxtSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    cityAdapter.getFilter().filter(charSequence.toString());
                }

                @Override
                public void afterTextChanged(Editable editable) {

                }
            });
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        bottomCityDialog.show();
    }


    BottomSheetDialog bottomStateDialog;
    private void ShowStatPopup() {
        bottomStateDialog = new BottomSheetDialog(RegisterationActivity.this);
        bottomStateDialog.setContentView(R.layout.state_list_ddl);
        bottomStateDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomStateDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomStateDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select State");

        RecyclerView rv = bottomStateDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mStateList.size() != 0) {
                stateListAdapter = new StateListAdapter(getApplicationContext(), mStateList, RegisterationActivity.this);
                rv.setAdapter(stateListAdapter);
            }

            EditText mTxtSearch = bottomStateDialog.findViewById(R.id.search_list);
            mTxtSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    stateListAdapter.getFilter().filter(charSequence.toString());
                }

                @Override
                public void afterTextChanged(Editable editable) {

                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}

        bottomStateDialog.show();
    }

    BottomSheetDialog bottomCountryDialog;

    private void ShowCountryPopup() {
        bottomCountryDialog = new BottomSheetDialog(RegisterationActivity.this);
        bottomCountryDialog.setContentView(R.layout.state_list_ddl);
        bottomCountryDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomCountryDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomCountryDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Country");

        RecyclerView rv = bottomCountryDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            // if (mCountryList.size() != 0) {
            countryListAdapter = new CountryAdapter(getApplicationContext(), mCountryList, RegisterationActivity.this);
            rv.setAdapter(countryListAdapter);
            // }

            EditText mTxtSearch = bottomCountryDialog.findViewById(R.id.search_list);
            mTxtSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    countryListAdapter.getFilter().filter(charSequence.toString());
                }

                @Override
                public void afterTextChanged(Editable editable) {

                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}

        bottomCountryDialog.show();
    }

    BottomSheetDialog bottomHeightDialog;
    private void ShowHeightPopup() {
        bottomHeightDialog = new BottomSheetDialog(RegisterationActivity.this);
        bottomHeightDialog.setContentView(R.layout.state_list_ddl);
        bottomHeightDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomHeightDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomHeightDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Height");

        RecyclerView rv = bottomHeightDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            HeightAdapter adapter = new HeightAdapter(getApplicationContext(), mHeightList, RegisterationActivity.this);
            rv.setAdapter(adapter);
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomHeightDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomHeightDialog.show();
    }


    private void getCountryList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<CountryRequest> call = serviceApi.getCountryList("");
        call.enqueue(new Callback<CountryRequest>() {
            @Override
            public void onResponse(Call<CountryRequest> call, Response<CountryRequest> response) {
                if (response.body().getStatus() == true) {
                    country.setEnabled(true);
                    mCountryList = response.body().getCountryList();
                } else {
                    Toast.makeText(getApplicationContext(), "No Country found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CountryRequest> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void getStateList(String id) {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<StateRequest> call = serviceApi.getStateList(id);
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<StateRequest>() {
            @Override
            public void onResponse(Call<StateRequest> call, Response<StateRequest> response) {
                if (response.body().getStatus() == true) {
                    loader.setVisibility(View.GONE);
                    mTxtState.setEnabled(true);
                    mStateList = response.body().getStateList();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "No State found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<StateRequest> call, Throwable t) {
                // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }


    private void getAreaList(String id) {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<AreaRequestModel> call = serviceApi.getAreaList(id);
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<AreaRequestModel>() {
            @Override
            public void onResponse(Call<AreaRequestModel> call, Response<AreaRequestModel> response) {
                if (response.body().getStatus()) {
                    loader.setVisibility(View.GONE);
                    mTxtCity.setEnabled(true);
                    mListArea = response.body().getStateList();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "No Area found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AreaRequestModel> call, Throwable t) {
                //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                loader.setVisibility(View.GONE);
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void getHeightList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<HeightModel> call = serviceApi.getHeightList("");
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<HeightModel>() {
            @Override
            public void onResponse(Call<HeightModel> call, Response<HeightModel> response) {
                if (response.body().getStatus()) {
                    loader.setVisibility(View.GONE);
                    height.setEnabled(true);
                    mHeightList = response.body().getHightlistResp();

                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "No Height found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<HeightModel> call, Throwable t) {
                //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                loader.setVisibility(View.GONE);
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void RegistrationApi1() {
        try {
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<RegistrationModel1> call = serviceApi.doRegistration1(create_for, gender_id, height_id, "1", dob_id, country_id, stateId, cityId, pincode.getText().toString().trim(),"");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<RegistrationModel1>() {
                @Override
                public void onResponse(Call<RegistrationModel1> call, Response<RegistrationModel1> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            MyPreferences.getInstance(getApplicationContext()).saveReg(response.body().getRegisterf1Resp().getId(), "1");
                            MyPreferences.getInstance(getApplicationContext()).saveUpdateId1(response.body().getRegisterf1Resp().getId());
                            Intent intent = new Intent(RegisterationActivity.this, RegistrationActivity2.class);
                            intent.putExtra("user_id","");
                            startActivity(intent);
                        } else {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegistrationModel1> call, Throwable t) {
                    //   Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            //  Toast.makeText(getApplicationContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            Log.e("Exception",e.getLocalizedMessage());
        }
    }

    public void goBackSplash(View view) {
        // startActivity(new Intent(this, MainActivity.class));
        onBackPressed();
    }

    public void goPersonalInformation(View view) {
        personalInformation.setVisibility(View.VISIBLE);
        educationDetail.setVisibility(View.GONE);
        socialDetail.setVisibility(View.GONE);
        familyDetail.setVisibility(View.GONE);
    }

    public void goEducationalDetails(View view) {
        personalInformation.setVisibility(View.GONE);
        educationDetail.setVisibility(View.VISIBLE);
        socialDetail.setVisibility(View.GONE);
        familyDetail.setVisibility(View.GONE);
    }

    public void goSocialDetails(View view) {
        personalInformation.setVisibility(View.GONE);
        educationDetail.setVisibility(View.GONE);
        socialDetail.setVisibility(View.VISIBLE);
        familyDetail.setVisibility(View.GONE);
    }

    public void goFamilyDetails(View view) {
        personalInformation.setVisibility(View.GONE);
        educationDetail.setVisibility(View.GONE);
        socialDetail.setVisibility(View.GONE);
        familyDetail.setVisibility(View.VISIBLE);
    }

    public void goLoginPage(View view) {
        Intent intent = new Intent(RegisterationActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    public void OnCountryClick(String id, String name) {
        country_id = id;
        getStateList(id);
        country.setText(name);
        bottomCountryDialog.dismiss();
    }

    public void OnStateClick(String id, String name) {
        stateId = id;
        getAreaList(id);
        mTxtState.setText(name);
        bottomStateDialog.dismiss();
    }

    public void OnCityClick(String id, String name) {
        cityId = id;
        mTxtCity.setText(name);
        bottomCityDialog.dismiss();
    }

    public void OnHeightClick(String id, String name) {
        height_id = id;
        height.setText(name);
        bottomHeightDialog.dismiss();
    }


    private void selectdate() {
        DatePickerDialog dialog;
        DatePickerDialog.OnDateSetListener mDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month = month + 1;
                Log.d("TAG", "onDateSet: mm/dd/yyy: " + month + "-" + day + "-" + year);

                String date = day + "-" + month + "-" + year;
                String date2 = year + "-" + month + "-" + day;
                dob_id = date2;
                dob.setText(date);
            }
        };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        dialog = new DatePickerDialog(
                RegisterationActivity.this,
                android.R.style.Theme_Holo_Light_Dialog_MinWidth,
                mDateSetListener,
                year, month, day);

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.show();
    }



    Dialog hdialog;
    public void HeightDialog() {
        hdialog = new Dialog(RegisterationActivity.this);
        hdialog.setCancelable(true);
        hdialog.setContentView(R.layout.height_dialog);
        hdialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        RecyclerView hrecyclerView = hdialog.findViewById(R.id.recyclerview);
        hrecyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        hrecyclerView.setHasFixedSize(true);
        HeightAdapter adapter = new HeightAdapter(getApplicationContext(),mHeightList,RegisterationActivity.this);
        hrecyclerView.setAdapter(adapter);
        hdialog.show();

        Window window = hdialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}