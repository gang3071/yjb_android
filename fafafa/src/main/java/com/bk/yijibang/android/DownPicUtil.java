package com.bk.wzrjcsdrz.android;

import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Random;
/**
 * 图片下载的工具类
 */
public class DownPicUtil {
    /**
     *下载图片，返回图片的地址
     * @param url
     */
    public static void downPic(String url,DownFinishListener downFinishListener){
// 获取存储卡的目录
        String filePath = Environment.getExternalStorageDirectory().getPath();
        File file = new File(filePath+File.separator+"jiyou");
        if(!file.exists()){
            file.mkdir();
        }
        loadPic(file.getPath(),url,downFinishListener);
    }
    private static void loadPic(final String filePath, final String url, final DownFinishListener downFinishListener) {
        Log.i("XHXDEBUG", "XHXDEBUG图片地址111：" + url);

        new AsyncTask<Void,Void,String> (){
            String fileName;
            InputStream is;
            OutputStream out;
            @Override
            protected String doInBackground(Void... voids) {
// 下载文件的名称
                String[] split = url.split("/");
                String newString = split[split.length - 1];
                fileName =newString.substring(newString.length()-20,newString.length()) ;
                Log.i("XHXDEBUG", "XHXDEBUG图片地址1112222：" + fileName);
//
                // 创建目标文件,不是文件夹
                File picFile = new File(filePath + File.separator + fileName);
                if(picFile.exists()){
                    return picFile.getPath();
                }
                try {
                    URL picUrl = new URL(url);
                    HttpURLConnection conn = (HttpURLConnection) picUrl.openConnection();
                    conn.setConnectTimeout(50000);
                    conn.setReadTimeout(50000);
//                    conn.addRequestProperty("accept","image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8");
//                    conn.addRequestProperty("sec-fetch-dest","image");
//                    conn.addRequestProperty("User-Agent","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/53.0.2785.143 Safari/537.36");
                    conn.connect();
                    Log.i("XHXDEBUG", "XHXDEBUG状态码：" + conn.getResponseCode());
                    Log.i("XHXDEBUG", "XHXDEBUG状态码11：" + conn.getResponseMessage());

                    //通过图片的链接打开输入流
                    is = conn.getInputStream();
                    if(is==null){
                        return null;
                    }
                    out = new FileOutputStream(picFile);
                    byte[] b=new byte[1024];
                    int end ;
                    while ((end=is.read(b))!=-1){
                        out.write(b,0,end);
                    }
                    Log.e("XHXDEBUG","OK??----------");
                    if(is!=null){
                        is.close();
                    }
                    if(out!=null){
                        out.close();
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                    Log.e("XHXDEBUG","OK??----------dddd "+e.getMessage());

                } catch (IOException e) {
                    e.printStackTrace();
                    Log.e("XHXDEBUG","OK??----------dddd111 "+e.getMessage());

                }
                return picFile.getPath();
            }
            @Override
            protected void onPostExecute(String s) {
                super.onPostExecute(s);
                if(s!=null){
                    downFinishListener.getDownPath(s);
                }
            }
        }.execute();
    }
    //下载完成回调的接口
    public interface DownFinishListener{
        void getDownPath(String s);
    }
}
