package com.bytedance.sdk.openadsdk.api.open;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int gb;

    public PAGAppOpenRequest() {
    }

    public PAGAppOpenRequest(Context context) {
        super(context);
    }

    public int getTimeout() {
        return this.gb;
    }

    public void setTimeout(int i) {
        this.gb = i;
    }
}
