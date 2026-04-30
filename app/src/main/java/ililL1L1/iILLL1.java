package ililL1L1;

import LiiLI.IiL;
import com.google.firebase.encoders.EncodingException;

/* JADX INFO: renamed from: ililL1L1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iILLL1 implements IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public LiiLI.I1I f30428I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30429IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f30430ILil = false;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final com.google.firebase.encoders.proto.ILil f15816IL;

    public void ILil(LiiLI.I1I i1i, boolean z) {
        this.f30429IL1Iii = false;
        this.f30428I1I = i1i;
        this.f30430ILil = z;
    }

    public final void IL1Iii() {
        if (this.f30429IL1Iii) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f30429IL1Iii = true;
    }

    public iILLL1(com.google.firebase.encoders.proto.ILil iLil) {
        this.f15816IL = iLil;
    }

    @Override // LiiLI.IiL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public IiL mo2355iILLL1(boolean z) {
        IL1Iii();
        this.f15816IL.Lil(this.f30428I1I, z, this.f30430ILil);
        return this;
    }

    @Override // LiiLI.IiL
    /* JADX INFO: renamed from: l丨Li1LL */
    public IiL mo2356lLi1LL(String str) {
        IL1Iii();
        this.f15816IL.m6682L11I(this.f30428I1I, str, this.f30430ILil);
        return this;
    }
}
