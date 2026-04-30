package L1li1;

import java.util.Set;
import p123iliiL.IiL;
import p123iliiL.InterfaceC3397il;
import p123iliiL.L11I;

/* JADX INFO: renamed from: L1li1.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lIlii implements InterfaceC3397il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I11li1 f22220I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f22221IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llL1ii f22222ILil;

    @Override // p123iliiL.InterfaceC3397il
    public L11I IL1Iii(String str, Class cls, p123iliiL.I1I i1i, IiL iiL) {
        if (this.f22221IL1Iii.contains(i1i)) {
            return new iIlLiL(this.f22222ILil, str, i1i, iiL, this.f22220I1I);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", i1i, this.f22221IL1Iii));
    }

    public lIlii(Set set, llL1ii lll1ii, I11li1 i11li1) {
        this.f22221IL1Iii = set;
        this.f22222ILil = lll1ii;
        this.f22220I1I = i11li1;
    }
}
