package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.Il丨iLL1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IliLL1i extends L111 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final boolean f29521iIilII1;

    /* JADX INFO: renamed from: freemarker.core.Il丨iLL1i$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14626ill;

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            int size = list.size();
            IliLL1i.this.lI1I1(size, 1, 2);
            int iIntValue = IliLL1i.this.m9549iil1(list, 0).intValue();
            if (size <= 1) {
                return new SimpleScalar(IliLL1i.this.f29521iIilII1 ? IIi.m13061(this.f14626ill, iIntValue) : IIi.m13040iI1iI(this.f14626ill, iIntValue));
            }
            String strLLIL1 = IliLL1i.this.lLIL1(list, 1);
            try {
                return new SimpleScalar(IliLL1i.this.f29521iIilII1 ? IIi.m13034LlIl(this.f14626ill, iIntValue, strLLIL1) : IIi.m13024ILLIi(this.f14626ill, iIntValue, strLLIL1));
            } catch (IllegalArgumentException e) {
                if (strLLIL1.length() == 0) {
                    throw new _TemplateModelException("?", IliLL1i.this.f14705iI1iI, "(...) argument #2 can't be a 0-length string.");
                }
                throw new _TemplateModelException(e, "?", IliLL1i.this.f14705iI1iI, "(...) failed: ", e);
            }
        }

        public IL1Iii(String str) {
            this.f14626ill = str;
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }

    public IliLL1i(boolean z) {
        this.f29521iIilII1 = z;
    }
}
