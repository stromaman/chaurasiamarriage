package com.chaurasiamarriage.Utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class Constant {
    public static String BASE_URL = "https://adminchaurasia.brightcodeapp.com/api/";
    public static String IMAGE_URL = "https://adminchaurasia.brightcodeapp.com/";
    public static String REG_FOR = "";
    public static String MY_TOKEN = "";

    public static boolean isInternetconnected(Context context) {
        Boolean isErrorOccurred = false;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED) {
            //we are connected to a network
            isErrorOccurred = true;
        }
        return isErrorOccurred;
    }

}

