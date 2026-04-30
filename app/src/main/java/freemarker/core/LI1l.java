package freemarker.core;

import com.safedk.android.analytics.brandsafety.m;
import freemarker.core.ii111i;

/* JADX INFO: renamed from: freemarker.core.LI1丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class LI1l extends AbstractC3239ILl {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f14645I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14646ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ii111i f29543LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ii111i f14647iI1iI;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 == null) {
            return this.f29543LLL.ILI1Ll() && this.f14647iI1iI.ILI1Ll();
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29543LLL.mo9438L111() + ' ' + this.f14646ILLIi + ' ' + this.f14647iI1iI.mo9438L111();
    }

    @Override // freemarker.core.ii111i
    public boolean Liil1L1l(Environment environment) {
        return ililL1L1.m9621L11I(this.f29543LLL, this.f14645I1L11L, this.f14646ILLIi, this.f14647iI1iI, this, environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14646ILLIi;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        return new LI1l(this.f29543LLL.I1IILIIL(str, ii111iVar, iL1Iii), this.f14647iI1iI.I1IILIIL(str, ii111iVar, iL1Iii), this.f14646ILLIi);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        return i == 0 ? this.f29543LLL : this.f14647iI1iI;
    }

    public LI1l(ii111i ii111iVar, ii111i ii111iVar2, String str) {
        this.f29543LLL = ii111iVar;
        this.f14647iI1iI = ii111iVar2;
        String strIntern = str.intern();
        this.f14646ILLIi = strIntern;
        if (strIntern != "==" && strIntern != m.ae) {
            if (strIntern == "!=") {
                this.f14645I1L11L = 2;
            } else if (strIntern != "gt" && strIntern != "\\gt" && strIntern != ">" && strIntern != "&gt;") {
                if (strIntern != "gte" && strIntern != "\\gte" && strIntern != ">=" && strIntern != "&gt;=") {
                    if (strIntern != "lt" && strIntern != "\\lt" && strIntern != "<" && strIntern != "&lt;") {
                        if (strIntern != "lte" && strIntern != "\\lte" && strIntern != "<=" && strIntern != "&lt;=") {
                            throw new BugException("Unknown comparison operator " + strIntern);
                        }
                        this.f14645I1L11L = 5;
                    } else {
                        this.f14645I1L11L = 3;
                    }
                } else {
                    this.f14645I1L11L = 6;
                }
            } else {
                this.f14645I1L11L = 4;
            }
        } else {
            this.f14645I1L11L = 1;
        }
        ii111i ii111iVarIL1Iii = I1LI11.IL1Iii(ii111iVar);
        ii111i ii111iVarIL1Iii2 = I1LI11.IL1Iii(ii111iVar2);
        if (ii111iVarIL1Iii instanceof IillIi) {
            if (ii111iVarIL1Iii2 instanceof l11IL) {
                ((IillIi) ii111iVarIL1Iii).m9805iliiL(this.f14645I1L11L, (l11IL) ii111iVarIL1Iii2);
            }
        } else if ((ii111iVarIL1Iii2 instanceof IillIi) && (ii111iVarIL1Iii instanceof l11IL)) {
            ((IillIi) ii111iVarIL1Iii2).m9805iliiL(ililL1L1.m9617ILl(this.f14645I1L11L), (l11IL) ii111iVarIL1Iii);
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        return C3310ILlLl.IL1Iii(i);
    }
}
