package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class EnumC2171df {
    public static final EnumC2171df a;
    public static final EnumC2171df b;
    public static final EnumC2171df c;
    public static final /* synthetic */ EnumC2171df[] d;

    static {
        EnumC2171df enumC2171df = new EnumC2171df("UNKNOWN", 0);
        a = enumC2171df;
        EnumC2171df enumC2171df2 = new EnumC2171df("HIDDEN", 1);
        b = enumC2171df2;
        EnumC2171df enumC2171df3 = new EnumC2171df("VISIBLE", 2);
        c = enumC2171df3;
        EnumC2171df[] enumC2171dfArr = {enumC2171df, enumC2171df2, enumC2171df3};
        d = enumC2171dfArr;
        EnumEntriesKt.enumEntries(enumC2171dfArr);
    }

    public static EnumC2171df valueOf(String str) {
        return (EnumC2171df) Enum.valueOf(EnumC2171df.class, str);
    }

    public static EnumC2171df[] values() {
        return (EnumC2171df[]) d.clone();
    }

    public EnumC2171df(String str, int i) {
    }
}
