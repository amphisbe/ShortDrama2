package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: renamed from: freemarker.core.ii丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3276ii1 extends L111 {

    /* JADX INFO: renamed from: freemarker.core.ii丨1$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f14764ill;

        public IL1Iii(String str) {
            this.f14764ill = str;
        }

        public final TemplateModelException I1I(int i, int i2, int i3) {
            return AbstractC3317LI.m9821lIlii("?" + C3276ii1.this.f14705iI1iI, i, "The index mustn't be greater than the length of the string, ", Integer.valueOf(i3), ", but it was ", Integer.valueOf(i2), mo.ono);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final TemplateModelException m9601lLi1LL(int i, int i2) {
            return AbstractC3317LI.m9821lIlii("?" + C3276ii1.this.f14705iI1iI, i, "The index must be at least 0, but was ", Integer.valueOf(i2), mo.ono);
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            int size = list.size();
            C3276ii1.this.lI1I1(size, 1, 2);
            int iIntValue = C3276ii1.this.m9549iil1(list, 0).intValue();
            int length = this.f14764ill.length();
            if (iIntValue >= 0) {
                if (iIntValue <= length) {
                    if (size > 1) {
                        int iIntValue2 = C3276ii1.this.m9549iil1(list, 1).intValue();
                        if (iIntValue2 >= 0) {
                            if (iIntValue2 <= length) {
                                if (iIntValue <= iIntValue2) {
                                    return new SimpleScalar(this.f14764ill.substring(iIntValue, iIntValue2));
                                }
                                throw AbstractC3317LI.llliI("?" + C3276ii1.this.f14705iI1iI, "The begin index argument, ", Integer.valueOf(iIntValue), ", shouldn't be greater than the end index argument, ", Integer.valueOf(iIntValue2), mo.ono);
                            }
                            throw I1I(1, iIntValue2, length);
                        }
                        throw m9601lLi1LL(1, iIntValue2);
                    }
                    return new SimpleScalar(this.f14764ill.substring(iIntValue));
                }
                throw I1I(0, iIntValue, length);
            }
            throw m9601lLi1LL(0, iIntValue);
        }
    }

    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        return new IL1Iii(str);
    }
}
