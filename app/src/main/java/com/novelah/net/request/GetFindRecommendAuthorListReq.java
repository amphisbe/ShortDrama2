package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class GetFindRecommendAuthorListReq extends BaseRequest {
    private int pageIndex;
    private int pageSize;
    private long queryTime;

    public GetFindRecommendAuthorListReq(int i, int i2, long j) {
        super("GetFindRecommendAuthorList", "1.0");
        this.pageIndex = i;
        this.pageSize = i2;
        this.queryTime = j;
    }
}
