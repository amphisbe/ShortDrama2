package com.smartdigimkt.y3;

import androidx.annotation.Nullable;
import com.smartdigimkt.y3.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class k implements f {
    private int b;
    private int c;

    @Nullable
    private int[] d;
    private boolean e;

    @Nullable
    private int[] f;
    private ByteBuffer g;
    private ByteBuffer h;
    private boolean i;

    public void a(@Nullable int[] iArr) {
        this.d = iArr;
    }

    @Override // com.smartdigimkt.y3.f
    public void e() {
        this.i = true;
    }

    @Override // com.smartdigimkt.y3.f
    public int i() {
        return 2;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean a(int i, int i2, int i3) throws f.a {
        boolean zEquals = Arrays.equals(this.d, this.f);
        boolean z = !zEquals;
        int[] iArr = this.d;
        this.f = iArr;
        if (iArr == null) {
            this.e = false;
            return z;
        }
        if (i3 != 2) {
            throw new f.a(i, i2, i3);
        }
        if (zEquals && this.c == i && this.b == i2) {
            return false;
        }
        this.c = i;
        this.b = i2;
        this.e = i2 != iArr.length;
        int i4 = 0;
        while (true) {
            int[] iArr2 = this.f;
            if (i4 >= iArr2.length) {
                return true;
            }
            int i5 = iArr2[i4];
            if (i5 >= i2) {
                throw new f.a(i, i2, i3);
            }
            this.e = (i5 != i4) | this.e;
            i4++;
        }
    }

    @Override // com.smartdigimkt.y3.f
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.h;
        this.h = f.a;
        return byteBuffer;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean f() {
        return this.e;
    }

    @Override // com.smartdigimkt.y3.f
    public void flush() {
        this.h = f.a;
        this.i = false;
    }

    @Override // com.smartdigimkt.y3.f
    public int g() {
        int[] iArr = this.f;
        return iArr == null ? this.b : iArr.length;
    }

    @Override // com.smartdigimkt.y3.f
    public int h() {
        return this.c;
    }

    public k() {
        ByteBuffer byteBuffer = f.a;
        this.g = byteBuffer;
        this.h = byteBuffer;
        this.b = -1;
        this.c = -1;
    }

    @Override // com.smartdigimkt.y3.f
    public void c() {
        flush();
        this.g = f.a;
        this.b = -1;
        this.c = -1;
        this.f = null;
        this.d = null;
        this.e = false;
    }

    @Override // com.smartdigimkt.y3.f
    public void a(ByteBuffer byteBuffer) {
        com.smartdigimkt.p4.a.b(this.f != null);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int length = ((iLimit - iPosition) / (this.b * 2)) * this.f.length * 2;
        if (this.g.capacity() < length) {
            this.g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.g.clear();
        }
        while (iPosition < iLimit) {
            for (int i : this.f) {
                this.g.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b * 2;
        }
        byteBuffer.position(iLimit);
        this.g.flip();
        this.h = this.g;
    }

    @Override // com.smartdigimkt.y3.f
    public boolean a() {
        return this.i && this.h == f.a;
    }
}
