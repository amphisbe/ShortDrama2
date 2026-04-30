package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.AbstractC3380i;
import iiiL.iI1L1Ll;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L11;
import org.greenrobot.eclipse.jdt.core.L111;
import org.greenrobot.eclipse.jdt.core.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I extends AbstractC3380i implements iILLL1 {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final iILLL1[] f18653LIl = new iILLL1[0];

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final L111[] f32630iI = new L111[0];

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f32631i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f18654ili11;

    public I1I(LlLI1 llLI1, String str) {
        this(llLI1, str, null);
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 16;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return AbstractJsonLexerKt.END_OBJ;
    }

    public I1I(LlLI1 llLI1, String str, String str2) {
        super(llLI1);
        this.f32631i1 = str.intern();
        this.f18654ili11 = str2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f32631i1;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (!(obj instanceof I1I)) {
            return false;
        }
        I1I i1i = (I1I) obj;
        String str = this.f18654ili11;
        if (str == null) {
            if (i1i.f18654ili11 != null) {
                return false;
            }
        } else if (!str.equals(i1i.f18654ili11)) {
            return false;
        }
        return super.equals(obj);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        stringBuffer.append('@');
        stringBuffer.append(IL1Iii());
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.LlIl
    /* JADX INFO: renamed from: I丨Ii */
    public L11 mo10494IIi() throws JavaModelException {
        org.greenrobot.eclipse.jdt.core.ILL illMo10345ili;
        iI1L1Ll ii1l1llL1ii1 = L1ii1();
        if (ii1l1llL1ii1 != null && (illMo10345ili = mo10345ili()) != null) {
            illMo10345ili.getBuffer();
            return ii1l1llL1ii1.m10415ill(this);
        }
        return super.mo10494IIi();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        String str = this.f18654ili11;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return ((iHashCode2 + iHashCode) * 31) + this.f32631i1.hashCode();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        return ((LlLI1) getParent()).mo10345ili();
    }
}
