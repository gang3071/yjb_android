package com.bk.wzrjcsdrz.android;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.provider.MediaStore;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * SD卡工具类
 * @author xuhuixiang
 */
public class SDCardUtils {
    //文件的缓存目录
    public static String filePathType= Environment.getExternalStorageDirectory().getPath() + File.separator +"jiyou";

    /**
     * @param path 文件夹路径
     */
    public static void isExist(String path) {
        File file = new File(path);
        //判断文件夹是否存在,如果不存在则创建文件夹
        if (!file.exists()) {
            file.mkdir();
        }
    }

    /**
     * @param path 文件夹路径
     */
    public static boolean isExistLocal(String path) {
        File file = new File(path);
        //判断文件夹是否存在,如果不存在则创建文件夹
        return file.exists();
    }

    /**
     * 计算Sdcard的剩余大小
     * @return MB
     */
    public static long getAvailableSize()
    {

        String sdcard= Environment.getExternalStorageState();
        String state=Environment.MEDIA_MOUNTED;
        File file=Environment.getExternalStorageDirectory();
        StatFs statFs=new StatFs(file.getPath());
        if(sdcard.equals(state))
        {
            //获得Sdcard上每个block的size
            long blockSize=statFs.getBlockSize();
            //获取可供程序使用的Block数量
            long blockavailable=statFs.getAvailableBlocks();
            //计算标准大小使用：1024，当然使用1000也可以
            long blockavailableTotal=blockSize*blockavailable/1024/1024/1024;
            return blockavailableTotal;
        }else
        {
            return -1;
        }
    }



    /**
     * 遍历文件夹下的文件
     *
     * @param file 地址
     */
    public static List<File> getDirectory(File file) {
        List<File> list = new ArrayList<>();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return null;
        } else {
            for (File f : fileArray) {
                if (f.isDirectory()) {
                    list.add(0, f);
                }
            }
        }
        return list;
    }


    /**
     * 重命名文件
     *
     * @param oldPath 原来的文件地址
     * @param newPath 新的文件地址
     */
    public static void renameFile(String oldPath, String newPath) {
        File oleFile = new File(oldPath);
        File newFile = new File(newPath);
        //执行重命名
        oleFile.renameTo(newFile);
    }



    /**
     * 获取文件夹大小
     *
     * @param file File实例
     * @return long
     */
    public static long getFolderSize(File file) {
        long size = 0;
        try {
            File[] fileList = file.listFiles();
            for (int i = 0; i < fileList.length; i++) {
                if (fileList[i].isDirectory()) size = size + getFolderSize(fileList[i]);
                else size = size + fileList[i].length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return size;
    }



    /***
     * 将指定路径的图片转uri
     * @param context
     * @param path ，指定图片(或文件)的路径
     * @return
     */
//    public static Uri getMediaUriFromPath(Context context, String path) {
//        Uri mediaUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
//        Cursor cursor = context.getContentResolver().query(mediaUri,
//                null,
//                MediaStore.Images.Media.DISPLAY_NAME + "= ?",
//                new String[] {path.substring(path.lastIndexOf("/") + 1)},
//                null);
//
//        Uri uri = null;
//        if(cursor.moveToFirst()) {
//            uri = ContentUris.withAppendedId(mediaUri,
//                    cursor.getLong(cursor.getColumnIndex(MediaStore.Images.Media._ID)));
//        }
//        cursor.close();
//        return uri;
//    }


    public static Uri getMediaUriFromPath(Context context, String filePath) {
//        String filePath = imageFile.getAbsolutePath();
        Cursor cursor = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                new String[] { MediaStore.Images.Media._ID }, MediaStore.Images.Media.DATA + "=? ",
                new String[] { filePath }, null);
        Uri uri = null;

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int id = cursor.getInt(cursor.getColumnIndex(MediaStore.MediaColumns._ID));
                Uri baseUri = Uri.parse("content://media/external/images/media");
                uri = Uri.withAppendedPath(baseUri, "" + id);
            }

            cursor.close();
        }

        if (uri == null) {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.DATA, filePath);
            uri = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        }

        return uri;
    }


//    public static Uri getMediaUriFromPath(Context context,String url){
//        File tempFile = new File(url);
//        //判断版本
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {   //如果在Android7.0以上,使用FileProvider获取Uri
//            try{
//                return FileProvider.getUriForFile(context, context.getPackageName()+".fileprovider", tempFile);
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//        } else {    //否则使用Uri.fromFile(file)方法获取Uri
//            return Uri.fromFile(tempFile);
//        }
//        return null;
//    }

}
