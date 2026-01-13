package com.bk.wzrjcsdrz.android;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.bk.wzrjcsdrz.android.api.Api;
import com.bk.wzrjcsdrz.android.api.ApiNew10;
import com.bk.wzrjcsdrz.android.api.ApiNew11;
import com.bk.wzrjcsdrz.android.api.ApiService;
import com.bk.wzrjcsdrz.android.api.BaseObserver;
import com.bk.wzrjcsdrz.android.api.BaseObserver1;
import com.bk.wzrjcsdrz.android.api.Result;
import com.smallbuer.jsbridge.core.BridgeHandler;
import com.smallbuer.jsbridge.core.CallBackFunction;
import com.smallbuer.jsbridge.core.X5BridgeWebView;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebIconDatabase;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebStorage;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;

import java.util.List;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;


public class MainActivity2 extends AppCompatActivity {
    WebView webView;
    ImageView show_top_v;
    ImageView menu_iv;
    private ImageView helpIv;
    private RelativeLayout showTopLy;

    String downloadImageUrl = "";
    private int requestCode;
    private String[] permissions;
    private int[] grantResults;
    private View topVvvv;
    private int index = 0;
    private FrameLayout videoContainer;
    private ProgressBar progressbar;
    private ValueCallback<Uri> mUploadCallbackForLowApi;
    private static final int REQUEST_CODE_FILE_CHOOSER = 1;
    private ValueCallback<Uri[]> mFilePathCallback5;
    private RelativeLayout bigRy;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        /* 在super.onCreate()之前添加代码块 start */
        /* 隐藏标题栏 */
//        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
//        /* 隐藏状态栏 */
//        supportRequestWindowFeature(Window.FEATURE_ACTION_BAR_OVERLAY);
//        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
//
//        WindowManager.LayoutParams lp = getWindow().getAttributes();
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
//            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
//        }
//        getWindow().setAttributes(lp);

        super.onCreate(savedInstanceState);
        View decor = getWindow().getDecorView();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED, WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
//            decor.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
            decor.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);

        }
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        setContentView(R.layout.activity_main2);
        initView();
        setopHeight();

    }

    public void hideStatusBar(Activity activity) {
        if (activity == null) return;
        Window window = activity.getWindow();
        if (window == null) return;
        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        }
        WindowManager.LayoutParams lp = window.getAttributes();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            lp.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
        }
        window.setAttributes(lp);
    }


    private void setopHeight() {
        RelativeLayout.LayoutParams linearParams = (RelativeLayout.LayoutParams) topVvvv.getLayoutParams(); //取控件textView当前的布局参数
        linearParams.height = getStatusBarHeight();// 控件的宽强制设成30

        topVvvv.setLayoutParams(linearParams);
    }

    //https://m.xiannvtu.com/
    public static String url = "https://game.greatboom.net?isApp=1";
