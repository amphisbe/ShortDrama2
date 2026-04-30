package com.novelah.util;

import com.smartdigimkt.n8.g;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.novelah.util.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class llL1ii {
    public static String IL1Iii() {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
    }

    public static String ILil() {
        return new SimpleDateFormat(g.b, Locale.getDefault()).format(new Date());
    }
}
