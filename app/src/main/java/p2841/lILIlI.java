package p2841;

import Il1iLLi.C0018;
import Il1iLLi.IliLL1i;
import Il1iLLi.lIlii;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;
import p185lil.lLIL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lILIlI implements LiL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f34358I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Lil f34359IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lILIlI f34360ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public LiL1[] f34361Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public C38551 f20788IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final lLIL1 f20787lLi1LL = new lLIL1(0, 0);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final iIl1il[] f20786iILLL1 = new iIl1il[0];

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final LiL1[] f20784IiL = new LiL1[0];

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Liil1L1l[] f20785L11I = new Liil1L1l[0];

    public static class IL1Iii extends lILIlI {

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public I1IILIIL f20789il;

        public IL1Iii(C38551 c38551, Lil lil, I1IILIIL i1iiliil) {
            super(c38551, lil);
            this.f20789il = i1iiliil;
        }
    }

    public static lILIlI I1I(C38551 c38551, Lil lil, I1IILIIL i1iiliil) {
        return i1iiliil != null ? new IL1Iii(c38551, lil, i1iiliil) : new lILIlI(c38551, lil);
    }

    @Override // p2841.LiL1
    public boolean IL1Iii() {
        return this.f34359IL1Iii.LI11() && !(this.f34359IL1Iii instanceof lIlii);
    }

    public boolean ILL() {
        int iMo507llL1ii = this.f34359IL1Iii.mo507llL1ii();
        if (iMo507llL1ii == 516 || iMo507llL1ii == 4100 || iMo507llL1ii == 8196) {
            return false;
        }
        return this.f34359IL1Iii.LiL1();
    }

    @Override // p2841.LiL1
    public boolean ILil() {
        return this.f34359IL1Iii.I1IILIIL();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m17703ILl() {
        return this.f34359IL1Iii == Lil.f32458iIiII;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LiL1 m17704IL() {
        Lil lil;
        int iMo507llL1ii = this.f34359IL1Iii.mo507llL1ii();
        if ((iMo507llL1ii == 516 || iMo507llL1ii == 8196) && (lil = ((IliLL1i) this.f34359IL1Iii).f381Lilil) != null) {
            return this.f20788IL.Ilil(lil);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m17706Ll1() {
        return this.f34359IL1Iii.mo14778i1I1I1l();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public LiL1[] m17707L11I() {
        lILIlI lilili = this.f34360ILil;
        if (lilili != null) {
            return lilili.m17707L11I();
        }
        LiL1[] liL1Arr = this.f34361Ilil;
        if (liL1Arr != null) {
            return liL1Arr;
        }
        if (!this.f34359IL1Iii.m14864ILI()) {
            LiL1[] liL1Arr2 = f20784IiL;
            this.f34361Ilil = liL1Arr2;
            return liL1Arr2;
        }
        Lil[] lilArr = ((lIiI) this.f34359IL1Iii).f18586LlI1;
        int length = lilArr.length;
        LiL1[] liL1Arr3 = new LiL1[length];
        for (int i = 0; i < length; i++) {
            LiL1 liL1Ilil = this.f20788IL.Ilil(lilArr[i]);
            if (liL1Ilil == null) {
                LiL1[] liL1Arr4 = f20784IiL;
                this.f34361Ilil = liL1Arr4;
                return liL1Arr4;
            }
            liL1Arr3[i] = liL1Ilil;
        }
        this.f34361Ilil = liL1Arr3;
        return liL1Arr3;
    }

    @Override // p2841.I1IILIIL
    public String getKey() {
        if (this.f34358I1I == null) {
            this.f34358I1I = new String(this.f34359IL1Iii.m14731iILLL1());
        }
        return this.f34358I1I;
    }

    @Override // p2841.LiL1
    public String getName() {
        int iMo507llL1ii = this.f34359IL1Iii.mo507llL1ii();
        if (iMo507llL1ii == 68) {
            LiL1 liL1M17705IiL = m17705IiL();
            if (liL1M17705IiL.mo17412lLi1LL() || liL1M17705IiL.Ilil() || liL1M17705IiL.IL1Iii()) {
                return "";
            }
            int iM17708iILLL1 = m17708iILLL1() * 2;
            char[] cArr = new char[iM17708iILLL1];
            for (int i = iM17708iILLL1 - 1; i >= 0; i -= 2) {
                cArr[i] = AbstractJsonLexerKt.END_LIST;
                cArr[i - 1] = AbstractJsonLexerKt.BEGIN_LIST;
            }
            StringBuffer stringBuffer = new StringBuffer(liL1M17705IiL.getName());
            stringBuffer.append(cArr);
            return String.valueOf(stringBuffer);
        }
        if (iMo507llL1ii == 260) {
            lIiI liii = (lIiI) this.f34359IL1Iii;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(liii.mo550LIIlL());
            LiL1[] liL1ArrM17707L11I = m17707L11I();
            int length = liL1ArrM17707L11I.length;
            if (length != 0) {
                stringBuffer2.append(Typography.less);
                for (int i2 = 0; i2 < length; i2++) {
                    if (i2 > 0) {
                        stringBuffer2.append(AbstractJsonLexerKt.COMMA);
                    }
                    stringBuffer2.append(liL1ArrM17707L11I[i2].getName());
                }
                stringBuffer2.append(Typography.greater);
            }
            return String.valueOf(stringBuffer2);
        }
        if (iMo507llL1ii != 516) {
            if (iMo507llL1ii == 1028) {
                return m17710il().getName();
            }
            if (iMo507llL1ii == 4100) {
                return IL1Iii() ? "" : new String(((LlLI1) this.f34359IL1Iii).f32434iIL);
            }
            if (iMo507llL1ii != 8196) {
                return iMo507llL1ii != 32772 ? (Lil() || m17703ILl()) ? new String(((ILil) this.f34359IL1Iii).f32429l1) : Ilil() ? "" : new String(this.f34359IL1Iii.mo550LIIlL()) : new String(((C0018) this.f34359IL1Iii).iI()[0].mo550LIIlL());
            }
        }
        IliLL1i iliLL1i = (IliLL1i) this.f34359IL1Iii;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(TypeConstants.f18465L111);
        if (iliLL1i.f381Lilil != null) {
            int i3 = iliLL1i.f378LLil1iI;
            if (i3 == 1) {
                stringBuffer3.append(TypeConstants.f18567);
            } else if (i3 == 2) {
                stringBuffer3.append(TypeConstants.f18574LLlI1);
            }
            stringBuffer3.append(m17704IL().getName());
        }
        return String.valueOf(stringBuffer3);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m17709lIiI() {
        int iMo507llL1ii = this.f34359IL1Iii.mo507llL1ii();
        if (iMo507llL1ii == 516 || iMo507llL1ii == 4100 || iMo507llL1ii == 8196) {
            return false;
        }
        return this.f34359IL1Iii.LII();
    }

    public String toString() {
        return this.f34359IL1Iii.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LiL1 m17710il() {
        Lil lil = this.f34359IL1Iii;
        return lil instanceof lIiI ? this.f20788IL.Ilil(((lIiI) lil).ilii()) : this.f20788IL.Ilil(lil.mo577iL11ll());
    }

    public lILIlI(C38551 c38551, Lil lil) {
        LiL1 liL1Ilil = null;
        this.f34360ILil = null;
        this.f34359IL1Iii = lil;
        this.f20788IL = c38551;
        Lil lilMo609LLil = lil.mo609LLil();
        if (lilMo609LLil != null && lilMo609LLil != lil) {
            liL1Ilil = c38551.Ilil(lilMo609LLil);
        }
        this.f34360ILil = (lILIlI) liL1Ilil;
    }

    @Override // p2841.LiL1
    public boolean Ilil() {
        if (!ILL() && !m17709lIiI() && !m17706Ll1()) {
            return false;
        }
        return ((AbstractC3741ILl) this.f34359IL1Iii).l1Lll();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LiL1 m17705IiL() {
        if (!ILil()) {
            return null;
        }
        return this.f20788IL.Ilil(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this.f34359IL1Iii).f32412l1);
    }

    public boolean Lil() {
        if (!m17703ILl() && this.f34359IL1Iii.ill1LI1l()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m17708iILLL1() {
        if (!ILil()) {
            return 0;
        }
        return ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii) this.f34359IL1Iii).f32411iIL;
    }

    @Override // p2841.LiL1
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo17412lLi1LL() {
        if (!ILL() && !m17709lIiI() && !m17706Ll1()) {
            return false;
        }
        AbstractC3741ILl abstractC3741ILl = (AbstractC3741ILl) this.f34359IL1Iii;
        if (!abstractC3741ILl.lI1I1() || abstractC3741ILl.li()) {
            return false;
        }
        return true;
    }
}
