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
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Adapter.CheckedListAdapter;
import com.chaurasiamarriage.Adapter.CuisineAdapter;
import com.chaurasiamarriage.Adapter.DietAdapter;
import com.chaurasiamarriage.Adapter.DressStyleAdapter;
import com.chaurasiamarriage.Adapter.FavBooksAdapter;
import com.chaurasiamarriage.Adapter.FavMusicAdapter;
import com.chaurasiamarriage.Adapter.HobbiesAdapter;
import com.chaurasiamarriage.Adapter.InterestsAdapter;
import com.chaurasiamarriage.Adapter.LanguageAdapter;
import com.chaurasiamarriage.Adapter.SportsAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.IsCuisineModel;
import com.chaurasiamarriage.Model.request.IsDressStyleModel;
import com.chaurasiamarriage.Model.request.IsFavBookModel;
import com.chaurasiamarriage.Model.request.IsFavMusicModel;
import com.chaurasiamarriage.Model.request.IsHobbiesModel;
import com.chaurasiamarriage.Model.request.IsInterestModel;
import com.chaurasiamarriage.Model.request.IsLanguagesModel;
import com.chaurasiamarriage.Model.request.IsSportsModel;
import com.chaurasiamarriage.Model.request.SaveLifeStyleModel;
import com.chaurasiamarriage.Model.response.LifeStyleResponse;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.skydoves.elasticviews.ElasticButton;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LifestyleActivity extends AppCompatActivity {
    private ProgressBar loader;
    RadioGroup rgPets, rgHouse, rgCar;
    ElasticButton save;
    TextView languages, hobbies, interests, music, books, dressStyle, sports, cuisine, diet, drinking, smoking, bloodGroup;
    EditText  food,  movies, reads, tvShows, vacation;
    String strpets="", strhouse="", strcar="", strdiet="", strdrinking="", strsmoking="", strbloodgroup="";
    String[] dietList = {"Vegetarian","Non Vegetarian","Jain","Eggetarian"};
    String[] drinkSmokeList = {"Yes","No","Occasionally"};
    String[] bloodGroupList = {"A+","A-","B+","B-","O+","O-","AB+","AB-"};
    List<String> strlanguageList, strhobbiesList, strinterestList, strfavmusicList, strfavbookList, strdressstyle, strcuisine, strsports;
    String strfood = "";
    List<IsHobbiesModel.HobbiesoptResp> hobbiesList;
    List<IsInterestModel.InterestoptResp> interestList;
    List<IsFavMusicModel.FavmusicoptResp> favMusicList;
    List<IsFavBookModel.FavbookoptResp> favBookList;
    List<IsLanguagesModel.LanguageResp> laguageL;
    List<IsDressStyleModel.DressstyleoptResp> dressstyleList;
    List<IsCuisineModel.CuisineoptResp> cuisineList;
    List<IsSportsModel.SportoptResp> sportsList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifestyle);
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
        rgPets = findViewById(R.id.pets);
        rgHouse = findViewById(R.id.house);
        rgCar = findViewById(R.id.car);
        languages = findViewById(R.id.languages);
        food = findViewById(R.id.food_cook);
        hobbies = findViewById(R.id.hobbies);
        interests = findViewById(R.id.interests);
        music = findViewById(R.id.music);
        books = findViewById(R.id.books);
        dressStyle = findViewById(R.id.dressstyle);
        sports = findViewById(R.id.sports);
        cuisine = findViewById(R.id.cuisine);
        movies = findViewById(R.id.movies);
        reads = findViewById(R.id.reads);
        tvShows = findViewById(R.id.tv_shows);
        vacation = findViewById(R.id.vacation);
        diet = findViewById(R.id.diet);
        drinking = findViewById(R.id.drinking);
        smoking = findViewById(R.id.smoking);
        save = findViewById(R.id.save);
        bloodGroup = findViewById(R.id.blood_group);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                LifestyleActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        findViewById(R.id.back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        LifeStyleApi();

        rgPets.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.pets_yes) {
                    strpets = "1";
                } else if (radioGroup.getCheckedRadioButtonId() == R.id.pets_no) {
                    strpets = "0";
                } else {
                    strpets = "";
                }
                Log.d("Pets", "" + strpets);
            }
        });

        rgHouse.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.house_yes) {
                    strhouse = "1";
                } else if (radioGroup.getCheckedRadioButtonId() == R.id.house_no) {
                    strhouse = "0";
                } else {
                    strhouse = "";
                }
                Log.d("House", "" + strhouse);
            }
        });

        rgCar.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (radioGroup.getCheckedRadioButtonId() == R.id.car_yes) {
                    strcar = "1";
                } else if (radioGroup.getCheckedRadioButtonId() == R.id.car_no) {
                    strcar = "0";
                } else {
                    strcar = "";
                }
                Log.d("Car", "" + strcar);
            }
        });

        diet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDietPopup("Dietary Habits", dietList);
            }
        });

        drinking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDietPopup("Drinking Habits", drinkSmokeList);
            }
        });

        smoking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDietPopup("Smoking Habits", drinkSmokeList);
            }
        });
        bloodGroup.setOnClickListener(view -> {
            ShowDietPopup("Blood Group", bloodGroupList);
        });
        languages.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowLanguagePopup();
            }
        });

        hobbies.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowHobbiesPopup();
            }
        });

        interests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowInterestsPopup();
            }
        });

        music.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowMusicPopup();
            }
        });

        books.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowBooksPopup();
            }
        });

        dressStyle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDressstylePopup();
            }
        });

        cuisine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowCuisinePopup();
            }
        });

        sports.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowSportsPopup();
            }
        });



        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SaveLifeStyleApi();
            }
        });

        getLanguageList();
        getHobbiesList();
        getFavMusicList();
    }

    private void getHobbiesList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsHobbiesModel> call = serviceApi.getHobbies("");
        call.enqueue(new Callback<IsHobbiesModel>() {
            @Override
            public void onResponse(Call<IsHobbiesModel> call, Response<IsHobbiesModel> response) {
                if (response.body().getStatus()) {
                    hobbies.setEnabled(true);
                    hobbiesList = response.body().getHobbiesoptResp();
                    getInterestList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsHobbiesModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getInterestList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsInterestModel> call = serviceApi.getInterest("");
        call.enqueue(new Callback<IsInterestModel>() {
            @Override
            public void onResponse(Call<IsInterestModel> call, Response<IsInterestModel> response) {
                if (response.body().getStatus()) {
                    interests.setEnabled(true);
                    interestList = response.body().getInterestoptResp();

                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsInterestModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getFavMusicList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsFavMusicModel> call = serviceApi.getFavMusic("");
        call.enqueue(new Callback<IsFavMusicModel>() {
            @Override
            public void onResponse(Call<IsFavMusicModel> call, Response<IsFavMusicModel> response) {
                if (response.body().getStatus()) {
                    music.setEnabled(true);
                    favMusicList = response.body().getFavmusicoptResp();

                    getFavBookList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsFavMusicModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getFavBookList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsFavBookModel> call = serviceApi.getFavBooks("");
        call.enqueue(new Callback<IsFavBookModel>() {
            @Override
            public void onResponse(Call<IsFavBookModel> call, Response<IsFavBookModel> response) {
                if (response.body().getStatus()) {
                    books.setEnabled(true);
                    favBookList = response.body().getFavbookoptResp();

                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsFavBookModel> call, Throwable t) {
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
                    languages.setEnabled(true);
                    laguageL = response.body().getLanguageResp();
                    getDressStyleList();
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

    private void getDressStyleList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsDressStyleModel> call = serviceApi.getDressStyle("");
        call.enqueue(new Callback<IsDressStyleModel>() {
            @Override
            public void onResponse(Call<IsDressStyleModel> call, Response<IsDressStyleModel> response) {
                if (response.body().getStatus()) {
                    dressStyle.setEnabled(true);
                    dressstyleList = response.body().getDressstyleoptResp();
                    getCuisineList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsDressStyleModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getCuisineList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsCuisineModel> call = serviceApi.getCuisine("");
        call.enqueue(new Callback<IsCuisineModel>() {
            @Override
            public void onResponse(Call<IsCuisineModel> call, Response<IsCuisineModel> response) {
                if (response.body().getStatus()) {
                    cuisine.setEnabled(true);
                    cuisineList = response.body().getCuisineoptResp();
                    getSportsList();
                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsCuisineModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }

    private void getSportsList() {
        ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
        Call<IsSportsModel> call = serviceApi.getSports("");
        call.enqueue(new Callback<IsSportsModel>() {
            @Override
            public void onResponse(Call<IsSportsModel> call, Response<IsSportsModel> response) {
                if (response.body().getStatus()) {
                    sports.setEnabled(true);
                    sportsList = response.body().getSportoptResp();

                } else {
                    Toast.makeText(getApplicationContext(), "Not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<IsSportsModel> call, Throwable t) {
                //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                Log.d("Error",t.getLocalizedMessage());
            }
        });
    }


    BottomSheetDialog bottomDietDialog;
    private void ShowDietPopup(String type, String[] list) {
        bottomDietDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomDietDialog.setContentView(R.layout.state_list_ddl);
        bottomDietDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomDietDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomDietDialog.findViewById(R.id.header);
        EditText mTxtSearch = bottomDietDialog.findViewById(R.id.search_list);
        mTxtHeaderText.setText(type);

        RecyclerView rv = bottomDietDialog.findViewById(R.id.recycler_state);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);

        try {
            DietAdapter adapter = new DietAdapter(getApplicationContext(), list, LifestyleActivity.this, type);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}
        mTxtSearch.setVisibility(View.GONE);
        bottomDietDialog.show();
    }

    BottomSheetDialog bottomLanguageDialog;
    CheckedListAdapter langadapter;
    private void ShowLanguagePopup() {
        bottomLanguageDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomLanguageDialog.setContentView(R.layout.multiple_select_dialog);
        bottomLanguageDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomLanguageDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomLanguageDialog.findViewById(R.id.header);
        ImageView close = bottomLanguageDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Languages Known");

        RecyclerView rv = bottomLanguageDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomLanguageDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strlanguageList = new ArrayList<>();
        langadapter = new CheckedListAdapter(getApplicationContext(), strlanguageList);
        rvLang.setAdapter(langadapter);

        try {
            LanguageAdapter adapter = new LanguageAdapter(getApplicationContext(), laguageL, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomLanguageDialog.dismiss();
            }
        });
        bottomLanguageDialog.show();
    }


    BottomSheetDialog bottomHobbiesDialog;
    CheckedListAdapter hobbieadapter;
    private void ShowHobbiesPopup() {
        bottomHobbiesDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomHobbiesDialog.setContentView(R.layout.multiple_select_dialog);
        bottomHobbiesDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomHobbiesDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomHobbiesDialog.findViewById(R.id.header);
        ImageView close = bottomHobbiesDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Favourite Hobbies");

        RecyclerView rv = bottomHobbiesDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomHobbiesDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strhobbiesList = new ArrayList<>();
        hobbieadapter = new CheckedListAdapter(getApplicationContext(), strhobbiesList);
        rvLang.setAdapter(hobbieadapter);

        try {
            HobbiesAdapter adapter = new HobbiesAdapter(getApplicationContext(), hobbiesList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomHobbiesDialog.dismiss();
            }
        });
        bottomHobbiesDialog.show();
    }

    BottomSheetDialog bottomInterestDialog;
    CheckedListAdapter interestadapter;
    private void ShowInterestsPopup() {
        bottomInterestDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomInterestDialog.setContentView(R.layout.multiple_select_dialog);
        bottomInterestDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomInterestDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomInterestDialog.findViewById(R.id.header);
        ImageView close = bottomInterestDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Interested In");

        RecyclerView rv = bottomInterestDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomInterestDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strinterestList = new ArrayList<>();
        interestadapter = new CheckedListAdapter(getApplicationContext(), strinterestList);
        rvLang.setAdapter(interestadapter);

        try {
            InterestsAdapter adapter = new InterestsAdapter(getApplicationContext(), interestList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomInterestDialog.dismiss();
            }
        });
        bottomInterestDialog.show();
    }

    BottomSheetDialog bottomMusicDialog;
    CheckedListAdapter musicadapter;
    private void ShowMusicPopup() {
        bottomMusicDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomMusicDialog.setContentView(R.layout.multiple_select_dialog);
        bottomMusicDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomMusicDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomMusicDialog.findViewById(R.id.header);
        ImageView close = bottomMusicDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Favourite Music");

        RecyclerView rv = bottomMusicDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomMusicDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strfavmusicList = new ArrayList<>();
        musicadapter = new CheckedListAdapter(getApplicationContext(), strfavmusicList);
        rvLang.setAdapter(musicadapter);

        try {
            FavMusicAdapter adapter = new FavMusicAdapter(getApplicationContext(), favMusicList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomMusicDialog.dismiss();
            }
        });
        bottomMusicDialog.show();
    }


    BottomSheetDialog bottomBooksDialog;
    CheckedListAdapter bookadapter;
    private void ShowBooksPopup() {
        bottomBooksDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomBooksDialog.setContentView(R.layout.multiple_select_dialog);
        bottomBooksDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomBooksDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomBooksDialog.findViewById(R.id.header);
        ImageView close = bottomBooksDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Favourite Books");

        RecyclerView rv = bottomBooksDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomBooksDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strfavbookList = new ArrayList<>();
        bookadapter = new CheckedListAdapter(getApplicationContext(), strfavbookList);
        rvLang.setAdapter(bookadapter);

        try {
            FavBooksAdapter adapter = new FavBooksAdapter(getApplicationContext(), favBookList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomBooksDialog.dismiss();
            }
        });
        bottomBooksDialog.show();
    }

    BottomSheetDialog bottomDressstyleDialog;
    CheckedListAdapter dressstyleadapter;
    private void ShowDressstylePopup() {
        bottomDressstyleDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomDressstyleDialog.setContentView(R.layout.multiple_select_dialog);
        bottomDressstyleDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomDressstyleDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomDressstyleDialog.findViewById(R.id.header);
        ImageView close = bottomDressstyleDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Dressing Style");

        RecyclerView rv = bottomDressstyleDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomDressstyleDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strdressstyle = new ArrayList<>();
        dressstyleadapter = new CheckedListAdapter(getApplicationContext(), strdressstyle);
        rvLang.setAdapter(dressstyleadapter);

        try {
            DressStyleAdapter adapter = new DressStyleAdapter(getApplicationContext(), dressstyleList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomDressstyleDialog.dismiss();
            }
        });
        bottomDressstyleDialog.show();
    }

    BottomSheetDialog bottomCuisineDialog;
    CheckedListAdapter cuisineadapter;
    private void ShowCuisinePopup() {
        bottomCuisineDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomCuisineDialog.setContentView(R.layout.multiple_select_dialog);
        bottomCuisineDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomCuisineDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomCuisineDialog.findViewById(R.id.header);
        ImageView close = bottomCuisineDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Favourite Cuisine");

        RecyclerView rv = bottomCuisineDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomCuisineDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strcuisine = new ArrayList<>();
        cuisineadapter = new CheckedListAdapter(getApplicationContext(), strcuisine);
        rvLang.setAdapter(cuisineadapter);

        try {
            CuisineAdapter adapter = new CuisineAdapter(getApplicationContext(), cuisineList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomCuisineDialog.dismiss();
            }
        });
        bottomCuisineDialog.show();
    }

    BottomSheetDialog bottomSportsDialog;
    CheckedListAdapter sportsadapter;
    private void ShowSportsPopup() {
        bottomSportsDialog = new BottomSheetDialog(LifestyleActivity.this);
        bottomSportsDialog.setContentView(R.layout.multiple_select_dialog);
        bottomSportsDialog.getWindow().findViewById(R.id.contantView).setBackgroundColor(Color.TRANSPARENT);
        bottomSportsDialog.getWindow().setTransitionBackgroundFadeDuration(10000);

        TextView mTxtHeaderText = bottomSportsDialog.findViewById(R.id.header);
        ImageView close = bottomSportsDialog.findViewById(R.id.close);
        mTxtHeaderText.setText("Favourite Sports");

        RecyclerView rv = bottomSportsDialog.findViewById(R.id.recycler_state);
        RecyclerView rvLang = bottomSportsDialog.findViewById(R.id.selected_recyclerview);
        rv.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        rv.setHasFixedSize(true);
        rvLang.setLayoutManager(new LinearLayoutManager(LifestyleActivity.this, LinearLayoutManager.HORIZONTAL, false));
        rvLang.setHasFixedSize(true);

        strsports = new ArrayList<>();
        sportsadapter = new CheckedListAdapter(getApplicationContext(), strsports);
        rvLang.setAdapter(sportsadapter);

        try {
            SportsAdapter adapter = new SportsAdapter(getApplicationContext(), sportsList, LifestyleActivity.this);
            rv.setAdapter(adapter);
        }catch(Exception e){Log.e("Exception",e.getLocalizedMessage());}

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSportsDialog.dismiss();
            }
        });
        bottomSportsDialog.show();
    }



    public void OnDietClick(String id,String name) {
        strdiet = name;
        diet.setText(name);
        bottomDietDialog.dismiss();
    }

    public void OnDrinkingClick(String id,String name) {
        strdrinking = name;
        drinking.setText(name);
        bottomDietDialog.dismiss();
    }

    public void OnSmokingClick(String id,String name) {
        strsmoking = name;
        smoking.setText(name);
        bottomDietDialog.dismiss();
    }
    public void OnBloodgroupClick(String id,String name) {
        strbloodgroup = name;
        bloodGroup.setText(name);
        bottomDietDialog.dismiss();
    }

    public void OnLanguageClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            langadapter.addNewRow(name);
            langadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strlanguageList).toString());
            for(int i=0;i<strlanguageList.size();i++){
                s = s + strlanguageList.get(i) + ", ";
            }
            languages.setText(s);
        }else{
            langadapter.remove(id, name);
            langadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strlanguageList).toString());
            for(int i=0;i<strlanguageList.size();i++){
                s = s + strlanguageList.get(i) + ", ";
            }
            languages.setText(s);
        }
    }

    public void OnHobbiesClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            hobbieadapter.addNewRow(name);
            hobbieadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strhobbiesList).toString());
            for(int i=0;i<strhobbiesList.size();i++){
                s = s + strhobbiesList.get(i) + ", " ;
            }
            hobbies.setText(s);
        }else{
            hobbieadapter.remove(id, name);
            hobbieadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strhobbiesList).toString());
            for(int i=0;i<strhobbiesList.size();i++){
                s = s + strhobbiesList.get(i) + ", ";
            }
            hobbies.setText(s);
        }
    }

    public void OnInterestClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            interestadapter.addNewRow(name);
            interestadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strinterestList).toString());
            for(int i=0;i<strinterestList.size();i++){
                s = s + strinterestList.get(i) + ", " ;
            }
            interests.setText(s);
        }else{
            interestadapter.remove(id, name);
            interestadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strinterestList).toString());
            for(int i=0;i<strinterestList.size();i++){
                s = s + strinterestList.get(i) + ", ";
            }
            interests.setText(s);
        }
    }

    public void OnFavMusicClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            musicadapter.addNewRow(name);
            musicadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strfavmusicList).toString());
            for(int i=0;i<strfavmusicList.size();i++){
                s = s + strfavmusicList.get(i) + ", " ;
            }
            music.setText(s);
        }else{
            musicadapter.remove(id, name);
            musicadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strfavmusicList).toString());
            for(int i=0;i<strfavmusicList.size();i++){
                s = s + strfavmusicList.get(i) + ", ";
            }
            music.setText(s);
        }
    }

    public void OnFavBooksClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            bookadapter.addNewRow(name);
            bookadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strfavbookList).toString());
            for(int i=0;i<strfavbookList.size();i++){
                s = s + strfavbookList.get(i) + ", " ;
            }
            books.setText(s);
        }else{
            bookadapter.remove(id, name);
            bookadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strfavbookList).toString());
            for(int i=0;i<strfavbookList.size();i++){
                s = s + strfavbookList.get(i) + ", ";
            }
            books.setText(s);
        }
    }

    public void OnDressstyleClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            dressstyleadapter.addNewRow(name);
            dressstyleadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strdressstyle).toString());
            for(int i=0;i<strdressstyle.size();i++){
                s = s + strdressstyle.get(i) + ", " ;
            }
            dressStyle.setText(s);
        }else{
            dressstyleadapter.remove(id, name);
            dressstyleadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strdressstyle).toString());
            for(int i=0;i<strdressstyle.size();i++){
                s = s + strdressstyle.get(i) + ", ";
            }
            dressStyle.setText(s);
        }
    }

    public void OnCuisineClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            cuisineadapter.addNewRow(name);
            cuisineadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strcuisine).toString());
            for(int i=0;i<strcuisine.size();i++){
                s = s + strcuisine.get(i) + ", " ;
            }
            cuisine.setText(s);
        }else{
            cuisineadapter.remove(id, name);
            cuisineadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strcuisine).toString());
            for(int i=0;i<strcuisine.size();i++){
                s = s + strcuisine.get(i) + ", ";
            }
            cuisine.setText(s);
        }
    }

    public void OnSportsClick(int id,String name, boolean type) {
        String s="";
        if(type) {
            sportsadapter.addNewRow(name);
            sportsadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strsports).toString());
            for(int i=0;i<strsports.size();i++){
                s = s + strsports.get(i) + ", " ;
            }
            sports.setText(s);
        }else{
            sportsadapter.remove(id, name);
            sportsadapter.notifyDataSetChanged();
            Log.d("List",new Gson().toJson(strsports).toString());
            for(int i=0;i<strsports.size();i++){
                s = s + strsports.get(i) + ", ";
            }
            sports.setText(s);
        }
    }

    private void SaveLifeStyleApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SaveLifeStyleModel> call = serviceApi.saveLifestyle(preferences.getToken(), diet.getText().toString(),drinking.getText().toString(), smoking.getText().toString(), strpets, strhouse, strcar,
                    new Gson().toJson(strlanguageList).toString(), food.getText().toString(), new Gson().toJson(strhobbiesList).toString(),new Gson().toJson(strinterestList).toString(),new Gson().toJson(strfavmusicList).toString(),new Gson().toJson(strfavbookList).toString(),
                    new Gson().toJson(strdressstyle).toString(), new Gson().toJson(strsports).toString(),new Gson().toJson(strcuisine).toString(), movies.getText().toString(), reads.getText().toString(), tvShows.getText().toString(), vacation.getText().toString(),strbloodgroup);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SaveLifeStyleModel>() {
                @Override
                public void onResponse(Call<SaveLifeStyleModel> call, Response<SaveLifeStyleModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            Log.d("response", ""+response.body());
                            finish();
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response", ""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<SaveLifeStyleModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void LifeStyleApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<LifeStyleResponse> call = serviceApi.getLifeStyle(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<LifeStyleResponse>() {
                @Override
                public void onResponse(Call<LifeStyleResponse> call, Response<LifeStyleResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            LifeStyleResponse.LifestyleResp s = response.body().getLifestyleResp();

                            loader.setVisibility(View.GONE);



                            if(s.getOwnahouse().equals("1")){
                                rgHouse.check(R.id.house_yes);
                            }else{
                                rgHouse.check(R.id.house_no);
                            }
                            if(s.getOwanacar().equals("1")){
                                rgCar.check(R.id.car_yes);
                            }else{
                                rgCar.check(R.id.car_no);
                            }
                            if(s.getOpentopets().equals("1")){
                                rgPets.check(R.id.pets_yes);
                            }else{
                                rgPets.check(R.id.pets_yes);
                            }

                            languages.setText(s.getLangSpeak().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            food.setText(s.getFoodicook());
                            hobbies.setText(s.getHobbies().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            interests.setText(s.getInterests().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            music.setText(s.getFavmusic().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            books.setText(s.getFavbooks().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            dressStyle.setText(s.getDressStyle().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            sports.setText(s.getSports().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            cuisine.setText(s.getCuisine().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            movies.setText(s.getMovies());
                            reads.setText(s.getFavRead());
                            tvShows.setText(s.getTvShows());
                            vacation.setText(s.getVacationDestination());
                            drinking.setText(s.getDrinkingHabits());
                            smoking.setText(s.getSmokingHabits());
                            diet.setText(s.getDietaryHabits());
                            bloodGroup.setText(s.getBloodGroup());

                            strhobbiesList = new ArrayList<>();
                            strlanguageList = new ArrayList<>();
                            strinterestList = new ArrayList<>();
                            strfavmusicList = new ArrayList<>();
                            strfavbookList = new ArrayList<>();
                            strdressstyle = new ArrayList<>();
                            strsports = new ArrayList<>();
                            strcuisine = new ArrayList<>();

                            strhobbiesList.add(s.getHobbies());
                            strlanguageList.add(s.getLangSpeak());
                            strinterestList.add(s.getInterests());
                            strfavmusicList.add(s.getFavmusic());
                            strfavbookList.add(s.getFavbooks());
                            strdressstyle.add(s.getDressStyle());
                            strsports.add(s.getSports());
                            strcuisine.add(s.getCuisine());

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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