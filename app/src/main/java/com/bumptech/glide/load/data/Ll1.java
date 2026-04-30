package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.lLi1LL;
import java.io.InputStream;
import p039L11.C1225lIII;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ll1 implements lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1225lIII f24892IL1Iii;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.Ll丨1$IL1Iii */
    public static final class IL1Iii implements lLi1LL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p073L1l.ILil f24893IL1Iii;

        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public lLi1LL ILil(InputStream inputStream) {
            return new Ll1(inputStream, this.f24893IL1Iii);
        }

        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        public Class IL1Iii() {
            return InputStream.class;
        }

        public IL1Iii(p073L1l.ILil iLil) {
            this.f24893IL1Iii = iLil;
        }
    }

    public void I1I() {
        this.f24892IL1Iii.I1I();
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    public void ILil() {
        this.f24892IL1Iii.release();
    }

    @Override // com.bumptech.glide.load.data.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InputStream IL1Iii() {
        this.f24892IL1Iii.reset();
        return this.f24892IL1Iii;
    }

    public Ll1(InputStream inputStream, p073L1l.ILil iLil) {
        C1225lIII c1225lIII = new C1225lIII(inputStream, iLil);
        this.f24892IL1Iii = c1225lIII;
        c1225lIII.mark(5242880);
    }
}
