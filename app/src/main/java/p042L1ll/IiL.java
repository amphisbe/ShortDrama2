package p042L1ll;

import freemarker.template.IIiI;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.Version;

/* JADX INFO: renamed from: L1丨ll.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IiL implements Cloneable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f1144IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f1145L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f22258LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f1146LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f1147iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Version f1148ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public InterfaceC3344ILl f1149lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LlLI1 f1150;

    public IiL(Version version, boolean z) {
        this.f1145L11 = false;
        this.f1144IIiI = 0;
        this.f1149lliiI1 = null;
        this.f22258LLL = false;
        this.f1147iI1iI = false;
        IIiI.IL1Iii(version);
        version = z ? version : iILLL1.llI(version);
        this.f1148ill = version;
        this.f1146LlIl = version.intValue() < IIiI.f15071il;
        this.f1150 = new LlLI1(version);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IiL iiL = (IiL) obj;
        return this.f1148ill.equals(iiL.f1148ill) && this.f1145L11 == iiL.f1145L11 && this.f1146LlIl == iiL.f1146LlIl && this.f1144IIiI == iiL.f1144IIiI && this.f1149lliiI1 == iiL.f1149lliiI1 && this.f22258LLL == iiL.f22258LLL && this.f1147iI1iI == iiL.f1147iI1iI && this.f1150.equals(iiL.f1150);
    }

    public int I1I() {
        return this.f1144IIiI;
    }

    public LlLI1 ILil() {
        return this.f1150;
    }

    public InterfaceC1243LLlI1 Ilil() {
        return this.f1150.m1752IL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Version m1715IL() {
        return this.f1148ill;
    }

    public boolean Lil() {
        return this.f22258LLL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1716L11I() {
        return this.f1146LlIl;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f1148ill.hashCode() + 31) * 31) + (this.f1145L11 ? 1231 : 1237)) * 31) + (this.f1146LlIl ? 1231 : 1237)) * 31) + this.f1144IIiI) * 31;
        InterfaceC3344ILl interfaceC3344ILl = this.f1149lliiI1;
        return ((((((iHashCode + (interfaceC3344ILl != null ? interfaceC3344ILl.hashCode() : 0)) * 31) + (this.f22258LLL ? 1231 : 1237)) * 31) + (this.f1147iI1iI ? 1231 : 1237)) * 31) + this.f1150.hashCode();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1717lIiI() {
        return this.f1145L11;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1718llL1ii(InterfaceC1243LLlI1 interfaceC1243LLlI1) {
        this.f1150.m1754lIiI(interfaceC1243LLlI1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public InterfaceC3344ILl m1719lLi1LL() {
        return this.f1149lliiI1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m1720il() {
        return this.f1147iI1iI;
    }

    public Object IL1Iii(boolean z) {
        try {
            IiL iiL = (IiL) super.clone();
            if (z) {
                iiL.f1150 = (LlLI1) this.f1150.clone();
                return iiL;
            }
            return iiL;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone BeansWrapperConfiguration", e);
        }
    }

    public IiL(Version version) {
        this(version, false);
    }
}
