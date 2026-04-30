package com.smartdigimkt.z3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class h extends f {
    private final g<?, h, ?> d;
    public ByteBuffer e;

    public ByteBuffer a(long j, int i) {
        this.b = j;
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.e.position(0);
        this.e.limit(i);
        return this.e;
    }

    @Override // com.smartdigimkt.z3.f
    public void e() {
        this.d.a(this);
    }

    public h(g<?, h, ?> gVar) {
        this.d = gVar;
    }

    @Override // com.smartdigimkt.z3.a
    public void a() {
        super.a();
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }
}
