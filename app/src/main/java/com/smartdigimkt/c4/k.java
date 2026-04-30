package com.smartdigimkt.c4;

import androidx.annotation.Nullable;
import com.smartdigimkt.b4.m;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class k {
    private static final String f = "TrackEncryptionBox";
    public final boolean a;

    @Nullable
    public final String b;
    public final m.a c;
    public final int d;
    public final byte[] e;

    private static int a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        switch (str) {
        }
        return 1;
    }

    public k(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        boolean z2;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        com.smartdigimkt.p4.a.a((bArr2 == null) ^ z2);
        this.a = z;
        this.b = str;
        this.d = i;
        this.e = bArr2;
        this.c = new m.a(a(str), bArr, i2, i3);
    }
}
