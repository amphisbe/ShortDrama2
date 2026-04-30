package LiiIll;

import java.util.function.Supplier;
import p156lL1Ll.IL;
import p156lL1Ll.IiL;

/* JADX INFO: renamed from: LiiIll.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C1278ill implements Supplier {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final char[] f22961I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p156lL1Ll.ILil f22962IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final char[] f22963ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f1819IL;

    /* JADX INFO: renamed from: LiiIll.il丨l丨$IL1Iii */
    public final class IL1Iii implements Supplier {
        public IL1Iii() {
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public AbstractC1279lIII get() {
            ILil.m2329iILLL1(C1278ill.this.f22962IL1Iii.ILil()).I1I(C1278ill.this.f22961I1I);
            return null;
        }
    }

    public static C1278ill IL1Iii(IiL iiL, char[] cArr, char[] cArr2) {
        return new C1278ill(iiL, cArr, cArr2);
    }

    public char[] I1I() {
        return this.f22961I1I;
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public AbstractC1279lIII get() {
        return (AbstractC1279lIII) this.f22962IL1Iii.get();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL m2339IL() {
        return this.f22962IL1Iii.I1I();
    }

    public C1278ill(IiL iiL, char[] cArr, char[] cArr2) {
        IL1Iii iL1Iii = new IL1Iii();
        this.f1819IL = iL1Iii;
        this.f22961I1I = cArr2;
        this.f22963ILil = cArr;
        this.f22962IL1Iii = new p156lL1Ll.ILil(iiL, iL1Iii);
    }
}
