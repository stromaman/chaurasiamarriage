package com.chaurasiamarriage.UI.Fragment;


import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import com.chaurasiamarriage.Adapter.AcceptedChatAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.InterestListModel;
import com.chaurasiamarriage.Model.request.InterestReceivedListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class IntrestedFragment extends Fragment {
    LinearLayout llChatBtn;
    RecyclerView messageRecycler, messageRecycler2;
    ProgressBar loader;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_intrested, container, false);

        messageRecycler = v.findViewById(R.id.message_recycler);
        messageRecycler.setHasFixedSize(true);
        messageRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        messageRecycler2 = v.findViewById(R.id.message_recycler2);
        messageRecycler2.setHasFixedSize(true);
        messageRecycler2.setLayoutManager(new LinearLayoutManager(getContext()));
        loader = v.findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        InterestListApi();
        //   InterestList2Api();

        return v;
    }

    private void InterestListApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestListModel> call = serviceApi.allInterestList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestListModel>() {
                @Override
                public void onResponse(Call<InterestListModel> call, Response<InterestListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            AcceptedChatAdapter Adapter = new AcceptedChatAdapter(getContext(),response.body().getSendList());
                            messageRecycler.setHasFixedSize(true);
                            messageRecycler.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
                            messageRecycler.setAdapter(Adapter);


                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void InterestList2Api() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<InterestReceivedListModel> call = serviceApi.InterestReceiveList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<InterestReceivedListModel>() {
                @Override
                public void onResponse(Call<InterestReceivedListModel> call, Response<InterestReceivedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            AcceptedChatAdapter Adapter = new AcceptedChatAdapter(getContext(),response.body().getReceivedList());
                            messageRecycler2.setHasFixedSize(true);
                            messageRecycler2.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
                            messageRecycler2.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<InterestReceivedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

}