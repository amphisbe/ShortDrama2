package com.smartdigimkt.m6;

import android.location.Location;
import com.smartdigimkt.sdk.api.SDMUserDeviceInfo;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class c {
    private static final String a = "SDMSettingContext";
    private static int b = 1;
    private static Location c = null;
    private static int d = 0;
    private static SDMUserDeviceInfo e = null;
    private static boolean f = false;
    private static boolean g = true;
    private static long h;
    private static long i;

    public static void a(int i2) {
        b = i2;
    }

    public static void b(boolean z) {
        g = z;
    }

    public static Location c() {
        return c;
    }

    public static void a(Location location) {
        c = location;
    }

    public static void b(long j) {
        h = j;
    }

    public static void c(boolean z) {
        d = z ? 1 : 2;
    }

    public static int d() {
        return b;
    }

    public static SDMUserDeviceInfo e() {
        return e;
    }

    public static int f() {
        return d;
    }

    public static boolean g() {
        return f;
    }

    public static boolean h() {
        return g;
    }

    public static void a(SDMUserDeviceInfo sDMUserDeviceInfo) {
        e = sDMUserDeviceInfo;
        Objects.toString(sDMUserDeviceInfo);
    }

    public static long b() {
        return h;
    }

    public static void a(boolean z) {
        f = z;
    }

    public static void a(long j) {
        i = j;
    }

    public static long a() {
        return i;
    }
}
