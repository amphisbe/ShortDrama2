package LLL;

import android.graphics.Bitmap;
import p073L1l.IL;
import p278LLlI1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILil implements IL1Iii.InterfaceC1148IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f22714IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p073L1l.ILil f22715ILil;

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    public void I1I(Bitmap bitmap) {
        this.f22714IL1Iii.I1I(bitmap);
    }

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    public byte[] IL1Iii(int i) {
        p073L1l.ILil iLil = this.f22715ILil;
        return iLil == null ? new byte[i] : (byte[]) iLil.I1I(i, byte[].class);
    }

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    public Bitmap ILil(int i, int i2, Bitmap.Config config) {
        return this.f22714IL1Iii.Ilil(i, i2, config);
    }

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    public void Ilil(byte[] bArr) {
        p073L1l.ILil iLil = this.f22715ILil;
        if (iLil == null) {
            return;
        }
        iLil.put(bArr);
    }

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int[] mo2219IL(int i) {
        p073L1l.ILil iLil = this.f22715ILil;
        return iLil == null ? new int[i] : (int[]) iLil.I1I(i, int[].class);
    }

    @Override // p278LLlI1.IL1Iii.InterfaceC1148IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo2220lLi1LL(int[] iArr) {
        p073L1l.ILil iLil = this.f22715ILil;
        if (iLil == null) {
            return;
        }
        iLil.put(iArr);
    }

    public ILil(IL il2, p073L1l.ILil iLil) {
        this.f22714IL1Iii = il2;
        this.f22715ILil = iLil;
    }
}
