package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class EnumC2112a7 {
    public static final EnumC2112a7 a;
    public static final EnumC2112a7 b;
    public static final EnumC2112a7 c;
    public static final EnumC2112a7 d;
    public static final /* synthetic */ EnumC2112a7[] e;

    static {
        EnumC2112a7 enumC2112a7 = new EnumC2112a7("INFO", 0);
        a = enumC2112a7;
        EnumC2112a7 enumC2112a72 = new EnumC2112a7("DEBUG", 1);
        b = enumC2112a72;
        EnumC2112a7 enumC2112a73 = new EnumC2112a7("ERROR", 2);
        c = enumC2112a73;
        EnumC2112a7 enumC2112a74 = new EnumC2112a7("STATE", 3);
        d = enumC2112a74;
        EnumC2112a7[] enumC2112a7Arr = {enumC2112a7, enumC2112a72, enumC2112a73, enumC2112a74};
        e = enumC2112a7Arr;
        EnumEntriesKt.enumEntries(enumC2112a7Arr);
    }

    public static EnumC2112a7 valueOf(String str) {
        return (EnumC2112a7) Enum.valueOf(EnumC2112a7.class, str);
    }

    public static EnumC2112a7[] values() {
        return (EnumC2112a7[]) e.clone();
    }

    public EnumC2112a7(String str, int i) {
    }
}
