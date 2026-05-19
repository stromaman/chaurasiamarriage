package com.chaurasiamarriage.UI.Activity;



import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.Toast;
import android.widget.VideoView;

import com.bumptech.glide.Glide;

import com.chaurasiamarriage.Adapter.GalleryAdapter;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.MemoryData;
import com.chaurasiamarriage.Model.request.GalleryListModel;
import com.chaurasiamarriage.Model.response.GalleryResponse;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.iceteck.silicompressorr.SiliCompressor;
import com.jsibbold.zoomage.ZoomageView;

import com.skydoves.elasticviews.ElasticButton;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GalleryActivity extends AppCompatActivity {
    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    private Bitmap bitmapImage;
    public ZoomageView image;
    ElasticButton addImage, addVideo;
    ProgressBar loader;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://chaurasia-marriage-default-rtdb.firebaseio.com/");
    RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);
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
        addImage = findViewById(R.id.add_image);
        addVideo = findViewById(R.id.add_video);
        loader = findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(GalleryActivity.this,2));

        addImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChooseImage();
            }
        });

        addVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PickImage(1001);
            }
        });

        GalleryApi();
    }

    private void PickImage(int code) {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("video/*");
        startActivityForResult(intent, code);
    }

    private void ChooseImage() {
        ImagePicker.Companion.with(this)

                /*   .saveDir(new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), ""+getResources().getString(R.string.app_name)))*/
                .crop()                    //Crop image(Optional), Check Customization for more option
                .compress(300)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(400, 550)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start(1000);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            Uri returnUri = data.getData();
            File file = new File(getRealPathFromUri(returnUri));
            Log.e("requestCode",requestCode+"");
            if (resultCode == Activity.RESULT_OK) {
                switch (requestCode) {
                    case 1000:

                        if (file != null) {
                            MyPreferences preferences = new MyPreferences(GalleryActivity.this);

                            uploadFile(returnUri, preferences.getToken(),"image");
                        }

                        try {
                            bitmapImage = MediaStore.Images.Media.getBitmap(getApplicationContext().getContentResolver(), returnUri);
                            //profileImage.setImageBitmap(bitmapImage);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        break;
                    case 1001:
                        if (file != null) {
                            MyPreferences preferences = new MyPreferences(GalleryActivity.this);

                            uploadFile(returnUri, preferences.getToken(),"video");
                            // Create compress video method
//                            new CompressVideo().execute(
//                                    "false", returnUri.toString(), file.getPath());


                        }

                        try {
                            bitmapImage = MediaStore.Images.Media.getBitmap(getApplicationContext().getContentResolver(), returnUri);

                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        break;
                }
            }
        }catch(Exception e){e.printStackTrace();}
    }

    private void uploadFile(Uri fileUri, String desc, String type) throws IOException {

        //creating a file
        File filePARCEL = new File(getRealPathFromUri(fileUri));

        MultipartBody.Part propertyStartRideImage = null;

        if(type.equals("image")) {
            if (filePARCEL != null) {

                RequestBody propertyImage = RequestBody.create(MediaType.parse("image/*"), filePARCEL.getAbsoluteFile());
                propertyStartRideImage = MultipartBody.Part.createFormData("profile_img",
                        filePARCEL.getName(),
                        propertyImage);
            } else {
                RequestBody attachmentEmpty = RequestBody.create(MediaType.parse("text/plain"), "");
                propertyStartRideImage = MultipartBody.Part.createFormData("profile_img", "", attachmentEmpty);
            }
        }else if(type.equals("video")){
            if (filePARCEL != null) {



                RequestBody propertyImage = RequestBody.create(MediaType.parse("video/*"), filePARCEL.getAbsoluteFile());
                propertyStartRideImage = MultipartBody.Part.createFormData("profile_img",
                        filePARCEL.getName(),
                        propertyImage);
            } else {
                RequestBody attachmentEmpty = RequestBody.create(MediaType.parse("text/plain"), "");
                propertyStartRideImage = MultipartBody.Part.createFormData("profile_img", "", attachmentEmpty);
            }
        }

        MyPreferences preferences = new MyPreferences(getApplicationContext());
        ServiceApi api = ApiClient.getClient().create(ServiceApi.class);
        Call<GalleryResponse> call = api.addGallery(RequestBody.create(MediaType.parse("multipart/form-data"), desc),
                propertyStartRideImage,
                RequestBody.create(MediaType.parse("multipart/form-data"), preferences.getUserId()),
                RequestBody.create(MediaType.parse("multipart/form-data"), type));
        loader.setVisibility(View.VISIBLE);

        call.enqueue(new Callback<GalleryResponse>() {
            @Override
            public void onResponse(Call<GalleryResponse> call, Response<GalleryResponse> response) {
                if (response.body() != null) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        GalleryApi();
                    } else {
                        loader.setVisibility(View.GONE);

                    }
                }
            }

            @Override
            public void onFailure(Call<GalleryResponse> call, Throwable t) {
                loader.setVisibility(View.GONE);
                call.cancel();
            }
        });

    }

    public String getRealPathFromUri(final Uri uri) { // function for file path from uri,
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT && DocumentsContract.isDocumentUri(getApplicationContext(), uri)) {
            // ExternalStorageProvider
            if (isExternalStorageDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                if ("primary".equalsIgnoreCase(type)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            }
            // DownloadsProvider
            else if (isDownloadsDocument(uri)) {

                final String id = DocumentsContract.getDocumentId(uri);
                final Uri contentUri = ContentUris.withAppendedId(
                        Uri.parse("content://downloads/public_downloads"), Long.valueOf(id));

                return getDataColumn(getApplicationContext(), contentUri, null, null);
            }
            // MediaProvider
            else if (isMediaDocument(uri)) {
                final String docId = DocumentsContract.getDocumentId(uri);
                final String[] split = docId.split(":");
                final String type = split[0];

                Uri contentUri = null;
                if ("image".equals(type)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(type)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if ("audio".equals(type)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }

                final String selection = "_id=?";
                final String[] selectionArgs = new String[]{
                        split[1]
                };

                return getDataColumn(getApplicationContext(), contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {

            // Return the remote address
            if (isGooglePhotosUri(uri))
                return uri.getLastPathSegment();

            return getDataColumn(getApplicationContext(), uri, null, null);
        }
        // File
        else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }

        return null;
    }


    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is ExternalStorageProvider.
     */
    private static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is DownloadsProvider.
     */
    private static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is MediaProvider.
     */
    private static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Photos.
     */
    private static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /**
     * @param uri The Uri to check.
     * @return Whether the Uri authority is Google Drive.
     */
    private static boolean isGoogleDriveUri(Uri uri) {
        return "com.google.android.apps.docs.storage".equals(uri.getAuthority()) ||
                "com.google.android.apps.docs.storage.legacy".equals(uri.getAuthority());
    }

    private static boolean isWhatsAppUri(Uri uri) {
        return "com.whatsapp.provider.media".equals(uri.getAuthority());
    }


    /**
     * Get the value of the data column for this Uri. This is useful for
     * MediaStore Uris, and other file-based ContentProviders.
     *
     * @param context       The context.
     * @param uri           The Uri to query.
     * @param selection     (Optional) Filter used in the query.
     * @param selectionArgs (Optional) Selection arguments used in the query.
     * @return The value of the _data column, which is typically a file path.
     */
    private static String getDataColumn(Context context, Uri uri, String selection,
                                        String[] selectionArgs) {

        Cursor cursor = null;
        final String column = "_data";
        final String[] projection = {
                column
        };

        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs,
                    null);
            if (cursor != null && cursor.moveToFirst()) {
                final int index = cursor.getColumnIndexOrThrow(column);
                String value = cursor.getString(index);
                if (value.startsWith("content://") || !value.startsWith("/") && !value.startsWith("file://")) {
                    return null;
                }

                return value;
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return null;
    }


    Dialog videodialog;
    public void videoDialog(String vid, String id) {
        videodialog = new Dialog(GalleryActivity.this);
        videodialog.setCancelable(true);
        videodialog.setContentView(R.layout.video_dialog);
        //  dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        VideoView videoView = videodialog.findViewById(R.id.videoView);
        ImageView back = videodialog.findViewById(R.id.back);
        ElasticButton delete = videodialog.findViewById(R.id.delete);

        Uri uri = Uri.parse(Constant.IMAGE_URL+vid);
        videoView.setVideoURI(uri);
        MediaController mediaController = new MediaController(GalleryActivity.this);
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
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DeleteImageApi(id, videodialog);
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
        dialog = new Dialog(GalleryActivity.this);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog2);
        //  dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        image = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);
        ElasticButton delete = dialog.findViewById(R.id.delete);
        ElasticButton setProfile = dialog.findViewById(R.id.set_profile);

        Glide.with(image.getRootView()).load(Constant.IMAGE_URL+img).into(image);
        scaleGestureDetector = new ScaleGestureDetector(GalleryActivity.this, new ScaleListener());
        image.setOnTouchListener((view, motionEvent) -> {
            scaleGestureDetector.onTouchEvent(motionEvent);
            return true;
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DeleteImageApi(id, dialog);
            }
        });

        setProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setImageApi(img, dialog);
            }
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

    private void addfirebasevalue(){
        MyPreferences preferences = new MyPreferences(GalleryActivity.this);

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {

                if (dataSnapshot.child("users").hasChild(preferences.getMobile())){
                    databaseReference.child("users").child(preferences.getMobile()).child("profile_pic").setValue(Constant.IMAGE_URL+preferences.getProfile_pic());
                    //save pic to memory
                    MemoryData.savePic(Constant.IMAGE_URL+preferences.getProfile_pic(), GalleryActivity.this);

                }

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.w("TAG", "Failed to read value.", error.toException());
            }
        });
    }

    private void GalleryApi() {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<GalleryListModel> call = serviceApi.galleryList(preferences.getUserId());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GalleryListModel>() {
                @Override
                public void onResponse(Call<GalleryListModel> call, Response<GalleryListModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            GalleryAdapter Adapter = new GalleryAdapter(getApplicationContext(),response.body().getImages(), GalleryActivity.this);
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

    private void DeleteImageApi(String id, Dialog dialog) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<GalleryResponse> call = serviceApi.deleteImage(id);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GalleryResponse>() {
                @Override
                public void onResponse(Call<GalleryResponse> call, Response<GalleryResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            GalleryApi();
                            dialog.dismiss();
                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<GalleryResponse> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void setImageApi(String img, Dialog dialog) {
        try {
            MyPreferences preferences = new MyPreferences(getApplicationContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<GalleryResponse> call = serviceApi.setImage(preferences.getUserId(), img);
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<GalleryResponse>() {
                @Override
                public void onResponse(Call<GalleryResponse> call, Response<GalleryResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {

                            loader.setVisibility(View.GONE);
                            Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            GalleryApi();
                            MyPreferences.getInstance(getApplicationContext()).saveImage(img);
                            addfirebasevalue();
                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            //  Toast.makeText(getApplicationContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<GalleryResponse> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private class CompressVideo
            extends AsyncTask<String, String, String> {

        // Initialize dialog
        Dialog dialog;

        @Override protected void onPreExecute()
        {
            super.onPreExecute();
            // Display dialog
            dialog = ProgressDialog.show(
                    GalleryActivity.this, "", "Compressing...");
        }

        @Override
        protected String doInBackground(String... strings)
        {
            // Initialize video path
            String videoPath = null;

            try {
                // Initialize uri
                Uri uri = Uri.parse(strings[1]);
                // Compress video
                videoPath
                        = SiliCompressor.with(GalleryActivity.this)
                        .compressVideo(uri, strings[2]);
            }
            catch (URISyntaxException e) {
                e.printStackTrace();
            }
            // Return Video path
            return videoPath;
        }

        @Override protected void onPostExecute(String s)
        {
            super.onPostExecute(s);
            // Dismiss dialog
            dialog.dismiss();

            // Visible all views
            // Initialize file
            File file = new File(s);
            // Initialize uri
            Uri uri = Uri.fromFile(file);
            MyPreferences preferences = new MyPreferences(GalleryActivity.this);
            try {
                uploadFile(uri, preferences.getToken(), "video");
            } catch (IOException e) {
                e.printStackTrace();
            }
            // set video uri
            // videoView2.setVideoURI(uri);

            // start both video
//            videoView1.start();
//            videoView2.start();

            // Compress video size
            float size = file.length() / 1024f;
            // Set size on text view
            Toast.makeText(GalleryActivity.this, String.format("Size : %.2f KB", size), Toast.LENGTH_SHORT).show();
            Log.e("Size of video",String.format("Size : %.2f KB", size));

        }
    }


    private void compressVideo(String path){

    }
}

