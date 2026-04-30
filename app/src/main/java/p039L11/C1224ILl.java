package p039L11;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import p073L1l.IL;
import p266.ILil;

/* JADX INFO: renamed from: L11丨.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C1224ILl extends IiL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte[] f22036ILil = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(ILil.f33968IL1Iii);

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(f22036ILil);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        return obj instanceof C1224ILl;
    }

    @Override // p039L11.IiL
    public Bitmap I1I(IL il2, Bitmap bitmap, int i, int i2) {
        return AbstractC1227LLlI1.m1309IL(il2, bitmap, i, i2);
    }

    @Override // p266.ILil
    public int hashCode() {
        return 1101716364;
    }
}
