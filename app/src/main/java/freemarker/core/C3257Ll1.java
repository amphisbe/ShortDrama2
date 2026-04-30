package freemarker.core;

import freemarker.core.Environment;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import java.io.StringWriter;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.Ll丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C3257Ll1 extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14689ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final i1IlIiLI f29566i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final int f29567iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14690li11;

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 3;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14907IiL;
        }
        if (i == 1) {
            return C3310ILlLl.f29696ILL;
        }
        if (i == 2) {
            return C3310ILlLl.f14910Ll1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return iILLL1.m9566iliiL(this.f29567iIilII1);
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final L111 m9539iliiL(String str) {
        i1IlIiLI i1iliili = this.f29566i1;
        return i1iliili == null ? new SimpleScalar(str) : i1iliili.mo9544iILLL1(str);
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("<");
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(this.f14689ILLIi);
        if (this.f14690li11 != null) {
            sb.append(" in ");
            sb.append(this.f14690li11.mo9438L111());
        }
        if (z) {
            sb.append(Typography.greater);
            sb.append(LiL1());
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        } else {
            sb.append(" = .nested_output");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14689ILLIi;
        }
        if (i == 1) {
            return Integer.valueOf(this.f29567iIilII1);
        }
        if (i == 2) {
            return this.f14690li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3257Ll1(C3330lilli c3330lilli, String str, int i, ii111i ii111iVar, i1IlIiLI i1iliili) {
        m9535ili(c3330lilli);
        this.f14689ILLIi = str;
        this.f14690li11 = ii111iVar;
        this.f29567iIilII1 = i;
        this.f29566i1 = i1iliili;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        L111 l111M9539iliiL;
        LLil1iI[] lLil1iIArrM9523iIl1il = m9523iIl1il();
        if (lLil1iIArrM9523iIl1il != null) {
            StringWriter stringWriter = new StringWriter();
            environment.i1IlIiLI(lLil1iIArrM9523iIl1il, stringWriter);
            l111M9539iliiL = m9539iliiL(stringWriter.toString());
        } else {
            l111M9539iliiL = m9539iliiL("");
        }
        ii111i ii111iVar = this.f14690li11;
        if (ii111iVar != null) {
            ((Environment.Namespace) ii111iVar.m9833i11LL(environment)).put(this.f14689ILLIi, l111M9539iliiL);
            return null;
        }
        int i = this.f29567iIilII1;
        if (i == 1) {
            environment.III(this.f14689ILLIi, l111M9539iliiL);
            return null;
        }
        if (i == 3) {
            environment.i11LI(this.f14689ILLIi, l111M9539iliiL);
            return null;
        }
        if (i == 2) {
            environment.m9387li1(this.f14689ILLIi, l111M9539iliiL);
            return null;
        }
        throw new BugException("Unhandled scope");
    }
}
