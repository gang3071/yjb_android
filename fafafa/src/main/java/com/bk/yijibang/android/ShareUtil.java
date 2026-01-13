package com.bk.wzrjcsdrz.android;


import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;

import androidx.annotation.DrawableRes;
import androidx.core.app.ShareCompat;

import java.util.ArrayList;

/**
 * 分享工具类
 * Created by xuhuixiang on 2017/11/2.
 */
public class ShareUtil {

    private static final String EMAIL_ADDRESS = "1234@qq.com";

    public static void shareText(Context context, String text, String title) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        context.startActivity(Intent.createChooser(intent, title));
    }


    public static void shareUrl(Activity context, String url, String title,String des) {
        Intent intent = ShareCompat.IntentBuilder.from(context)
                .setType("text/html")
                .setHtmlText("<a href='"+url+"'>"+des+"</a>")
                .setSubject(title).getIntent();
        context.startActivity(intent);
    }


    public static void shareImage(Context context, Uri uri, String title) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("image/*");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        context.startActivity(Intent.createChooser(intent, title));
    }




    public static void shareImageString(Context context, String uri, String title) {
        Uri mUri = SDCardUtils.getMediaUriFromPath(context,uri);
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("image/png");
        intent.putExtra(Intent.EXTRA_STREAM, mUri);
        context.startActivity(Intent.createChooser(intent, title));
    }






    public static void sendEmail(Context context, String title) {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + EMAIL_ADDRESS));
        context.startActivity(Intent.createChooser(intent, title));
    }

    public static void sendMoreImage(Context context, ArrayList<Uri> imageUris, String title) {
        Intent mulIntent = new Intent(Intent.ACTION_SEND_MULTIPLE);
        mulIntent.putParcelableArrayListExtra(Intent.EXTRA_STREAM, imageUris);
        mulIntent.setType("image/*");
        context.startActivity(Intent.createChooser(mulIntent, "多图文件分享"));
    }


    public static String getResourcesUri(Resources resources, @DrawableRes int id) {
        String uriPath = ContentResolver.SCHEME_ANDROID_RESOURCE + "://" +
                resources.getResourcePackageName(id) + "/" +
                resources.getResourceTypeName(id) + "/" +
                resources.getResourceEntryName(id);
//        Toast.makeText(this, "Uri:" + uriPath, Toast.LENGTH_SHORT).show();
        return uriPath;
    }
}