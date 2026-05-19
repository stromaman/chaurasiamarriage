package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.RegisterationActivity;

public class CreateForActivity extends AppCompatActivity {
    private CardView self, relative, son, daughter, brother, sister, client, friend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_for);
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
        self = findViewById(R.id.self);
        relative = findViewById(R.id.relative);
        son = findViewById(R.id.son);
        daughter = findViewById(R.id.daughter);
        brother = findViewById(R.id.brother);
        sister = findViewById(R.id.sister);
        client = findViewById(R.id.client);
        friend = findViewById(R.id.friend);

        self.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","self");
                startActivity(intent);
            }
        });
        relative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","relative");
                startActivity(intent);
            }
        });

        son.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","son");
                startActivity(intent);
            }
        });

        daughter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","daughter");
                startActivity(intent);
            }
        });

        brother.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","brother");
                startActivity(intent);
            }
        });

        sister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","sister");
                startActivity(intent);
            }
        });

        client.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","client");
                startActivity(intent);
            }
        });

        friend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CreateForActivity.this, RegisterationActivity.class);
                intent.putExtra("create_for","friend");
                startActivity(intent);
            }
        });
    }

    public void callBackPressed(View view){
        onBackPressed();
    }
}