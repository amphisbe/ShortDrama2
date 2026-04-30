package LIIIiI;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class I1I extends ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f22430I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ByteBuffer f22431IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22432ILil;

    public I1I(int i) {
        this(i, i);
    }

    public abstract IL ILil();

    public abstract void Ilil(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract void mo1877IL(ByteBuffer byteBuffer);

    public I1I(int i, int i2) {
        LlLI1.m409IL(i2 % i == 0);
        this.f22431IL1Iii = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f22432ILil = i2;
        this.f22430I1I = i;
    }

    public final void I1I() {
        L11I.IL1Iii(this.f22431IL1Iii);
        while (this.f22431IL1Iii.remaining() >= this.f22430I1I) {
            mo1877IL(this.f22431IL1Iii);
        }
        this.f22431IL1Iii.compact();
    }

    @Override // LIIIiI.iILLL1
    public final IL hash() {
        I1I();
        L11I.IL1Iii(this.f22431IL1Iii);
        if (this.f22431IL1Iii.remaining() > 0) {
            Ilil(this.f22431IL1Iii);
            ByteBuffer byteBuffer = this.f22431IL1Iii;
            L11I.ILil(byteBuffer, byteBuffer.limit());
        }
        return ILil();
    }
}
