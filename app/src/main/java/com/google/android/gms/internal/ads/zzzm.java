package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzzm extends IOException {
    public zzzm(Throwable th) {
        String strConcat;
        String simpleName = th.getClass().getSimpleName();
        if (th.getMessage() != null) {
            strConcat = ": ".concat(String.valueOf(th.getMessage()));
        } else {
            strConcat = "";
        }
        StringBuilder sb = new StringBuilder(simpleName.length() + 11 + strConcat.length());
        sb.append("Unexpected ");
        sb.append(simpleName);
        sb.append(strConcat);
        super(sb.toString(), th);
    }
}
