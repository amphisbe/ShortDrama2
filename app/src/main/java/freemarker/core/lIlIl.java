package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIlIl extends iIi1 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final boolean f29654iIilII1;

    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14839ill;

        public IL1Iii(String str) {
            this.f14839ill = str;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            int iIndexOf;
            int iIndexOf2;
            int size = list.size();
            lIlIl.this.lI1I1(size, 1, 2);
            String strLLIL1 = lIlIl.this.lLIL1(list, 0);
            if (size > 1) {
                int iIntValue = lIlIl.this.m9549iil1(list, 1).intValue();
                if (lIlIl.this.f29654iIilII1) {
                    iIndexOf2 = this.f14839ill.lastIndexOf(strLLIL1, iIntValue);
                } else {
                    iIndexOf2 = this.f14839ill.indexOf(strLLIL1, iIntValue);
                }
                return new SimpleNumber(iIndexOf2);
            }
            if (lIlIl.this.f29654iIilII1) {
                iIndexOf = this.f14839ill.lastIndexOf(strLLIL1);
            } else {
                iIndexOf = this.f14839ill.indexOf(strLLIL1);
            }
            return new SimpleNumber(iIndexOf);
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return new IL1Iii(this.f29568LLL.LiL1(environment, "For sequences/collections (lists and such) use \"?seq_index_of\" instead."));
    }

    public lIlIl(boolean z) {
        this.f29654iIilII1 = z;
    }
}
