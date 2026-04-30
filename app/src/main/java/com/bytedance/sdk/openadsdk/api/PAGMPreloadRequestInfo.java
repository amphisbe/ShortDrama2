package com.bytedance.sdk.openadsdk.api;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class PAGMPreloadRequestInfo {
    private PAGRequest gb;
    private List<String> pFY;

    public PAGRequest getPagRequest() {
        return this.gb;
    }

    public List<String> getSlotIds() {
        return this.pFY;
    }

    public PAGMPreloadRequestInfo(PAGRequest pAGRequest, List<String> list) {
        this.gb = pAGRequest;
        this.pFY = list;
    }
}
