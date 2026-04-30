package p039L11;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p048LIl.ILL;
import p048LIl.Ll1;
import p073L1l.IL;
import p266.ILil;

/* JADX INFO: renamed from: L11丨.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L111 extends IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final byte[] f22037I1I = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(ILil.f33968IL1Iii);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22038ILil;

    @Override // p039L11.IiL
    public Bitmap I1I(IL il2, Bitmap bitmap, int i, int i2) {
        return AbstractC1227LLlI1.Lil(il2, bitmap, this.f22038ILil);
    }

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(f22037I1I);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f22038ILil).array());
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        return (obj instanceof L111) && this.f22038ILil == ((L111) obj).f22038ILil;
    }

    @Override // p266.ILil
    public int hashCode() {
        return Ll1.Lil(-569625254, Ll1.m2062ILl(this.f22038ILil));
    }

    public L111(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ILL.IL1Iii(z, "roundingRadius must be greater than 0.");
        this.f22038ILil = i;
    }
}
