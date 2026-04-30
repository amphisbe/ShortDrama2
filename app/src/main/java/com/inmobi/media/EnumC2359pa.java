package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class EnumC2359pa {
    public static final EnumC2359pa a;
    public static final EnumC2359pa b;
    public static final EnumC2359pa c;
    public static final EnumC2359pa d;
    public static final /* synthetic */ EnumC2359pa[] e;

    static {
        EnumC2359pa enumC2359pa = new EnumC2359pa("PORTRAIT", 0);
        a = enumC2359pa;
        EnumC2359pa enumC2359pa2 = new EnumC2359pa("LANDSCAPE", 1);
        b = enumC2359pa2;
        EnumC2359pa enumC2359pa3 = new EnumC2359pa("REVERSE_PORTRAIT", 2);
        c = enumC2359pa3;
        EnumC2359pa enumC2359pa4 = new EnumC2359pa("REVERSE_LANDSCAPE", 3);
        d = enumC2359pa4;
        EnumC2359pa[] enumC2359paArr = {enumC2359pa, enumC2359pa2, enumC2359pa3, enumC2359pa4};
        e = enumC2359paArr;
        EnumEntriesKt.enumEntries(enumC2359paArr);
    }

    public static EnumC2359pa valueOf(String str) {
        return (EnumC2359pa) Enum.valueOf(EnumC2359pa.class, str);
    }

    public static EnumC2359pa[] values() {
        return (EnumC2359pa[]) e.clone();
    }

    public EnumC2359pa(String str, int i) {
    }
}
