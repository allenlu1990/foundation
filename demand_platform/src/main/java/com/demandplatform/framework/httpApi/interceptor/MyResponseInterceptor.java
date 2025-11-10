package com.demandplatform.framework.httpApi.interceptor;

import com.github.lianjiatech.retrofit.spring.boot.interceptor.BasePathMatchInterceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import java.io.IOException;

/**
 * @author allen
 * @date 2021年08月10日 9:53
 */
public class MyResponseInterceptor extends BasePathMatchInterceptor {
    @Override
    protected Response doIntercept(Chain chain) throws IOException {
        Request request = chain.request();
        Response response = chain.proceed(request);
        if (request.url().toString().contains("GetN7XBTimeData")) {
            String json = response.body().string();
            ResponseBody myBody = ResponseBody.create(MediaType.get("application/json"),
                    json.replaceFirst("Table", "data").toLowerCase());
            return response.newBuilder().body(myBody).build();
        }
        return response;
    }
}
