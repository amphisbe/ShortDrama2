package p044LI1l;

import java.io.File;
import p270I11.IiL;

/* JADX INFO: renamed from: LI1丨l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ILil f22416I1I = new ILil();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f22417IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public I1I f22418ILil;

    /* JADX INFO: renamed from: LI1丨l.l丨Li1LL$ILil */
    public static final class ILil implements I1I {
        public ILil() {
        }

        @Override // p044LI1l.I1I
        public void I1I(long j, String str) {
        }

        @Override // p044LI1l.I1I
        public byte[] IL1Iii() {
            return null;
        }

        @Override // p044LI1l.I1I
        public void ILil() {
        }

        @Override // p044LI1l.I1I
        public String Ilil() {
            return null;
        }

        @Override // p044LI1l.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo1822IL() {
        }
    }

    public lLi1LL(IiL iiL) {
        this.f22417IL1Iii = iiL;
        this.f22418ILil = f22416I1I;
    }

    public String I1I() {
        return this.f22418ILil.Ilil();
    }

    public void IL1Iii() {
        this.f22418ILil.ILil();
    }

    public byte[] ILil() {
        return this.f22418ILil.IL1Iii();
    }

    public final void Ilil(String str) {
        this.f22418ILil.mo1822IL();
        this.f22418ILil = f22416I1I;
        if (str == null) {
            return;
        }
        m1869lLi1LL(m1867IL(str), 65536);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final File m1867IL(String str) {
        return this.f22417IL1Iii.m17033llL1ii(str, "userlog");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1868iILLL1(long j, String str) {
        this.f22418ILil.I1I(j, str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1869lLi1LL(File file, int i) {
        this.f22418ILil = new L11I(file, i);
    }

    public lLi1LL(IiL iiL, String str) {
        this(iiL);
        Ilil(str);
    }
}
