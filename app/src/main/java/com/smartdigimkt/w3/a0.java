package com.smartdigimkt.w3;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class a0 {
    public static final a0 b = new a0(0);
    public final int a;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && a0.class == obj.getClass() && this.a == ((a0) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public a0(int i) {
        this.a = i;
    }
}
