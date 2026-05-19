package com.chaurasiamarriage.UI.Activity;


import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Menu;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.SendInterestModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.chaurasiamarriage.Utils.Utils;
import com.chaurasiamarriage.databinding.ActivityNavigationBinding;
import com.google.android.material.navigation.NavigationView;

import androidx.appcompat.app.AlertDialog;
import androidx.core.view.GravityCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.skydoves.elasticviews.ElasticButton;
import com.squareup.picasso.Picasso;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

import java.util.Date;

import de.hdodenhof.circleimageview.CircleImageView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class NavigationActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    public ActivityNavigationBinding binding;
    DrawerLayout drawer;
    NavigationView navigationView;
    Menu menu;
    CircleImageView image;
    TextView greetingText, name;
    private View navHeader;
    ElasticButton upgradeMembership;
    TextView memberTxt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNavigationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarNavigation.toolbar);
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
        binding.appBarNavigation.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();*/
                Intent intent = new Intent(NavigationActivity.this, ExploreActivity.class);
                intent.putExtra("type","show");
                startActivity(intent);

            }
        });
        drawer = binding.drawerLayout;
        navigationView = binding.navView;
        navHeader = navigationView.getHeaderView(0);

        image = navHeader.findViewById(R.id.imageView);
        greetingText = navHeader.findViewById(R.id.greeting_txt);
        name = navHeader.findViewById(R.id.name);
        upgradeMembership = navigationView.findViewById(R.id.upgrade_membership);
        memberTxt = navigationView.findViewById(R.id.member_txt);

        MyPreferences preferences = new MyPreferences(getApplicationContext());
        name.setText(preferences.getFull_name());
        greetingText.setText(GreetingMessage());
        Picasso.get().load(Constant.IMAGE_URL + preferences.getProfile_pic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(image);


        upgradeMembership.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(NavigationActivity.this, MembershipOffers.class);
                startActivity(intent);
            }
        });


        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_navigation);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);



        menu = navigationView.getMenu();
        menu.findItem(R.id.daily_recommendation).setVisible(false);
        menu.findItem(R.id.Just_joined).setVisible(false);
        menu.findItem(R.id.match_of_the_day).setVisible(false);
        menu.findItem(R.id.profile_viewed).setVisible(false);
        menu.findItem(R.id.interest_received).setVisible(false);
        menu.findItem(R.id.interest_sent).setVisible(false);
        menu.findItem(R.id.all_acceptance).setVisible(false);
        menu.findItem(R.id.declined_members).setVisible(false);
        menu.findItem(R.id.shortlisted).setVisible(false);
        menu.findItem(R.id.blocked_ignored).setVisible(false);
        navigationView.setNavigationItemSelectedListener(item -> {
            if(item.getItemId() == R.id.search){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ExploreActivity.class);
                intent.putExtra("type","show");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.matches){

                menu.findItem(R.id.daily_recommendation).setVisible(true);
                menu.findItem(R.id.Just_joined).setVisible(true);
                menu.findItem(R.id.match_of_the_day).setVisible(true);
                menu.findItem(R.id.profile_viewed).setVisible(true);

                return true;
            }
            if(item.getItemId() == R.id.chat){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ChatBoatActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.phonebook){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, PhoneBookActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.settings){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, SettingsActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.success_story){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, SuccessStoryActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.daily_recommendation){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","Daily Recommendation");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.Just_joined){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","Just Joined");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.match_of_the_day){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","Match Of The Day");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.profile_viewed){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","Profiles Viewed");
                startActivity(intent);
                return true;
            }

            if(item.getItemId() == R.id.nearby_matches){
                drawer.closeDrawer(GravityCompat.START);
                String str = Utils.getGPSLocation(NavigationActivity.this);
                if (!str.equals("")) {
                    Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                    intent.putExtra("type", "Nearby Matches");
                    startActivity(intent);
                }else{
                    Toast.makeText(getApplicationContext(), "Unable to fetch location", Toast.LENGTH_SHORT).show();
                }
                return true;
            }

            if(item.getItemId() == R.id.paid_matches){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","eAdvantage Matches");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.profile_visitors){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileListActivity.class);
                intent.putExtra("type","Profiles Visited");
                startActivity(intent);
                return true;
            }

            if(item.getItemId() == R.id.contacts){

                menu.findItem(R.id.interest_received).setVisible(true);
                menu.findItem(R.id.interest_sent).setVisible(true);
                menu.findItem(R.id.all_acceptance).setVisible(true);
                menu.findItem(R.id.declined_members).setVisible(true);
                menu.findItem(R.id.shortlisted).setVisible(true);
                menu.findItem(R.id.blocked_ignored).setVisible(true);

                return true;
            }
            if(item.getItemId() == R.id.interest_received) {
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","Interest Received");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.interest_sent){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","Interest Sent");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.all_acceptance){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","All Acceptance");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.declined_members){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","Declined requests");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.shortlisted){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","Shortlisted");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.blocked_ignored){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ProfileContact.class);
                intent.putExtra("type","Blocked/Ignored");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.rating){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, RatingActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.report_problem){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, ReportProblem.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.privacy_policy){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, WebActivity.class);
