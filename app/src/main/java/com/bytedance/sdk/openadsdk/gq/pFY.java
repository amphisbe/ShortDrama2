package com.bytedance.sdk.openadsdk.gq;

import com.bytedance.sdk.openadsdk.gq.ax.gb;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    public static final String gb = gb.InterfaceC0283gb.gb;
    public static final String pFY = gb.InterfaceC0283gb.pFY;
    public static final String ax = gb.InterfaceC0283gb.ax;
    public static final String gq = gb.InterfaceC0283gb.gq;
    public static final String jK = gb.InterfaceC0283gb.jK;
    public static final String cHk = gb.InterfaceC0283gb.cHk;
    public static final Set<String> Czi = new HashSet(Arrays.asList("click", "show", "insight_log"));

    public static class gb {
        public static String ax = "direct";
        public static String gb = "openDetailPage";
        public static String gq = "saLandingPageLinks";
        public static String pFY = "openAdLandPageLinks";
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.gq.pFY$pFY, reason: collision with other inner class name */
    public static class C0287pFY {
        public static int ax = 100;
        public static int gb = 1;
        public static int pFY = 2;
    }

    public static boolean gb(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
