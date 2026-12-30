package com.bilibili.lib.fasthybrid.runtime.ability.toy;

import com.alibaba.fastjson.JSONObject;
import com.bilibili.okretro.GeneralResponse;
import com.bilibili.okretro.call.BiliCall;
import java.util.List;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.BaseUrl;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: 哔哩哔哩_9.25.0.apk */
@BaseUrl("https://miniapp.bilibili.com")
public interface ToyOpenApi {
    @GET("/open/open_api/v1/miniapp/up/info")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> getAuthorProfile();

    @GET("/open/open_api/v1/miniapp/up/relation")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> getAuthorRelation(@Query("access_key") String str);

    @GET("/open/open_api/v1/miniapp/up/archives")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> getAuthorVideos(@Query("page") int i, @Query("size") int i2);

    @GET("/open/open_api/v1/miniapp/cloud-storage/get")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> getCloudStorage(@Query("keys") List<String> list, @Query("access_key") String str);

    @GET("/open/open_api/v1/miniapp/common/qr-code")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> getQrCode(@Query("path") String str, @Query("size") int i, @Query("access_key") String str2);

    @POST("/open/open_api/v1/miniapp/cloud-storage/delete")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> removeCloudStorage(@Body RequestBody requestBody, @Query("access_key") String str);

    @POST("/open/open_api/v1/miniapp/cloud-storage/set")
    @NotNull
    BiliCall<GeneralResponse<JSONObject>> setCloudStorage(@Body RequestBody requestBody, @Query("access_key") String str);
}
