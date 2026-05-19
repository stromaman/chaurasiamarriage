package com.chaurasiamarriage.UI.Activity;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;


import com.chaurasiamarriage.R;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OrderSummary extends AppCompatActivity {
    TextView orderId, amount, duration, datetv, bankRefNo, payMode;
    String order_id, amountS, durationS,created_at, traking_id ,bank_ref_no, pay_mode;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);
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
        orderId = findViewById(R.id.order_id);
        amount = findViewById(R.id.amount);
        duration = findViewById(R.id.duration);
        datetv = findViewById(R.id.date);
        bankRefNo = findViewById(R.id.bank_ref_no);
        payMode = findViewById(R.id.pay_mode);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                OrderSummary.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        order_id = getIntent().getStringExtra("order_id");
        amountS = getIntent().getStringExtra("amount");
        created_at = getIntent().getStringExtra("created_at");
        traking_id = getIntent().getStringExtra("traking_id");
        bank_ref_no = getIntent().getStringExtra("bank_ref_no");
        pay_mode = getIntent().getStringExtra("pay_mode");
//        durationS = getIntent().getStringExtra("duration");

        orderId.setText(order_id);
        amount.setText("₹ "+amountS);
        duration.setText(traking_id);
        bankRefNo.setText(bank_ref_no);
        payMode.setText(pay_mode);

        String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        datetv.setText(created_at);

    }

    public void goToHome(View view){
        Intent intent = new Intent(OrderSummary.this, NavigationActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        // super.onBackPressed();
        Intent intent = new Intent(OrderSummary.this, NavigationActivity.class);
        startActivity(intent);
        finish();
    }
}