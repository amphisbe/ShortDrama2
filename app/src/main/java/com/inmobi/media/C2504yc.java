package com.inmobi.media;

import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2504yc {
    public I9 a;
    public Map b;
    public byte[] c;
    public Integer d;
    public int e;

    public final String toString() {
        return "STATUS_CODE:" + this.d + " | ERROR:" + this.a + " | HEADERS:" + this.b + " | RESPONSE: " + J9.a(this.c);
    }
}
