package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class EnumC2321n4 {
    public static final /* synthetic */ EnumC2321n4[] a;

    static {
        EnumC2321n4[] enumC2321n4Arr = {new EnumC2321n4(0, -100, "PING_V2_DISABLED", "Ping V2 is disabled from SDK config"), new EnumC2321n4(1, com.smartdigimkt.a6.d.n, "PING_ID_MISSING", "Ping ID is missing"), new EnumC2321n4(2, -102, "PING_URL_INVALID", "Ping url is invalid"), new EnumC2321n4(3, -103, "PING_URL_MISSING", "Ping URL is missing"), new EnumC2321n4(4, -104, "PING_JSON_INVALID", "Ping JSON is invalid"), new EnumC2321n4(5, -105, "PING_ARRAY_EMPTY", "Ping array is empty"), new EnumC2321n4(6, -106, "PING_UNKNOWN_RESPONSE", "Ping response is unknown"), new EnumC2321n4(7, -107, "PING_EXCEPTION", "Ping exception occurred")};
        a = enumC2321n4Arr;
        EnumEntriesKt.enumEntries(enumC2321n4Arr);
    }

    public static EnumC2321n4 valueOf(String str) {
        return (EnumC2321n4) Enum.valueOf(EnumC2321n4.class, str);
    }

    public static EnumC2321n4[] values() {
        return (EnumC2321n4[]) a.clone();
    }

    public EnumC2321n4(int i, int i2, String str, String str2) {
    }
}
