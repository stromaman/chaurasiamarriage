package com.chaurasiamarriage.UI.Fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.chaurasiamarriage.Api.ApiClient;
import com.chaurasiamarriage.Api.ServiceApi;
import com.chaurasiamarriage.Firebase.MemoryData;
import com.chaurasiamarriage.Model.request.ProfileDetailsModel;
import com.chaurasiamarriage.Model.request.ProfilepicModel;
import com.chaurasiamarriage.Model.response.LifeStyleResponse;
import com.chaurasiamarriage.R;
import com.chaurasiamarriage.UI.Activity.AboutMeActivity;
import com.chaurasiamarriage.UI.Activity.FamilyDetailsActivity;
import com.chaurasiamarriage.UI.Activity.GalleryActivity;
import com.chaurasiamarriage.UI.Activity.LifestyleActivity;
import com.chaurasiamarriage.UI.Activity.PrivacySettings;
import com.chaurasiamarriage.UI.Activity.RegistrationActivity2;
import com.chaurasiamarriage.Utils.Constant;
import com.chaurasiamarriage.Utils.MyPreferences;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.IOException;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AboutMeFragment extends Fragment {
    private CircleImageView profileImage;
    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    public ImageView image, gallery;
    private ProgressBar loader;
    private CardView personalDetailCard, educationCard, carrierCard, familyCard, contactCard, lifestyle, aboutMeCard;
    private TextView name, detail1, detail2, detail3, degree1, degree2, degree3, degree4, employedIn, occupation, orgName, settlingAbroad, familyBackground, familyIncome, fatherOcc, motherOcc, brotherSister, gothra, livingWith;
    private TextView email, altEmail, mobile, altMobile, callTime, habbit, assets, languageKnown, foodCook, hobbies, interests, music, books, dressStyle, sports, cuisine, movies, reads, tvShows, vacation, dob, married, about, managedBy, bloodGroup;
    private CardView camera;
    private Bitmap bitmapImage;
   // DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReferenceFromUrl("https://pranay-bandhan-default-rtdb.firebaseio.com/");
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_about_me, container, false);
        lifestyle = view.findViewById(R.id.lifestyle);
        profileImage = view.findViewById(R.id.image);
        loader = view.findViewById(R.id.loader);
        loader.setVisibility(View.GONE);
        personalDetailCard = view.findViewById(R.id.personal_detail_card);
        educationCard = view.findViewById(R.id.education_card);
        carrierCard = view.findViewById(R.id.carrier_card);
        familyCard = view.findViewById(R.id.family_card);
        contactCard = view.findViewById(R.id.contact_card);
        name = view.findViewById(R.id.name);
        detail1 = view.findViewById(R.id.detail1);
        detail2 = view.findViewById(R.id.detail2);
        detail3 = view.findViewById(R.id.detail3);
        degree1 = view.findViewById(R.id.degree1);
        degree2 = view.findViewById(R.id.degree2);
        degree3 = view.findViewById(R.id.degree3);
        degree4 = view.findViewById(R.id.degree4);
        employedIn = view.findViewById(R.id.employed_in);
        occupation = view.findViewById(R.id.occupation);
        orgName = view.findViewById(R.id.org_name);
        settlingAbroad = view.findViewById(R.id.settling_abroad);
        familyBackground = view.findViewById(R.id.family_background);
        familyIncome = view.findViewById(R.id.family_income);
        fatherOcc = view.findViewById(R.id.father_occupation);
        motherOcc = view.findViewById(R.id.mother_occupation);
        brotherSister = view.findViewById(R.id.brother_sister);
        gothra = view.findViewById(R.id.gothra);
        livingWith = view.findViewById(R.id.living_with);
        email = view.findViewById(R.id.email);
        altEmail = view.findViewById(R.id.alt_email);
        altMobile = view.findViewById(R.id.alt_mobile);
        mobile = view.findViewById(R.id.mobile);
        callTime = view.findViewById(R.id.call_time);
        habbit = view.findViewById(R.id.habbit);
        assets = view.findViewById(R.id.assets);
        languageKnown = view.findViewById(R.id.language_known);
        foodCook = view.findViewById(R.id.food_cook);
        hobbies = view.findViewById(R.id.hobbies);
        interests = view.findViewById(R.id.interests);
        books = view.findViewById(R.id.books);
        music = view.findViewById(R.id.music);
        dressStyle = view.findViewById(R.id.dressstyle);
        sports = view.findViewById(R.id.sports);
        cuisine = view.findViewById(R.id.cuisine);
        movies = view.findViewById(R.id.movies);
        reads = view.findViewById(R.id.reads);
        tvShows = view.findViewById(R.id.tv_shows);
        vacation = view.findViewById(R.id.vacation);
        dob = view.findViewById(R.id.dob);
        married = view.findViewById(R.id.married);
        about = view.findViewById(R.id.about);
        managedBy = view.findViewById(R.id.managed_by);
        camera = view.findViewById(R.id.camera);
        aboutMeCard = view.findViewById(R.id.about_card);
        bloodGroup = view.findViewById(R.id.blood_group);
        gallery = view.findViewById(R.id.gallery);


        MyPreferences preferences = new MyPreferences(getContext());
