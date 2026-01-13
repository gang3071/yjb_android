package com.bk.wzrjcsdrz.android.api;

import com.bk.wzrjcsdrz.android.DomainBean;
import com.bk.wzrjcsdrz.android.InitApp;

import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Url;

/**
 * 项目名:
 * 包名       com.azhon.mvvm.api
 * 文件名:    ApiService
 * 创建时间:  2019-03-27 on 14:55
 * 描述:
 *
 */

public interface ApiService {
    String NET_TEST_FILE ="/assets/main/config.json";
    String NET_TEST_FILE1 ="assets/main/config.json";
    //测试服
//    String BASE_URL = "https://yjb-test-api.qtalk666.top";
//    String Site_Id = "74ad23cb-4354-4a5e-f3c5-df6b04c3c9b6";
//    String DEFAULT_WEB_URL = "http://game-test.qtalk666.top";


    //大陆站
    String BASE_URL = "https://api.1ting.cn";
    String Site_Id = "7e3c09b8-38ed-4092-b8ec-872fdec78499";
    String DEFAULT_WEB_URL = "https://game.senboli.com";


    //台湾站
//    String BASE_URL = "https://api.baozhuangmall.com";
//    String Site_Id = "998c6764-ed3c-4c84-807a-45d0d5706e20";
//    String DEFAULT_WEB_URL = "https://tw.wlokq.com";


    //钱来来站
//    String BASE_URL = "https://api.greatboom.net";
//    String Site_Id = "59da26e1-6549-471b-e7fc-037744d18b82";
//    String DEFAULT_WEB_URL = "https://qq.greatboom.net";


    @FormUrlEncoded
    @POST("/external/channel-info")
    Observable<Result<DomainBean>> getChannelInfo(@Field("app_id") String game_type);


    @GET
    Observable<String> getConfigs(@Url String fullUrl);



}

