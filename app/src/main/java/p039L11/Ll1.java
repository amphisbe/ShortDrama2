package p039L11;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import p073L1l.IL;
import p266.ILil;

/* JADX INFO: renamed from: L11丨.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ll1 extends IiL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte[] f22041ILil = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(ILil.f33968IL1Iii);

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(f22041ILil);
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        return obj instanceof Ll1;
    }

    @Override // p039L11.IiL
    public Bitmap I1I(IL il2, Bitmap bitmap, int i, int i2) {
        return AbstractC1227LLlI1.ILil(il2, bitmap, i, i2);
    }

    @Override // p266.ILil
    public int hashCode() {
        return -599754482;
    }
}
