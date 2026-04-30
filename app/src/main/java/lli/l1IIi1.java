package lli;

import java.util.List;
import org.greenrobot.greendao.generator.PropertyType;

/* JADX INFO: renamed from: lli.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class l1IIi1 extends L1l {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final C3678LLlI1[] f17368iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3678LLlI1[] f17369lLi1LL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C3678LLlI1[] m13508IiL() {
        return this.f17368iILLL1;
    }

    public l1IIi1(llI lli2, LL1IL ll1il, C3678LLlI1[] c3678LLlI1Arr, LL1IL ll1il2, C3678LLlI1[] c3678LLlI1Arr2) {
        super(lli2, ll1il, ll1il2);
        this.f17369lLi1LL = c3678LLlI1Arr;
        this.f17368iILLL1 = c3678LLlI1Arr2;
    }

    @Override // lli.L1l
    public void I1I() {
        super.I1I();
        if (this.f17369lLi1LL == null) {
            List listLlliI = this.f31522I1I.llliI();
            if (!listLlliI.isEmpty()) {
                C3678LLlI1[] c3678LLlI1Arr = new C3678LLlI1[listLlliI.size()];
                this.f17369lLi1LL = c3678LLlI1Arr;
                this.f17369lLi1LL = (C3678LLlI1[]) listLlliI.toArray(c3678LLlI1Arr);
            } else {
                throw new RuntimeException("Source entity has no primary key, but we need it for " + this);
            }
        }
        int length = this.f17369lLi1LL.length;
        if (length == this.f17368iILLL1.length) {
            for (int i = 0; i < length; i++) {
                C3678LLlI1 c3678LLlI1 = this.f17369lLi1LL[i];
                C3678LLlI1 c3678LLlI12 = this.f17368iILLL1[i];
                PropertyType propertyTypeIIi1 = c3678LLlI1.iIi1();
                PropertyType propertyTypeIIi12 = c3678LLlI12.iIi1();
                if (propertyTypeIIi1 != null && propertyTypeIIi12 != null) {
                    if (propertyTypeIIi1 != propertyTypeIIi12) {
                        System.err.println("Warning to-one property type does not match target key type: " + this);
                    }
                } else {
                    throw new RuntimeException("Property type uninitialized");
                }
            }
            return;
        }
        throw new RuntimeException("Source properties do not match target properties: " + this);
    }

    @Override // lli.L1l
    /* JADX INFO: renamed from: I丨L */
    public void mo13501IL() {
        super.mo13501IL();
    }
}
