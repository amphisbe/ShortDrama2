package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum Ofk {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int gq;

    public static Ofk gb(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return EXACTLY;
        }
        if (i == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    Ofk(int i) {
        this.gq = i;
    }
}
