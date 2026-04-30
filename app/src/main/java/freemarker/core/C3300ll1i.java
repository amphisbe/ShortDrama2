package freemarker.core;

import freemarker.core.C3314L1;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.ll1i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3300ll1i extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14862ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f14863li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            if (this.f14862ILLIi != null) {
                return C3310ILlLl.f29694I11li1;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 1) {
            throw new IndexOutOfBoundsException();
        }
        if (this.f14863li11 != null) {
            return C3310ILlLl.f29694I11li1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#items";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(" as ");
        sb.append(IILLi.Ilil(this.f14862ILLIi));
        if (this.f14863li11 != null) {
            sb.append(", ");
            sb.append(IILLi.Ilil(this.f14863li11));
        }
        if (z) {
            sb.append(Typography.greater);
            sb.append(LiL1());
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return this.f14863li11 != null ? 2 : 1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            String str = this.f14862ILLIi;
            if (str != null) {
                return str;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 1) {
            throw new IndexOutOfBoundsException();
        }
        String str2 = this.f14863li11;
        if (str2 != null) {
            return str2;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3300ll1i(String str, String str2, C3330lilli c3330lilli) {
        this.f14862ILLIi = str;
        this.f14863li11 = str2;
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws _MiscTemplateException {
        C3314L1.IL1Iii iL1IiiI1iL1 = environment.i1iL1();
        if (iL1IiiI1iL1 != null) {
            iL1IiiI1iL1.m9813il(environment, m9523iIl1il(), this.f14862ILLIi, this.f14863li11);
            return null;
        }
        throw new _MiscTemplateException(environment, mo9439L1l(), " without iteration in context");
    }
}
