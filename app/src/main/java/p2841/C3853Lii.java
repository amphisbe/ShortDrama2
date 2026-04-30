package p2841;

import LlIII.llI;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;

/* JADX INFO: renamed from: 丨丨丨1.丨丨Li丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3853Lii implements LiL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C38551 f34474I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public L11LlL f34475IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LllL f34476ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public C3853Lii f34477Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f20944IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Lil f20945iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LiL1[] f20946lLi1LL;

    public C3853Lii(C38551 c38551, L11LlL l11LlL) {
        this.f34475IL1Iii = l11LlL;
        this.f34474I1I = c38551;
        this.f34476ILil = m17820IiL();
        this.f20944IL = l11LlL.m17333LlLiLL();
        if (this.f34476ILil.iI()) {
            this.f20944IL += ((I11L) this.f34476ILil).l1Lll();
        }
    }

    @Override // p2841.LiL1
    public boolean IL1Iii() {
        return false;
    }

    @Override // p2841.LiL1
    public boolean ILil() {
        return false;
    }

    @Override // p2841.LiL1
    public boolean Ilil() {
        return false;
    }

    @Override // p2841.LiL1
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo17412lLi1LL() {
        return false;
    }

    public int I1I() {
        return this.f20944IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m17819IL() {
        C3853Lii c3853Lii = this.f34477Ilil;
        if (c3853Lii != null) {
            return c3853Lii.m17819IL();
        }
        AbstractC3741ILl abstractC3741ILlM17822iILLL1 = m17822iILLL1();
        if (abstractC3741ILlM17822iILLL1 == null) {
            return m17823il(m17820IiL());
        }
        return new String(abstractC3741ILlM17822iILLL1.f32435l1[r0.length - 1]);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final LllL m17820IiL() {
        LllL lllL = this.f34476ILil;
        if (lllL != null) {
            return lllL;
        }
        L11LlL l11LlL = this.f34475IL1Iii;
        if (l11LlL == null) {
            return null;
        }
        if (l11LlL.LlLI1() == 44) {
            return ((C3835l11) this.f34475IL1Iii).m17681i1I1I1l();
        }
        AbstractC3824IiL abstractC3824IiLM17318lIlii = this.f34475IL1Iii.m17318lIlii();
        int iLlLI1 = abstractC3824IiLM17318lIlii.LlLI1();
        if (iLlLI1 == 23) {
            return ((L1iI1) abstractC3824IiLM17318lIlii).m17350lIIiIlL();
        }
        if (iLlLI1 == 58) {
            return ((lILi1lLl) abstractC3824IiLM17318lIlii).m17715iiIIi11();
        }
        if (iLlLI1 != 60) {
            return null;
        }
        return ((il1L) abstractC3824IiLM17318lIlii).m17641I();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public LiL1[] m17821L11I() {
        if (this.f20945iILLL1 != null) {
            LiL1[] liL1Arr = lILIlI.f20784IiL;
            this.f20946lLi1LL = liL1Arr;
            return liL1Arr;
        }
        LiL1[] liL1Arr2 = this.f20946lLi1LL;
        if (liL1Arr2 != null) {
            return liL1Arr2;
        }
        C3853Lii c3853Lii = this.f34477Ilil;
        if (c3853Lii != null) {
            return c3853Lii.m17821L11I();
        }
        if (!this.f34476ILil.m17825LlLiLL()) {
            LiL1[] liL1Arr3 = lILIlI.f20784IiL;
            this.f20946lLi1LL = liL1Arr3;
            return liL1Arr3;
        }
        List listI1IILIIL = ((C3854l1L) this.f34476ILil).I1IILIIL();
        int size = listI1IILIIL.size();
        LiL1[] liL1Arr4 = new LiL1[size];
        for (int i = 0; i < size; i++) {
            LiL1 liL1M17828i11i = ((LllL) listI1IILIIL.get(i)).m17828i11i();
            if (liL1M17828i11i == null) {
                LiL1[] liL1Arr5 = lILIlI.f20784IiL;
                this.f20946lLi1LL = liL1Arr5;
                return liL1Arr5;
            }
            liL1Arr4[i] = liL1M17828i11i;
        }
        this.f20946lLi1LL = liL1Arr4;
        return liL1Arr4;
    }

    @Override // p2841.I1IILIIL
    public String getKey() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Recovered#");
        if (this.f34477Ilil != null) {
            stringBuffer.append("innerTypeBinding");
            stringBuffer.append(this.f34477Ilil.getKey());
        } else if (this.f34476ILil != null) {
            stringBuffer.append("currentType");
            stringBuffer.append(this.f34476ILil.toString());
        } else if (this.f20945iILLL1 != null) {
            stringBuffer.append("typeBinding");
            stringBuffer.append(this.f20945iILLL1.m14731iILLL1());
        } else if (this.f34475IL1Iii != null) {
            stringBuffer.append("variableDeclaration");
            stringBuffer.append(this.f34475IL1Iii.getClass());
            stringBuffer.append(this.f34475IL1Iii.m17335iILilI().I1());
            stringBuffer.append(this.f34475IL1Iii.m17333LlLiLL());
        }
        stringBuffer.append(I1I());
        if (this.f20946lLi1LL != null) {
            stringBuffer.append(Typography.less);
            int length = this.f20946lLi1LL.length;
            for (int i = 0; i < length; i++) {
                if (i != 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(this.f20946lLi1LL[i].getKey());
            }
            stringBuffer.append(Typography.greater);
        }
        return String.valueOf(stringBuffer);
    }

    @Override // p2841.LiL1
    public String getName() {
        int i = this.f20944IL;
        char[] cArr = new char[i * 2];
        for (int i2 = (i * 2) - 1; i2 >= 0; i2 -= 2) {
            cArr[i2] = AbstractJsonLexerKt.END_LIST;
            cArr[i2 - 1] = AbstractJsonLexerKt.BEGIN_LIST;
        }
        StringBuffer stringBuffer = new StringBuffer(m17819IL());
        stringBuffer.append(cArr);
        return String.valueOf(stringBuffer);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final AbstractC3741ILl m17822iILLL1() {
        Lil lil = this.f20945iILLL1;
        if (lil == null) {
            C3853Lii c3853Lii = this.f34477Ilil;
            if (c3853Lii != null) {
                return c3853Lii.m17822iILLL1();
            }
            return null;
        }
        if (lil.I1IILIIL()) {
            Lil lil2 = ((IL1Iii) this.f20945iILLL1).f32412l1;
            if (lil2 instanceof AbstractC3741ILl) {
                return (AbstractC3741ILl) lil2;
            }
            return null;
        }
        Lil lil3 = this.f20945iILLL1;
        if (lil3 instanceof AbstractC3741ILl) {
            return (AbstractC3741ILl) lil3;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String m17823il(LllL lllL) {
        if (lllL == null) {
            return llI.f2057;
        }
        int iMo17205llL1ii = lllL.mo17205llL1ii();
        if (iMo17205llL1ii == 5) {
            return m17823il(((I11L) lllL).I1IILIIL());
        }
        if (iMo17205llL1ii == 39) {
            return ((LIIlL) lllL).ill1LI1l().toString();
        }
        if (iMo17205llL1ii == 43) {
            I11IIi i11IIiIll1LI1l = ((iIli1) lllL).ill1LI1l();
            return i11IIiIll1LI1l.m17200iiIIi11() ? ((C3842L) i11IIiIll1LI1l).I1().I1() : ((iL11ll) i11IIiIll1LI1l).I1();
        }
        if (iMo17205llL1ii == 88) {
            return ((lI11lLL) lllL).ill1LI1l().I1();
        }
        if (iMo17205llL1ii != 74) {
            return iMo17205llL1ii != 75 ? llI.f2057 : ((i1lL1l) lllL).ill1LI1l().I1();
        }
        StringBuffer stringBuffer = new StringBuffer(m17823il(((C3854l1L) lllL).L1iI1()));
        LiL1[] liL1ArrM17821L11I = m17821L11I();
        int length = liL1ArrM17821L11I.length;
        if (length != 0) {
            stringBuffer.append(Typography.less);
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
                stringBuffer.append(liL1ArrM17821L11I[i].getName());
            }
            stringBuffer.append(Typography.greater);
        }
        return String.valueOf(stringBuffer);
    }

    public C3853Lii(C38551 c38551, Lil lil) {
        this.f34474I1I = c38551;
        this.f20944IL = lil.mo14733L11();
        this.f20945iILLL1 = lil;
    }
}
