package com.smartdigimkt.y3;

import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.y3.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class t implements f {
    public static final float o = 8.0f;
    public static final float p = 0.1f;
    public static final float q = 8.0f;
    public static final float r = 0.1f;
    public static final int s = -1;
    private static final float t = 0.01f;
    private static final int u = 1024;
    private int g;

    @Nullable
    private s h;
    private ByteBuffer i;
    private ShortBuffer j;
    private ByteBuffer k;
    private long l;
    private long m;
    private boolean n;
    private float d = 1.0f;
    private float e = 1.0f;
    private int b = -1;
    private int c = -1;
    private int f = -1;

    public float a(float f) {
        float fA = f0.a(f, 0.1f, 8.0f);
        if (this.e != fA) {
            this.e = fA;
            this.h = null;
        }
        flush();
        return fA;
    }

    @Override // com.smartdigimkt.y3.f
    public int i() {
        return 2;
    }

    @Override // com.smartdigimkt.y3.f
    public void c() {
        this.d = 1.0f;
        this.e = 1.0f;
        this.b = -1;
        this.c = -1;
        this.f = -1;
        ByteBuffer byteBuffer = f.a;
        this.i = byteBuffer;
        this.j = byteBuffer.asShortBuffer();
        this.k = byteBuffer;
        this.g = -1;
        this.h = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // com.smartdigimkt.y3.f
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.k;
        this.k = f.a;
        return byteBuffer;
    }

    @Override // com.smartdigimkt.y3.f
    public void e() {
        com.smartdigimkt.p4.a.b(this.h != null);
        this.h.d();
        this.n = true;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean f() {
        if (this.c != -1) {
            return Math.abs(this.d - 1.0f) >= t || Math.abs(this.e - 1.0f) >= t || this.f != this.c;
        }
        return false;
    }

    @Override // com.smartdigimkt.y3.f
    public int g() {
        return this.b;
    }

    @Override // com.smartdigimkt.y3.f
    public int h() {
        return this.f;
    }

    public t() {
        ByteBuffer byteBuffer = f.a;
        this.i = byteBuffer;
        this.j = byteBuffer.asShortBuffer();
        this.k = byteBuffer;
        this.g = -1;
    }

    public float b(float f) {
        float fA = f0.a(f, 0.1f, 8.0f);
        if (this.d != fA) {
            this.d = fA;
            this.h = null;
        }
        flush();
        return fA;
    }

    @Override // com.smartdigimkt.y3.f
    public void flush() {
        if (f()) {
            s sVar = this.h;
            if (sVar == null) {
                this.h = new s(this.c, this.b, this.d, this.e, this.f);
            } else {
                sVar.a();
            }
        }
        this.k = f.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    public void a(int i) {
        this.g = i;
    }

    public long a(long j) {
        long j2 = this.m;
        if (j2 >= 1024) {
            int i = this.f;
            int i2 = this.c;
            if (i == i2) {
                return f0.c(j, this.l, j2);
            }
            return f0.c(j, this.l * ((long) i), j2 * ((long) i2));
        }
        return (long) (((double) this.d) * j);
    }

    @Override // com.smartdigimkt.y3.f
    public boolean a(int i, int i2, int i3) throws f.a {
        if (i3 == 2) {
            int i4 = this.g;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.c == i && this.b == i2 && this.f == i4) {
                return false;
            }
            this.c = i;
            this.b = i2;
            this.f = i4;
            this.h = null;
            return true;
        }
        throw new f.a(i, i2, i3);
    }

    @Override // com.smartdigimkt.y3.f
    public void a(ByteBuffer byteBuffer) {
        com.smartdigimkt.p4.a.b(this.h != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.l += (long) iRemaining;
            this.h.b(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int iB = this.h.b() * this.b * 2;
        if (iB > 0) {
            if (this.i.capacity() < iB) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iB).order(ByteOrder.nativeOrder());
                this.i = byteBufferOrder;
                this.j = byteBufferOrder.asShortBuffer();
            } else {
                this.i.clear();
                this.j.clear();
            }
            this.h.a(this.j);
            this.m += (long) iB;
            this.i.limit(iB);
            this.k = this.i;
        }
    }

    @Override // com.smartdigimkt.y3.f
    public boolean a() {
        if (!this.n) {
            return false;
        }
        s sVar = this.h;
        return sVar == null || sVar.b() == 0;
    }
}
