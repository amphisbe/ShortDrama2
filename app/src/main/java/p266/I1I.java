package p266;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p143l1IIi1.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class I1I implements L11I {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Collection f33967ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        Iterator it = this.f33967ILil.iterator();
        while (it.hasNext()) {
            ((L11I) it.next()).IL1Iii(messageDigest);
        }
    }

    @Override // p266.L11I
    public lL ILil(Context context, lL lLVar, int i, int i2) {
        Iterator it = this.f33967ILil.iterator();
        lL lLVar2 = lLVar;
        while (it.hasNext()) {
            lL lLVarILil = ((L11I) it.next()).ILil(context, lLVar2, i, i2);
            if (lLVar2 != null && !lLVar2.equals(lLVar) && !lLVar2.equals(lLVarILil)) {
                lLVar2.recycle();
            }
            lLVar2 = lLVarILil;
        }
        return lLVar2;
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof I1I) {
            return this.f33967ILil.equals(((I1I) obj).f33967ILil);
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return this.f33967ILil.hashCode();
    }

    public I1I(L11I... l11iArr) {
        if (l11iArr.length != 0) {
            this.f33967ILil = Arrays.asList(l11iArr);
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
