package p2841;

import LlIII.llI;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import p046LIIi.ILil;

/* JADX INFO: renamed from: 丨丨丨1.丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3844i implements LI11 {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final LiL1[] f20878lLi1LL = new LiL1[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f34425I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f34426IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile String f34427ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C38551 f34428Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILL f20879IL;

    @Override // p2841.I1IILIIL
    public String getKey() {
        if (this.f34427ILil == null) {
            char[] cArrM14731iILLL1 = this.f20879IL.m14731iILLL1();
            this.f34427ILil = (cArrM14731iILLL1 == null || cArrM14731iILLL1 == ILil.f22451IL1Iii) ? llI.f2057 : new String(cArrM14731iILLL1);
        }
        return this.f34427ILil;
    }

    public String toString() {
        return this.f20879IL.toString();
    }

    public C3844i(C38551 c38551, ILL ill) {
        this.f34425I1I = false;
        this.f34428Ilil = c38551;
        this.f20879IL = ill;
        this.f34425I1I = ill.m14740I();
    }
}
