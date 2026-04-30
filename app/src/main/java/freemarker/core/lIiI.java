package freemarker.core;

import freemarker.core.Environment;
import freemarker.core.Environment.Namespace;
import freemarker.core.LLIl11l;
import freemarker.template.L111;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lIiI extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f14838ILLIi;

    /* JADX INFO: renamed from: freemarker.core.lIi丨I$IL1Iii */
    public class IL1Iii implements LiiLIiIL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public LLIl11l.IL1Iii f29652IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Environment.Namespace f29653ILil;

        public IL1Iii(Environment environment) {
            LLIl11l.IL1Iii iL1IiiIli = environment.Ili();
            this.f29652IL1Iii = iL1IiiIli;
            List list = iL1IiiIli.f14663IL;
            if (lIiI.this.f14838ILLIi != null) {
                for (int i = 0; i < lIiI.this.f14838ILLIi.size(); i++) {
                    L111 l111M9833i11LL = ((ii111i) lIiI.this.f14838ILLIi.get(i)).m9833i11LL(environment);
                    if (list != null && i < list.size()) {
                        String str = (String) list.get(i);
                        if (this.f29653ILil == null) {
                            this.f29653ILil = environment.new Namespace();
                        }
                        this.f29653ILil.put(str, l111M9833i11LL == null ? lIiI.this.m9610iI1iI().IliI().lILIlI() ? null : I1IlL.f14900ill : l111M9833i11LL);
                    }
                }
            }
        }

        @Override // freemarker.core.LiiLIiIL
        public Collection IL1Iii() {
            List list = this.f29652IL1Iii.f14663IL;
            return list == null ? Collections.EMPTY_LIST : list;
        }

        @Override // freemarker.core.LiiLIiIL
        public L111 ILil(String str) {
            Environment.Namespace namespace = this.f29653ILil;
            if (namespace == null) {
                return null;
            }
            return namespace.get(str);
        }
    }

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    private void IIi1II(int i) {
        List list = this.f14838ILLIi;
        if (list == null || i >= list.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        environment.II1(new IL1Iii(environment));
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#nested";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        if (this.f14838ILLIi != null) {
            for (int i = 0; i < this.f14838ILLIi.size(); i++) {
                sb.append(' ');
                sb.append(((ii111i) this.f14838ILLIi.get(i)).mo9438L111());
            }
        }
        if (z) {
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        List list = this.f14838ILLIi;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public lIiI(List list) {
        this.f14838ILLIi = list;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        IIi1II(i);
        return C3310ILlLl.f14904ILl;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        IIi1II(i);
        return this.f14838ILLIi.get(i);
    }
}
