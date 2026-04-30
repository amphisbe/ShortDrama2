package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class U1 {
    public String a;
    public long b;
    public int c;
    public String d;

    public U1(String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = eventType;
        this.d = str;
        this.b = System.currentTimeMillis();
    }

    public final String a() {
        String str = this.d;
        return str == null ? "" : str;
    }
}
