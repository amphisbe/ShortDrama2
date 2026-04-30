package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class QueryParagraphInformationRequest extends BaseRequest {
    private String paragraphId;

    public QueryParagraphInformationRequest(String str) {
        super("queryParagraphInformation", "1.0");
        this.paragraphId = str;
    }
}
