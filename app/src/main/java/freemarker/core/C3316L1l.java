package freemarker.core;

import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.丨L1l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3316L1l extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14942ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final int f14943li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        ii111i ii111iVar = this.f14942ILLIi;
        if (ii111iVar == null || ii111iVar.Liil1L1l(environment)) {
            return m9523iIl1il();
        }
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29700Lil;
        }
        if (i == 1) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        int i = this.f14943li11;
        if (i == 1) {
            return "#else";
        }
        if (i == 0) {
            return "#if";
        }
        if (i == 2) {
            return "#elseif";
        }
        throw new BugException("Unknown type");
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (this.f14942ILLIi != null) {
            sb.append(' ');
            sb.append(this.f14942ILLIi.mo9438L111());
        }
        if (z) {
            sb.append(">");
            sb.append(LiL1());
            if (!(m9529l() instanceof iiLIL)) {
                sb.append("</#if>");
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14942ILLIi;
        }
        if (i == 1) {
            return Integer.valueOf(this.f14943li11);
        }
        throw new IndexOutOfBoundsException();
    }

    public C3316L1l(ii111i ii111iVar, C3330lilli c3330lilli, int i) {
        this.f14942ILLIi = ii111iVar;
        m9535ili(c3330lilli);
        this.f14943li11 = i;
    }
}
