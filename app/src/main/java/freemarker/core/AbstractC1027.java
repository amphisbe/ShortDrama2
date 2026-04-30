package freemarker.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.thinkup.core.common.n.mo;
import freemarker.core.ii111i;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC1027 extends IiIllLI {
    /* JADX INFO: renamed from: IL11L丨 */
    public abstract List mo9484IL11L();

    public abstract int L1ii1();

    public abstract ii111i L1li1(int i);

    public boolean Li1l() {
        return false;
    }

    /* JADX INFO: renamed from: il丨iiL丨 */
    public abstract void mo9486iliiL(List list, ll1111i ll1111iVar, ll1111i ll1111iVar2);

    /* JADX INFO: renamed from: 丨i */
    public abstract void mo9488i(ii111i ii111iVar, String str, ii111i ii111iVar2, ii111i.IL1Iii iL1Iii);

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.mo9438L111());
        sb.append("(");
        List listMo9484IL11L = mo9484IL11L();
        int size = listMo9484IL11L.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(((ii111i) listMo9484IL11L.get(i)).mo9438L111());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return super.mo9439L1l() + "(...)";
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final ParseException m9893llI11I(String str, ll1111i ll1111iVar, ll1111i ll1111iVar2) {
        return new ParseException("?" + this.f14705iI1iI + "(...) " + str + " parameters", m9610iI1iI(), ll1111iVar.f14877, ll1111iVar.f14873L11, ll1111iVar2.f14874LlIl, ll1111iVar2.f14872IIiI);
    }

    public final void IIi1II(C3287iL c3287iL, int i) throws ParseException {
        String str;
        int size = c3287iL.LIlLi().I1I().size();
        if (size != i) {
            StringBuilder sb = new StringBuilder();
            sb.append("?");
            sb.append(this.f14705iI1iI);
            sb.append("(...) parameter lambda expression must declare exactly ");
            sb.append(i);
            sb.append(" parameter");
            if (i > 1) {
                str = CmcdData.STREAMING_FORMAT_SS;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(", but it declared ");
            sb.append(size);
            sb.append(mo.ono);
            throw new ParseException(sb.toString(), c3287iL);
        }
    }

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        int iMo9440iILLl = super.mo9440iILLl();
        if (i < iMo9440iILLl) {
            return super.mo9437IIi(i);
        }
        if (i - iMo9440iILLl < L1ii1()) {
            return C3310ILlLl.f14908L111;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.iIi1, freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        ii111i ii111iVarIll1LI1l = super.ill1LI1l(str, ii111iVar, iL1Iii);
        mo9488i(ii111iVarIll1LI1l, str, ii111iVar, iL1Iii);
        return ii111iVarIll1LI1l;
    }

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return super.mo9440iILLl() + L1ii1();
    }

    @Override // freemarker.core.iIi1, freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        int iMo9440iILLl = super.mo9440iILLl();
        if (i < iMo9440iILLl) {
            return super.mo9441(i);
        }
        return L1li1(i - iMo9440iILLl);
    }
}
