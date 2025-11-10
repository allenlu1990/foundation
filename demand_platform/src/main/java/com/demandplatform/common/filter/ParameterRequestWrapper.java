package com.demandplatform.common.filter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.demandplatform.common.utils.StringUtils;
import org.apache.commons.io.IOUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.*;

/**
 * 构建去除参数空格的request
 *
 * @author shancf
 * @date 2022/03/15 15:25
 **/
public class ParameterRequestWrapper extends HttpServletRequestWrapper {

    private Map<String, String[]> params = new HashMap<String, String[]>();

    public ParameterRequestWrapper(HttpServletRequest request) {
        // 将request交给父类，以便于调用对应方法的时候，将其输出，其实父亲类的实现方式和第一种new的方式类似
        super(request);
        //将参数表，赋予给当前的Map以便于持有request中的参数
        Map<String, String[]> requestMap = request.getParameterMap();
        this.params.putAll(requestMap);
        this.modifyParameterValues();
    }

    /**
     * 重写getInputStream方法  post类型的请求参数必须通过流才能获取到值
     */
    @Override
    public ServletInputStream getInputStream() throws IOException {
        try {
            //非json类型，直接返回
            if (super.getHeader(HttpHeaders.CONTENT_TYPE).toLowerCase().indexOf(MediaType.APPLICATION_JSON_VALUE.toLowerCase()) < 0) {
                return super.getInputStream();
            }
            //为空，直接返回
            String json = IOUtils.toString(super.getInputStream(), "utf-8");
            if (StringUtils.isEmpty(json)) {
                return super.getInputStream();
            }
            Object commonObject = JSONObject.parse(json);
            if (commonObject instanceof JSONArray) {
                List<Object> list = this.jsonStringToList((JSONArray)commonObject);
                ByteArrayInputStream bis = new ByteArrayInputStream(JSON.toJSONString(list).getBytes("utf-8"));
                return new MyServletInputStream(bis);
            } else if (commonObject instanceof JSONObject) {
                Map<String, Object> map = this.jsonStringToMap((JSONObject)commonObject);
                ByteArrayInputStream bis = new ByteArrayInputStream(JSON.toJSONString(map).getBytes("utf-8"));
                return new MyServletInputStream(bis);
            } else {
                return super.getInputStream();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return super.getInputStream();
        }
    }

    /**
     * 将parameter的值去除空格后重写回去
     */
    public void modifyParameterValues() {
        Set<String> set = params.keySet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            String key = (String) it.next();
            String[] values = params.get(key);
            values[0] = values[0].trim();
            params.put(key, values);
        }
    }

    /**
     * 重写getParameter 参数从当前类中的map获取
     */
    @Override
    public String getParameter(String name) {
        String[] values = params.get(name);
        if (values == null || values.length == 0) {
            return null;
        }
        return values[0];
    }

    /**
     * 重写getParameterValues
     */
    public String[] getParameterValues(String name) {//同上
        return params.get(name);
    }

    /**
     * 将json串转成list,并去除参数值首尾空格
     *
     * @param jsonArray
     * @return
     */
    private List<Object> jsonStringToList(JSONArray jsonArray) {
        List<Object> list = new ArrayList<>();
        Iterator<Object> it = jsonArray.iterator();
        while (it.hasNext()) {
            Object obj = it.next();
            if (obj instanceof JSONObject) {
                list.add(jsonStringToMap((JSONObject)obj));
            } else if (obj instanceof String) {
                list.add(obj.toString().trim());
            } else {
                list.add(obj);
            }
        }
        return list;
    }

    /**
     * 将json串转成map,并去除参数值首尾空格
     *
     * @param jsonObject
     * @return
     */
    private Map<String, Object> jsonStringToMap(JSONObject jsonObject) {
        Map<String, Object> map = new HashMap<>();
        for (Object k : jsonObject.keySet()) {
            Object o = jsonObject.get(k);
            if (o instanceof JSONArray) {
                List<Object> list = this.jsonStringToList((JSONArray) o);
                map.put(k.toString(), list);
            } else if (o instanceof JSONObject) {
                // 如果内层是json对象的话，继续解析
                map.put(k.toString(), jsonStringToMap((JSONObject)o));
            } else {
                // 如果内层是普通对象的话，直接放入map中
                // map.put(k.toString(), o.toString().trim());
                if (o instanceof String) {
                    map.put(k.toString(), o.toString().trim());
                } else {
                    map.put(k.toString(), o);
                }
            }
        }
        return map;
    }

    /**
     * 判断字符串是否可以转化为json对象
     *
     * @param content
     * @return
     */
    public static boolean isJsonObject(String content) {
        // 此处应该注意，不要使用StringUtils.isEmpty(),因为当content为"  "空格字符串时，JSONObject.parseObject可以解析成功，
        // 实际上，这是没有什么意义的。所以content应该是非空白字符串且不为空，判断是否是JSON数组也是相同的情况。
        if (StringUtils.isBlank(content))
            return false;
        try {
            Object jsonStr = JSONObject.parse(content);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    class MyServletInputStream extends ServletInputStream {
        private ByteArrayInputStream bis;

        public MyServletInputStream(ByteArrayInputStream bis) {
            this.bis = bis;
        }

        @Override
        public boolean isFinished() {
            return true;
        }

        @Override
        public boolean isReady() {
            return true;
        }

        @Override
        public void setReadListener(ReadListener listener) {

        }

        @Override
        public int read() throws IOException {
            return bis.read();
        }
    }

}
