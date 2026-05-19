package com.chaurasiamarriage.UI.Fragment;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chaurasiamarriage.Adapter.OnlineAdapter2;
import com.chaurasiamarriage.Firebase.OnlineUsersList2;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;


import java.util.ArrayList;
import java.util.List;

public class OnlineFragment extends Fragment {
    RecyclerView recyclerView;
    OnlineAdapter2 onlineAdapter;
    private final List<OnlineUsersList2> onlineLists = new ArrayList<>();
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_online, container, false);

        recyclerView = view.findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

        onlineAdapter = new OnlineAdapter2(onlineLists, getContext());
        Log.e("chat", ""+new Gson().toJson(onlineLists));
        recyclerView.setAdapter(onlineAdapter);

        getOnlineList();
        return view;
    }

    public void getOnlineList(){
        MyPreferences preferences = new MyPreferences(getContext());

        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/users/");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                onlineLists.clear();
                for (DataSnapshot driverSnapshot: snapshot.getChildren())
                {
                    if(driverSnapshot.child("connections").hasChild("state")){
                        try {

                            String mobile= driverSnapshot.getKey().toString();
                            String id = driverSnapshot.child("id").getValue().toString();
                            String gender = driverSnapshot.child("gender").getValue().toString();
                            String profile_pic = driverSnapshot.child("profile_pic").getValue().toString();
                            String name = driverSnapshot.child("name").getValue().toString();
                            String epin = driverSnapshot.child("epin").getValue().toString();
                            String name_visiblity = driverSnapshot.child("name_visiblity").getValue().toString();

                            if (!preferences.getGender().equals(gender)) {
                                OnlineUsersList2 list = new OnlineUsersList2(id, gender, profile_pic, mobile,name, epin, name_visiblity);
                                onlineLists.add(list);
                                onlineAdapter.updateOnlineList(onlineLists);
                            }

                            Log.e("online list...", new Gson().toJson(onlineLists).toString());
                            onlineAdapter.notifyDataSetChanged();
                        }catch (Exception e){
                            Log.e("Exception", e.getLocalizedMessage());
                        }
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }
}