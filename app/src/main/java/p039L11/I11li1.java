package p039L11;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ILil;
import java.security.MessageDigest;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I11li1 implements L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f22026I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L11I f22027ILil;

    public L11I I1I() {
        return this;
    }

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        this.f22027ILil.IL1Iii(messageDigest);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof I11li1) {
            return this.f22027ILil.equals(((I11li1) obj).f22027ILil);
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return this.f22027ILil.hashCode();
    }

    public I11li1(L11I l11i, boolean z) {
        this.f22027ILil = l11i;
        this.f22026I1I = z;
    }

    @Override // p266.L11I
    public lL ILil(Context context, lL lLVar, int i, int i2) {
        IL ilM4181lLi1LL = ILil.I1I(context).m4181lLi1LL();
        Drawable drawable = (Drawable) lLVar.get();
        lL lLVarIL1Iii = iIlLiL.IL1Iii(ilM4181lLi1LL, drawable, i, i2);
        if (lLVarIL1Iii == null) {
            if (!this.f22026I1I) {
                return lLVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        lL lLVarILil = this.f22027ILil.ILil(context, lLVarIL1Iii, i, i2);
        if (lLVarILil.equals(lLVarIL1Iii)) {
            lLVarILil.recycle();
            return lLVar;
        }
        return m1282IL(context, lLVarILil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lL m1282IL(Context context, lL lLVar) {
        return C1.I1I(context.getResources(), lLVar);
    }
}
