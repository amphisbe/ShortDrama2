package p039L11;

import android.graphics.Bitmap;
import p048LIl.Ll1;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: renamed from: L11丨.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C0032 implements iILLL1 {

    /* JADX INFO: renamed from: L11丨.丨丨$IL1Iii */
    public static final class IL1Iii implements lL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Bitmap f955ill;

        @Override // p143l1IIi1.lL
        public void recycle() {
        }

        @Override // p143l1IIi1.lL
        public Class IL1Iii() {
            return Bitmap.class;
        }

        @Override // p143l1IIi1.lL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f955ill;
        }

        @Override // p143l1IIi1.lL
        public int getSize() {
            return Ll1.m2064IiL(this.f955ill);
        }

        public IL1Iii(Bitmap bitmap) {
            this.f955ill = bitmap;
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Bitmap bitmap, lLi1LL lli1ll) {
        return true;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(Bitmap bitmap, int i, int i2, lLi1LL lli1ll) {
        return new IL1Iii(bitmap);
    }
}
