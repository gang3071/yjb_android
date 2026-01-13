package com.bk.wzrjcsdrz.android;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.WindowManager;

import com.tencent.bugly.crashreport.CrashReport;

import ren.yale.android.cachewebviewlib.WebViewCacheInterceptor;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/**
 * Application 主入口
 *
 * @author xuhuixiang
 */

public class InitApp extends Application {
    public static Context AppContext;
    public static InitApp initApp;


    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);

    }


    @Override
    public void onCreate() {
        super.onCreate();
        AppContext = getApplicationContext();
        initApp = this;

        CrashReport.initCrashReport(getApplicationContext(), "af0e3d7852", true);
        WebViewCacheInterceptorInst.getInstance().
                init(new WebViewCacheInterceptor.Builder(getApplicationContext()));

    }


    public static void saveString(String key, String value) {
        SharedPreferences sp = AppContext.getSharedPreferences("InitApp", Activity.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString(key, value);
        editor.apply();
    }

    public static String getString(String key, String defValue) {
        Context context = AppContext;
        if (context == null) {
            return defValue;
        }
        SharedPreferences sp = context.getSharedPreferences("InitApp", Activity.MODE_PRIVATE);
        return sp.getString(key, defValue);
    }
}
