package p121ili11;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p048LIl.Ll1;
import p266.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f30439I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f30440ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        this.f30439I1I.IL1Iii(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f30440ILil).array());
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (obj instanceof IL1Iii) {
            IL1Iii iL1Iii = (IL1Iii) obj;
            if (this.f30440ILil == iL1Iii.f30440ILil && this.f30439I1I.equals(iL1Iii.f30439I1I)) {
                return true;
            }
        }
        return false;
    }

    @Override // p266.ILil
    public int hashCode() {
        return Ll1.LlLI1(this.f30439I1I, this.f30440ILil);
    }

    public IL1Iii(int i, ILil iLil) {
        this.f30440ILil = i;
        this.f30439I1I = iLil;
    }

    public static ILil I1I(Context context) {
        return new IL1Iii(context.getResources().getConfiguration().uiMode & 48, ILil.I1I(context));
    }
}
