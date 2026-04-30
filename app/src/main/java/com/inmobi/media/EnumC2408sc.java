package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class EnumC2408sc {
    public static final EnumC2408sc a;
    public static final /* synthetic */ EnumC2408sc[] b;

    static {
        EnumC2408sc enumC2408sc = new EnumC2408sc("HIGH", 0);
        EnumC2408sc enumC2408sc2 = new EnumC2408sc("LOW", 1);
        a = enumC2408sc2;
        EnumC2408sc[] enumC2408scArr = {enumC2408sc, enumC2408sc2};
        b = enumC2408scArr;
        EnumEntriesKt.enumEntries(enumC2408scArr);
    }

    public static EnumC2408sc valueOf(String str) {
        return (EnumC2408sc) Enum.valueOf(EnumC2408sc.class, str);
    }

    public static EnumC2408sc[] values() {
        return (EnumC2408sc[]) b.clone();
    }

    public EnumC2408sc(String str, int i) {
    }
}
