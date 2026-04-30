package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Ac extends N9 {
    public final AtomicBoolean A;
    public final int y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ac(String url, C2442ue c2442ue, String str, int i, int i2) {
        super("POST", url, c2442ue, G4.a(G4.a, false, 1, null), (InterfaceC2513z5) null, "application/x-www-form-urlencoded", 64);
        Intrinsics.checkNotNullParameter("POST", "requestType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter("application/x-www-form-urlencoded", "requestContentType");
        this.y = i;
        this.z = i2;
        this.m = str;
        this.A = new AtomicBoolean(false);
    }
}
