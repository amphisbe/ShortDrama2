package com.smartdigimkt.n4;

import com.smartdigimkt.p4.f0;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class l implements b {
    private static final int i = 100;
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final a[] d;
    private int e;
    private int f;
    private int g;
    private a[] h;

    public l(boolean z, int i2) {
        this(z, i2, 0);
    }

    public synchronized void a(int i2) {
        boolean z = i2 < this.e;
        this.e = i2;
        if (z) {
            a();
        }
    }

    @Override // com.smartdigimkt.n4.b
    public synchronized int b() {
        return this.f * this.b;
    }

    @Override // com.smartdigimkt.n4.b
    public synchronized a c() {
        a aVar;
        try {
            this.f++;
            int i2 = this.g;
            if (i2 > 0) {
                a[] aVarArr = this.h;
                int i3 = i2 - 1;
                this.g = i3;
                aVar = aVarArr[i3];
                aVarArr[i3] = null;
            } else {
                aVar = new a(new byte[this.b], 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    public synchronized void e() {
        if (this.a) {
            a(0);
        }
    }

    public l(boolean z, int i2, int i3) {
        com.smartdigimkt.p4.a.a(i2 > 0);
        com.smartdigimkt.p4.a.a(i3 >= 0);
        this.a = z;
        this.b = i2;
        this.g = i3;
        this.h = new a[i3 + 100];
        if (i3 > 0) {
            this.c = new byte[i3 * i2];
            for (int i4 = 0; i4 < i3; i4++) {
                this.h[i4] = new a(this.c, i4 * i2);
            }
        } else {
            this.c = null;
        }
        this.d = new a[1];
    }

    @Override // com.smartdigimkt.n4.b
    public int d() {
        return this.b;
    }

    @Override // com.smartdigimkt.n4.b
    public synchronized void a(a aVar) {
        a[] aVarArr = this.d;
        aVarArr[0] = aVar;
        a(aVarArr);
    }

    @Override // com.smartdigimkt.n4.b
    public synchronized void a(a[] aVarArr) {
        try {
            int i2 = this.g;
            int length = aVarArr.length + i2;
            a[] aVarArr2 = this.h;
            if (length >= aVarArr2.length) {
                this.h = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i2 + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                byte[] bArr = aVar.a;
                if (bArr != this.c && bArr.length != this.b) {
                    throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(aVar.a) + ", " + System.identityHashCode(this.c) + ", " + aVar.a.length + ", " + this.b);
                }
                a[] aVarArr3 = this.h;
                int i3 = this.g;
                this.g = i3 + 1;
                aVarArr3[i3] = aVar;
            }
            this.f -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.smartdigimkt.n4.b
    public synchronized void a() {
        try {
            int i2 = 0;
            int iMax = Math.max(0, f0.a(this.e, this.b) - this.f);
            int i3 = this.g;
            if (iMax >= i3) {
                return;
            }
            if (this.c != null) {
                int i4 = i3 - 1;
                while (i2 <= i4) {
                    a[] aVarArr = this.h;
                    a aVar = aVarArr[i2];
                    byte[] bArr = aVar.a;
                    byte[] bArr2 = this.c;
                    if (bArr == bArr2) {
                        i2++;
                    } else {
                        a aVar2 = aVarArr[i4];
                        if (aVar2.a != bArr2) {
                            i4--;
                        } else {
                            aVarArr[i2] = aVar2;
                            aVarArr[i4] = aVar;
                            i4--;
                            i2++;
                        }
                    }
                }
                iMax = Math.max(iMax, i2);
                if (iMax >= this.g) {
                    return;
                }
            }
            Arrays.fill(this.h, iMax, this.g, (Object) null);
            this.g = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }
}
