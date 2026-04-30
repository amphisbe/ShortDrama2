package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.k4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2273k4 {
    public static EnumC2305m4 a(int i) {
        if (400 <= i && 500 > i) {
            return EnumC2305m4.f;
        }
        if (200 < i && 300 > i) {
            return EnumC2305m4.g;
        }
        EnumC2305m4 enumC2305m4 = (EnumC2305m4) EnumC2305m4.c.get(i);
        return enumC2305m4 == null ? EnumC2305m4.d : enumC2305m4;
    }
}
