package p185lil;

import Il1iLLi.AbstractC1188ili;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class li extends l1Lll {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f17941I1l = 0;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public C3710lL f32100LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public ILL f32101ii1IlLLL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public int f17942iI1II;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean m14185I() {
        return (this.f17941I1l & 32) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        stringBuffer.append("requires ");
        if (m14185I()) {
            stringBuffer.append("transitive ");
        }
        if (m14186LlLiLL()) {
            stringBuffer.append("static ");
        }
        this.f32100LlIILI.LLL(i, stringBuffer);
        stringBuffer.append(";");
        return stringBuffer;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean m14186LlLiLL() {
        return (this.f17941I1l & 64) != 0;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public ILL m14187iiIIi11(AbstractC1188ili abstractC1188ili) {
        ILL ill = this.f32101ii1IlLLL;
        if (ill != null) {
            return ill;
        }
        ILL illM14183LlLiLL = this.f32100LlIILI.m14183LlLiLL(abstractC1188ili);
        this.f32101ii1IlLLL = illM14183LlLiLL;
        if (abstractC1188ili != null) {
            if (illM14183LlLiLL == null) {
                abstractC1188ili.mo559IlL1ll1().LIii1II(this.f32100LlIILI);
            } else if (illM14183LlLiLL.iI()) {
                abstractC1188ili.mo559IlL1ll1().m15944LIl(this.f32100LlIILI);
            }
        }
        return this.f32101ii1IlLLL;
    }

    public li(C3710lL c3710lL) {
        this.f32100LlIILI = c3710lL;
    }
}
