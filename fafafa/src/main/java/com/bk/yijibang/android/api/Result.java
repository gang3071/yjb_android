package com.bk.wzrjcsdrz.android.api;


import com.bk.wzrjcsdrz.android.GsonUtils;

import java.io.Serializable;

/**
 * created by wmm on 2020/9/8
 */
public class Result<T> implements Serializable {

    public String msg;
    public int code;
    public T data;


    public boolean isSuccessful() {
        return code == 200;
    }

    @Override
    public String toString() {
        return "Result{" +
                "message='" + msg + '\'' +
                ", code=" + code +
                ", data=" + GsonUtils.beanToJSONString(data) +
                '}';
    }
}
