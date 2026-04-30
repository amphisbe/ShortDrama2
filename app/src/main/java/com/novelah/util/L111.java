package com.novelah.util;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.novelah.App;
import com.thinkup.core.common.oo0.on;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.novelah.util.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class L111 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Map f28870IL1Iii;

    static {
        HashMap map = new HashMap();
        f28870IL1Iii = map;
        map.put(10001, "没有网络");
        map.put(10002, "网络连接超时");
        map.put(Integer.valueOf(on.n), "数据解析失败");
    }

    public static boolean IL1Iii() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) App.instance.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }
}
