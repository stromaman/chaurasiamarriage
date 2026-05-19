package com.chaurasiamarriage.Firebase;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.multidex.MultiDexApplication;

import com.chaurasiamarriage.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;

public class ChaurasiaMarriageApplication extends MultiDexApplication {
    private static ChaurasiaMarriageApplication mInstance;
    private static SharedPreferences mSharedPreferences;
    private static Context mCtx;

    private static final String SHARED_PREFF_NAME = "prranybandhan";
    public static final String FIRTOKEN = "FIRTOKEN";
    public static final String FIRID = "FIREID";

    @Override
    public void onCreate() {
        super.onCreate();

        mInstance = this;
        mSharedPreferences = getSharedPreferences(getResources().getString(R.string.app_name), MODE_PRIVATE);
//        FacebookSdk.sdkInitialize(getApplicationContext());
//        AppEventsLogger.activateApp(this);

        FirebaseApp.initializeApp(this);
//        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(new OnCompleteListener<String>() {
                    @Override
                    public void onComplete(@NonNull Task<String> task) {
                        if (!task.isSuccessful()) {
                            Log.w("TAG", "Fetching FCM registration token failed", task.getException());
                            return;
                        }

                        // Get new FCM registration token
                        String token = task.getResult();
//                        String currentuser = FirebaseAuth.getInstance().getCurrentUser().getUid();
                        saveFirebaseToken(token);
                        // Log and toast
//                        String msg = getString(R.string.msg_token_fmt, token);
                        Log.d("TAG", token);
//                        Toast.makeText(getApplicationContext(), token, Toast.LENGTH_SHORT).show();
                    }
                });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // Create channel to show notifications.
            String channelId = getString(R.string.default_notification_channel_id);
            String channelName = getString(R.string.default_notification_channel_name);
            NotificationManager notificationManager =
                    getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel(channelId,
                    channelName, NotificationManager.IMPORTANCE_HIGH));
        }
    }

    public static ChaurasiaMarriageApplication getInstance() {
        return mInstance;
    }

    public boolean logout() {
        SharedPreferences.Editor editor = mSharedPreferences.edit();
        editor.clear();
        editor.commit();
        return true;
    }

    public static boolean saveFirebaseToken(String token) {
        SharedPreferences.Editor editor = mSharedPreferences.edit();
        editor.putString(FIRTOKEN, token);
        editor.apply();
        return true;
    }

    public static String getFireToken() {
        return mSharedPreferences.getString(FIRTOKEN, "");
    }

}


