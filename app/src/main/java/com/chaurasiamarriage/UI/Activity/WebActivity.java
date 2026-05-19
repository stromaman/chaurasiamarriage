package com.chaurasiamarriage.UI.Activity;
import static android.Manifest.permission.READ_EXTERNAL_STORAGE;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.app.Activity;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.chaurasiamarriage.R;


import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

public class WebActivity extends AppCompatActivity {
    private static final String CONNECT_PAGE_URL = "";
    private static final int API = Build.VERSION.SDK_INT;
    private boolean _doubleBackToExitPressedOnce = false;

    private static final int INPUT_FILE_REQUEST_CODE = 1;
    private static final String TAG = WebActivity.class.getSimpleName();
    private WebView wvLogicsUser;
    private WebSettings webSettings;
    private ValueCallback<Uri[]> mUploadMessage;
    private String mCameraPhotoPath = null;
    private long size = 0;
    String url="";

    // Storage Permissions variables
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE,
            Manifest.permission.CAMERA
    };

    private String durl, duserAgent, dcontentDisposition, dmimetype;

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != INPUT_FILE_REQUEST_CODE || mUploadMessage == null) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        try {
            String file_path = mCameraPhotoPath.replace("file:","");
            File file = new File(file_path);
            size = file.length();

        }catch (Exception e){
            Log.e("Error!", "Error while opening image file" + e.getLocalizedMessage());
        }

        if (data != null || mCameraPhotoPath != null) {
            Integer count = 0; //fix fby https://github.com/nnian
            ClipData images = null;
            try {
                images = data.getClipData();
            }catch (Exception e) {
                Log.e("Error!", e.getLocalizedMessage());
            }

            if (images == null && data != null && data.getDataString() != null) {
                count = data.getDataString().length();
            } else if (images != null) {
                count = images.getItemCount();
            }
            Uri[] results = new Uri[count];
            // Check that the response is a good one
            if (resultCode == Activity.RESULT_OK) {
                if (size != 0) {
                    // If there is not data, then we may have taken a photo
                    if (mCameraPhotoPath != null) {
                        results = new Uri[]{Uri.parse(mCameraPhotoPath)};
                    }
                } else if (data.getClipData() == null) {
                    results = new Uri[]{Uri.parse(data.getDataString())};
                } else {

                    for (int i = 0; i < images.getItemCount(); i++) {
                        results[i] = images.getItemAt(i).getUri();
                    }
                }
            }

            mUploadMessage.onReceiveValue(results);
            mUploadMessage = null;
        }
    }

    public static void verifyStoragePermissions(Activity activity) {
        // Check if we have read or write permission
        int writePermission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        int readPermission = ActivityCompat.checkSelfPermission(activity, READ_EXTERNAL_STORAGE);
        int cameraPermission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.CAMERA);

        if (writePermission != PackageManager.PERMISSION_GRANTED || readPermission != PackageManager.PERMISSION_GRANTED || cameraPermission != PackageManager.PERMISSION_GRANTED) {
            // We don't have permission so prompt the user
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_STORAGE,
                    REQUEST_EXTERNAL_STORAGE
            );
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);
        getSupportActionBar().hide();
        verifyStoragePermissions(this);

        wvLogicsUser = (WebView) findViewById(R.id.webview);


        url = getIntent().getStringExtra("url");
        /*webSettings = webView.getSettings();
        webSettings.setAppCacheEnabled(true);
        webSettings.setCacheMode(webSettings.LOAD_CACHE_ELSE_NETWORK);
        webSettings.setJavaScriptEnabled(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setAllowFileAccess(true);
        webView.setWebViewClient(new PQClient());
        webView.setWebChromeClient(new PQChromeClient());
        //if SDK version is greater of 19 then activate hardware acceleration otherwise activate software acceleration
        if (Build.VERSION.SDK_INT >= 19) {
            webView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        } else if (Build.VERSION.SDK_INT >= 11 && Build.VERSION.SDK_INT < 19) {
            webView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }

        webView.loadUrl(CONNECT_PAGE_URL);*/

        wvLogicsUser.getSettings().setJavaScriptEnabled(true);
        wvLogicsUser.getSettings().setAllowFileAccess(true);
        wvLogicsUser.getSettings().setBuiltInZoomControls(false);
        wvLogicsUser.getSettings().setDisplayZoomControls(false);
        wvLogicsUser.getSettings().setSupportMultipleWindows(false);
        wvLogicsUser.getSettings().setAllowFileAccessFromFileURLs(true);
        wvLogicsUser.getSettings().setAllowUniversalAccessFromFileURLs(true);
        wvLogicsUser.getSettings().setAllowContentAccess(true);
        wvLogicsUser.getSettings().setSupportZoom(true);

        if (API >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            wvLogicsUser.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(WebActivity.this));
        } else {
            wvLogicsUser.getSettings().setUserAgentString("Mozilla/5.0 (Linux; <Android Version>; <Build Tag etc.>) AppleWebKit/<WebKit Rev> (KHTML, like Gecko) Chrome/<Chrome Rev> Mobile Safari/<WebKit Rev> ");
        }

        if (API < Build.VERSION_CODES.JELLY_BEAN_MR2) {
            //noinspection deprecation
            wvLogicsUser.getSettings().setAppCacheMaxSize(Long.MAX_VALUE);
        }
        if (API < Build.VERSION_CODES.JELLY_BEAN_MR1) {
            //noinspection deprecation
            wvLogicsUser.getSettings().setEnableSmoothTransition(true);
        }
        if (API > Build.VERSION_CODES.JELLY_BEAN) {
            wvLogicsUser.getSettings().setMediaPlaybackRequiresUserGesture(true);
        }
        if (API >= Build.VERSION_CODES.LOLLIPOP) {
            wvLogicsUser.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        }
        wvLogicsUser.getSettings().setDomStorageEnabled(true);
        wvLogicsUser.getSettings().setAppCacheEnabled(true);
        wvLogicsUser.getSettings().setLightTouchEnabled(true);
        wvLogicsUser.getSettings().setCacheMode(WebSettings.LOAD_DEFAULT);
        wvLogicsUser.getSettings().setDatabaseEnabled(true);
        wvLogicsUser.getSettings().setPluginState(WebSettings.PluginState.ON);
        wvLogicsUser.getSettings().setGeolocationEnabled(true);
        wvLogicsUser.getSettings().setLoadWithOverviewMode(true);
        wvLogicsUser.getSettings().setUseWideViewPort(true);
        wvLogicsUser.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        wvLogicsUser.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        wvLogicsUser.getSettings().setPluginState(WebSettings.PluginState.ON);
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(wvLogicsUser, true);
        } else {
            CookieSyncManager.getInstance().sync();
            CookieSyncManager.createInstance(this);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
        }

        if (Build.VERSION.SDK_INT >= 19) {
            wvLogicsUser.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        } else {
            wvLogicsUser.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }

