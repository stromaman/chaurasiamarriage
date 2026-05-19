package com.chaurasiamarriage.UI.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;


import com.chaurasiamarriage.R;

import com.chaurasiamarriage.Utils.MyPreferences;

import org.imaginativeworld.oopsnointernet.dialogs.signal.DialogPropertiesSignal;
import org.imaginativeworld.oopsnointernet.dialogs.signal.NoInternetDialogSignal;

public class MainActivity extends AppCompatActivity {
    private ViewPager viewPager;
    private MyViewPagerAdapter myViewPagerAdapter;
    private LinearLayout dotsLayout;
    private TextView[] dots;
    private int[] layouts;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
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
        viewPager = (ViewPager) findViewById(R.id.view_pager);
        dotsLayout = (LinearLayout) findViewById(R.id.layoutDots);

   /*     btnSkip = (Button) findViewById(R.id.btn_skip);
        btnNext = (Button) findViewById(R.id.btn_next);*/

        // layouts of welcome sliders
        layouts = new int[]{
                R.layout.fragment_image,
                R.layout.fragment_image2,
                R.layout.fragment_image3
        };

        // adding bottom dots
        addBottomDots(0);

        // making notification bar transparent
        changeStatusBarColor();

        myViewPagerAdapter = new MyViewPagerAdapter();
        viewPager.setAdapter(myViewPagerAdapter);
        viewPager.addOnPageChangeListener(viewPagerPageChangeListener);

        NoInternetDialogSignal.Builder builder = new NoInternetDialogSignal.Builder(
                MainActivity.this,
                getLifecycle()
        );
        DialogPropertiesSignal properties = builder.getDialogProperties();

        properties.setNoInternetConnectionTitle(getResources().getString(R.string.app_name)); // Optional
        // properties.setNoInternetConnectionMessage("Check your Internet connection and try again"); // Optional
        builder.build();


    }


    @Override
    protected void onResume() {
        super.onResume();
        viewPager.setAdapter(myViewPagerAdapter);
        viewPager.addOnPageChangeListener(viewPagerPageChangeListener);
    }

    private void addBottomDots(int currentPage) {
        dots = new TextView[layouts.length];

        int[] colorsActive = getResources().getIntArray(R.array.array_dot_active);
        int[] colorsInactive = getResources().getIntArray(R.array.array_dot_inactive);

        dotsLayout.removeAllViews();
        for (int i = 0; i < dots.length; i++) {
            dots[i] = new TextView(this);
            dots[i].setText(Html.fromHtml("- "));
            dots[i].setTextSize(35);
            ;
            dots[i].setTextColor(colorsInactive[currentPage]);
            dotsLayout.addView(dots[i]);
        }

        if (dots.length > 0)
            dots[currentPage].setTextColor(colorsActive[currentPage]);
    }

    private int getItem(int i) {
        return viewPager.getCurrentItem() + i;
    }


    //  viewpager change listener
    ViewPager.OnPageChangeListener viewPagerPageChangeListener = new ViewPager.OnPageChangeListener() {

        @Override
        public void onPageSelected(int position) {
            addBottomDots(position);

            // changing the next button text 'NEXT' / 'GOT IT'
            if (position == layouts.length - 1) {
                // last page. make button text to GOT IT
               /* btnNext.setText(getString(R.string.start));
                btnSkip.setVisibility(View.GONE);*/
            } else {
                // still pages are left
               /* btnNext.setText(getString(R.string.next));
                btnSkip.setVisibility(View.VISIBLE);*/
            }
        }

        @Override
        public void onPageScrolled(int arg0, float arg1, int arg2) {

        }

        @Override
        public void onPageScrollStateChanged(int arg0) {

        }
    };

    // Making notification bar transparent

    private void changeStatusBarColor() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.TRANSPARENT);
        }
    }

    /**
     * View pager adapter
     */
    public class MyViewPagerAdapter extends PagerAdapter {
        private LayoutInflater layoutInflater;

        public MyViewPagerAdapter() {
        }

        @Override
        public Object instantiateItem(ViewGroup container, int position) {
            layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            View view = layoutInflater.inflate(layouts[position], container, false);

            if (position == 1) {
                VideoView mVideoView;
                mVideoView = view.findViewById(R.id.video);
                String path = "android.resource://" + getPackageName() + "/" + R.raw.video;
                mVideoView.setVideoURI(Uri.parse(path));
                mVideoView.requestFocus();
                if (!mVideoView.isPlaying())
                    mVideoView.start();
                else
                    mVideoView.start();
                mVideoView.setOnCompletionListener(mediaPlayer -> mVideoView.start());
            }

            if (position == 2) {
                VideoView mVideoView;
                mVideoView = view.findViewById(R.id.video);
                String path = "android.resource://" + getPackageName() + "/" + R.raw.video2;
                mVideoView.setVideoURI(Uri.parse(path));
                mVideoView.requestFocus();
                if (!mVideoView.isPlaying())
                    mVideoView.start();
                else
                    mVideoView.start();
                mVideoView.setOnCompletionListener(mediaPlayer -> mVideoView.start());
            }

            container.addView(view);

            return view;
        }

        @Override
        public int getCount() {
            return layouts.length;
        }

        @Override
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }


        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            View view = (View) object;
            container.removeView(view);
        }
    }

    public void goToPersonal(View view) {
        MyPreferences preferences = new MyPreferences(getApplicationContext());
        //  startActivity(new Intent(this, CreateForActivity.class));

        if (preferences.getReg_status()==null) {
            startActivity(new Intent(this, CreateForActivity.class));
        }else if (preferences.getReg_status().equals("1")){
            startActivity(new Intent(this, RegistrationActivity2.class));
        }else if (preferences.getReg_status().equals("2")){
            startActivity(new Intent(this, RegistrationActivity3.class));
        }else if (preferences.getReg_status().equals("3")){
            startActivity(new Intent(this, LoginActivity.class));
        }else if (preferences.getReg_status().equals("4")){
            startActivity(new Intent(this, LoginActivity.class));
        }else if (preferences.getReg_status().equals("5")){
            startActivity(new Intent(this, ProfilePicActivity.class));
        }else if (preferences.getReg_status().equals("6")){
            startActivity(new Intent(this, AboutMeActivity.class));
        }else if (preferences.getReg_status().equals("7")){
            startActivity(new Intent(this, FamilyDetailsActivity.class));
        }else if (preferences.getReg_status().equals("8")){
            startActivity(new Intent(this, NavigationActivity.class));
        }

        Log.d("Page",""+preferences.getReg_status());
    }

    public void goToLogin(View view) {
        startActivity(new Intent(this, LoginPage.class));
    }

    public void goToExplore(View view) {
        Intent intent = new Intent(MainActivity.this, ExploreActivity.class);
        intent.putExtra("type","hide");
        startActivity(intent);
    }
}