//        RequestOptions requestOptions = new RequestOptions();
//        requestOptions.placeholder(R.drawable.users);
//        requestOptions.error(R.drawable.users);
//
//        Glide.with(getContext())
//                .setDefaultRequestOptions(requestOptions)
//                .load(Constant.IMAGE_URL +preferences.getProfile_pic()).into(profileImage);
        Picasso.get().load(Constant.IMAGE_URL + preferences.getProfile_pic()).fit().centerCrop()
                .placeholder(R.drawable.blank)
                .error(R.drawable.blank)
                .into(profileImage);

        gallery.setOnClickListener(view1 -> {
            Intent intent = new Intent(getContext(), GalleryActivity.class);
            startActivity(intent);
        });

        lifestyle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), LifestyleActivity.class);
                startActivity(intent);
            }
        });

        profileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageDialog(Constant.IMAGE_URL +preferences.getProfile_pic());
            }
        });

        educationCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), RegistrationActivity2.class);
                intent.putExtra("user_id",preferences.getUserId());
                startActivity(intent);
            }
        });

        carrierCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), RegistrationActivity2.class);
                intent.putExtra("user_id",preferences.getUserId());
                startActivity(intent);
            }
        });

        familyCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), FamilyDetailsActivity.class);
                intent.putExtra("user_id",preferences.getUserId());
                startActivity(intent);
            }
        });

        contactCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), PrivacySettings.class);
                startActivity(intent);
            }
        });

        aboutMeCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getContext(), AboutMeActivity.class);
