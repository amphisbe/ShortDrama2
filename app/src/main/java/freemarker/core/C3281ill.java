package freemarker.core;

import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3281ill extends LIll {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final freemarker.template.LL1IL f29612iIilII1 = new IL1Iii();

    /* JADX INFO: renamed from: freemarker.core.il丨l丨$ILil */
    public static class ILil implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final L111 f14778ill;

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) {
            return this.f14778ill;
        }

        public ILil(L111 l111) {
            this.f14778ill = l111;
        }
    }

    public C3281ill() {
        super();
    }

    /* JADX INFO: renamed from: freemarker.core.il丨l丨$IL1Iii */
    public static class IL1Iii implements freemarker.template.LL1IL {
        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            int size = list.size();
            if (size != 0) {
                for (int i = 0; i < size; i++) {
                    L111 l111 = (L111) list.get(i);
                    if (l111 != null) {
                        return l111;
                    }
                }
                return null;
            }
            throw AbstractC3317LI.ILL("?default", size, 1, Integer.MAX_VALUE);
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        L111 l111M9514iliiL = m9514iliiL(environment);
        if (l111M9514iliiL == null) {
            return f29612iIilII1;
        }
        return new ILil(l111M9514iliiL);
    }
}
