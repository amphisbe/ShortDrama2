package com.smartdigimkt.z3;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class e extends com.smartdigimkt.z3.a {
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public final b b = new b();
    public ByteBuffer c;
    public long d;
    private final int e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public final void e() {
        this.c.flip();
    }

    public void f(int i) throws IllegalStateException {
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer == null) {
            this.c = e(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = this.c.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            return;
        }
        ByteBuffer byteBufferE = e(i2);
        if (iPosition > 0) {
            this.c.position(0);
            this.c.limit(iPosition);
            byteBufferE.put(this.c);
        }
        this.c = byteBufferE;
    }

    private ByteBuffer e(int i) {
        int i2 = this.e;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.c;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i + ")");
    }

    public static e h() {
        return new e(0);
    }

    public final boolean g() {
        return this.c == null && this.e == 0;
    }

    public e(int i) {
        this.e = i;
    }

    @Override // com.smartdigimkt.z3.a
    public void a() {
        super.a();
        ByteBuffer byteBuffer = this.c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final boolean f() {
        return c(1073741824);
    }
}
