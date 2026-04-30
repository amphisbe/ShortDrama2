package com.smartdigimkt.y3;

import com.smartdigimkt.p4.f0;
import com.smartdigimkt.y3.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class n implements f {
    private static final int h = Float.floatToIntBits(Float.NaN);
    private static final double i = 4.656612875245797E-10d;
    private int b = -1;
    private int c = -1;
    private int d = 0;
    private ByteBuffer e;
    private ByteBuffer f;
    private boolean g;

    @Override // com.smartdigimkt.y3.f
    public boolean a(int i2, int i3, int i4) throws f.a {
        if (!f0.f(i4)) {
            throw new f.a(i2, i3, i4);
        }
        if (this.b == i2 && this.c == i3 && this.d == i4) {
            return false;
        }
        this.b = i2;
        this.c = i3;
        this.d = i4;
        return true;
    }

    @Override // com.smartdigimkt.y3.f
    public void e() {
        this.g = true;
    }

    @Override // com.smartdigimkt.y3.f
    public int i() {
        return 4;
    }

    @Override // com.smartdigimkt.y3.f
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.f;
        this.f = f.a;
        return byteBuffer;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean f() {
        return f0.f(this.d);
    }

    @Override // com.smartdigimkt.y3.f
    public void flush() {
        this.f = f.a;
        this.g = false;
    }

    @Override // com.smartdigimkt.y3.f
    public int g() {
        return this.c;
    }

    @Override // com.smartdigimkt.y3.f
    public int h() {
        return this.b;
    }

    public n() {
        ByteBuffer byteBuffer = f.a;
        this.e = byteBuffer;
        this.f = byteBuffer;
    }

    @Override // com.smartdigimkt.y3.f
    public void c() {
        flush();
        this.b = -1;
        this.c = -1;
        this.d = 0;
        this.e = f.a;
    }

    @Override // com.smartdigimkt.y3.f
    public void a(ByteBuffer byteBuffer) {
        boolean z = this.d == 1073741824;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        if (!z) {
            i2 = (i2 / 3) * 4;
        }
        if (this.e.capacity() < i2) {
            this.e = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.e.clear();
        }
        if (z) {
            while (iPosition < iLimit) {
                a((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), this.e);
                iPosition += 4;
            }
        } else {
            while (iPosition < iLimit) {
                a(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), this.e);
                iPosition += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.e.flip();
        this.f = this.e;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean a() {
        return this.g && this.f == f.a;
    }

    private static void a(int i2, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i2) * i));
        if (iFloatToIntBits == h) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }
}
