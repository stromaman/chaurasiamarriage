package com.chaurasiamarriage.Utils;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.util.Log;

import androidx.core.app.ActivityCompat;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class Utils {
    public static String getGPSLocation(Context context) {
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions((Activity) (context), new String[]{
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION}, 3);
            return "";
        } else {
            GPSTracker gps = new GPSTracker(context);

            // Check if GPS enabled
            if (gps.canGetLocation()) {

                double latitude = gps.getLatitude();
                double longitude = gps.getLongitude();
                /*------- To get city name from coordinates -------- */
                String cityName = null;
                String stateName = null;
                Geocoder gcd = new Geocoder(context, Locale.getDefault());
                List<Address> addresses;
                try {
                    addresses = gcd.getFromLocation(latitude,
                            longitude, 1);
                    if (addresses.size() > 0) {
                        System.out.println(addresses.get(0).getLocality());
                        cityName = addresses.get(0).getLocality();
                        stateName = addresses.get(0).getAdminArea();
                        Log.e("Location>>>", ""+addresses.get(0).getAddressLine(0)+" .... "+ addresses.get(0).getSubLocality() + " .... "+addresses.get(0).getSubAdminArea()+ " .... "+addresses.get(0).getPremises()+ " .... "+ addresses.get(0).getFeatureName());
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

              //  MyPreferences.getInstance(context.getApplicationContext()).saveLatLang(String.valueOf(latitude), String.valueOf(longitude));

                String s = cityName+","+stateName;
               // String s = latitude + "  " + longitude;
                return s;
                // \n is for new line
                //Toast.makeText(((CustomerDashboardActivity)getContext()), "Your Location is - \nLat: " + latitude + "\nLong: " + longitude+"\n"+cityName, Toast.LENGTH_LONG).show();
            } else {
                // Can't get location.
                // GPS or network is not enabled.
                // Ask user to enable GPS/network in settings.
                gps.showSettingsAlert();
                return "";
            }
        }

    }

//    public static Drawable drawableFromUrl(String url) throws IOException {
//        Bitmap x;
//
//        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
//        connection.connect();
//        InputStream input = connection.getInputStream();
//
//        x = BitmapFactory.decodeStream(input);
//        return new BitmapDrawable(Resources.getSystem(), x);
//    }
}
