package com.demandplatform.framework.httpApi.api;


import com.demandplatform.framework.httpApi.domain.CaseNumPositionInfo;
import com.demandplatform.framework.httpApi.domain.Result;
import com.github.lianjiatech.retrofit.spring.boot.annotation.RetrofitClient;
import org.springframework.stereotype.Service;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

import java.util.Map;

@RetrofitClient(baseUrl = "http://10.30.6.245:6061/foreign/", readTimeoutMs=1000*60*2)
@Service
public interface TcsMapDataApi {

    @GET("getPositionByCaseNum")
    Result<CaseNumPositionInfo> getPositionByCaseNum(@QueryMap Map<String, Object> map);

}