//    public static String url = "file:///android_asset/index.html";


    //先定义
    private static final int REQUEST_EXTERNAL_STORAGE = 1;

    private static String[] PERMISSIONS_STORAGE = {
            "android.permission.READ_EXTERNAL_STORAGE",
            "android.permission.WRITE_EXTERNAL_STORAGE"};

    //然后通过一个函数来申请
    public static void verifyStoragePermissions(Activity activity) {

        // 没有写的权限，去申请写的权限，会弹出对话框
        ActivityCompat.requestPermissions(activity, PERMISSIONS_STORAGE, REQUEST_EXTERNAL_STORAGE);

    }


    @SuppressLint({"NewApi", "WrongConstant"})
    protected void initView() {
        topVvvv = (View) findViewById(R.id.top_vvvv);
        webView = findViewById(R.id.webview);
        show_top_v = findViewById(R.id.show_top_v);
        showTopLy = findViewById(R.id.show_top_ly);
        videoContainer = (FrameLayout) findViewById(R.id.videoContainer);
        progressbar = (ProgressBar) findViewById(R.id.progressbar);
        bigRy = (RelativeLayout) findViewById(R.id.big_ry);
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        // 设置允许访问文件数据
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDatabaseEnabled(true);
        settings.setSavePassword(true);
        settings.setSaveFormData(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);

        settings.setSupportZoom(false);
        webView.setScrollBarStyle(WebView.SCROLLBARS_OUTSIDE_OVERLAY);
//        webView.setHorizontalScrollbarOverlay(true);
        webView.setHorizontalScrollBarEnabled(true);
        webView.requestFocus();
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        // 设置在WebView内部是否允许通过file url加载的 Js代码读取其他的本地文件
        // Android 4.1前默认允许，4.1后默认禁止
        settings.setAllowFileAccessFromFileURLs(true);
        // 设置WebView内部是否允许通过 file url 加载的 Javascript 可以访问其他的源(包括http、https等源)
        // Android 4.1前默认允许，4.1后默认禁止
        settings.setAllowUniversalAccessFromFileURLs(true);

        webView.setWebChromeClient(new MyWebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView webView, String s) {
                LogUtils.i("地址是啥：" + s);
                if (s.contains("api.ehpay168.com")){
                    openLinkInBrowser(s);
                    return true;
                }else {
                    return super.shouldOverrideUrlLoading(webView, s);
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                LogUtils.i("地址是啥1：" + webResourceRequest.getUrl().toString());
                //https://api.ehpay168.com/api/v1/cashier/GX202507041617052057718
                if (webResourceRequest.getUrl().toString().contains("api.ehpay168.com")){
                    LogUtils.i("地址是啥11：" + webResourceRequest.getUrl().toString());
                    openLinkInBrowser(webResourceRequest.getUrl());
                    return true;
                }else{
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
            }

            @Override
            public void onPageFinished(WebView webView, String s) {
                super.onPageFinished(webView, s);
                handler.postDelayed(() -> {
                    progressbar.setVisibility(View.GONE);
                    showTopLy.setVisibility(View.GONE);
                }, 500);
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest request) {
                // 获取请求的URL

                // 如果不是file域请求，则返回null继续加载
                return super.shouldInterceptRequest(webView, request);
            }
        });
        Log.i("XHXDEBUG", "XHXDEBUGURL:::" + url);

        getBaseUrls();

//        handler.postDelayed(() -> showTopLy.setVisibility(View.GONE), 2000);
//        verifyStoragePermissions(this);


//        webView.addHandlerLocal("openLinkInBrowser", new BridgeHandler() {
//            @Override
//            public void handler(Context context, String s, CallBackFunction callBackFunction) {
//                LogUtils.i("openLinkInBrowser:"+s);
//                callBackFunction.onCallBack("");
//                openLinkInBrowser(s);
//            }
//        });

    }

    private void openLinkInBrowser(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    private void openLinkInBrowser(Uri url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, url);
            startActivity(intent);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    // 清除 X5 内核的缓存
    public void clearX5Cache() {
        // 清除 WebView 缓存
        QbSdk.clearAllWebViewCache(getApplicationContext(), true);
        // 清除 WebStorage 缓存
        WebStorage.getInstance().deleteAllData();
        // 清除 WebIconDatabase 缓存
        WebIconDatabase.getInstance().removeAllIcons();

    }


    private Intent getFilerChooserIntent() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        return intent;
    }

    public static int REQUEST_CODE_FOR_QRCODE_SCAN = 1016;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case REQUEST_CODE_FILE_CHOOSER:
                if (resultCode == RESULT_OK || resultCode == RESULT_CANCELED) {
//                    LogUtils.i("000000000000000000000:" + data.getData() + ";;;" + resultCode);
                    afterFileChooseGoing(resultCode, data);
                }
                break;
            default:
                break;
        }
    }


    /**
     * onActivityResult方法
     */

    private void afterFileChooseGoing(int resultCode, Intent data) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (mFilePathCallback5 == null) {
                return;
            }
