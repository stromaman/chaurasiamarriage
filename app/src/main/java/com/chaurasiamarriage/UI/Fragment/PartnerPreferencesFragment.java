package com.chaurasiamarriage.UI.Fragment;


import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.PartnerPrefResponse;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ExploreActivity;
import com.chaurasiamarriage.Utils.MyPreferences;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PartnerPreferencesFragment extends Fragment {
    private ProgressBar loader;
    private TextView age, height, residentialStatus, marritalStatus, country, degree, occupation, income, religion, cast , motherTongue, manglik, aboutPartner;
    CardView basicDetailsCard, educationCard, religionCard, aboutCard;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_partner_preferences, container, false);
        loader = view.findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        age = view.findViewById(R.id.age);
        height = view.findViewById(R.id.height);
        residentialStatus = view.findViewById(R.id.residential_status);
        marritalStatus = view.findViewById(R.id.marital_status);
        country = view.findViewById(R.id.country);
        degree  = view.findViewById(R.id.degree);
        occupation = view.findViewById(R.id.occupation);
        income = view.findViewById(R.id.income);
        religion = view.findViewById(R.id.religion);
        cast = view.findViewById(R.id.cast);
        motherTongue = view.findViewById(R.id.mother_tongue);
        manglik = view.findViewById(R.id.manglik);
        basicDetailsCard = view.findViewById(R.id.basic_details_card);
        educationCard = view.findViewById(R.id.education_card);
        religionCard = view.findViewById(R.id.religion_card);
        aboutCard = view.findViewById(R.id.about_card);
        aboutPartner = view.findViewById(R.id.about_partner);

        basicDetailsCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToSearch();
            }
        });

        educationCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToSearch();
            }
        });


        religionCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToSearch();
            }
        });


        aboutCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToSearch();
            }
        });

        PartnerPrefApi();
        return view;
    }

    public void goToSearch(){
        Intent intent = new Intent(getContext(), ExploreActivity.class);
        intent.putExtra("type","show");
        startActivity(intent);
    }

    @Override
    public void onResume() {
        super.onResume();
        PartnerPrefApi();
    }

    private void PartnerPrefApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<PartnerPrefResponse> call = serviceApi.partnrePref(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<PartnerPrefResponse>() {
                @Override
                public void onResponse(Call<PartnerPrefResponse> call, Response<PartnerPrefResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            PartnerPrefResponse.Preference s = response.body().getPreference();

                            loader.setVisibility(View.GONE);
                            try {
                                age.setText(s.getMinAge()+" - "+s.getMaxAge());
                                height.setText(s.getMinHeight() + " - " +s.getMaxHeight());
                                income.setText(s.getMinIncome() + " - " +s.getMaxIncome());
                                if (!s.getCountry().isEmpty()&& s.getCountry()!=null){
                                    country.setText(s.getCountry().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getOccupation().isEmpty()&& s.getOccupation()!=null){
                                    occupation.setText(s.getOccupation().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getEducation().isEmpty()&& s.getEducation()!=null){
                                    degree.setText(s.getEducation().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getOccupation().isEmpty()&& s.getOccupation()!=null){
                                    occupation.setText(s.getOccupation().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getReligion().isEmpty()&& s.getReligion()!=null){
                                    religion.setText(s.getReligion().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getCastelist().isEmpty()&& s.getCastelist()!=null){
                                    cast.setText(s.getCastelist().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getManglikStatus().isEmpty()&& s.getManglikStatus()!=null){
                                    manglik.setText(s.getManglikStatus().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }
                                if (!s.getMotherTongue().isEmpty() && s.getMotherTongue()!=null){
                                    motherTongue.setText(s.getMotherTongue().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                                }

                                if (!s.getAbout_partner().equals("") && s.getAbout_partner() != null) {
                                    aboutPartner.setText(s.getAbout_partner());
                                }
                            }catch(Exception e){e.printStackTrace();}

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            // Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<PartnerPrefResponse> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }
}