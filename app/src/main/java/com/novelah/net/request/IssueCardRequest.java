package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IssueCardRequest extends BaseRequest {
    public String advertiseType;
    public String issueType;

    public IssueCardRequest(String str) {
        super("issueCard", "1.0");
        this.advertiseType = "1";
        this.issueType = str;
    }
}
