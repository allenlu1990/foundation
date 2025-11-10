package com.demandplatform.framework.httpApi.interceptor;

import com.demandplatform.common.utils.Message;
import com.demandplatform.common.utils.StringUtils;
import com.demandplatform.common.utils.email.domain.AttachmentFile;
import com.github.lianjiatech.retrofit.spring.boot.interceptor.BasePathMatchInterceptor;
import com.google.gson.Gson;
import okhttp3.*;
import okio.Buffer;

import java.io.File;
import java.io.IOException;

/**
 * @author allen
 * @date 2021年08月10日 9:53
 */
public class MessageInterceptor extends BasePathMatchInterceptor {

    @Override
    protected Response doIntercept(Chain chain) throws IOException {
        Request request = chain.request();
        final Request copy = request.newBuilder().build();
        final Buffer buffer = new Buffer();
        copy.body().writeTo(buffer);
        Message message = new Gson().fromJson(buffer.readUtf8(), Message.class);
        MultipartBody.Builder builder = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("title", message.getTitle())
                .addFormDataPart("sendTos", String.join(",", message.getSendTos()))
                .addFormDataPart("messageContext", message.getMessageContext())
                .addFormDataPart("messageType", message.getMessageType());
        if (StringUtils.isNotEmpty(message.getHyperlink())) {
            builder.addFormDataPart("hyperlink", message.getHyperlink());
        }
        if (message.getAttachmentFiles() != null && message.getAttachmentFiles().size() > 0) {
            for (AttachmentFile file : message.getAttachmentFiles()) {
                builder.addFormDataPart("file", file.getFileName(),
                        RequestBody.create(MediaType.parse("application/octet-stream"), new File(file.getFilePath())));
            }
        }
        Request newRequest = request.newBuilder().post(builder.build()).build();
        return chain.proceed(newRequest);
    }


}
