package com.inmobi.media;

import androidx.browser.trusted.sharing.ShareTarget;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class EnumC2392rc {
    public static final EnumC2392rc a;
    public static final EnumC2392rc b;
    public static final /* synthetic */ EnumC2392rc[] c;

    static {
        EnumC2392rc enumC2392rc = new EnumC2392rc(ShareTarget.METHOD_GET, 0);
        a = enumC2392rc;
        EnumC2392rc enumC2392rc2 = new EnumC2392rc("POST", 1);
        b = enumC2392rc2;
        EnumC2392rc[] enumC2392rcArr = {enumC2392rc, enumC2392rc2, new EnumC2392rc(com.safedk.android.a.g.f, 2), new EnumC2392rc("DELETE", 3), new EnumC2392rc("PATCH", 4)};
        c = enumC2392rcArr;
        EnumEntriesKt.enumEntries(enumC2392rcArr);
    }

    public static EnumC2392rc valueOf(String str) {
        return (EnumC2392rc) Enum.valueOf(EnumC2392rc.class, str);
    }

    public static EnumC2392rc[] values() {
        return (EnumC2392rc[]) c.clone();
    }

    public EnumC2392rc(String str, int i) {
    }
}
