package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC2129b7 {
    public static final EnumC2112a7 a(String logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        return StringsKt.equals(logLevel, "DEBUG", true) ? EnumC2112a7.b : StringsKt.equals(logLevel, "ERROR", true) ? EnumC2112a7.c : StringsKt.equals(logLevel, "INFO", true) ? EnumC2112a7.a : StringsKt.equals(logLevel, "STATE", true) ? EnumC2112a7.d : EnumC2112a7.c;
    }
}
