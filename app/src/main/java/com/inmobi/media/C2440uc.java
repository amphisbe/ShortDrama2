package com.inmobi.media;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2440uc {
    public final String a;
    public final EnumC2392rc b;
    public final HashMap c;
    public final HashMap d;
    public final String e;
    public final EnumC2408sc f;
    public final boolean g;
    public final C2424tc h;
    public final int i;
    public final int j;
    public final boolean k;
    public M9 l;
    public int m;

    public final String toString() {
        return "URL:" + J9.a(this.a, this.d) + " | TAG:null | METHOD:" + this.b + " | PAYLOAD:" + this.e + " | HEADERS:" + this.c + " | RETRY_POLICY:" + this.h;
    }

    public C2440uc(C2377qc c2377qc) {
        boolean zBooleanValue;
        int iIntValue;
        boolean zBooleanValue2;
        Intrinsics.checkNotNullExpressionValue(C2440uc.class.getSimpleName(), "getSimpleName(...)");
        this.a = c2377qc.a;
        this.b = c2377qc.b;
        this.c = c2377qc.c;
        this.d = c2377qc.d;
        String str = c2377qc.e;
        this.e = str == null ? "" : str;
        this.f = EnumC2408sc.a;
        Boolean bool = c2377qc.f;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.g = zBooleanValue;
        this.h = c2377qc.g;
        Integer num = c2377qc.h;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 60000;
        }
        this.i = iIntValue;
        Integer num2 = c2377qc.i;
        this.j = num2 != null ? num2.intValue() : 60000;
        Boolean bool2 = c2377qc.j;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.k = zBooleanValue2;
    }
}
