package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class QueryCardClassInfoReq extends BaseRequest {
    private String showReadPage;

    public QueryCardClassInfoReq() {
        super("queryCardClassInfo", "1.0");
    }

    public QueryCardClassInfoReq(String str) {
        super("queryCardClassInfo", "1.0");
        this.showReadPage = str;
    }
}