//                Intent intent = new Intent(getContext(), RegistrationActivity3.class);
                intent.putExtra("user_id",preferences.getUserId());
                startActivity(intent);
            }
        });

        camera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChooseImage();
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        ProfileDetailsApi();
        LifeStyleApi();
    }


    public void imageDialog(String img) {
        Dialog dialog = new Dialog(getContext());
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.image_dialog);

        image = dialog.findViewById(R.id.image);
        ImageView back = dialog.findViewById(R.id.back);

        Glide.with(image.getRootView()).load(img).into(image);
        scaleGestureDetector = new ScaleGestureDetector(getContext(), new ScaleListener());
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

    private void LifeStyleApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<LifeStyleResponse> call = serviceApi.getLifeStyle(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<LifeStyleResponse>() {
                @Override
                public void onResponse(Call<LifeStyleResponse> call, Response<LifeStyleResponse> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            LifeStyleResponse.LifestyleResp s = response.body().getLifestyleResp();

                            loader.setVisibility(View.GONE);
                            habbit.setText(s.getDietaryHabits()+" ,Drinking-"+s.getDrinkingHabits()+" ,Smoking-"+s.getSmokingHabits());
                            String ast="";
                            if(s.getOwnahouse().equals("1")){
                                ast = ast + "Owns a House";
                            }
                            if(s.getOwanacar().equals("1")){
                                ast = ast + " ,Owns a car";
                            }
                            assets.setText(ast);
                            if(s.getLangSpeak()!=null) {
                                languageKnown.setText(s.getLangSpeak().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }
                            if (!s.getFoodicook().equals("")) {
                                foodCook.setText(s.getFoodicook());
                            }
                            if (s.getHobbies()!=null) {
                                hobbies.setText(s.getHobbies().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            }
                            if (s.getInterests()!=null) {
                                interests.setText(s.getInterests().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            }
                            if (s.getFavmusic()!=null||!s.getFavmusic().equals("null")) {
                                music.setText(s.getFavmusic().replace("[","").replace("]","").replace("\"","").replace("\\",""));
                            }
                            if (s.getFavbooks()!=null) {
                                books.setText(s.getFavbooks().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }
                            if (s.getDressStyle()!=null) {
                                dressStyle.setText(s.getDressStyle().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }
                            if (s.getSports()!=null) {
                                sports.setText(s.getSports().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }
                            if (s.getCuisine()!=null) {
                                cuisine.setText(s.getCuisine().replace("[", "").replace("]", "").replace("\"", "").replace("\\", ""));
                            }
                            if (!s.getMovies().equals("")) {
                                movies.setText(s.getMovies());
                            }
                            if (!s.getFavRead().equals("")) {
                                reads.setText(s.getFavRead());
                            }
                            if (!s.getTvShows().equals("")) {
                                tvShows.setText(s.getTvShows());
                            }
                            if (!s.getVacationDestination().equals("")) {
                                vacation.setText(s.getVacationDestination());
                            }
                            if (!s.getBloodGroup().equals("")) {
                                bloodGroup.setText(s.getBloodGroup());
                            }

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<LifeStyleResponse> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ProfileDetailsApi() {
        try {
            MyPreferences preferences = new MyPreferences(getContext());
            ServiceApi serviceApi = ApiClient.getClient().create(ServiceApi.class);
            Call<ProfileDetailsModel> call = serviceApi.doProfileDetails(preferences.getToken());
            loader.setVisibility(View.VISIBLE);
            call.enqueue(new Callback<ProfileDetailsModel>() {
                @Override
                public void onResponse(Call<ProfileDetailsModel> call, Response<ProfileDetailsModel> response) {
                    if (response.body() != null) {
                        if (response.body().getStatus()) {
                            ProfileDetailsModel.ProfileResp s = response.body().getProfileResp();

                            loader.setVisibility(View.GONE);
                            name.setText(" "+response.body().getProfileResp().getFullName().toUpperCase());
                            detail1.setText(s.getReligionId()+":"+ s.getHeightName()+"\n"+s.getCasteId()+" "+s.getSubcasteId()+" "+s.getSectId()+" "+s.getJammatId()+"\n"+s.getCityName());
                            detail2.setText(s.getIncomeId()+"\n"+s.getMotherToungeId()+"\n"+s.getStateName());
                            detail3.setText("Your profile is verified");
                            dob.setText(s.getDob());
                            married.setText(s.getMartialStatusId());
                            managedBy.setText(preferences.getReg_for());
                            about.setText(s.getAbout());
                            degree1.setText(s.getHighEduId());
                            degree2.setText(s.getOtherDeg());
                            degree3.setText("N/A");
                            degree4.setText("N/A");
                            employedIn.setText(s.getEmployeedId());
                            occupation.setText(s.getOccupationId());
                            orgName.setText("N/A");
                            settlingAbroad.setText("N/A");
                            familyBackground.setText(s.getFamilyStatus()+","+s.getFamilyType()+","+s.getFamilyValue());
                            familyIncome.setText(s.getFamilyIncome());
                            fatherOcc.setText(s.getFatherOccupation());
                            motherOcc.setText(s.getMotherOccupation());
                            gothra.setText(s.getGotra());
                            if (s.getTotalBrother()!=null) {
                                if (s.getTotalBrother().equals("None")) {
                                    brotherSister.setText(s.getTotalSister() + " Sister of which married " + s.getSisterMarried());
                                } else if (s.getTotalBrother().equals("None")) {
                                    brotherSister.setText(s.getTotalBrother() + " Brother of which married " + s.getBrotherMarried());
                                }  else {
                                    brotherSister.setText(s.getTotalBrother() + " Brother of which married " + s.getBrotherMarried() + "\n" + s.getTotalSister() + " Sister of which married " + s.getSisterMarried());
                                }
                            }else{
                                brotherSister.setText("N/A");
                            }
                            livingWith.setText("N/A");
                            email.setText(s.getEmail());
                            altEmail.setText("N/A");
                            mobile.setText(s.getMobile());
                            altMobile.setText("N/A");
                            callTime.setText(s.getVtimefrom()+" to "+s.getVtimeto());
                            habbit.setText("N/A");
                            assets.setText("N/A");
                            languageKnown.setText("N/A");
                            foodCook.setText("N/A");
                            hobbies.setText("N/A");
                            interests.setText("N/A");
                            music.setText("N/A");
                            books.setText("N/A");
                            dressStyle.setText("N/A");
                            sports.setText("N/A");
                            cuisine.setText("N/A");
                            movies.setText("N/A");
                            reads.setText("N/A");
                            tvShows.setText("N/A");
                            vacation.setText("N/A");
//                            Glide.with(getContext())
//                                    .load(Constant.IMAGE_URL + s.getProfileImg())
//                                    .fitCenter()
//                                    .into(profileImage);

                            Picasso.get().load(Constant.IMAGE_URL + s.getProfileImg()).fit().centerCrop()
                                    .placeholder(R.drawable.blank)
                                    .error(R.drawable.blank)
                                    .into(profileImage);

                            Log.d("response",""+response.body());
                        } else {
                            loader.setVisibility(View.GONE);
                            Log.d("response",""+response.body());
                            Toast.makeText(getContext(), "" + response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onFailure(Call<ProfileDetailsModel> call, Throwable t) {
                    //  Toast.makeText(getApplicationContext(), t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    loader.setVisibility(View.GONE);
                    Log.d("Error", t.getLocalizedMessage());
                }
            });
        }catch (Exception e){Log.e("Exception",e.getLocalizedMessage());}
    }

    private void ChooseImage() {
        ImagePicker.Companion.with(this)

                /*   .saveDir(new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), ""+getResources().getString(R.string.app_name)))*/
                .crop()                    //Crop image(Optional), Check Customization for more option
                .compress(300)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(400, 550)    //Final image resolution will be less than 1080 x 1080(Optional)
                .start();
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {
            Uri returnUri = data.getData();
            File file = new File(getRealPathFromUri(returnUri));


            if(file != null){
                MyPreferences preferences = new MyPreferences(getContext());

                uploadFile(returnUri, preferences.getToken());
            }

            try {
                bitmapImage = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), returnUri);
                profileImage.setImageBitmap(bitmapImage);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    private void uploadFile(Uri fileUri, String desc) {

        //creating a file
        File filePARCEL = new File(getRealPathFromUri(fileUri));
        Log.e("uri",filePARCEL.getAbsolutePath());
        Log.e("uri1", fileUri.toString()+"  "+getRealPathFromUri(fileUri) + "   "+filePARCEL.getAbsolutePath()+ "   "+filePARCEL);

        MultipartBody.Part propertyStartRideImage = null;

        if (filePARCEL != null) {

            RequestBody propertyImage = RequestBody.create(MediaType.parse("image/*"), filePARCEL.getAbsoluteFile());
            propertyStartRideImage = MultipartBody.Part.createFormData("profile_img",
                    filePARCEL.getName(),
                    propertyImage);
        } else {
            RequestBody attachmentEmpty = RequestBody.create(MediaType.parse("text/plain"), "");
            propertyStartRideImage = MultipartBody.Part.createFormData("profile_img", "", attachmentEmpty);
        }

        MyPreferences preferences = new MyPreferences(getContext());
        ServiceApi api = ApiClient.getClient().create(ServiceApi.class);
        Call<ProfilepicModel> call = api.ProfilePhoto(RequestBody.create(MediaType.parse("multipart/form-data"), desc), propertyStartRideImage);
        loader.setVisibility(View.VISIBLE);

        call.enqueue(new Callback<ProfilepicModel>() {
            @Override
            public void onResponse(Call<ProfilepicModel> call, Response<ProfilepicModel> response) {
                if (response.body() != null) {
                    if (response.body().getStatus()) {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        Glide.with(getContext()).load(bitmapImage).into(profileImage);
                        MyPreferences.getInstance(getContext()).saveImage(response.body().getProfilepicRes());
                        //addfirebasevalue();
                    } else {
                        loader.setVisibility(View.GONE);
                        Toast.makeText(getContext(), ""+response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ProfilepicModel> call, Throwable t) {
                loader.setVisibility(View.GONE);
                call.cancel();
            }
        });

    }

    public String getRealPathFromUri(final Uri uri) { // function for file path from uri,
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT && DocumentsContract.isDocumentUri(getContext(), uri)) {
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

                return getDataColumn(getContext(), contentUri, null, null);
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

                return getDataColumn(getContext(), contentUri, selection, selectionArgs);
            }
        }
        // MediaStore (and general)
        else if ("content".equalsIgnoreCase(uri.getScheme())) {

            // Return the remote address
            if (isGooglePhotosUri(uri))
                return uri.getLastPathSegment();

            return getDataColumn(getContext(), uri, null, null);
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

//    private void addfirebasevalue(){
//        // Read from the database
//        MyPreferences preferences = new MyPreferences(getContext());
//
//        databaseReference.addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot dataSnapshot) {
//                // This method is called once with the initial value and again
//                // whenever data at this location is updated.
//
//
//                if (dataSnapshot.child("users").hasChild(preferences.getMobile())){
//                    databaseReference.child("users").child(preferences.getMobile()).child("profile_pic").setValue(Constant.IMAGE_URL+preferences.getProfile_pic());
//                    //save pic to memory
//                    MemoryData.savePic(Constant.IMAGE_URL+preferences.getProfile_pic(), getContext());
//
//                    //  Toast.makeText(ProfilePicActivity.this, "Success", Toast.LENGTH_SHORT).show();
//                }
//
//            }
//
//            @Override
//            public void onCancelled(DatabaseError error) {
//                // Failed to read value
//                Log.w("TAG", "Failed to read value.", error.toException());
//            }
//        });
//    }

}