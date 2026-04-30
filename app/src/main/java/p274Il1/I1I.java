package p274Il1;

import L1IIlli.LlLI1;
import p167liiLIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public LlLI1 f34045I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL f34046IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f34047ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public lLi1LL f34048Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f20396IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f20397lLi1LL = false;

    public abstract char[] I1I();

    public abstract byte[] ILil();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m17116IiL() {
        this.f20397lLi1LL = true;
    }

    public void IL1Iii(char[] cArr, char[] cArr2) {
        IL il2 = this.f34046IL1Iii;
        if (il2 != null) {
            il2.IL1Iii(cArr, cArr2, m17115IL());
        }
    }

    public LlLI1 Ilil() {
        return this.f34045I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m17115IL() {
        if (this.f34047ILil == null) {
            this.f34047ILil = this.f34046IL1Iii.ILil(m17119lLi1LL());
        }
        return this.f34047ILil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m17117L11I(IL il2) {
        this.f34046IL1Iii = il2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m17118iILLL1() {
        IL il2 = this.f34046IL1Iii;
        if (il2 != null) {
            il2.m13292il(m17115IL());
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m17119lLi1LL() {
        return this.f20396IL;
    }

    public I1I(String str, lLi1LL lli1ll) {
        this.f20396IL = str;
        this.f34048Ilil = lli1ll;
    }
}
