package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.AgeAdapter;
import com.chaurasiamarriage.Adapter.CheckedListAdapter;
import com.chaurasiamarriage.Adapter.MinMaxHeightAdapter;
import com.chaurasiamarriage.Adapter.MinMaxIncomeAdapter;
import com.chaurasiamarriage.Adapter.MultiCountryAdapter;
import com.chaurasiamarriage.Adapter.MultiEducationAdapter;
import com.chaurasiamarriage.Adapter.MultiManglikAdapter;
import com.chaurasiamarriage.Adapter.MultiOccupationAdapter;
import com.chaurasiamarriage.Adapter.MultiReligionAdapter;
import com.chaurasiamarriage.Adapter.MultilanguageAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.CountryRequest;
import com.chaurasiamarriage.Model.request.HeightModel;
import com.chaurasiamarriage.Model.request.IncomeRangeModel;
import com.chaurasiamarriage.Model.request.IsLanguagesModel;
import com.chaurasiamarriage.Model.request.OccupationModel;
import com.chaurasiamarriage.Model.request.QualificationModel;
import com.chaurasiamarriage.Model.request.ReligionModel;
import com.chaurasiamarriage.Model.response.Country;
import com.chaurasiamarriage.Model.response.FilterModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.CreateForActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.skydoves.elasticviews.ElasticButton;
import com.skydoves.elasticviews.ElasticImageView;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ExploreActivity extends AppCompatActivity {
    ImageView drawer;
    ElasticButton search;
    ProgressBar loader;
    EditText aboutPartner;
    LinearLayout top, top2, cityLay, castLay;
    String type ="";
    TextView minAge, maxAge, minHeight, maxHeight, minIncome, maxIncome, maritalStatus, religion, cast, motherTongue, country, state, manglik, diet, education, occupation;
    String[] ageList = {
            "21","22","23","24","25","26","27","28","29","30","31","32","33","34","35","36","37","38","39","40","41","42","43","44","45","46","47","48","49","50","51","52","53","54","55","56","57","58","59","60","61","62","63","64","65","66","67","68","69","70"
    };
    String[] manglikList = {"Dosen't Matter","Manglik","Non Manglik","Angshik(partial manglik)"};
    String[] dietList = {"Dosen't Matter","Vegetarian","Non Vegetarian","Jain","Eggetarian"};
    String strminage, strmaxage, strminheight, strmaxheight, strminincome, strmaxincome;
    List<String> strReligionList, strLanguageList, strCountryList, strmanglikList, strDietList, strQualificationList, strOccupationList;
    List<HeightModel.HightlistResp> mHeightList;
    List<ReligionModel.ReligionResp> mReligionList;
    List<IsLanguagesModel.LanguageResp> mLanguagesList;
    List<Country> mCountryList;
    List<IncomeRangeModel.EmployedinResp> mIncomeList;
    List<QualificationModel.QualificationResp> mQalificationList;
    List<OccupationModel.OccupationResp> mOccupationList;
    List<FilterModel> mFilter, mFilterQual;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);
        getSupportActionBar().hide();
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
        drawer = findViewById(R.id.drawer);
        search = findViewById(R.id.search);
        top = findViewById(R.id.top);
        top2 = findViewById(R.id.top_2);
        minAge = findViewById(R.id.min_age);
        maxAge = findViewById(R.id.max_age);
        minHeight = findViewById(R.id.min_height);
        maxHeight = findViewById(R.id.max_height);
        minIncome = findViewById(R.id.min_income);
        maxIncome = findViewById(R.id.max_income);
        maritalStatus = findViewById(R.id.marital_status);
        religion = findViewById(R.id.religion);
        cast = findViewById(R.id.cast);
        motherTongue = findViewById(R.id.mother_tongue);
        country = findViewById(R.id.country);
        state = findViewById(R.id.state);
        manglik = findViewById(R.id.manglik);
        diet = findViewById(R.id.diet);
        education = findViewById(R.id.education);
        occupation = findViewById(R.id.occupation);
        cityLay = findViewById(R.id.cityLay);
        castLay = findViewById(R.id.castLay);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        aboutPartner = findViewById(R.id.about_partner);

        type = getIntent().getStringExtra("type");
        if(type.equals("hide")){
            top.setVisibility(View.VISIBLE);
            top2.setVisibility(View.GONE);
        }else if(type.equals("show")){
            top.setVisibility(View.GONE);
            top2.setVisibility(View.VISIBLE);
        }

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                ExploreActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        drawer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                drawerDialog();
            }
        });

        search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (education.getText().toString().isEmpty()){
                    Toast.makeText(ExploreActivity.this, "Enter preferred education", Toast.LENGTH_SHORT).show();
                }else if (occupation.getText().toString().isEmpty()){
                    Toast.makeText(ExploreActivity.this, "Enter preferred occupation", Toast.LENGTH_SHORT).show();
                }else {
                    Intent intent = new Intent(ExploreActivity.this, ExploreProfileActivity.class);
                    intent.putExtra("min_age", strminage);
                    intent.putExtra("max_age", strmaxage);
                    intent.putExtra("religion", new Gson().toJson(strReligionList).toString());
                    intent.putExtra("seclist", "");
                    intent.putExtra("jammatlist", "");
                    intent.putExtra("castelist", "");
                    intent.putExtra("min_height", strminheight);
                    intent.putExtra("max_height", strmaxheight);
                    intent.putExtra("mother_tongue", new Gson().toJson(strLanguageList).toString());
                    intent.putExtra("min_income", strminincome);
                    intent.putExtra("max_income", strmaxincome);
                    intent.putExtra("income_range", maxIncome.getText().toString());
                    intent.putExtra("country", new Gson().toJson(strCountryList).toString());
                    intent.putExtra("state", "");
                    intent.putExtra("city", "");
                    intent.putExtra("all_profileorwithphoto", "1");
                    intent.putExtra("manglik_status", new Gson().toJson(strmanglikList).toString());
                    intent.putExtra("diet", new Gson().toJson(strDietList).toString());
                    intent.putExtra("education", new Gson().toJson(strQualificationList).toString());
                    intent.putExtra("occupation", new Gson().toJson(strOccupationList).toString());
                    intent.putExtra("type", type);
                    intent.putExtra("about_partner", aboutPartner.getText().toString());
                    startActivity(intent);
                }
            }
        });

        minAge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowAgePopup("Min Age", ageList);
            }
        });

        maxAge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowAgePopup("Max Age", ageList);
            }
        });
        minHeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowHeightPopup("Min Height");
            }
        });
        maxHeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowHeightPopup("Max Height");
            }
        });
        religion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowReligionPopup();
            }
        });
        motherTongue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowLanguagePopup();
            }
        });
        country.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowCountryPopup();
            }
        });
        minIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowIncomePopup("Min Income");
            }
        });
        maxIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowIncomePopup("Max Income");
            }
        });
        manglik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowManglikPopup("Manglik Status", manglikList);
            }
        });
        diet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowManglikPopup("Diet", dietList);
            }
        });
        education.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowQualificationPopup();
            }
        });
        occupation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowOccupationPopup();
            }
        });


        getHeightList();
        getCountryList();
    }

    public void drawerDialog() {
        final Dialog dialog;
        dialog = new Dialog(ExploreActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.drawer_layout);
        dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT);
        dialog.getWindow().getAttributes().windowAnimations = R.style.DialogAnimationReport;
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            dialog.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            dialog.getWindow().setStatusBarColor(this.getColor(R.color.black));
        }

        LinearLayout layout2 = dialog.findViewById(R.id.layout_2);
        layout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        ElasticImageView register = dialog.findViewById(R.id.register);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
                startActivity(new Intent(ExploreActivity.this, CreateForActivity.class));
            }
        });

        ElasticImageView login = dialog.findViewById(R.id.login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
                startActivity(new Intent(ExploreActivity.this, LoginActivity.class));
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.TOP);

    }

    public void goToRegistration(View view) {
        startActivity(new Intent(this, CreateForActivity.class));
    }

    public void backPressed(View view) {
        onBackPressed();
    }

    private void getHeightList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<HeightModel> call = serviceApi.getHeightList("");
        call.enqueue(new Callback<HeightModel>() {
            @Override
            public void onResponse(Call<HeightModel> call, Response<HeightModel> response) {
                if (response.body().getStatus()) {
                    mHeightList = response.body().getHightlistResp();
                    getReligionList();
                } else {
                    Toast.makeText(getApplicationContext(), "No Height found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<HeightModel> call, Throwable t) {
                //Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error", t.getLocalizedMessage());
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
                    getLanguageList();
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

    private void getLanguageList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsLanguagesModel> call = serviceApi.getLanguagesKnown("");
        call.enqueue(new Callback<IsLanguagesModel>() {
            @Override
            public void onResponse(Call<IsLanguagesModel> call, Response<IsLanguagesModel> response) {
                if (response.body().getStatus()) {
                    mLanguagesList = response.body().getLanguageResp();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsLanguagesModel> call, Throwable t) {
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
                if (response.body().getStatus()) {
                    mCountryList = response.body().getCountryList();
                    getIncomeList();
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

    private void getIncomeList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IncomeRangeModel> call = serviceApi.getIncomeList("");
        call.enqueue(new Callback<IncomeRangeModel>() {
            @Override
            public void onResponse(Call<IncomeRangeModel> call, Response<IncomeRangeModel> response) {
                if (response.body().getStatus()) {
                    mIncomeList = response.body().getEmployedinResp();
                    getQualificationList();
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

    private void getQualificationList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<QualificationModel> call = serviceApi.getQualificationList("");
        call.enqueue(new Callback<QualificationModel>() {
            @Override
            public void onResponse(Call<QualificationModel> call, Response<QualificationModel> response) {
                if (response.body().getStatus()) {
                    mQalificationList = response.body().getQualificationResp();
                    mFilterQual = new ArrayList<>();
                    for(int i=0; i<mQalificationList.size(); i++)
                    {
                        FilterModel filter = new FilterModel(mQalificationList.get(i).getId(), "", mQalificationList.get(i).getQualificationcatgName(), "parent");
                        mFilterQual.add(filter);
                        for(int j=0; j<mQalificationList.get(i).getQualificationList().size();j++){
                            FilterModel cFilter = new FilterModel(mQalificationList.get(i).getId(),mQalificationList.get(i).getQualificationList().get(j).getId(),mQalificationList.get(i).getQualificationList().get(j).getQualificationName(),"child");
                            mFilterQual.add(cFilter);
                        }
                    }
                    getOccupationList();
                    Log.d("LIST..",mFilterQual.toString());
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

    private void getOccupationList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<OccupationModel> call = serviceApi.getOccupationList("");
        call.enqueue(new Callback<OccupationModel>() {
            @Override
            public void onResponse(Call<OccupationModel> call, Response<OccupationModel> response) {
                if (response.body().getStatus()) {
                    mOccupationList = response.body().getOccupationResp();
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

    BottomSheetDialog bottomAgeDialog;
    private void ShowAgePopup(String type, String[] list) {
        bottomAgeDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomAgeDialog.setContentView(R.layout.state_list_ddl);
        bottomAgeDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomAgeDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomAgeDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomAgeDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText(type);

        RecyclerView rv = bottomAgeDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            AgeAdapter adapter = new AgeAdapter(getApplicationContext(), list, ExploreActivity.this, type);
            rv.setAdapter(adapter);
        }catch(Exception e){
            Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomAgeDialog.show();
    }

    BottomSheetDialog bottomHeightDialog;
    private void ShowHeightPopup(String type) {
        bottomHeightDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomHeightDialog.setContentView(R.layout.state_list_ddl);
        bottomHeightDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomHeightDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomHeightDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Height");

        RecyclerView rv = bottomHeightDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            MinMaxHeightAdapter adapter = new MinMaxHeightAdapter(getApplicationContext(), mHeightList, ExploreActivity.this, type);
            rv.setAdapter(adapter);
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomHeightDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomHeightDialog.show();
    }

    BottomSheetDialog bottomReligionDialog;
    CheckedListAdapter religionadapter;
    private void ShowReligionPopup() {
        bottomReligionDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomReligionDialog.setContentView(R.layout.multiple_select_dialog);
        bottomReligionDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomReligionDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomReligionDialog.findViewById(R.id.header);
        ImageView close = bottomReligionDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Religion");
        EditText search = bottomReligionDialog.findViewById(R.id.search);
        search.setVisibility(View.VISIBLE);

        RecyclerView rv = bottomReligionDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomReligionDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strReligionList = new ArrayList<>();
        religionadapter = new CheckedListAdapter(getApplicationContext(), strReligionList);
        rvLang.setAdapter(religionadapter);

        try {
            MultiReligionAdapter adapter = new MultiReligionAdapter(getApplicationContext(), mReligionList, ExploreActivity.this);
            rv.setAdapter(adapter);

            search.addTextChangedListener(new TextWatcher() {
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

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomReligionDialog.dismiss();
            }
        });
        bottomReligionDialog.show();
    }

    BottomSheetDialog bottomLanguageDialog;
    CheckedListAdapter languageadapter;
    private void ShowLanguagePopup() {
        bottomLanguageDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomLanguageDialog.setContentView(R.layout.multiple_select_dialog);
        bottomLanguageDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomLanguageDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomLanguageDialog.findViewById(R.id.header);
        ImageView close = bottomLanguageDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Religion");
        EditText search = bottomLanguageDialog.findViewById(R.id.search);
        search.setVisibility(View.VISIBLE);

        RecyclerView rv = bottomLanguageDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomLanguageDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strLanguageList = new ArrayList<>();
        languageadapter = new CheckedListAdapter(getApplicationContext(), strLanguageList);
        rvLang.setAdapter(languageadapter);

        try {
            MultilanguageAdapter adapter = new MultilanguageAdapter(getApplicationContext(), mLanguagesList, ExploreActivity.this);
            rv.setAdapter(adapter);

            search.addTextChangedListener(new TextWatcher() {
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

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomLanguageDialog.dismiss();
            }
        });
        bottomLanguageDialog.show();
    }

    BottomSheetDialog bottomCountryDialog;
    CheckedListAdapter countryadapter;
    private void ShowCountryPopup() {
        bottomCountryDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomCountryDialog.setContentView(R.layout.multiple_select_dialog);
        bottomCountryDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomCountryDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomCountryDialog.findViewById(R.id.header);
        ImageView close = bottomCountryDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Country");
        EditText search = bottomCountryDialog.findViewById(R.id.search);
        search.setVisibility(View.VISIBLE);

        RecyclerView rv = bottomCountryDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomCountryDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strCountryList = new ArrayList<>();
        countryadapter = new CheckedListAdapter(getApplicationContext(), strCountryList);
        rvLang.setAdapter(countryadapter);

        try {
            MultiCountryAdapter adapter = new MultiCountryAdapter(getApplicationContext(), mCountryList, ExploreActivity.this);
            rv.setAdapter(adapter);

            search.addTextChangedListener(new TextWatcher() {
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

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomCountryDialog.dismiss();
            }
        });
        bottomCountryDialog.show();
    }

    BottomSheetDialog bottomIncomeDialog;
    private void ShowIncomePopup(String type) {
        bottomIncomeDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomIncomeDialog.setContentView(R.layout.state_list_ddl);
        bottomIncomeDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomIncomeDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomIncomeDialog.findViewById(R.id.header);
        mTxtHeaderText.setText("Select Income");

        RecyclerView rv = bottomIncomeDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            MinMaxIncomeAdapter adapter = new MinMaxIncomeAdapter(getApplicationContext(), mIncomeList, ExploreActivity.this, type);
            rv.setAdapter(adapter);
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
        EditText mTxtSearch = bottomIncomeDialog.findViewById(R.id.search_list);
        mTxtSearch.setVisibility(View.GONE);

        bottomIncomeDialog.show();
    }

    BottomSheetDialog bottomManglikDialog;
    CheckedListAdapter manglikadapter, dietadapter;
    private void ShowManglikPopup(String type, String[] list) {
        bottomManglikDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomManglikDialog.setContentView(R.layout.multiple_select_dialog);
        bottomManglikDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomManglikDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomManglikDialog.findViewById(R.id.header);
        ImageView close = bottomManglikDialog.findViewById(R.id.close);
        mTxtHeaderText.setText(type);

        RecyclerView rv = bottomManglikDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomManglikDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        if (type.equals("Manglik Status")) {
            strmanglikList = new ArrayList<>();
            manglikadapter = new CheckedListAdapter(getApplicationContext(), strmanglikList);
            rvLang.setAdapter(manglikadapter);
        }else if(type.equals("Diet")){
            strDietList = new ArrayList<>();
            dietadapter = new CheckedListAdapter(getApplicationContext(), strDietList);
            rvLang.setAdapter(dietadapter);
        }else{}


        try {
            MultiManglikAdapter adapter = new MultiManglikAdapter(getApplicationContext(), list, ExploreActivity.this, type);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomManglikDialog.dismiss();
            }
        });
        bottomManglikDialog.show();
    }

    BottomSheetDialog bottomQualificationDialog;
    CheckedListAdapter qualificationadapter;
    private void ShowQualificationPopup() {
        bottomQualificationDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomQualificationDialog.setContentView(R.layout.multiple_select_dialog);
        bottomQualificationDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomQualificationDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomQualificationDialog.findViewById(R.id.header);
        ImageView close = bottomQualificationDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Qualification");
        EditText search = bottomQualificationDialog.findViewById(R.id.search);
        search.setVisibility(View.VISIBLE);

        RecyclerView rv = bottomQualificationDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomQualificationDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strQualificationList = new ArrayList<>();
        qualificationadapter = new CheckedListAdapter(getApplicationContext(), strQualificationList);
        rvLang.setAdapter(qualificationadapter);

        try {
            MultiEducationAdapter adapter = new MultiEducationAdapter(getApplicationContext(), mFilterQual, ExploreActivity.this);
            rv.setAdapter(adapter);

            search.addTextChangedListener(new TextWatcher() {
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

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomQualificationDialog.dismiss();
            }
        });
        bottomQualificationDialog.show();
    }

    BottomSheetDialog bottomOccupationDialog;
    CheckedListAdapter occupationadapter;
    private void ShowOccupationPopup() {
        bottomOccupationDialog = new BottomSheetDialog(ExploreActivity.this);
        bottomOccupationDialog.setContentView(R.layout.multiple_select_dialog);
        bottomOccupationDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomOccupationDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomOccupationDialog.findViewById(R.id.header);
        ImageView close = bottomOccupationDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Qualification");
        EditText search = bottomOccupationDialog.findViewById(R.id.search);
        search.setVisibility(View.VISIBLE);

        RecyclerView rv = bottomOccupationDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomOccupationDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(ExploreActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strOccupationList = new ArrayList<>();
        occupationadapter = new CheckedListAdapter(getApplicationContext(), strOccupationList);
        rvLang.setAdapter(occupationadapter);

        try {
            MultiOccupationAdapter adapter = new MultiOccupationAdapter(getApplicationContext(), mFilter, ExploreActivity.this);
            rv.setAdapter(adapter);

            search.addTextChangedListener(new TextWatcher() {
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

        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomOccupationDialog.dismiss();
            }
        });
        bottomOccupationDialog.show();
    }






    public void OnMinAgeClick(String id,String name) {
        strminage = name;
        minAge.setText(name + "Years");
        bottomAgeDialog.dismiss();
    }
    public void OnMaxAgeClick(String id,String name) {
        strmaxage = name;
        maxAge.setText(name + "Years");
        bottomAgeDialog.dismiss();
    }
    public void OnMinHeightClick(String id,String name) {
        strminheight = id;
        minHeight.setText(name);
        bottomHeightDialog.dismiss();
    }
    public void OnMaxHeightClick(String id,String name) {
        strmaxheight = id;
        maxHeight.setText(name);
        bottomHeightDialog.dismiss();
    }
    public void OnReligionClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            religionadapter.addNewRow(name);
            religionadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strReligionList).toString());
            for(int i=0;i<strReligionList.size();i++){
                s = s + strReligionList.get(i) + ", " ;
            }
            religion.setText(s);
        }else{
            religionadapter.remove(id, name);
            religionadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strReligionList).toString());
            for(int i=0;i<strReligionList.size();i++){
                s = s + strReligionList.get(i) + ", ";
            }
            religion.setText(s);
        }

        //   castLay.setVisibility(View.VISIBLE);
    }

    public void OnLanguageClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            languageadapter.addNewRow(name);
            languageadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strLanguageList).toString());
            for(int i=0;i<strLanguageList.size();i++){
                s = s + strLanguageList.get(i) + ", " ;
            }
            motherTongue.setText(s);
        }else{
            languageadapter.remove(id, name);
            languageadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strLanguageList).toString());
            for(int i=0;i<strLanguageList.size();i++){
                s = s + strLanguageList.get(i) + ", ";
            }
            motherTongue.setText(s);
        }
    }
    public void OnCountryClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            countryadapter.addNewRow(name);
            countryadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strCountryList).toString());
            for(int i=0;i<strCountryList.size();i++){
                s = s + strCountryList.get(i) + ", " ;
            }
            country.setText(s);
        }else{
            countryadapter.remove(id, name);
            countryadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strCountryList).toString());
            for(int i=0;i<strCountryList.size();i++){
                s = s + strCountryList.get(i) + ", ";
            }
            country.setText(s);
        }
    }
    public void OnMinIncomeClick(String id,String name) {
        strminincome = id;
        minIncome.setText(name);
        bottomIncomeDialog.dismiss();
    }
    public void OnMaxIncomeClick(String id,String name) {
        strmaxincome = id;
        maxIncome.setText(name);
        bottomIncomeDialog.dismiss();
    }
    public void OnManglikClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            manglikadapter.addNewRow(name);
            manglikadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strmanglikList).toString());
            for(int i=0;i<strmanglikList.size();i++){
                s = s + strmanglikList.get(i) + ", " ;
            }
            manglik.setText(s);
        }else{
            manglikadapter.remove(id, name);
            manglikadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strmanglikList).toString());
            for(int i=0;i<strmanglikList.size();i++){
                s = s + strmanglikList.get(i) + ", ";
            }
            manglik.setText(s);
        }
    }
    public void OnDietClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            dietadapter.addNewRow(name);
            dietadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strDietList).toString());
            for(int i=0;i<strDietList.size();i++){
                s = s + strDietList.get(i) + ", " ;
            }
            diet.setText(s);
        }else{
            dietadapter.remove(id, name);
            dietadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strDietList).toString());
            for(int i=0;i<strDietList.size();i++){
                s = s + strDietList.get(i) + ", ";
            }
            diet.setText(s);
        }
    }
    public void OnQualificationClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            qualificationadapter.addNewRow(name);
            qualificationadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strQualificationList).toString());
            for(int i=0;i<strQualificationList.size();i++){
                s = s + strQualificationList.get(i) + ", " ;
            }
            education.setText(s);
        }else{
            qualificationadapter.remove(id, name);
            qualificationadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strQualificationList).toString());
            for(int i=0;i<strQualificationList.size();i++){
                s = s + strQualificationList.get(i) + ", ";
            }
            education.setText(s);
        }
    }
    public void OnOccupationClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            occupationadapter.addNewRow(name);
            occupationadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strOccupationList).toString());
            for(int i=0;i<strOccupationList.size();i++){
                s = s + strOccupationList.get(i) + ", " ;
            }
            occupation.setText(s);
        }else{
            occupationadapter.remove(id, name);
            occupationadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strOccupationList).toString());
            for(int i=0;i<strOccupationList.size();i++){
                s = s + strOccupationList.get(i) + ", ";
            }
            occupation.setText(s);
        }
    }


}