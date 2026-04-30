package com.inmobi.media;

import android.util.SparseArray;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.inmobi.media.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class EnumC2305m4 {
    public static final C2273k4 b;
    public static final SparseArray c;
    public static final EnumC2305m4 d;
    public static final EnumC2305m4 e;
    public static final EnumC2305m4 f;
    public static final EnumC2305m4 g;
    public static final EnumC2305m4 h;
    public static final EnumC2305m4 i;
    public static final /* synthetic */ EnumC2305m4[] j;
    public final int a;

    static {
        EnumC2305m4 enumC2305m4 = new EnumC2305m4(0, 0, "NETWORK_UNAVAILABLE_ERROR");
        EnumC2305m4 enumC2305m42 = new EnumC2305m4(1, -1, "UNKNOWN_ERROR");
        d = enumC2305m42;
        EnumC2305m4 enumC2305m43 = new EnumC2305m4(2, -2, "NETWORK_IO_ERROR");
        e = enumC2305m43;
        EnumC2305m4 enumC2305m44 = new EnumC2305m4(3, -3, "OUT_OF_MEMORY_ERROR");
        EnumC2305m4 enumC2305m45 = new EnumC2305m4(4, -4, "INVALID_ENCRYPTED_RESPONSE_RECEIVED");
        EnumC2305m4 enumC2305m46 = new EnumC2305m4(5, -5, "RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT");
        EnumC2305m4 enumC2305m47 = new EnumC2305m4(6, -6, "GZIP_DECOMPRESSION_FAILED");
        EnumC2305m4 enumC2305m48 = new EnumC2305m4(7, -7, "BAD_REQUEST");
        f = enumC2305m48;
        EnumC2305m4 enumC2305m49 = new EnumC2305m4(8, -8, "GDPR_COMPLIANCE_ENFORCED");
        EnumC2305m4 enumC2305m410 = new EnumC2305m4(9, -9, "GENERIC_HTTP_2XX");
        g = enumC2305m410;
        EnumC2305m4 enumC2305m411 = new EnumC2305m4(10, -10, "RESPONSE_PARSING_ERROR");
        EnumC2305m4 enumC2305m412 = new EnumC2305m4(11, -11, "RETRY_ATTEMPTED");
        EnumC2305m4 enumC2305m413 = new EnumC2305m4(12, -12, "NETWORK_UNAVAILABLE_CONTEXT_LOSS");
        EnumC2305m4 enumC2305m414 = new EnumC2305m4(13, -13, "NETWORK_UNAVAILABLE_IDLE_MODE");
        EnumC2305m4 enumC2305m415 = new EnumC2305m4(14, -14, "NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE");
        EnumC2305m4 enumC2305m416 = new EnumC2305m4(15, -15, "NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M");
        EnumC2305m4 enumC2305m417 = new EnumC2305m4(16, -16, "NETWORK_UNAVAILABLE_EXCEPTION");
        EnumC2305m4 enumC2305m418 = new EnumC2305m4(17, -17, "NETWORK_PREPARE_FAIL");
        EnumC2305m4 enumC2305m419 = new EnumC2305m4(18, -19, "NETWORK_REQUEST_GENERIC_DROPPED_BY_INTERCEPTOR");
        EnumC2305m4 enumC2305m420 = new EnumC2305m4(19, -20, "NETWORK_REQUEST_CANCELLED");
        EnumC2305m4 enumC2305m421 = new EnumC2305m4(20, -21, "NETWORK_REQUEST_EXCEPTION");
        EnumC2305m4 enumC2305m422 = new EnumC2305m4(21, -18, "NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR");
        EnumC2305m4 enumC2305m423 = new EnumC2305m4(22, -22, "NETWORK_REDIRECT_MALFORMED");
        h = enumC2305m423;
        EnumC2305m4 enumC2305m424 = new EnumC2305m4(23, 204, "HTTP_NO_CONTENT");
        EnumC2305m4 enumC2305m425 = new EnumC2305m4(24, 304, "HTTP_NOT_MODIFIED");
        EnumC2305m4 enumC2305m426 = new EnumC2305m4(25, 303, "HTTP_SEE_OTHER");
        EnumC2305m4 enumC2305m427 = new EnumC2305m4(26, 404, "HTTP_SERVER_NOT_FOUND");
        EnumC2305m4 enumC2305m428 = new EnumC2305m4(27, 302, "HTTP_MOVED_TEMP");
        EnumC2305m4 enumC2305m429 = new EnumC2305m4(28, 500, "HTTP_INTERNAL_SERVER_ERROR");
        EnumC2305m4 enumC2305m430 = new EnumC2305m4(29, 501, "HTTP_NOT_IMPLEMENTED");
        EnumC2305m4 enumC2305m431 = new EnumC2305m4(30, 502, "HTTP_BAD_GATEWAY");
        EnumC2305m4 enumC2305m432 = new EnumC2305m4(31, 503, "HTTP_SERVER_NOT_AVAILABLE");
        EnumC2305m4 enumC2305m433 = new EnumC2305m4(32, 504, "HTTP_GATEWAY_TIMEOUT");
        i = enumC2305m433;
        EnumC2305m4[] enumC2305m4Arr = {enumC2305m4, enumC2305m42, enumC2305m43, enumC2305m44, enumC2305m45, enumC2305m46, enumC2305m47, enumC2305m48, enumC2305m49, enumC2305m410, enumC2305m411, enumC2305m412, enumC2305m413, enumC2305m414, enumC2305m415, enumC2305m416, enumC2305m417, enumC2305m418, enumC2305m419, enumC2305m420, enumC2305m421, enumC2305m422, enumC2305m423, enumC2305m424, enumC2305m425, enumC2305m426, enumC2305m427, enumC2305m428, enumC2305m429, enumC2305m430, enumC2305m431, enumC2305m432, enumC2305m433, new EnumC2305m4(33, 505, "HTTP_VERSION_NOT_SUPPORTED"), new EnumC2305m4(34, 401, "HTTP_UNAUTHORISED")};
        j = enumC2305m4Arr;
        EnumEntries<EnumC2305m4> enumEntries = EnumEntriesKt.enumEntries(enumC2305m4Arr);
        b = new C2273k4();
        c = new SparseArray();
        for (EnumC2305m4 enumC2305m434 : enumEntries) {
            c.put(enumC2305m434.a, enumC2305m434);
        }
    }

    public static EnumC2305m4 valueOf(String str) {
        return (EnumC2305m4) Enum.valueOf(EnumC2305m4.class, str);
    }

    public static EnumC2305m4[] values() {
        return (EnumC2305m4[]) j.clone();
    }

    public EnumC2305m4(int i2, int i3, String str) {
        this.a = i3;
    }
}
