package com.smartdigimkt.b4;

import com.smartdigimkt.b4.m;
import com.smartdigimkt.p4.s;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class d implements m {
    @Override // com.smartdigimkt.b4.m
    public void a(long j, int i, int i2, int i3, m.a aVar) {
    }

    @Override // com.smartdigimkt.b4.m
    public void a(com.smartdigimkt.w3.m mVar) {
    }

    @Override // com.smartdigimkt.b4.m
    public int a(f fVar, int i, boolean z) throws InterruptedException, IOException {
        int iA = fVar.a(i);
        if (iA != -1) {
            return iA;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.smartdigimkt.b4.m
    public void a(s sVar, int i) {
        sVar.f(i);
    }
}
