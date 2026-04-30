package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.bitmap.IL1Iii;
import java.io.IOException;
import java.io.InputStream;
import p039L11.C1225lIII;
import p048LIl.L11I;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.bitmap.IL1Iii f24908IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p073L1l.ILil f24909ILil;

    public static class IL1Iii implements IL1Iii.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final C1225lIII f24910IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final p048LIl.I1I f24911ILil;

        @Override // com.bumptech.glide.load.resource.bitmap.IL1Iii.ILil
        public void IL1Iii() {
            this.f24910IL1Iii.I1I();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.IL1Iii.ILil
        public void ILil(IL il2, Bitmap bitmap) throws IOException {
            IOException iOExceptionILil = this.f24911ILil.ILil();
            if (iOExceptionILil != null) {
                if (bitmap == null) {
                    throw iOExceptionILil;
                }
                il2.I1I(bitmap);
                throw iOExceptionILil;
            }
        }

        public IL1Iii(C1225lIII c1225lIII, p048LIl.I1I i1i) {
            this.f24910IL1Iii = c1225lIII;
            this.f24911ILil = i1i;
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(InputStream inputStream, int i, int i2, lLi1LL lli1ll) {
        boolean z;
        C1225lIII c1225lIII;
        if (inputStream instanceof C1225lIII) {
            c1225lIII = (C1225lIII) inputStream;
            z = false;
        } else {
            z = true;
            c1225lIII = new C1225lIII(inputStream, this.f24909ILil);
        }
        p048LIl.I1I I1I2 = p048LIl.I1I.I1I(c1225lIII);
        try {
            lL lLVarM4273lLi1LL = this.f24908IL1Iii.m4273lLi1LL(new L11I(I1I2), i, i2, lli1ll, new IL1Iii(c1225lIII, I1I2));
            I1I2.release();
            if (z) {
                c1225lIII.release();
            }
            return lLVarM4273lLi1LL;
        } finally {
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(InputStream inputStream, lLi1LL lli1ll) {
        return this.f24908IL1Iii.LlLI1(inputStream);
    }

    public I1I(com.bumptech.glide.load.resource.bitmap.IL1Iii iL1Iii, p073L1l.ILil iLil) {
        this.f24908IL1Iii = iL1Iii;
        this.f24909ILil = iLil;
    }
}
