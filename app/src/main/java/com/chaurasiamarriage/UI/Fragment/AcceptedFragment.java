package com.chaurasiamarriage.UI.Fragment;


import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import com.chaurasiamarriage.Message.MessagesAdapter;
import com.chaurasiamarriage.Message.MessagesList;
import com.chaurasiamarriage.Model.request.AcceptedListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ChatActivity;
import com.chaurasiamarriage.UI.Activity.ChatBoatActivity;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AcceptedFragment extends Fragment {

    LinearLayout llChatBtn;
    RecyclerView messageRecycler;
    ProgressBar loader;
    private final List<MessagesList> messagesLists = new ArrayList<>();
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/");

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_accepted, container, false);
        messageRecycler = v.findViewById(R.id.message_recycler);
        messageRecycler.setHasFixedSize(true);
        messageRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        loader = v.findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        llChatBtn = v.findViewById(R.id.chatView);
        llChatBtn.setOnClickListener(view -> {
            startActivity(new Intent(((ChatBoatActivity)getContext()), ChatActivity.class));
        });

        //addFirebaseList();
        AcceptListApi();
        return v;
    }

    private void AcceptListApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<AcceptedListModel> call = serviceApi.AcceptedList(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<AcceptedListModel>() {
                @Override
                public void onResponse(Call<AcceptedListModel> call, Response<AcceptedListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            AcceptedChatAdapter Adapter = new AcceptedChatAdapter(getContext(),response.body().getAcceptList());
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
                public void onFailure(Call<AcceptedListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    public void addFirebaseList(){
        MyPreferences preferences = new MyPreferences(getContext());
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messagesLists.clear();
                for(DataSnapshot dataSnapshot : snapshot.child("users").getChildren()){
                    final String getMobile = dataSnapshot.getKey();

                    if(!getMobile.equals(preferences.getMobile())){
                        final String getName = dataSnapshot.child("name").getValue(String.class);
                        final String getProfilePic = dataSnapshot.child("profile_pic").getValue(String.class);

                        MessagesList messagesList = new MessagesList(getName, getMobile, "",0, getProfilePic);
                        messagesLists.add(messagesList);
                    }
                }
                messageRecycler.setAdapter(new MessagesAdapter(messagesLists, getContext()));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }


}