package com.chaurasiamarriage.UI.Activity;



import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;


import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.GenerateOrderId;
import com.chaurasiamarriage.Model.request.SendInterestModel;

import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.skydoves.elasticviews.ElasticButton;
import com.squareup.picasso.Picasso;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.concurrent.TimeUnit;

import de.hdodenhof.circleimageview.CircleImageView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class YourCartActivity extends AppCompatActivity  {
    private static final String TAG = "PaymentGatway";
    CircleImageView image;
    TextView name, validity, costPrice, mrpPrice, services, payAmount;
    ElasticButton continueBtn;
    String id, mrp, cost_price, servicesS, validityS, order_id="", duration;
    private ProgressBar loader;
   // Checkout checkout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_your_cart);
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

        //  checkout.setKeyID(RAZOR_PAY_KEY);
      //  Checkout.preload(getApplicationContext());

        image = findViewById(R.id.image);
        name = findViewById(R.id.name);
        validity = findViewById(R.id.validity);
        costPrice = findViewById(R.id.cost_price);
        mrpPrice = findViewById(R.id.mrp);
        services = findViewById(R.id.services);
        payAmount = findViewById(R.id.pay_amount);
        continueBtn = findViewById(R.id.continue_btn);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                YourCartActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

        id = getIntent().getStringExtra("id");
        mrp = getIntent().getStringExtra("mrp");
        cost_price = getIntent().getStringExtra("cost_price");
        servicesS = getIntent().getStringExtra("services");
        validityS = getIntent().getStringExtra("validity");
        duration = getIntent().getStringExtra("duration");

        MyPreferences preferences = new MyPreferences(getApplicationContext());
        name.setText(preferences.getFull_name()+"("+preferences.getEpin()+")");
        Picasso.get().load(Constant.IMAGE_URL + preferences.getProfile_pic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(image);

        validity.setText("Expires on "+ duration + " Months");
        mrpPrice.setText("₹ " + mrp);
        mrpPrice.setPaintFlags(mrpPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        costPrice.setText("₹ "+cost_price);
        services.setText(servicesS);
        payAmount.setText("₹ " + cost_price);

        continueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                GenerateOrder();
                ConfirmDialog();
            }
        });

    }

    public void ConfirmDialog(/*String order_id, int i*/) {
        AlertDialog alertDialog = new AlertDialog.Builder(YourCartActivity.this)

                .setTitle("You have to pay ₹ "+ cost_price)
                .setMessage("")
                .setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
//                        startPayment(order_id, i);
                      //  Payment();
                    }
                })
                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                })
                .show();
    }


    private void GenerateOrder() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            String timeStamp = String.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
            String reciptid = preferences.getUserId()+timeStamp+preferences.getEpin();
            float f = Float.parseFloat(cost_price);
            int i = Math.round(f);

            Call<GenerateOrderId> call = serviceApi.generateOrder(i, preferences.getUserId(), reciptid);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GenerateOrderId>() {
                @Override
                public void onResponse(Call<GenerateOrderId> call, Response<GenerateOrderId> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        order_id = response.body().getOrder().getOrderId();
                        ConfirmDialog(/*order_id, i*/);
                    } else {
                        loader.setVisibility(View.GONE);

                        Toast.makeText(getApplicationContext(), ""+response.body().getStatus() , Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<GenerateOrderId> call, Throwable t) {
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void PaymentSuccessApi(String razor) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.paymentSuccess(preferences.getUserId(), razor, order_id, cost_price, "membership");
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Intent intent = new Intent(YourCartActivity.this, OrderSummary.class);
                        intent.putExtra("order_id",order_id);
                        intent.putExtra("amount", cost_price);
                        intent.putExtra("duration", validity.getText().toString());
                        startActivity(intent);
                        finish();
                    } else {
                        loader.setVisibility(View.GONE);

                        Toast.makeText(getApplicationContext(), ""+response.body().getStatus() , Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void Membership() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.membership(preferences.getToken(), id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);

                    } else {
                        loader.setVisibility(View.GONE);

                        Toast.makeText(getApplicationContext(), ""+response.body().getStatus() , Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<SendInterestModel> call, Throwable t) {
                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.e("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){
            Log.e("Exception", e.getLocalizedMessage());
        }
    }

    public void callBackPressed(View view){
        onBackPressed();
    }


//    public void startPayment(String order_id, int i) {
//        MyPreferences preferences = new MyPreferences(getApplicationContext());
//        /**
//         * Instantiate Checkout
//         */
//        Checkout checkout2 = new Checkout();
//        checkout2.setKeyID("rzp_test_nq0AzadVsFG1Qv");
//        /**
//         * Set your logo here
//         */
//        // checkout.setImage(R.drawable.logo);
//
//        /**
//         * Reference to current activity
//         */
//        final Activity activity = this;
//
//        /**
//         * Pass your payment options to the Razorpay Checkout as a JSONObject
//         */
//        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
//
//        double am = Double.parseDouble(cost_price) * 100;
//        try {
//            JSONObject options = new JSONObject();
//            int amountp = Integer.parseInt(i + "00");
//            Log.e("amount", "ttt " + "" + i + "00"+"\n"+amountp);
//            options.put("name", preferences.getFull_name());
//            options.put("description", "Order id"+order_id);
//            // options.put("image", "https://s3.amazonaws.com/rzp-mobile/images/rzp.png");
//
//            options.put("order_id", order_id);//from response of step 3.
////            options.put("theme.color", "#3399cc");
//            options.put("currency", "INR");
////            options.put("amount",String.valueOf(Double.parseDouble( order_total)*100));//pass amount in currency subunits
//            options.put("amount", i+"00" );//pass amount in currency subunits
//            options.put("prefill.email", preferences.getEmail());
//            options.put("prefill.contact", preferences.getMobile());
//            JSONObject retryObj = new JSONObject();
//            retryObj.put("enabled", true);
//            retryObj.put("max_count", 1);
//            options.put("retry", retryObj);
//
//            checkout2.open(activity, options);
//
//        } catch (Exception e) {
//            Log.e(TAG, "Error in starting Razorpay Checkout", e);
//        }
//    }
//
//
//    @Override
//    public void onPaymentSuccess(String s) {
//        Log.e("Success", "Success " + s);
//        PaymentSuccessApi(s);
//        Membership();
//    }
//
//    @Override
//    public void onPaymentError(int i, String s) {
//        Log.e("Payerror", " " + s);
//        Toast.makeText(this, "Payment failed !!  Retry.", Toast.LENGTH_SHORT).show();
//    }
//
//    Integer randomNum;
//    @Override
//    protected void onStart() {
//        super.onStart();
//        //generating new order number for every transaction
//        randomNum = ServiceUtility.randInt(0, 9999999);
//    }
//
//    public void Payment(){
//        try {
//            MyPreferences preferences = new MyPreferences(getApplicationContext());
//            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
//            Call<PaymentModel> call = serviceApi.payment(id, preferences.getToken(), cost_price);
//            loader.setVisibility(View.VISIBLE);
//            call.enqueue(new Callback<PaymentModel>() {
//                @Override
//                public void onResponse(Call<PaymentModel> call, Response<PaymentModel> response) {
//                    if (response.body().getStatus()) {
//                        loader.setVisibility(View.GONE);
//                        String url = response.body().getMyUrl();
//                        Intent intent = new Intent(YourCartActivity.this, PaymentWebActivity.class);
//                        intent.putExtra("url", url);
//                        startActivity(intent);
//                    } else {
//                        loader.setVisibility(View.GONE);
//
//                        Toast.makeText(getApplicationContext(), ""+response.body().getMessage() , Toast.LENGTH_SHORT).show();
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<PaymentModel> call, Throwable t) {
//                    // Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
//                    loader.setVisibility(View.GONE);
//                    Log.e("Error", t.getLocalizedMessage());
//                }
//            });
//        }catch (Exception e){
//            Log.e("Exception", e.getLocalizedMessage());
//        }
//    }
}