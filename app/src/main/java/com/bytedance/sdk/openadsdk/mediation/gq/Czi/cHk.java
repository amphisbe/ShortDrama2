package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import com.smartdigimkt.n8.g;
import com.thinkup.core.common.om.n;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class cHk {
    public static long gb(long j) {
        Date date = new Date();
        Date date2 = (j >= n.m || date.getMinutes() <= 30) ? new Date(date.getYear(), date.getMonth(), date.getDate(), date.getHours(), 0, 0) : new Date(date.getYear(), date.getMonth(), date.getDate(), date.getHours(), 30, 0);
        return gb(date2.getTime(), j);
    }

    public static String pFY(long j) {
        return new SimpleDateFormat(g.a).format(new Date(j));
    }

    private static long gb(long j, long j2) {
        Date date = new Date(j2 + j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(g.a);
        long time = date.getTime();
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_IntervalEffectiveTime", "Old Time" + j + "New Time =" + simpleDateFormat.format(date) + "millisecond =" + time);
        return time;
    }
}
