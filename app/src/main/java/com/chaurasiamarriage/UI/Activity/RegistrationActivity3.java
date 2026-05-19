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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.CasteAdapter;
import com.chaurasiamarriage.Adapter.ChildrenAdapter;
import com.chaurasiamarriage.Adapter.HoroscopeAdapter;
import com.chaurasiamarriage.Adapter.JammatAdapter;
import com.chaurasiamarriage.Adapter.ManglikAdapter;
import com.chaurasiamarriage.Adapter.MaritalStatusAdapter;
import com.chaurasiamarriage.Adapter.MotherTongueAdapter;
import com.chaurasiamarriage.Adapter.ReligionAdapter;
import com.chaurasiamarriage.Adapter.SectAdapter;
import com.chaurasiamarriage.Adapter.SubCastAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;

import com.chaurasiamarriage.Model.request.MaritalStatusModel;
import com.chaurasiamarriage.Model.request.MotherTongueModel;
import com.chaurasiamarriage.Model.request.RegistrationModel3;
import com.chaurasiamarriage.Model.request.ReligionDetailModel;
import com.chaurasiamarriage.Model.request.ReligionModel;
import com.chaurasiamarriage.Model.request.SubCastModel;
import com.chaurasiamarriage.Model.response.Caste;
import com.chaurasiamarriage.Model.response.FilterModel;
import com.chaurasiamarriage.Model.response.Horoscopeoption;
import com.chaurasiamarriage.Model.response.Jammat;
import com.chaurasiamarriage.Model.response.Manglikoption;
import com.chaurasiamarriage.Model.response.Sect;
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