//                intent.putExtra("url","https://pranaybandhan.com/website/privacy_policy");
              //  intent.putExtra("url","https://8x8.vc/vpaas-magic-cookie-37812e1ad379413a8d4ca54a1e2de975/SampleAppExperiencedThresholdsAppealEverywhere1ba1eec71c0632df5cfc5b0cfcb218e9");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.about_us){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, WebActivity.class);
              //  intent.putExtra("url","https://pranaybandhan.com/website/about_us");
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.terms_conditions){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, WebActivity.class);
               // intent.putExtra("url","https://pranaybandhan.com/website/terms");
                startActivity(intent);
                return true;
            }

            if(item.getItemId() == R.id.contact_us){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, WebActivity.class);
               // intent.putExtra("url","https://pranaybandhan.com/website/contact");
                startActivity(intent);
                return true;
            }

            if(item.getItemId() == R.id.faq){
                drawer.closeDrawer(GravityCompat.START);
                Intent intent = new Intent(NavigationActivity.this, FAQActivity.class);
                startActivity(intent);
                return true;
            }
            if(item.getItemId() == R.id.logout){
                drawer.closeDrawer(GravityCompat.START);
                logoutDialog();
                return true;
            }

            NavigationUI.onNavDestinationSelected(item, navController);
            drawer.closeDrawer(GravityCompat.START);
            return true;
        });


        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                NavigationActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
//        properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.navigation, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_navigation);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    public void goToHome() {
        Navigation.findNavController(this, R.id.nav_host_fragment_content_navigation).navigate(R.id.nav_home);
    }

    public void nextFragment(int fragment) {
        Navigation.findNavController(this, R.id.nav_host_fragment_content_navigation).navigate(fragment);
    }


    public void openNavigationDrawer() {
        drawer.openDrawer(Gravity.LEFT);
    }


    public String GreetingMessage() {
        Date dt = new Date();
        int hours = dt.getHours();
        int min = dt.getMinutes();

        if(hours>=1 && hours<=12){
            return "Good Morning";
        }else if(hours>=12 && hours<=16){
            return "Good Afternoon";
        }else if(hours>=16 && hours<=21){
            return "Good Evening";
        }else if(hours>=21 && hours<=24){
            return "Good Night";
        }else{
            return "";
        }
    }

    public void logoutDialog() {
        AlertDialog alertDialog = new AlertDialog.Builder(NavigationActivity.this)

                .setTitle("Are you sure to Logout Application")
                .setMessage("")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        logoutApi();
                    }
                })
                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                })
                .show();
    }

    public void logoutApi(){
        try {
            ProgressBar loader = new ProgressBar(getApplicationContext());
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<SendInterestModel> call = serviceApi.logout(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<SendInterestModel>() {
                @Override
                public void onResponse(Call<SendInterestModel> call, Response<SendInterestModel> response) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        MyPreferences preferences = new MyPreferences(NavigationActivity.this);
                        preferences.logout();

//                        Intent intent = new Intent(NavigationActivity.this, MainActivity.class);
//                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                        startActivity(intent);
                        finishAffinity();
                        System.exit(0);
                    } else {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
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

    public void membershipCheck(){
        if(MyPreferences.getInstance(getApplicationContext()).getMembership().equals("1")){
            upgradeMembership.setVisibility(View.GONE);
            memberTxt.setVisibility(View.VISIBLE);
        }else{
            upgradeMembership.setVisibility(View.VISIBLE);
            memberTxt.setVisibility(View.GONE);
        }
    }
}