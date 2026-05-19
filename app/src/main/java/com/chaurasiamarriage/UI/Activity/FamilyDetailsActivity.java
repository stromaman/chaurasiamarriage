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
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.AreaAdapter2;
import com.chaurasiamarriage.Adapter.ChildNoAdapter;
import com.chaurasiamarriage.Adapter.CountryAdapter2;
import com.chaurasiamarriage.Adapter.FamilyOccupationAdapter;
import com.chaurasiamarriage.Adapter.FamilyStatusAdapter;
import com.chaurasiamarriage.Adapter.FamilyTypeAdapter;
import com.chaurasiamarriage.Adapter.FamilyValuesAdapter;
import com.chaurasiamarriage.Adapter.GothraAdapter;
import com.chaurasiamarriage.Adapter.IncomeAdapter2;
import com.chaurasiamarriage.Adapter.StateListAdapter2;
import com.chaurasiamarriage.Adapter.TimingAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;

import com.chaurasiamarriage.Model.request.AreaRequestModel;
import com.chaurasiamarriage.Model.request.CallTimingModel;
import com.chaurasiamarriage.Model.request.ChildNumberModel;
import com.chaurasiamarriage.Model.request.CountryRequest;
import com.chaurasiamarriage.Model.request.FamilyDetailsModel;
import com.chaurasiamarriage.Model.request.FamilyOccupationModel;
import com.chaurasiamarriage.Model.request.FamilyStatusModel;
import com.chaurasiamarriage.Model.request.FamilyTypeModel;
import com.chaurasiamarriage.Model.request.FamilyValuesModel;
import com.chaurasiamarriage.Model.request.GothraModel;
import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.Model.request.StateRequest;
import com.chaurasiamarriage.Model.response.Area;
import com.chaurasiamarriage.Model.response.Country;
import com.chaurasiamarriage.Model.response.State;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import com.skydoves.elasticviews.ElasticButton;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FamilyDetailsActivity extends AppCompatActivity {
    private ElasticButton nextBtn;
    private TextView familyStatus, familyValues, familyType, familyIncome, fatherOccupation, motherOccupation, brothers, sisters, gothra, brotherMarried, sisterMarried, country, mTxtState, mTxtCity;
    private ProgressBar loader;
    List<FamilyStatusModel.FamilystatusoptResp> mStatusList;
    List<FamilyValuesModel.FamilyvalueoptResp> mValuesList;
    List<FamilyTypeModel.FamilytypeoptResp> mTypeList;
    List<IncomeRangeModel.EmployedinResp> mIncomeList;
    List<FamilyOccupationModel.FamilyoccupResp> mOccupationList;
    List<ChildNumberModel.ChildnolistResp> mChildNoList;
    List<GothraModel.GotralistResp> mGothraList;
    List<Country> mCountryList;
    List<State> mStateList;
    List<Area> mListArea;
    CountryAdapter2 countryListAdapter;
    StateListAdapter2 stateListAdapter;
    AreaAdapter2 cityAdapter;
    String user_id="";
    String call1="0",call2="0", vidcall1="0",vidcall2="0", time1="",time2="",time3="", time4="";
    String status_id="", values_id="", type_id, income_id="", fatheroccupation_id="",motheroccupation_id="", brother_id="", sister_id="" , gothra_id="", brothermarried_id="", sistermarried_id="", stateId = "", cityId = "", country_id = "";
    String[] time = {/*"12:00 AM",*/"01:00 AM","02:00 AM","03:00 AM","04:00 AM","05:00 AM","06:00 AM","07:00 AM","08:00 AM","09:00 AM","10:00 AM","11:00 AM","12:00 PM","01:00 PM","02:00 PM","03:00 PM","04:00 PM","05:00 PM","06:00 PM","07:00 PM","08:00 PM","09:00 PM","10:00 PM","11:00 PM"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_details);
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
        nextBtn = findViewById(R.id.next_btn);
        familyStatus = findViewById(R.id.family_status);
        familyValues = findViewById(R.id.family_values);
        familyType = findViewById(R.id.family_type);
        familyIncome = findViewById(R.id.family_income);
        fatherOccupation = findViewById(R.id.father_occupation);
        motherOccupation = findViewById(R.id.mother_occupation);
        brothers = findViewById(R.id.brothers);
        sisters = findViewById(R.id.sisters);
        gothra = findViewById(R.id.gothra);
        loader= findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        brotherMarried = findViewById(R.id.brothers_married);
        sisterMarried = findViewById(R.id.sisters_married);
        country = findViewById(R.id.country);

        user_id = getIntent().getStringExtra("user_id");

        getFamilyStatusList();
        getFamilyTypeList();
        getFamilyValuesList();
        getIncomeList();

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                FamilyDetailsActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        mTxtState = findViewById(R.id.state);
        mTxtState.setFocusable(true);
        mTxtState.setOnClickListener(view -> {
            if (!country_id.equals("")) {
                ShowStatPopup();
            } else {
                Toast.makeText(getApplicationContext(), "Select Country", Toast.LENGTH_SHORT).show();
            }
        });


        mTxtCity = findViewById(R.id.city);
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

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Intent intent = new Intent(FamilyDetailsActivity.this,NavigationActivity.class);
//                startActivity(intent);

                if (fatheroccupation_id.equals("")) {
                    Toast.makeText(getApplicationContext(), "Select Father's Occupation", Toast.LENGTH_SHORT).show();
                } else if (motheroccupation_id.equals("")) {
                    Toast.makeText(getApplicationContext(), "Select Mother's Occupation", Toast.LENGTH_SHORT).show();
                } else {
                    FamilyDetailsApi();
                }

            }
        });

        familyStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowStatusPopup();
            }
        });

        familyValues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowValuesPopup();
            }
        });

        familyType.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTypePopup();
            }
        });

        familyIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowIncomePopup();
            }
        });

        fatherOccupation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowOccupationPopup("father");
            }
        });

        motherOccupation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowOccupationPopup("mother");
            }
        });

        brothers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowChildPopup("brother");
            }
        });

        sisters.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowChildPopup("sister");
            }
        });

        brotherMarried.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowChildPopup("brother of which married");
            }
        });

        sisterMarried.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowChildPopup("sister of which married");
            }
        });

        gothra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowGothraPopup();
            }
        });



    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    private void getFamilyStatusList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<FamilyStatusModel> call = serviceApi.getFamilyStatus("");
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<FamilyStatusModel>() {
            @Override
            public void onResponse(Call<FamilyStatusModel> call, Response<FamilyStatusModel> response) {
                if (response.body().getStatus()) {
                    loader.setVisibility(View.GONE);
                    familyStatus.setEnabled(true);
                    mStatusList = response.body().getFamilystatusoptResp();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<FamilyStatusModel> call, Throwable t) {
                // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void getFamilyValuesList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<FamilyValuesModel> call = serviceApi.getFamilyValues("");
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<FamilyValuesModel>() {
            @Override
            public void onResponse(Call<FamilyValuesModel> call, Response<FamilyValuesModel> response) {
                if (response.body().getStatus() == true) {
                    loader.setVisibility(View.GONE);
                    familyValues.setEnabled(true);
                    mValuesList = response.body().getFamilyvalueoptResp();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "No found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<FamilyValuesModel> call, Throwable t) {
                // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void getFamilyTypeList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<FamilyTypeModel> call = serviceApi.getFamilyType("");
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<FamilyTypeModel>() {
            @Override
            public void onResponse(Call<FamilyTypeModel> call, Response<FamilyTypeModel> response) {
                if (response.body().getStatus() == true) {
                    loader.setVisibility(View.GONE);
                    familyType.setEnabled(true);
                    mTypeList = response.body().getFamilytypeoptResp();
                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "No found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<FamilyTypeModel> call, Throwable t) {
                // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
            }
        });
    }

    private void getIncomeList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IncomeRangeModel> call = serviceApi.getIncomeList("");
        call.enqueue(new Callback<IncomeRangeModel>() {
            @Override
            public void onResponse(Call<IncomeRangeModel> call, Response<IncomeRangeModel> response) {
                if (response.body().getStatus()) {
                    familyIncome.setEnabled(true);
                    mIncomeList = response.body().getEmployedinResp();
                    getOccupationList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IncomeRangeModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getOccupationList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<FamilyOccupationModel> call = serviceApi.getFamilyOccupation("");
        call.enqueue(new Callback<FamilyOccupationModel>() {
            @Override
            public void onResponse(Call<FamilyOccupationModel> call, Response<FamilyOccupationModel> response) {
                if (response.body().getStatus()) {
                    fatherOccupation.setEnabled(true);
                    motherOccupation.setEnabled(true);
                    mOccupationList = response.body().getFamilyoccupResp();
                    getChildNoList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<FamilyOccupationModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getChildNoList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<ChildNumberModel> call = serviceApi.getChildNumber("");
        call.enqueue(new Callback<ChildNumberModel>() {
            @Override
            public void onResponse(Call<ChildNumberModel> call, Response<ChildNumberModel> response) {
                if (response.body().getStatus()) {
                    brothers.setEnabled(true);
                    mChildNoList = response.body().getChildnolistResp();
                    getGothraList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ChildNumberModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getGothraList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<GothraModel> call = serviceApi.getGothra("");
        call.enqueue(new Callback<GothraModel>() {
            @Override
            public void onResponse(Call<GothraModel> call, Response<GothraModel> response) {
                if (response.body().getStatus()) {
                    gothra.setEnabled(true);
                    mGothraList = response.body().getGotralistResp();
                    getCountryList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<GothraModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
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

    private void FamilyDetailsApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<FamilyDetailsModel> call = serviceApi.doFamilyDetails(preferences.getToken(), status_id, type_id, values_id, income_id, fatheroccupation_id, motheroccupation_id, brother_id, brothermarried_id, sister_id, sistermarried_id, country_id, stateId, cityId,gothra_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<FamilyDetailsModel>() {
                @Override
                public void onResponse(Call<FamilyDetailsModel> call, Response<FamilyDetailsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            if (user_id.equals("")) {
                                MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "8");
//                            Intent intent = new Intent(FamilyDetailsActivity.this, NavigationActivity.class);
//                            startActivity(intent);
                                MyPreferences.getInstance(getApplicationContext()).saveUpdateId4(response.body().getFamilydetailResp().getId());
                                TimingDialog();
                            }else{
                                onBackPressed();
                            }
                        } else {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<FamilyDetailsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void CallTimingApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<CallTimingModel> call = serviceApi.doCallTiming(preferences.getToken(), call1, call2, time1, time2, vidcall1, vidcall2, time3, time4);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<CallTimingModel>() {
                @Override
                public void onResponse(Call<CallTimingModel> call, Response<CallTimingModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            Intent intent = new Intent(FamilyDetailsActivity.this, LoginPage.class);
                            startActivity(intent);
                            finish();
                        } else {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<CallTimingModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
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


    BottomSheetDialog bottomStatusDialog;
    private void ShowStatusPopup() {
        bottomStatusDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomStatusDialog.setContentView(R.layout.state_list_ddl);
        bottomStatusDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomStatusDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomStatusDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Family Status");

        RecyclerView rv = bottomStatusDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mStatusList.size() != 0) {
                FamilyStatusAdapter adapter = new FamilyStatusAdapter(getApplicationContext(), mStatusList, FamilyDetailsActivity.this);
                rv.setAdapter(adapter);
            }
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomStatusDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomStatusDialog.show();
    }

    BottomSheetDialog bottomTypeDialog;
    private void ShowTypePopup() {
        bottomTypeDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomTypeDialog.setContentView(R.layout.state_list_ddl);
        bottomTypeDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomTypeDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomTypeDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Family Type");

        RecyclerView rv = bottomTypeDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mTypeList.size() != 0) {
                FamilyTypeAdapter adapter = new FamilyTypeAdapter(getApplicationContext(), mTypeList, FamilyDetailsActivity.this);
                rv.setAdapter(adapter);
            }
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomTypeDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomTypeDialog.show();
    }

    BottomSheetDialog bottomValuesDialog;
    private void ShowValuesPopup() {
        bottomValuesDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomValuesDialog.setContentView(R.layout.state_list_ddl);
        bottomValuesDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomValuesDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomValuesDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Family Values");

        RecyclerView rv = bottomValuesDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mValuesList.size() != 0) {
                FamilyValuesAdapter adapter = new FamilyValuesAdapter(getApplicationContext(), mValuesList, FamilyDetailsActivity.this);
                rv.setAdapter(adapter);
            }
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomValuesDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomValuesDialog.show();
    }

    BottomSheetDialog bottomIncomeDialog;
    private void ShowIncomePopup() {
        bottomIncomeDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomIncomeDialog.setContentView(R.layout.state_list_ddl);
        bottomIncomeDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomIncomeDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomIncomeDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Annual Income");

        RecyclerView rv = bottomIncomeDialog.findViewById(R.id.recycler_state);
        EditText mTxtSearch = bottomIncomeDialog.findViewById(R.id.search_list);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mIncomeList.size() != 0) {
                IncomeAdapter2 adapter = new IncomeAdapter2(getApplicationContext(), mIncomeList, FamilyDetailsActivity.this);
                rv.setAdapter(adapter);


                mTxtSearch.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        adapter.getFilter().filter(charSequence.toString());
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        bottomIncomeDialog.show();
    }

    BottomSheetDialog bottomFatherOccDialog;
    private void ShowOccupationPopup(String auth) {
        bottomFatherOccDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomFatherOccDialog.setContentView(R.layout.state_list_ddl);
        bottomFatherOccDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomFatherOccDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomFatherOccDialog.findViewById(R.id.header);
        mTxtHeaderText.setText(auth+" Occupation");

        RecyclerView rv = bottomFatherOccDialog.findViewById(R.id.recycler_state);
        EditText mTxtSearch = bottomFatherOccDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mOccupationList.size() != 0) {
                FamilyOccupationAdapter adapter = new FamilyOccupationAdapter(getApplicationContext(), mOccupationList, FamilyDetailsActivity.this, auth);
                rv.setAdapter(adapter);

            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        bottomFatherOccDialog.show();
    }

    BottomSheetDialog bottomChildDialog;
    private void ShowChildPopup(String auth) {
        bottomChildDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomChildDialog.setContentView(R.layout.state_list_ddl);
        bottomChildDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomChildDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomChildDialog.findViewById(R.id.header);
        mTxtHeaderText.setText(auth);

        RecyclerView rv = bottomChildDialog.findViewById(R.id.recycler_state);
        EditText mTxtSearch = bottomChildDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mChildNoList.size() != 0) {
                ChildNoAdapter adapter = new ChildNoAdapter(getApplicationContext(), mChildNoList, FamilyDetailsActivity.this, auth);
                rv.setAdapter(adapter);

            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        bottomChildDialog.show();
    }

    BottomSheetDialog bottomGothraDialog;
    private void ShowGothraPopup() {
        bottomGothraDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomGothraDialog.setContentView(R.layout.state_list_ddl);
        bottomGothraDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomGothraDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomGothraDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Gothra");

        RecyclerView rv = bottomGothraDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mGothraList.size() != 0) {
                GothraAdapter adapter = new GothraAdapter(getApplicationContext(), mGothraList, FamilyDetailsActivity.this);
                rv.setAdapter(adapter);
                EditText mTxtSearch = bottomGothraDialog.findViewById(R.id.search_list);
                mTxtSearch.setVisibility(View.VISIBLE);
                mTxtSearch.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        adapter.getFilter().filter(charSequence.toString());
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });
            }
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}


        bottomGothraDialog.show();
    }

    BottomSheetDialog bottomCityDialog;
    private void ShowCityPopup() {
        bottomCityDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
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
            cityAdapter = new AreaAdapter2(getApplicationContext(), mListArea, FamilyDetailsActivity.this);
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
        bottomStateDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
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
                stateListAdapter = new StateListAdapter2(getApplicationContext(), mStateList, FamilyDetailsActivity.this);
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
        bottomCountryDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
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
            countryListAdapter = new CountryAdapter2(getApplicationContext(), mCountryList, FamilyDetailsActivity.this);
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

    BottomSheetDialog bottomTimingDialog;
    private void ShowTimingPopup(String auth) {
        bottomTimingDialog = new BottomSheetDialog(FamilyDetailsActivity.this);
        bottomTimingDialog.setContentView(R.layout.state_list_ddl);
        bottomTimingDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomTimingDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomTimingDialog.findViewById(R.id.header);
        mTxtHeaderText.setText(auth);

        RecyclerView rv = bottomTimingDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            TimingAdapter adapter = new TimingAdapter(getApplicationContext(), time, FamilyDetailsActivity.this, auth);
            rv.setAdapter(adapter);

        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomTimingDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomTimingDialog.show();
    }


    public void OnStatusClick(String id, String name) {
        status_id = name;
        familyStatus.setText(name);
        bottomStatusDialog.dismiss();
    }

    public void OnTypeClick(String id, String name) {
        type_id = name;
        familyType.setText(name);
        bottomTypeDialog.dismiss();
    }

    public void OnValuesClick(String id, String name) {
        values_id = name;
        familyValues.setText(name);
        bottomValuesDialog.dismiss();
    }

    public void OnIncomeClick(String id, String name) {
        income_id = name;
        familyIncome.setText(name);
        bottomIncomeDialog.dismiss();
    }

    public void OnFatherOccClick(String id, String name) {
        fatheroccupation_id = name;
        fatherOccupation.setText(name);
        bottomFatherOccDialog.dismiss();
    }

    public void OnMotherOccClick(String id, String name) {
        motheroccupation_id = name;
        motherOccupation.setText(name);
        bottomFatherOccDialog.dismiss();
    }

    public void OnBrotherClick(String id, String name) {
        brother_id = name;
        brothers.setText(name);
        bottomChildDialog.dismiss();
    }

    public void OnSisterClick(String id, String name) {
        sister_id = name;
        sisters.setText(name);
        bottomChildDialog.dismiss();
    }

    public void OnBrotherMarriedClick(String id, String name) {
        brothermarried_id = name;
        brotherMarried.setText(name);
        bottomChildDialog.dismiss();
    }

    public void OnSisterMarriedClick(String id, String name) {
        sistermarried_id = name;
        sisterMarried.setText(name);
        bottomChildDialog.dismiss();
    }

    public void OnGothraClick(String id, String name) {
        gothra_id = name;
        gothra.setText(name);
        bottomGothraDialog.dismiss();
    }

    public void OnCountryClick(String id, String name) {
        country_id = name;
        getStateList(id);
        country.setText(name);
        bottomCountryDialog.dismiss();
    }

    public void OnStateClick(String id, String name) {
        stateId = name;
        getAreaList(id);
        mTxtState.setText(name);
        bottomStateDialog.dismiss();
    }

    public void OnCityClick(String id, String name) {
        cityId = name;
        mTxtCity.setText(name);
        bottomCityDialog.dismiss();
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
        callFrom.setText(time1);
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
        callTo.setText(time2);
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
        VidFrom.setText(time3);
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
        VidTo.setText(time4);
        bottomTimingDialog.dismiss();
    }

    Dialog dialog;
    EditText callFrom,callTo,VidFrom, VidTo;
    public void TimingDialog() {
        dialog = new Dialog(FamilyDetailsActivity.this);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.call_setting_dialog);

        RadioGroup radioGroup = dialog.findViewById(R.id.radiogroup_call);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.call_1) {
                    call1 = "1";
                    call2 = "";

                }else if (radioGroup.getCheckedRadioButtonId() == R.id.call_2) {
                    call2 = "1";
                    call1 = "";

                }else{}
            }
        });

        RadioGroup radioGroupVid = dialog.findViewById(R.id.radiogroup_video);
        radioGroupVid.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.videocall_1) {
                    vidcall1 = "1";
                    vidcall2 = "0";

                }else if (radioGroup.getCheckedRadioButtonId() == R.id.videocall_2) {
                    vidcall2 = "1";
                    vidcall1 = "0";
                }else{}
            }
        });

        ElasticButton save = dialog.findViewById(R.id.save);
        callFrom = dialog.findViewById(R.id.call_from);
        callTo = dialog.findViewById(R.id.call_to);
        VidFrom = dialog.findViewById(R.id.vid_from);
        VidTo = dialog.findViewById(R.id.vid_to);
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CallTimingApi();
            }
        });

        callFrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("call From");

            }
        });

        callTo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("call To");

            }
        });

        VidFrom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("Video call from");

            }
        });
        VidTo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowTimingPopup("Video call To");

            }
        });

        ImageView close = dialog.findViewById(R.id.close);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FamilyDetailsActivity.this, NavigationActivity.class);
                startActivity(intent);
                finish();
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

    }

}