package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.丨IL1i丨LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL1iLI extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨IL1i丨LI$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Environment f14902ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f14903;

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            L111 l111;
            Integer num;
            int size = list.size();
            IL1iLI.this.lI1I1(size, 1, 3);
            int iIntValue = IL1iLI.this.m9549iil1(list, 0).intValue();
            if (iIntValue < 0) {
                throw new _TemplateModelException("?", IL1iLI.this.f14705iI1iI, "(...) argument #1 can't be negative.");
            }
            if (size > 1) {
                L111 l1112 = (L111) list.get(1);
                if (!(l1112 instanceof LIll)) {
                    if (!IL1iLI.this.mo9483i()) {
                        throw AbstractC3317LI.I11li1("?" + IL1iLI.this.f14705iI1iI, 1, l1112);
                    }
                    if (!(l1112 instanceof LL1L11)) {
                        throw AbstractC3317LI.m9825lL("?" + IL1iLI.this.f14705iI1iI, 1, l1112);
                    }
                }
                Number numberIIlL1 = IL1iLI.this.iIlL1(list, 2);
                Integer numValueOf = numberIIlL1 != null ? Integer.valueOf(numberIIlL1.intValue()) : null;
                if (numValueOf != null && numValueOf.intValue() < 0) {
                    throw new _TemplateModelException("?", IL1iLI.this.f14705iI1iI, "(...) argument #3 can't be negative.");
                }
                l111 = l1112;
                num = numValueOf;
            } else {
                l111 = null;
                num = null;
            }
            try {
                return IL1iLI.this.L1li1(this.f14902ill.m9310iI1LI(), this.f14903, iIntValue, l111, num, this.f14902ill);
            } catch (TemplateException e) {
                throw new _TemplateModelException(IL1iLI.this, e, this.f14902ill, "Truncation failed; see cause exception");
            }
        }

        public IL1Iii(Environment environment, String str) {
            this.f14902ill = environment;
            this.f14903 = str;
        }
    }

    public abstract L111 L1li1(I11IIL1 i11iil1, String str, int i, L111 l111, Integer num, Environment environment);

    /* JADX INFO: renamed from: 丨i */
    public abstract boolean mo9483i();

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(environment, str);
    }
}
