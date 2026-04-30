package com.smartdigimkt.y3;

import android.media.AudioAttributes;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class b {
    public static final b e = new C0912b().a();
    public final int a;
    public final int b;
    public final int c;
    private AudioAttributes d;

    /* JADX INFO: renamed from: com.smartdigimkt.y3.b$b, reason: collision with other inner class name */
    public static final class C0912b {
        private int a = 0;
        private int b = 0;
        private int c = 1;

        public C0912b a(int i) {
            this.a = i;
            return this;
        }

        public b a() {
            return new b(this.a, this.b, this.c);
        }

        public C0912b b(int i) {
            this.b = i;
            return this;
        }

        public C0912b c(int i) {
            this.c = i;
            return this;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.a == bVar.a && this.b == bVar.b && this.c == bVar.c) {
                return true;
            }
        }
        return false;
    }

    private b(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public AudioAttributes a() {
        if (this.d == null) {
            this.d = new AudioAttributes.Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c).build();
        }
        return this.d;
    }

    public int hashCode() {
        return ((((this.a + 527) * 31) + this.b) * 31) + this.c;
    }
}
