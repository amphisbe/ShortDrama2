package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.Lll丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LllI11 extends iIi1 {

    /* JADX INFO: renamed from: freemarker.core.Lll丨I11$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14687ill;

        public IL1Iii(String str) {
            this.f14687ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            LllI11.this.li(list, 1);
            return this.f14687ill.indexOf(LllI11.this.lLIL1(list, 0)) != -1 ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL;
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return new IL1Iii(this.f29568LLL.LiL1(environment, "For sequences/collections (lists and such) use \"?seq_contains\" instead."));
    }
}
