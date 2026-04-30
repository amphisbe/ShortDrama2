package com.smartdigimkt.u4;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class d implements a {
    @Override // com.smartdigimkt.u4.a
    public boolean a(String str) {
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
