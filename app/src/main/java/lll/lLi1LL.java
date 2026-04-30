package LLL;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;
import p039L11.iILLL1;
import p048LIl.ILL;
import p143l1IIi1.lL;
import p266.L11I;

/* JADX INFO: renamed from: LLL.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL implements L11I {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L11I f22722ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        this.f22722ILil.IL1Iii(messageDigest);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof lLi1LL) {
            return this.f22722ILil.equals(((lLi1LL) obj).f22722ILil);
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return this.f22722ILil.hashCode();
    }

    public lLi1LL(L11I l11i) {
        this.f22722ILil = (L11I) ILL.m2054IL(l11i);
    }

    @Override // p266.L11I
    public lL ILil(Context context, lL lLVar, int i, int i2) {
        GifDrawable gifDrawable = (GifDrawable) lLVar.get();
        lL iilll1 = new iILLL1(gifDrawable.Ilil(), com.bumptech.glide.ILil.I1I(context).m4181lLi1LL());
        lL lLVarILil = this.f22722ILil.ILil(context, iilll1, i, i2);
        if (!iilll1.equals(lLVarILil)) {
            iilll1.recycle();
        }
        gifDrawable.m4282lIiI(this.f22722ILil, (Bitmap) lLVarILil.get());
        return lLVar;
    }
}
