package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;

import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.EmployedInAdapter;
import com.chaurasiamarriage.Adapter.IncomeAdapter;
import com.chaurasiamarriage.Adapter.OccupationAdapter;
import com.chaurasiamarriage.Adapter.QualificationAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.EmployedInListModel;
import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.Model.request.OccupationModel;
import com.chaurasiamarriage.Model.request.QualificationModel;
import com.chaurasiamarriage.Model.request.RegistrationModel2;
import com.chaurasiamarriage.Model.response.FilterModel;
import com.chaurasiamarriage.R;

import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegistrationActivity2 extends AppCompatActivity {
    private ElasticImageView nextBtn;
    private TextView qualification, employedIn, occupation, income;
    private EditText otherQualification;
    private ProgressBar loader;
    List<QualificationModel.QualificationResp> mQalificationList;
    List<OccupationModel.OccupationResp> mOccupationList;
    List<EmployedInListModel.EmployedinResp> mEmployedInList;
    List<IncomeRangeModel.EmployedinResp> mIncomeList;
    List<FilterModel> mFilter;
    String qualification_id = "",otherqualification_id = "", employedin_id = "", occupation_id = "", income_id="", user_id="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration2);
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
        qualification = findViewById(R.id.qualification);
        otherQualification = findViewById(R.id.other_qualification);
        employedIn = findViewById(R.id.employed_in);
        occupation = findViewById(R.id.occupation);
        income = findViewById(R.id.income);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                RegistrationActivity2.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();
        user_id = getIntent().getStringExtra("user_id");

        getQualificationList();

        getEmployedInList();

        getOccupationList();

        getIncomeList();

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Toast.makeText(getApplicationContext(), "Success", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(RegistrationActivity2.this, RegistrationActivity3.class);
//                startActivity(intent);
                if(qualification_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Qualification", Toast.LENGTH_SHORT).show();
                }else if(employedin_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Employed option", Toast.LENGTH_SHORT).show();
                }else if(occupation_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Occupation", Toast.LENGTH_SHORT).show();
                }else if(income_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Income", Toast.LENGTH_SHORT).show();
                }else{
                    RegistrationApi2();
                }

            }
        });

        qualification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowQualificationPopup();
            }
        });

        otherQualification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // ShowOtherQualificationPopup();
            }
        });

        employedIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowEmployedInPopup();
            }
        });
        occupation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowOccupationPopup();
            }
        });

        income.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowIncomePopup();
            }
        });

    }

    private void getQualificationList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<QualificationModel> call = serviceApi.getQualificationList("");
        call.enqueue(new Callback<QualificationModel>() {
            @Override
            public void onResponse(Call<QualificationModel> call, Response<QualificationModel> response) {
                if (response.body().getStatus()) {
                    qualification.setEnabled(true);
                    mQalificationList = response.body().getQualificationResp();
                    //getEmployedInList();
                } else {
                    Toast.makeText(getApplicationContext(), "No Qualification found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<QualificationModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getEmployedInList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<EmployedInListModel> call = serviceApi.getEmployedInList("");
        call.enqueue(new Callback<EmployedInListModel>() {
            @Override
            public void onResponse(Call<EmployedInListModel> call, Response<EmployedInListModel> response) {
                if (response.body().getStatus()) {
                    employedIn.setEnabled(true);
                    mEmployedInList = response.body().getEmployedinResp();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<EmployedInListModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getOccupationList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<OccupationModel> call = serviceApi.getOccupationList("");
        call.enqueue(new Callback<OccupationModel>() {
            @Override
            public void onResponse(Call<OccupationModel> call, Response<OccupationModel> response) {
                if (response.body().getStatus()) {
                    mOccupationList = response.body().getOccupationResp();
                    occupation.setEnabled(true);
                    mFilter = new ArrayList<>();
                    for(int i=0; i<mOccupationList.size(); i++)
                    {
                        FilterModel filter = new FilterModel(mOccupationList.get(i).getId(), "", mOccupationList.get(i).getOccupationcatgName(), "parent");
                        mFilter.add(filter);
                        for(int j=0; j<mOccupationList.get(i).getOccupationList().size();j++){
                            FilterModel cFilter = new FilterModel(mOccupationList.get(i).getId(),mOccupationList.get(i).getOccupationList().get(j).getId(),mOccupationList.get(i).getOccupationList().get(j).getOccupationName(),"child");
                            mFilter.add(cFilter);
                        }
                    }

                    Log.d("LIST..",mFilter.toString());

                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<OccupationModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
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
                    mIncomeList = response.body().getEmployedinResp();
                    income.setEnabled(true);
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

    private void RegistrationApi2() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<RegistrationModel2> call = serviceApi.doRegistration2(preferences.getReg_id(), "2", qualification_id, otherQualification.getText().toString(), employedin_id, occupation_id, income_id, user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<RegistrationModel2>() {
                @Override
                public void onResponse(Call<RegistrationModel2> call, Response<RegistrationModel2> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == true) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();

                            if (user_id.equals("")) {
                                MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "2");
                                MyPreferences.getInstance(getApplicationContext()).saveUpdateId2(response.body().getRegisterf2Resp().getId());
                                Intent intent = new Intent(RegistrationActivity2.this, RegistrationActivity3.class);
                                startActivity(intent);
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
                public void onFailure(Call<RegistrationModel2> call, Throwable t) {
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


    BottomSheetDialog bottomQualificationDialog;
    private void ShowQualificationPopup() {
        bottomQualificationDialog = new BottomSheetDialog(RegistrationActivity2.this);
        bottomQualificationDialog.setContentView(R.layout.state_list_ddl);
        bottomQualificationDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomQualificationDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomQualificationDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Qualification");

        RecyclerView rv = bottomQualificationDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if(mQalificationList.size()!=0) {
                QualificationAdapter adapter = new QualificationAdapter(getApplicationContext(), mQalificationList, RegistrationActivity2.this, "Highest Qualification");
                rv.setAdapter(adapter);
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}


        EditText mTxtSearch = bottomQualificationDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomQualificationDialog.show();
    }

    BottomSheetDialog bottomOtherQualificationDialog;
    private void ShowOtherQualificationPopup() {
        bottomOtherQualificationDialog = new BottomSheetDialog(RegistrationActivity2.this);
        bottomOtherQualificationDialog.setContentView(R.layout.state_list_ddl);
        bottomOtherQualificationDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomOtherQualificationDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomOtherQualificationDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Other Qualifications");

        RecyclerView rv = bottomOtherQualificationDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mQalificationList.size() != 0) {
                QualificationAdapter adapter = new QualificationAdapter(getApplicationContext(), mQalificationList, RegistrationActivity2.this, "Other Qualification");
                rv.setAdapter(adapter);
            }

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        EditText mTxtSearch = bottomOtherQualificationDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomOtherQualificationDialog.show();
    }

    BottomSheetDialog bottomEmployedInDialog;
    private void ShowEmployedInPopup() {
        bottomEmployedInDialog = new BottomSheetDialog(RegistrationActivity2.this);
        bottomEmployedInDialog.setContentView(R.layout.state_list_ddl);
        bottomEmployedInDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomEmployedInDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomEmployedInDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomEmployedInDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Employed In");

        RecyclerView rv = bottomEmployedInDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mEmployedInList.size() != 0) {
                EmployedInAdapter adapter = new EmployedInAdapter(getApplicationContext(), mEmployedInList, RegistrationActivity2.this);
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
        bottomEmployedInDialog.show();
    }

    BottomSheetDialog bottomOccupationDialog;
    private void ShowOccupationPopup() {
        bottomOccupationDialog = new BottomSheetDialog(RegistrationActivity2.this);
        bottomOccupationDialog.setContentView(R.layout.state_list_ddl);
        bottomOccupationDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomOccupationDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomOccupationDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomOccupationDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Occupation");

        RecyclerView rv = bottomOccupationDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mFilter.size() != 0) {
                OccupationAdapter adapter = new OccupationAdapter(getApplicationContext(), mFilter, RegistrationActivity2.this);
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
        bottomOccupationDialog.show();
    }

    BottomSheetDialog bottomIncomeDialog;
    private void ShowIncomePopup() {
        bottomIncomeDialog = new BottomSheetDialog(RegistrationActivity2.this);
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
                IncomeAdapter adapter = new IncomeAdapter(getApplicationContext(), mIncomeList, RegistrationActivity2.this);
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


    public void OnQualificationClick(String id, String name) {
        qualification_id = name;
        qualification.setText(name);
        bottomQualificationDialog.dismiss();
    }

    public void OnOtherQualificationClick(String id, String name) {
        otherqualification_id = name;
        otherQualification.setText(name);
        bottomOtherQualificationDialog.dismiss();
    }

    public void OnEmployedInClick(String id, String name) {
        employedin_id = name;
        employedIn.setText(name);
        bottomEmployedInDialog.dismiss();
    }
    public void OnOccupationClick(String id, String name) {
        occupation_id = name;
        occupation.setText(name);
        bottomOccupationDialog.dismiss();
    }

    public void OnIncomeClick(String id, String name) {
        income_id = name;
        income.setText(name);
        bottomIncomeDialog.dismiss();
    }


}