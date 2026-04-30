package freemarker.core;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import java.util.List;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.丨丨Li丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C3340Lii extends L111 {

    /* JADX INFO: renamed from: freemarker.core.丨丨Li丨i$IL1Iii */
    public class IL1Iii implements InterfaceC3346lIII {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public String f14997ill;

        public IL1Iii(String str) {
            this.f14997ill = str;
        }

        @Override // freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            long jM9576lLi1LL;
            String[] strArrSplit;
            int size = list.size();
            boolean z = true;
            C3340Lii.this.lI1I1(size, 1, 2);
            String str = (String) list.get(0);
            if (size > 1) {
                jM9576lLi1LL = iLLILi.m9576lLi1LL((String) list.get(1));
            } else {
                jM9576lLi1LL = 0;
            }
            if ((4294967296L & jM9576lLi1LL) == 0) {
                iLLILi.IL1Iii(C3340Lii.this.f14705iI1iI, jM9576lLi1LL);
                String str2 = this.f14997ill;
                if ((jM9576lLi1LL & iLLILi.f14737lLi1LL) == 0) {
                    z = false;
                }
                strArrSplit = IIi.m13044ili11(str2, str, z);
            } else {
                strArrSplit = iLLILi.I1I(str, (int) jM9576lLi1LL).split(this.f14997ill);
            }
            return InterfaceC3344ILl.f29793ILil.ILil(strArrSplit);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
