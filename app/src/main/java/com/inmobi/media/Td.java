package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Td {
    public static final Td a;
    public static final Td b;
    public static final /* synthetic */ Td[] c;

    static {
        Td td = new Td("SDK", 0);
        a = td;
        Td td2 = new Td("TEMPLATE", 1);
        b = td2;
        Td[] tdArr = {td, td2};
        c = tdArr;
        EnumEntriesKt.enumEntries(tdArr);
    }

    public static Td valueOf(String str) {
        return (Td) Enum.valueOf(Td.class, str);
    }

    public static Td[] values() {
        return (Td[]) c.clone();
    }

    public Td(String str, int i) {
    }
}