//        wvLogicsUser.getSettings().setLoadsImagesAutomatically(!utils.getBlockImages());
        wvLogicsUser.setSoundEffectsEnabled(true);
        wvLogicsUser.loadUrl(url);

      /*  wvLogicsUser.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {
                String newUrl = "", formatedUrl = "";
                if (url.startsWith("blob:")) {
                    newUrl = url.replace("blob:", "");
                    Log.d("newurl",newUrl+"   "+url);
                    wvLogicsUser.loadUrl(JavaScriptInterface.getBase64StringFromBlobUrl(url));
                }
            }
        });*/





        wvLogicsUser.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {

            String newUrl = "", formatedUrl = "";

            Log.d("url",""+url);
            if (url.startsWith("blob:")) {
                newUrl = url.replace("blob:","");
                try {

                    formatedUrl = java.net.URLDecoder.decode(newUrl, StandardCharsets.UTF_8.name());
                    Log.d("FORMATTED",formatedUrl);
//                    Intent i = new Intent(Intent.ACTION_VIEW);
//                    i.setData(Uri.parse(newUrl));
//                    startActivity(i);
                } catch (UnsupportedEncodingException e) {
                    // not going to happen - value came from JDK's own StandardCharsets
                }
            }

            try {
                DownloadManager.Request request = new DownloadManager.Request(
                        Uri.parse(formatedUrl));
                request.setMimeType(mimeType);
                String cookies = CookieManager.getInstance().getCookie(formatedUrl);
                request.addRequestHeader("cookie", cookies);
                request.addRequestHeader("User-Agent", userAgent);
                request.setDescription("Downloading File");
                request.setTitle(URLUtil.guessFileName(formatedUrl, contentDisposition, mimeType));
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                request.setDestinationInExternalPublicDir(
                        Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(
                                formatedUrl, contentDisposition, mimeType));
                DownloadManager dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                dm.enqueue(request);
            }catch(Exception e){
                Log.e("Exception", e.getLocalizedMessage());
            }
        });



      /*  wvLogicsUser.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse("http://webview.web-app.cf/"));
                    request.setMimeType(mimetype);
                    String cookies = CookieManager.getInstance().getCookie("http://webview.web-app.cf/");
                    request.addRequestHeader("cookie",cookies);
                    request.addRequestHeader("User-agent",userAgent);
                    request.setDescription("Downloading File . . .");
                    request.allowScanningByMediaScanner();
                    request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName("http://webview.web-app.cf/",null,null));
                    DownloadManager dm = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                    dm.enqueue(request);
                    Toast.makeText(getApplicationContext(),"Downloading File",Toast.LENGTH_LONG).show();
                }catch (Exception e){
                    if (ContextCompat.checkSelfPermission(MainWebActivity.this,
                            android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                            != PackageManager.PERMISSION_GRANTED) {

                        if (ActivityCompat.shouldShowRequestPermissionRationale(MainWebActivity.this,
                                android.Manifest.permission.WRITE_EXTERNAL_STORAGE)) {
                            Toast.makeText(getBaseContext(), "To download attachments, Please tap allow when prompted", Toast.LENGTH_LONG).show();
                            ActivityCompat.requestPermissions(MainWebActivity.this, new String[]{android.Manifest.permission.WRITE_EXTERNAL_STORAGE},
                                    110);
                        } else {
                            Toast.makeText(getBaseContext(), "To download attachments, Please tap allow when prompted", Toast.LENGTH_LONG).show();
                            ActivityCompat.requestPermissions(MainWebActivity.this, new String[]{android.Manifest.permission.WRITE_EXTERNAL_STORAGE},
                                    110);
                        }
                    }
                }
            }
        });*/

        wvLogicsUser.setWebViewClient(new PQClient());
        wvLogicsUser.setWebChromeClient(new PQChromeClient());
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_PICTURES);
        File imageFile = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );
        return imageFile;
    }

    public class PQChromeClient extends WebChromeClient {

        // For Android 5.0+
        public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> filePath, FileChooserParams fileChooserParams) {
            // Double check that we don't have any existing callbacks
            if (mUploadMessage != null) {
                mUploadMessage.onReceiveValue(null);
            }
            mUploadMessage = filePath;
            Log.e("FileCooserParams => ", filePath.toString());

            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
                // Create the File where the photo should go
                File photoFile = null;
                try {
                    photoFile = createImageFile();
                    takePictureIntent.putExtra("PhotoPath", mCameraPhotoPath);
                } catch (IOException ex) {
                    // Error occurred while creating the File
                    Log.e(TAG, "Unable to create Image File", ex);
                }

                // Continue only if the File was successfully created
                if (photoFile != null) {
                    mCameraPhotoPath = "file:" + photoFile.getAbsolutePath();
                    takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(photoFile));
                } else {
                    takePictureIntent = null;
                }
            }

            Intent contentSelectionIntent = new Intent(Intent.ACTION_GET_CONTENT);
            contentSelectionIntent.addCategory(Intent.CATEGORY_OPENABLE);
            contentSelectionIntent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
            contentSelectionIntent.setType("image/*");

            Intent[] intentArray;
            if (takePictureIntent != null) {
                intentArray = new Intent[]{takePictureIntent};
            } else {
                intentArray = new Intent[2];
            }

            Intent chooserIntent = new Intent(Intent.ACTION_CHOOSER);
            chooserIntent.putExtra(Intent.EXTRA_INTENT, contentSelectionIntent);
            chooserIntent.putExtra(Intent.EXTRA_TITLE, "Image Chooser");
            chooserIntent.putExtra(Intent.EXTRA_INITIAL_INTENTS, intentArray);
            startActivityForResult(Intent.createChooser(chooserIntent, "Select images"), 1);

            return true;

        }
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        // Check if the key event was the Back button and if there's history
        if ((keyCode == KeyEvent.KEYCODE_BACK) && wvLogicsUser.canGoBack()) {
            wvLogicsUser.goBack();
            return true;
        }
        // If it wasn't the Back key or there's no web page history, bubble up to the default
        // system behavior (probably exit the activity)

        return super.onKeyDown(keyCode, event);
    }


    public class PQClient extends WebViewClient {
        ProgressDialog progressDialog;

        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {

            if (request.getUrl().toString().startsWith("tel:")) {
                try {
                    Intent intent = new Intent(Intent.ACTION_DIAL,
                            Uri.parse(request.getUrl().toString()));
                    startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                } catch (Exception e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                }
                wvLogicsUser.goBack();
                return true;
            } else if (request.getUrl().toString().startsWith("mailto:")) {
                try {
                    startActivity(new Intent(Intent.ACTION_SENDTO, Uri.parse(request.getUrl().toString())));
                } catch (ActivityNotFoundException e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                } catch (Exception e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                }
                wvLogicsUser.goBack();
                return true;
            } else if (request.getUrl().toString().startsWith("gbwhatsapp:")) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(request.getUrl().toString()));
                startActivity(intent);
                wvLogicsUser.goBack();
                return true;
            } else if (request.getUrl().toString().startsWith("whatsapp:") || request.getUrl().toString().startsWith("intent://")) {
                try {
//                        || request.getUrl().toString().startsWith("http://") || request.getUrl().toString().startsWith("https://") ) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(request.getUrl().toString()));
                    if (intent.resolveActivity(getPackageManager()) != null) {
                        startActivity(intent);
                    }
                } catch (ActivityNotFoundException e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                } catch (Exception e) {
                    Log.e("TAG", "Web Call. Error: ", e);
                }
                wvLogicsUser.goBack();
                return true;
            } else
                // If url contains mailto link then open Mail Intent
                if (request.getUrl().toString().contains("mailto:")) {
                    // Could be cleverer and use a regex
                    //Open links in new browser
                    view.getContext().startActivity(
                            new Intent(Intent.ACTION_VIEW, Uri.parse(request.getUrl().toString())));
                    // Here we can open new activity
                    return true;
                } else {
                    // Stay within this webview and load url
                    view.loadUrl(request.getUrl().toString());
                    return true;
                }
        }

        @Override
        public void onReceivedError(WebView webView, int errorCode, String description, String failingUrl) {
            try {
                webView.stopLoading();
            } catch (Exception e) {
            }

            if (webView.canGoBack()) {
                webView.goBack();
            }

            webView.loadUrl("about:blank");
            AlertDialog alertDialog = new AlertDialog.Builder(WebActivity.this).create();
            alertDialog.setTitle("Error");
            alertDialog.setMessage("Check your internet connection and try again.");
            alertDialog.setButton(DialogInterface.BUTTON_POSITIVE, "Try Again", (dialog, which) -> {
                finish();
                startActivity(getIntent());
            });

            super.onReceivedError(webView, errorCode, description, failingUrl);
        }

        //Show loader on url load
        public void onPageStarted(WebView view, String url, Bitmap favicon) {

            // Then show progress  Dialog
            // in standard case YourActivity.this
            if (progressDialog == null) {
                progressDialog = new ProgressDialog(WebActivity.this);
                progressDialog.setMessage("Loading...");
                progressDialog.hide();
            }
        }

        // Called when all page resources loaded
        public void onPageFinished(WebView view, String url) {
            wvLogicsUser.loadUrl("javascript:(function(){ " +
                    "document.getElementById('android-app').style.display='none';})()");
            if(url.contains("print")){
                createWebPrintJob(view);
            }
            try {
                // Close progressDialog
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                    progressDialog = null;
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    private void createWebPrintJob(WebView webView) {
        PrintManager printManager = (PrintManager) this.getSystemService(Context.PRINT_SERVICE);
        PrintDocumentAdapter printAdapter = webView.createPrintDocumentAdapter();
        String jobName = getString(R.string.app_name) + " Print Test";
        printManager.print(jobName, printAdapter, new PrintAttributes.Builder().build());
    }


}