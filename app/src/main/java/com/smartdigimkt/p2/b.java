package com.smartdigimkt.p2;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b {
    private static final long e = 1000;
    private long a = 0;
    private long b;
    private com.smartdigimkt.p2.a c;
    private a d;

    public static class a extends CountDownTimer {
        private com.smartdigimkt.p2.a a;

        public void a(com.smartdigimkt.p2.a aVar) {
            this.a = aVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.smartdigimkt.p2.a aVar = this.a;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            com.smartdigimkt.p2.a aVar = this.a;
            if (aVar != null) {
                aVar.a(j);
            }
        }

        public a(long j, long j2) {
            super(j, j2);
        }
    }

    public b a(long j) {
        if (j < 0) {
            j = 1000;
        }
        this.b = j;
        return this;
    }

    public b b(long j) {
        this.a = j;
        return this;
    }

    public b a(com.smartdigimkt.p2.a aVar) {
        this.c = aVar;
        return this;
    }

    public void b() {
        a aVar = this.d;
        if (aVar != null) {
            aVar.cancel();
            this.d = null;
        }
        if (this.b <= 0) {
            this.b = this.a + 1000;
        }
        a aVar2 = new a(this.a, this.b);
        this.d = aVar2;
        aVar2.a(this.c);
    }

    public void c() {
        if (this.d == null) {
            b();
        }
        this.d.start();
    }

    public void a(long j, com.smartdigimkt.p2.a aVar) {
        this.a = j;
        this.c = aVar;
        b();
        a aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    public void a() {
        a aVar = this.d;
        if (aVar != null) {
            aVar.cancel();
            this.d = null;
        }
    }
}
