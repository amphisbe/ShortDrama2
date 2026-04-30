package com.thinkup.core.express.web;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class o0 implements o {
    @Override // com.thinkup.core.express.web.o
    public final boolean o(String str) {
        if (!TextUtils.isEmpty(str)) {
            String scheme = Uri.parse(str).getScheme();
            if (!TextUtils.isEmpty(scheme)) {
                scheme.equals("intent");
                return false;
            }
            return false;
        }
        return false;
    }
}
