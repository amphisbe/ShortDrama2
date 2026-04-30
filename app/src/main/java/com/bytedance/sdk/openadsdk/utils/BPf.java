package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BPf {
    public static void gb(Uri uri, com.bytedance.sdk.openadsdk.core.nU nUVar) {
        if (nUVar == null || !nUVar.gb(uri)) {
            return;
        }
        try {
            nUVar.pFY(uri);
        } catch (Exception e) {
            e.toString();
        }
    }

    public static String gb(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
