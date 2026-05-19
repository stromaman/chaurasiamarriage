package com.chaurasiamarriage.UI.Activity;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.ChatBoatActivity;


public class ChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        getSupportActionBar().hide();


    }

    public void goBackChatBoat(View view) {
        startActivity(new Intent(this, ChatBoatActivity.class));
    }
}