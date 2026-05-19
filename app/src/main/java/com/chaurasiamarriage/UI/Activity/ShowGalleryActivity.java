package com.chaurasiamarriage.UI.Activity;



import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.VideoView;

import com.bumptech.glide.Glide;
import com.chaurasiamarriage.Adapter.GalleryAdapter2;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.jsibbold.zoomage.ZoomageView;
import com.skydoves.elasticviews.ElasticButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ShowGalleryActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    ProgressBar loader;
    String user_id="";
    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    private Bitmap bitmapImage;
    public ZoomageView image;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_gallery);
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
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(ShowGalleryActivity.this,2));

        user_id = getIntent().getStringExtra("user_id");

        GalleryApi();
    }

    private void GalleryApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<GalleryListModel> call = serviceApi.galleryList(user_id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GalleryListModel>() {
                @Override
                public void onResponse(Call<GalleryListModel> call, Response<GalleryListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            GalleryAdapter2 Adapter = new GalleryAdapter2(getApplicationContext(),response.body().getImages(), ShowGalleryActivity.this);
                            recyclerView.setAdapter(Adapter);

                            loader.setVisibility(View.GONE);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<GalleryListModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    Dialog videodialog;
    public void videoDialog(String vid, String id) {
        videodialog = new Dialog(ShowGalleryActivity.this);
        videodialog.setCancelable(true);
        videodialog.setContentView(R.layout.video_dialog);
        //  dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        VideoView videoView = videodialog.findViewById(R.id.videoView);
        ImageView back = videodialog.findViewById(R.id.back);
        ElasticButton delete = videodialog.findViewById(R.id.delete);
        delete.setVisibility(View.GONE);

        Uri uri = Uri.parse(Constant.IMAGE_URL+vid);
        videoView.setVideoURI(uri);
        MediaController mediaController = new MediaController(ShowGalleryActivity.this);
        mediaController.setAnchorView(videoView);
        mediaController.setMediaPlayer(videoView);
        videoView.setMediaController(mediaController);
        videoView.start();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                videodialog.cancel();
            }
        });


        videodialog.show();

        Window window = videodialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.CENTER);
    }

    Dialog dialog;
    public void imageDialog(String img, String id) {
        dialog = new Dialog(ShowGalleryActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog);
        //  dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        image = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);


        Glide.with(image.getRootView()).load(Constant.IMAGE_URL+img).into(image);
        scaleGestureDetector = new ScaleGestureDetector(ShowGalleryActivity.this, new ScaleListener());
        image.setOnTouchListener((view, motionEvent) -> {
            scaleGestureDetector.onTouchEvent(motionEvent);
            return true;
        });


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        dialog.show();

        Window window = dialog.getWindow();
        assert window != null;
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.CENTER);
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            mScaleFactor *= scaleGestureDetector.getScaleFactor();
            mScaleFactor = Math.max(0.1f, Math.min(mScaleFactor, 10.0f));
            image.setScaleX(mScaleFactor);
            image.setScaleY(mScaleFactor);
            return true;
        }
    }

    public void callBackPressed(View view){
        onBackPressed();
    }
}