public class RegistrationActivity3 extends AppCompatActivity {
    private ElasticImageView nextBtn;
    private TextView maritalStatus, motherTongue, religion, cast,subCast, horoscope, manglik, sect, jammat, haveChildren;
    private LinearLayout castLay, subCastLay, horoscopeLay, manglikLay, sectLay, jammatLay, childrenLay;
    private CheckBox checkBox;
    private ProgressBar loader;
    String marital_id="", mothertongue_id="", religion_id="", cast_id="", subcast_id="", manglik_id="", horoscope_id="", sect_id="", jammat_id="", children_id="", check = "0";
    List<MaritalStatusModel.MaritalstatusResp> mMaritalStatusList;
    List<MotherTongueModel.MothertongueResp> mMotherTongueList;
    List<ReligionModel.ReligionResp> mReligionList;
    List<FilterModel> mFilter;
    List<Caste> mCastList;
    List<Horoscopeoption> mHoroscopeList;
    List<Jammat> mJammatList;
    List<Manglikoption> mManglikList;
    List<Sect> mSectList;
    List<SubCastModel.Subcaste> mSubCastList;
    String[] childrenOption = {"No","Yes, Living Together","Yes, Living Seperately"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration3);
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
        maritalStatus = findViewById(R.id.marital_status);
        motherTongue = findViewById(R.id.mother_tongue);
        religion = findViewById(R.id.religion);
        cast = findViewById(R.id.cast);
        subCast = findViewById(R.id.sub_cast);
        horoscope = findViewById(R.id.horoscope);
        manglik = findViewById(R.id.manglik);
        sect = findViewById(R.id.sect);
        jammat = findViewById(R.id.jammat);
        castLay = findViewById(R.id.cast_lay);
        castLay.setVisibility(View.GONE);
        subCastLay = findViewById(R.id.subcast_lay);
        subCastLay.setVisibility(View.GONE);
        horoscopeLay = findViewById(R.id.horoscope_lay);
        horoscopeLay.setVisibility(View.GONE);
        manglikLay = findViewById(R.id.manglik_lay);
        manglikLay.setVisibility(View.GONE);
        sectLay = findViewById(R.id.sect_lay);
        sectLay.setVisibility(View.GONE);
        jammatLay = findViewById(R.id.jammat_lay);
        jammatLay.setVisibility(View.GONE);
        checkBox = findViewById(R.id.checkbox);
        checkBox.setVisibility(View.GONE);
        haveChildren = findViewById(R.id.have_children);
        childrenLay = findViewById(R.id.children_Lay);
        childrenLay.setVisibility(View.GONE);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);


        getMaritalStatusList();
        getMotherTongueList();
        getReligionList();

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                RegistrationActivity3.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Toast.makeText(getApplicationContext(), "Success", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(RegistrationActivity3.this, LoginActivity.class);
//                startActivity(intent);

                if (marital_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Marital Status", Toast.LENGTH_SHORT).show();
                }else if (mothertongue_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Mother Tongue", Toast.LENGTH_SHORT).show();
                }else if (religion_id.equals("")){
                    Toast.makeText(getApplicationContext(), "Select Religion", Toast.LENGTH_SHORT).show();
                }else{
                    RegistrationApi3();
                }
            }
        });

        maritalStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowMaritalPopup();
            }
        });
        motherTongue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowMotherTonguePopup();
            }
        });
        religion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowReligionPopup();
            }
        });

        cast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowCastePopup();
            }
        });

        horoscope.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowHoroscopePopup();
            }
        });

        manglik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowManglikPopup();
            }
        });

        sect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowSectPopup();
            }
        });

        jammat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowJammatPopup();
            }
        });

        subCast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowSubCastePopup();
            }
        });

        haveChildren.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowChildrenPopup();
            }
        });

        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b){
                    check = "1";
                }else{
                    check = "0";
                }
            }
        });
    }


    private void getMaritalStatusList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<MaritalStatusModel> call = serviceApi.getMaritalStatus("");
        call.enqueue(new Callback<MaritalStatusModel>() {
            @Override
            public void onResponse(Call<MaritalStatusModel> call, Response<MaritalStatusModel> response) {
                if (response.body().getStatus()) {
                    maritalStatus.setEnabled(true);
                    mMaritalStatusList = response.body().getMaritalstatusResp();

                } else {
                    Toast.makeText(getApplicationContext(), "No found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<MaritalStatusModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getMotherTongueList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<MotherTongueModel> call = serviceApi.getMotherTongue("");
        call.enqueue(new Callback<MotherTongueModel>() {
            @Override
            public void onResponse(Call<MotherTongueModel> call, Response<MotherTongueModel> response) {
                if (response.body().getStatus()) {
                    mMotherTongueList = response.body().getMothertongueResp();
                    motherTongue.setEnabled(true);
                    mFilter = new ArrayList<>();
                    for(int i=0; i<mMotherTongueList.size(); i++)
                    {
                        FilterModel filter = new FilterModel(mMotherTongueList.get(i).getId(), "", mMotherTongueList.get(i).getMothertonguecatName(), "parent");
                        mFilter.add(filter);
                        for(int j=0; j<mMotherTongueList.get(i).getMothertongueList().size();j++){
                            FilterModel cFilter = new FilterModel(mMotherTongueList.get(i).getId(),mMotherTongueList.get(i).getMothertongueList().get(j).getMtcatId(),mMotherTongueList.get(i).getMothertongueList().get(j).getMothertongueName(),"child");
                            mFilter.add(cFilter);
                        }
                    }

                    Log.d("LIST..",mFilter.toString());

                } else {
                    Toast.makeText(getApplicationContext(), "No Qualification found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<MotherTongueModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getReligionList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<ReligionModel> call = serviceApi.getReligion("");
        call.enqueue(new Callback<ReligionModel>() {
            @Override
            public void onResponse(Call<ReligionModel> call, Response<ReligionModel> response) {
                if (response.body().getStatus()) {
                    mReligionList = response.body().getReligionResp();
                    religion.setEnabled(true);
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ReligionModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getReligionDetailsList(String id, String name) {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<ReligionDetailModel> call = serviceApi.getReligionDetail(id);
        castLay.setVisibility(View.GONE);
        horoscopeLay.setVisibility(View.GONE);
        manglikLay.setVisibility(View.GONE);
        sectLay.setVisibility(View.GONE);
        jammatLay.setVisibility(View.GONE);
        checkBox.setVisibility(View.GONE);
        subCastLay.setVisibility(View.GONE);
        cast_id="";
        subcast_id="";
        manglik_id="";
        horoscope_id="";
        sect_id="";
        jammat_id="";
        loader.setVisibility(View.VISIBLE);
        call.enqueue(new Callback<ReligionDetailModel>() {
            @Override
            public void onResponse(Call<ReligionDetailModel> call, Response<ReligionDetailModel> response) {
                if (response.body().getStatus()) {
                    loader.setVisibility(View.GONE);
                    mCastList = response.body().getReligiondetailResp().getCastelist();
                    mHoroscopeList = response.body().getReligiondetailResp().getHoroscopeoption();
                    mJammatList = response.body().getReligiondetailResp().getJammatlist();
                    mSectList = response.body().getReligiondetailResp().getSeclist();
                    mManglikList = response.body().getReligiondetailResp().getManglikoption();
                    if(mHoroscopeList.size()!=0){
                        horoscopeLay.setVisibility(View.VISIBLE);
                    }
                    if(mManglikList.size()!=0){
                        manglikLay.setVisibility(View.VISIBLE);
                    }
                    if (mSectList.size()!=0){
                        sectLay.setVisibility(View.VISIBLE);
                    }
                    if(mCastList.size()!=0){
                        if(!name.equalsIgnoreCase("muslim")){
                            castLay.setVisibility(View.VISIBLE);
                            checkBox.setVisibility(View.VISIBLE);
                        }
                    }
                    jammatLay.setVisibility(View.GONE);


                } else {
                    loader.setVisibility(View.GONE);
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ReligionDetailModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                loader.setVisibility(View.GONE);
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getSubCastList(String id) {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<SubCastModel> call = serviceApi.getSubCast(id);
        subCastLay.setVisibility(View.GONE);

        call.enqueue(new Callback<SubCastModel>() {
            @Override
            public void onResponse(Call<SubCastModel> call, Response<SubCastModel> response) {
                if (response.body().getStatus()) {
                    mSubCastList = response.body().getSubcasteList();
                    if (mSubCastList.size()!=0){
                        subCastLay.setVisibility(View.VISIBLE);
                    }
                } else {
                    Toast.makeText(getApplicationContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SubCastModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
                subCastLay.setVisibility(View.GONE);
            }
        });
    }

    private void RegistrationApi3() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<RegistrationModel3> call = serviceApi.doRegistration3(preferences.getReg_id(), "3", marital_id, children_id, mothertongue_id, religion_id, cast_id, subcast_id, sect_id, jammat_id, check, horoscope_id, manglik_id, "");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<RegistrationModel3>() {
                @Override
                public void onResponse(Call<RegistrationModel3> call, Response<RegistrationModel3> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus() == true) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            MyPreferences.getInstance(getApplicationContext()).saveReg(preferences.getReg_id(), "3");
                            MyPreferences.getInstance(getApplicationContext()).saveUpdateId3(response.body().getRegisterf3Resp().getId());
                            Intent intent = new Intent(RegistrationActivity3.this, LoginActivity.class);
                            startActivity(intent);
                        } else {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<RegistrationModel3> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    BottomSheetDialog bottomMaritalDialog;
    private void ShowMaritalPopup() {
        bottomMaritalDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomMaritalDialog.setContentView(R.layout.state_list_ddl);
        bottomMaritalDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomMaritalDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        EditText mTxtSearch = bottomMaritalDialog.findViewById(R.id.search_list);
        TextView mTxtHeaderText = bottomMaritalDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Marital Status");

        RecyclerView rv = bottomMaritalDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mMaritalStatusList.size() != 0) {
                MaritalStatusAdapter adapter = new MaritalStatusAdapter(getApplicationContext(), mMaritalStatusList, RegistrationActivity3.this);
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
        bottomMaritalDialog.show();
    }


    BottomSheetDialog bottomMotherTongueDialog;
    private void ShowMotherTonguePopup() {
        bottomMotherTongueDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomMotherTongueDialog.setContentView(R.layout.state_list_ddl);
        bottomMotherTongueDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomMotherTongueDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomMotherTongueDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomMotherTongueDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Mother Tongue");

        RecyclerView rv = bottomMotherTongueDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mFilter.size() != 0) {
                MotherTongueAdapter adapter = new MotherTongueAdapter(getApplicationContext(), mFilter, RegistrationActivity3.this);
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

        bottomMotherTongueDialog.show();
    }


    BottomSheetDialog bottomReligionDialog;
    private void ShowReligionPopup() {
        bottomReligionDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomReligionDialog.setContentView(R.layout.state_list_ddl);
        bottomReligionDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomReligionDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomReligionDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomReligionDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Religion");

        RecyclerView rv = bottomReligionDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mReligionList.size() != 0) {
                ReligionAdapter adapter = new ReligionAdapter(getApplicationContext(), mReligionList, RegistrationActivity3.this);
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
        bottomReligionDialog.show();
    }


    BottomSheetDialog bottomCasteDialog;
    private void ShowCastePopup() {
        bottomCasteDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomCasteDialog.setContentView(R.layout.state_list_ddl);
        bottomCasteDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomCasteDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomCasteDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomCasteDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Caste");

        RecyclerView rv = bottomCasteDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mCastList.size() != 0) {
                CasteAdapter adapter = new CasteAdapter(getApplicationContext(), mCastList, RegistrationActivity3.this);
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
        bottomCasteDialog.show();
    }

    BottomSheetDialog bottomSubCasteDialog;
    private void ShowSubCastePopup() {
        bottomSubCasteDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomSubCasteDialog.setContentView(R.layout.state_list_ddl);
        bottomSubCasteDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomSubCasteDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomSubCasteDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomSubCasteDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Sub Caste");

        RecyclerView rv = bottomSubCasteDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            if (mSubCastList.size() != 0) {
                SubCastAdapter adapter = new SubCastAdapter(getApplicationContext(), mSubCastList, RegistrationActivity3.this);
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
        bottomSubCasteDialog.show();
    }

    BottomSheetDialog bottomHoroscopeDialog;
    private void ShowHoroscopePopup() {
        bottomHoroscopeDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomHoroscopeDialog.setContentView(R.layout.state_list_ddl);
        bottomHoroscopeDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomHoroscopeDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomHoroscopeDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomHoroscopeDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Horoscope");

        RecyclerView rv = bottomHoroscopeDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mHoroscopeList.size() != 0) {
                HoroscopeAdapter adapter = new HoroscopeAdapter(getApplicationContext(), mHoroscopeList, RegistrationActivity3.this);
                rv.setAdapter(adapter);
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);

        bottomHoroscopeDialog.show();
    }

    BottomSheetDialog bottomManglikDialog;
    private void ShowManglikPopup() {
        bottomManglikDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomManglikDialog.setContentView(R.layout.state_list_ddl);
        bottomManglikDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomManglikDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomManglikDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomManglikDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Manglik");

        RecyclerView rv = bottomManglikDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mManglikList.size() != 0) {
                ManglikAdapter adapter = new ManglikAdapter(getApplicationContext(), mManglikList, RegistrationActivity3.this);
                rv.setAdapter(adapter);
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomManglikDialog.show();
    }

    BottomSheetDialog bottomSectDialog;
    private void ShowSectPopup() {
        bottomSectDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomSectDialog.setContentView(R.layout.state_list_ddl);
        bottomSectDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomSectDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomSectDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomSectDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Sect");

        RecyclerView rv = bottomSectDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mSectList.size() != 0) {
                SectAdapter adapter = new SectAdapter(getApplicationContext(), mSectList, RegistrationActivity3.this);
                rv.setAdapter(adapter);
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomSectDialog.show();
    }

    BottomSheetDialog bottomJammatDialog;
    private void ShowJammatPopup() {
        bottomJammatDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomJammatDialog.setContentView(R.layout.state_list_ddl);
        bottomJammatDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomJammatDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomJammatDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomJammatDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Jammat");

        RecyclerView rv = bottomJammatDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        try {
            if (mJammatList.size() != 0) {
                JammatAdapter adapter = new JammatAdapter(getApplicationContext(), mJammatList, RegistrationActivity3.this);
                rv.setAdapter(adapter);
            }
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomJammatDialog.show();
    }

    BottomSheetDialog bottomChildrenDialog;
    private void ShowChildrenPopup() {
        bottomChildrenDialog = new BottomSheetDialog(RegistrationActivity3.this);
        bottomChildrenDialog.setContentView(R.layout.state_list_ddl);
        bottomChildrenDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomChildrenDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomChildrenDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomChildrenDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText("Have Children");

        RecyclerView rv = bottomChildrenDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            ChildrenAdapter adapter = new ChildrenAdapter(getApplicationContext(), childrenOption, RegistrationActivity3.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomChildrenDialog.show();
    }

    public void callBackPressed(View view){
        onBackPressed();
    }

    public void OnMaritalClick(String id, String name) {
        marital_id = name;
        maritalStatus.setText(name);
        if(id.equals("1")){
            children_id="";
            childrenLay.setVisibility(View.GONE);
        }else{
            children_id = "";
            childrenLay.setVisibility(View.VISIBLE);
        }
        bottomMaritalDialog.dismiss();
    }

    public void OnMotherTongueClick(String id, String name) {
        mothertongue_id = name;
        motherTongue.setText(name);
        bottomMotherTongueDialog.dismiss();
    }

    public void OnReligionClick(String id, String name) {
        religion_id = name;
        religion.setText(name);
        getReligionDetailsList(id, name);
        bottomReligionDialog.dismiss();
    }

    public void OnCastClick(String id, String name) {
        cast_id = name;
        cast.setText(name);
        getSubCastList(id);
        bottomCasteDialog.dismiss();
    }

    public void OnHoroscopeClick(String id, String name) {
        horoscope_id = name;
        horoscope.setText(name);
        bottomHoroscopeDialog.dismiss();
    }

    public void OnManglikClick(String id, String name) {
        manglik_id = name;
        manglik.setText(name);
        bottomManglikDialog.dismiss();
    }

    public void OnSectClick(String id, String name) {
        sect_id = name;
        sect.setText(name);
        if(id.equals("2")){
            jammatLay.setVisibility(View.VISIBLE);
            castLay.setVisibility(View.VISIBLE);
            jammat_id = "";
            checkBox.setVisibility(View.GONE);
        }else{
            jammat_id = "";
            jammatLay.setVisibility(View.GONE);
        }
        bottomSectDialog.dismiss();
    }

    public void OnJammatClick(String id, String name) {
        jammat_id = name;
        jammat.setText(name);
        bottomJammatDialog.dismiss();
    }

    public void OnSubCastClick(String id, String name) {
        subcast_id = name;
        subCast.setText(name);
        bottomSubCasteDialog.dismiss();
    }

    public void OnChildrenClick(String id,String name) {
        children_id = name;
        haveChildren.setText(name);
        bottomChildrenDialog.dismiss();
    }
}