package com.thinkup.core.common.no.m.o.n;

import androidx.browser.trusted.sharing.ShareTarget;
import com.safedk.android.a.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class om {
    public static boolean m(String str) {
        return str.equals("POST") || str.equals(g.f) || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean n(String str) {
        return (str.equals(ShareTarget.METHOD_GET) || str.equals("HEAD")) ? false : true;
    }

    public static boolean o(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals(g.f) || str.equals("DELETE") || str.equals("MOVE");
    }

    private static boolean o0(String str) {
        return str.equals("PROPFIND");
    }

    private static boolean oo(String str) {
        return !str.equals("PROPFIND");
    }

    private om() {
    }
}