//            LogUtils.i("11111111111111111111111111");
//            LogUtils.i("11111111111111111111111111:" + WebChromeClient.FileChooserParams.parseResult(resultCode, data));
//            LogUtils.i("11111111111111111111111111:" + data.getData());

            mFilePathCallback5.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, data));
            mFilePathCallback5 = null;
        } else {
            if (mUploadCallbackForLowApi == null) {
                return;
            }
            Uri result = data == null ? null : data.getData();
            mUploadCallbackForLowApi.onReceiveValue(result);
            mUploadCallbackForLowApi = null;
        }

    }

    private void getBaseUrls() {

        Api.getInstance().getChannelInfo(ApiService.Site_Id)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new BaseObserver<Result<DomainBean>>() {

                    @Override
                    public void onSuccess(Result<DomainBean> feedbackResp) {
//                        LogUtils.i("请求结果是啥：" + GsonUtils.beanToJSONString(feedbackResp.data));
                        InitApp.saveString("domain", feedbackResp.data.getDomain());
//                        LogUtils.i("请求结果是啥1：" + feedbackResp.data.getDomain() + "?isApp=1");
//                        if (!feedbackResp.data.getClient_version().equals(InitApp.getString("Client_version", ""))) {
//                            clearX5Cache();
//                        }
                        InitApp.saveString("Client_version", feedbackResp.data.getClient_version());
                        checkNet(feedbackResp.data);
                    }

                    @Override
                    public void onError(int code, String msg) {
                        toLoadUrl(InitApp.getString("domain", ApiService.DEFAULT_WEB_URL));

                    }
                });
    }

    int indexGames = 0;

    private void checkNet(DomainBean data) {
        List<DomainBean> domainBeans = data.getDomain_ext();
        if (domainBeans == null || domainBeans.size() > 0) {
            toChcek(data, domainBeans);
//            isToLoad = false;
//            for (int i = 1;i< domainBeans.size();i++){
//                toChcek1(data,domainBeans.get(i).getDomain());
//            }
        } else {
            toLoadUrl(data.getDomain());
        }

    }


    private void toChcek(DomainBean data, List<DomainBean> domainBeans) {
        String urls = domainBeans.get(indexGames).getDomain();
        if (urls.endsWith("/")) {
            urls += ApiService.NET_TEST_FILE1;
        } else {
            urls += ApiService.NET_TEST_FILE;
        }

        ApiNew10.getInstance().getConfigs(urls)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new BaseObserver1<String>() {

                    @Override
                    public void onSuccess(String feedbackResp) {
                        toLoadUrl(domainBeans.get(indexGames).getDomain());
                    }

                    @Override
                    public void onError(int code, String msg) {
                        if (domainBeans.size() > 1) {
                            isToLoad = false;
                            countS = 0;
                            for (int i = 1; i < domainBeans.size(); i++) {
                                toChcek1(data, domainBeans.get(i).getDomain());
                            }
                        } else {
                            toLoadUrl(data.getDomain());
                        }
                    }
                });


    }


    boolean isToLoad = false;
    int countS = 0;

    private void toChcek1(DomainBean data, String url) {
        String urls = url;
        if (urls.endsWith("/")) {
            urls += ApiService.NET_TEST_FILE1;
        } else {
            urls += ApiService.NET_TEST_FILE;
        }
        String finalUrls = urls;
        ApiNew11.getInstance().getConfigs(urls)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new BaseObserver1<String>() {

                    @Override
                    public void onSuccess(String feedbackResp) {
                        if (!isToLoad) {
                            isToLoad = true;
                            toLoadUrl(url);
                        }
                    }

                    @Override
                    public void onError(int code, String msg) {
//                        toChcek(data,data.getDomain_ext());
                        if (!isToLoad) {
                            countS++;
                        }
                        if (countS >= data.getDomain_ext().size()) {
                            toLoadUrl(data.getDomain());
                        }
                    }
                });


    }


    private void toLoadUrl(String domain) {
        if (domain.endsWith("/")) {
            domain = domain.substring(0, domain.length() - 1);
        }
        LogUtils.i("请求地址是啥：" + domain + "?isApp=1");
        webView.loadUrl(domain + "?isApp=1");
//        webView.loadUrl("https://game-test.qtalk666.top/");
    }

    Handler handler = new Handler();

    public class JavaScriptinterface {
        Context context;

        public JavaScriptinterface(Context c) {
            context = c;
        }

    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {
            case REQUEST_EXTERNAL_STORAGE:
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED && grantResults[1] == PackageManager.PERMISSION_GRANTED) {
                }
                break;
            default:
                break;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    /**
     * 设置网页中图片的点击事件
     *
     * @param view
     */
    public static void setWebImageClick(WebView view, String method) {


    }


//    @Override
//    public boolean onKeyDown(int keyCode, KeyEvent event) {
//
//        if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//            if (webView.canGoBack()) {
//                webView.goBack();
//                return true;
//            } else {
//                ExitOutDialog exitOutDialog = new ExitOutDialog(this);
//                exitOutDialog.setLeftButton(v -> {
//                    exitOutDialog.dismiss();
//
//                });
//                exitOutDialog.setRightButton(v -> {
//                    exitOutDialog.dismiss();
//                    System.exit(0);
//                });
//                exitOutDialog.show();
//                return true;
//
//            }
//
//        }
//        return super.onKeyDown(keyCode, event);
//    }


    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            ExitOutDialog exitOutDialog = new ExitOutDialog(this);
            exitOutDialog.setLeftButton(v -> {
                exitOutDialog.dismiss();

            });
            exitOutDialog.setRightButton(v -> {
                exitOutDialog.dismiss();
                super.onBackPressed();
            });
            exitOutDialog.show();
        }
    }

    @Override
    public void onDestroy() {
        WebViewCacheInterceptorInst.getInstance().clearCache();

        if (webView != null) {
            //加载null内容
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            //清除历史记录
            webView.clearHistory();
            //移除WebView
//            ((ViewGroup) webView.getParent()).removeView(webView);
            //销毁VebView
            webView.destroy();
        }
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();


    }

    @Override
    protected void onPause() {
        super.onPause();

    }


    /**
     * 获取状态栏高度
     *
     * @return
     */
    public int getStatusBarHeight() {
        int result = 0;
        //获取状态栏高度的资源id
        int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            result = getResources().getDimensionPixelSize(resourceId);
        }
        return result;
    }
    //wp-caption alignnone

    /**
     * **********************
     *
     * @Author bug machine
     * 创建时间： 2025/1/16 16:06
     * 用途
     * **********************
     */
    public class MyWebChromeClient extends WebChromeClient {


        // For Android 3.0+
        public void openFileChooser(com.tencent.smtt.sdk.ValueCallback<Uri> uploadMsg) {
            LogUtils.i("UPFILE", "in openFile Uri Callback");
            if (uploadMsg != null) {
                mUploadCallbackForLowApi.onReceiveValue(null);
            }
            mUploadCallbackForLowApi = uploadMsg;
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("*/*");
            startActivityForResult(Intent.createChooser(i, "File Chooser"), REQUEST_CODE_FILE_CHOOSER);
        }

        // For Android 3.0+
        public void openFileChooser(com.tencent.smtt.sdk.ValueCallback uploadMsg, String acceptType) {
            LogUtils.i("UPFILE", "in openFile Uri Callback has accept Type" + acceptType);
            if (mUploadCallbackForLowApi != null) {
                mUploadCallbackForLowApi.onReceiveValue(null);
            }
            mUploadCallbackForLowApi = uploadMsg;
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            String type = TextUtils.isEmpty(acceptType) ? "*/*" : acceptType;
            i.setType(type);
            startActivityForResult(Intent.createChooser(i, "File Chooser"),
                    REQUEST_CODE_FILE_CHOOSER);
        }

        // For Android 4.1
        public void openFileChooser(com.tencent.smtt.sdk.ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
            LogUtils.i("UPFILE", "in openFile Uri Callback has accept Type" + acceptType + "has capture" + capture);
            if (mUploadCallbackForLowApi != null) {
                mUploadCallbackForLowApi.onReceiveValue(null);
            }
            mUploadCallbackForLowApi = uploadMsg;
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            String type = TextUtils.isEmpty(acceptType) ? "*/*" : acceptType;
            i.setType(type);
            startActivityForResult(Intent.createChooser(i, "File Chooser"), REQUEST_CODE_FILE_CHOOSER);
        }

        //Android 5.0+
        @Override
        @SuppressLint("NewApi")
        public boolean onShowFileChooser(WebView webView, com.tencent.smtt.sdk.ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
            if (mFilePathCallback5 != null) {
                mFilePathCallback5.onReceiveValue(null);
            }
            LogUtils.i("UPFILE", "file chooser params：" + fileChooserParams.toString());
            mFilePathCallback5 = filePathCallback;
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            if (fileChooserParams != null && fileChooserParams.getAcceptTypes() != null
                    && fileChooserParams.getAcceptTypes().length > 0) {
                i.setType(fileChooserParams.getAcceptTypes()[0]);
            } else {
                i.setType("*/*");
            }
            startActivityForResult(Intent.createChooser(i, "File Chooser"), REQUEST_CODE_FILE_CHOOSER);
            return true;
        }
    }

}
