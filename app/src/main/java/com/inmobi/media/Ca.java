package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Ca {
    public static final Ca a;
    public static final Ca b;
    public static final Ca c;
    public static final /* synthetic */ Ca[] d;

    static {
        Ca ca = new Ca("STOPPED", 0);
        a = ca;
        Ca ca2 = new Ca("PAUSED", 1);
        b = ca2;
        Ca ca3 = new Ca("STARTED", 2);
        c = ca3;
        Ca[] caArr = {ca, ca2, ca3};
        d = caArr;
        EnumEntriesKt.enumEntries(caArr);
    }

    public static Ca valueOf(String str) {
        return (Ca) Enum.valueOf(Ca.class, str);
    }

    public static Ca[] values() {
        return (Ca[]) d.clone();
    }

    public Ca(String str, int i) {
    }
}
