package iiiL;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.lIiI;
import org.greenrobot.eclipse.jdt.internal.core.l;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.li11;
import p172ll1lLI.L11I;

/* JADX INFO: renamed from: iiiL.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iI1iI extends li11 implements C1 {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String f30257ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public L1l[] f15619Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L[] f15620L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public InterfaceC1101 f15621il;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final L1l[] f15618lIiI = new L1l[0];

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final C1 f15617ILl = new iI1iI(0, 0, L11I.f17461IIiI);

    public iI1iI() {
        super(4, "org.greenrobot.eclipse.jdt.core", 0, "JavaModelStatus", null);
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];
        this.f15619Ll1 = f15618lIiI;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m10426ILl(iI1iI ii1ii, int i) {
        int i2 = i & 7;
        int i3 = i & (-8);
        int iM10429lIiI = ii1ii.m10429lIiI();
        if (i2 == 0 || (i2 & iM10429lIiI) != 0) {
            return i3 == 0 || (iM10429lIiI & i3) != 0;
        }
        return false;
    }

    @Override // p165lil.li11, p165lil.L1l
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int mo10427IL() {
        L1l[] l1lArr = this.f15619Ll1;
        if (l1lArr == f15618lIiI) {
            return super.mo10427IL();
        }
        int length = l1lArr.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            int iMo10427IL = this.f15619Ll1[i2].mo10427IL();
            if (iMo10427IL > i) {
                i = iMo10427IL;
            }
        }
        return i;
    }

    @Override // p165lil.li11, p165lil.L1l
    public L1l[] getChildren() {
        return this.f15619Ll1;
    }

    @Override // org.greenrobot.eclipse.jdt.core.C1
    public InterfaceC1101 getPath() {
        return this.f15621il;
    }

    @Override // p165lil.li11, p165lil.L1l
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo10430lLi1LL() {
        return this.f15619Ll1 != f15618lIiI;
    }

    @Override // p165lil.li11
    public String toString() {
        if (this == f15617ILl) {
            return "JavaModelStatus[OK]";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Java Model Status [");
        stringBuffer.append(getMessage());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // p165lil.li11, p165lil.L1l
    public boolean I1I() {
        if (getCode() == 0) {
            return true;
        }
        return false;
    }

    @Override // p165lil.li11, p165lil.L1l
    public boolean ILil(int i) {
        if (!mo10430lLi1LL()) {
            return m10426ILl(this, i);
        }
        int length = this.f15619Ll1.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m10426ILl((iI1iI) this.f15619Ll1[i2], i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p165lil.li11, p165lil.L1l
    public String getMessage() {
        lIiI liiiM14422IL;
        String string;
        Throwable thIL1Iii = IL1Iii();
        if (thIL1Iii == null) {
            String description = null;
            switch (getCode()) {
                case 962:
                    LlLLL llLLL = (LlLLL) this.f15620L11I[0];
                    try {
                        liiiM14422IL = I1L11L.m14422IL(this.f15621il, llLLL);
                        break;
                    } catch (JavaModelException unused) {
                        liiiM14422IL = null;
                    }
                    if (liiiM14422IL == null) {
                        org.greenrobot.eclipse.jdt.core.IL1Iii iL1IiiIlil = I1L11L.Ilil(this.f15621il.mo13227lIII(0));
                        if (iL1IiiIlil != null) {
                            description = iL1IiiIlil.IL1Iii(this.f15621il, llLLL);
                        }
                    } else {
                        description = liiiM14422IL.getDescription();
                    }
                    if (description == null) {
                        description = this.f15621il.l1Lll().toString();
                    }
                    return L11I.m13662L11I(L11I.f17464I, new String[]{description, llLLL.IL1Iii()});
                case 963:
                    LlLLL llLLL2 = (LlLLL) this.f15620L11I[0];
                    org.greenrobot.eclipse.jdt.core.IL1Iii iL1IiiIlil2 = I1L11L.Ilil(this.f15621il.mo13227lIII(0));
                    if (iL1IiiIlil2 != null) {
                        description = iL1IiiIlil2.IL1Iii(this.f15621il, llLLL2);
                    }
                    if (description == null) {
                        description = this.f15621il.l1Lll().toString();
                    }
                    return L11I.m13662L11I(L11I.f17482iiIIi11, new String[]{description, llLLL2.IL1Iii()});
                case 965:
                    return L11I.m13662L11I(L11I.f17481iILilI, new String[]{this.f15621il.l1Lll().toString(), ((LlLLL) this.f15620L11I[0]).IL1Iii()});
                case 966:
                    return L11I.f175091;
                case 967:
                    StringBuffer stringBuffer = new StringBuffer(L11I.f31650LlLI1);
                    for (int i = 0; i < this.f15620L11I.length; i++) {
                        if (i > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append(((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[i]).m15093LLil());
                    }
                    return stringBuffer.toString();
                case 968:
                    return L11I.f31638ILL;
                case 969:
                    return L11I.IL1Iii(L11I.f31639Ilil, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil());
                case 970:
                    return L11I.f17490lIiI;
                case 971:
                    return L11I.m13662L11I(L11I.f31653iIi1, new String[]{this.f30257ILL, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil()});
                case 972:
                    return L11I.IL1Iii(L11I.f17463ILl, getPath().toString());
                case 973:
                    return L11I.IL1Iii(L11I.f17506l, getPath().toString());
                case 974:
                    return L11I.f31649Lil;
                case 976:
                    org.greenrobot.eclipse.jdt.core.I11L i11l = this.f15620L11I[0];
                    String strIL1Iii = i11l.IL1Iii();
                    if ((i11l instanceof IIi) && strIL1Iii.equals("")) {
                        return L11I.f17476LlLLL;
                    }
                    return L11I.IL1Iii(L11I.f17496lliiI1, strIL1Iii);
                case 977:
                    org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = this.f15620L11I;
                    if (i11lArr != null && i11lArr.length > 0) {
                        org.greenrobot.eclipse.jdt.core.I11L i11l2 = i11lArr[0];
                        if ((i11l2 instanceof l) && ((l) i11l2).I1IILIIL()) {
                            return L11I.f17492lIlii;
                        }
                    }
                    String str = this.f30257ILL;
                    if (str != null) {
                        return str;
                    }
                    return L11I.IL1Iii(L11I.f17467L11, "");
                case 978:
                    return L11I.IL1Iii(L11I.f31661llI, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil());
                case 979:
                    String str2 = this.f30257ILL;
                    if (str2 != null) {
                        return str2;
                    }
                    String str3 = L11I.f17503iILLl;
                    if (getPath() == null) {
                        string = AbstractJsonLexerKt.NULL;
                    } else {
                        string = getPath().toString();
                    }
                    return L11I.m13662L11I(str3, new String[]{string});
                case 980:
                    return L11I.f17508LLlI1;
                case 981:
                    return L11I.f17460I1L11L;
                case 982:
                    return L11I.f17473Ll1;
                case 983:
                    return L11I.IL1Iii(L11I.f17488l1IIi1, this.f30257ILL);
                case 984:
                    return L11I.f17507;
                case 985:
                    return L11I.f17468L111;
                case 986:
                    return L11I.f31645LL1IL;
                case 987:
                    return L11I.f31646LLL;
                case 990:
                    return L11I.f31635I11li1;
                case 991:
                    return L11I.f17505lL;
                case 992:
                    return L11I.IL1Iii(L11I.f17491lIII, this.f30257ILL);
                case 993:
                    String str4 = this.f30257ILL;
                    if (str4 != null) {
                        return L11I.IL1Iii(L11I.f17510, str4);
                    }
                    return L11I.IL1Iii(L11I.f17510, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil());
                case 995:
                    return L11I.IL1Iii(L11I.f17470LIll, this.f30257ILL);
                case 996:
                    return L11I.IL1Iii(L11I.f17485ill, this.f30257ILL);
                case 997:
                    return L11I.IL1Iii(L11I.f17465IIi, this.f30257ILL);
                case 998:
                    return L11I.IL1Iii(L11I.f17474L1l, this.f30257ILL);
                case 999:
                    return L11I.IL1Iii(L11I.f17471LlIl, getPath().toString());
                case 1001:
                    return L11I.m13662L11I(L11I.f17497li11, new String[]{((LlLLL) this.f15620L11I[0]).IL1Iii(), this.f30257ILL});
                case 1002:
                    String strIL1Iii2 = ((LlLLL) this.f15620L11I[0]).IL1Iii();
                    InterfaceC1101 interfaceC1101Mo13232i11i = this.f15621il;
                    if (interfaceC1101Mo13232i11i.mo13227lIII(0).toString().equals(strIL1Iii2)) {
                        interfaceC1101Mo13232i11i = this.f15621il.mo13232i11i(1);
                    }
                    return L11I.m13662L11I(L11I.f17501i11i, new String[]{interfaceC1101Mo13232i11i.l1Lll().toString(), strIL1Iii2});
                case 1003:
                    String strIL1Iii3 = ((LlLLL) this.f15620L11I[0]).IL1Iii();
                    InterfaceC1101 interfaceC1101Mo13232i11i2 = this.f15621il;
                    if (interfaceC1101Mo13232i11i2.mo13227lIII(0).toString().equals(strIL1Iii3)) {
                        interfaceC1101Mo13232i11i2 = this.f15621il.mo13232i11i(1);
                    }
                    return L11I.m13662L11I(L11I.f31640L1iI1, new String[]{interfaceC1101Mo13232i11i2.l1Lll().toString(), strIL1Iii3});
                case 1006:
                    return L11I.IL1Iii(L11I.f17495lLi1LL, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil());
                case 1008:
                    org.greenrobot.eclipse.jdt.core.I11L[] i11lArr2 = this.f15620L11I;
                    if (i11lArr2 != null && i11lArr2.length == 1) {
                        if (this.f30257ILL != null) {
                            return L11I.m13661IiL(L11I.f31634I11L, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lArr2[0]).m15093LLil(), this.f30257ILL);
                        }
                        return L11I.m13661IiL(L11I.f31634I11L, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lArr2[0]).m15093LLil(), "");
                    }
                    String str5 = this.f30257ILL;
                    if (str5 != null) {
                        return L11I.m13661IiL(L11I.f31634I11L, str5, "");
                    }
                    break;
                case 1009:
                    return L11I.IL1Iii(L11I.f17477iI1iI, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15620L11I[0]).m15093LLil());
                case 1010:
                    return L11I.m13662L11I(L11I.f31657l1Lll, new String[]{this.f15621il.mo13227lIII(0).toString(), ((LlLLL) this.f15620L11I[0]).IL1Iii(), this.f30257ILL});
                case 1012:
                    org.greenrobot.eclipse.jdt.core.I11L[] i11lArr3 = this.f15620L11I;
                    if (i11lArr3 != null && i11lArr3.length == 1) {
                        if (this.f30257ILL != null) {
                            return L11I.m13661IiL(L11I.f31662llliI, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lArr3[0]).m15093LLil(), this.f30257ILL);
                        }
                        return L11I.m13661IiL(L11I.f31662llliI, ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lArr3[0]).m15093LLil(), "");
                    }
                    String str6 = this.f30257ILL;
                    if (str6 != null) {
                        return L11I.m13661IiL(L11I.f31662llliI, str6, "");
                    }
                    break;
                case 1015:
                    String strIL1Iii4 = ((LlLLL) this.f15620L11I[0]).IL1Iii();
                    InterfaceC1101 interfaceC1101Mo13232i11i3 = this.f15621il;
                    if (interfaceC1101Mo13232i11i3.mo13227lIII(0).toString().equals(strIL1Iii4)) {
                        interfaceC1101Mo13232i11i3 = this.f15621il.mo13232i11i(1);
                    }
                    return L11I.m13662L11I(L11I.f31636I1IILIIL, new String[]{interfaceC1101Mo13232i11i3.l1Lll().toString(), strIL1Iii4});
                case 1016:
                    String strIL1Iii5 = ((LlLLL) this.f15620L11I[0]).IL1Iii();
                    InterfaceC1101 interfaceC1101Mo13232i11i4 = this.f15621il;
                    if (interfaceC1101Mo13232i11i4.mo13227lIII(0).toString().equals(strIL1Iii5)) {
                        interfaceC1101Mo13232i11i4 = this.f15621il.mo13232i11i(1);
                    }
                    return L11I.m13662L11I(L11I.f31656ill1LI1l, new String[]{interfaceC1101Mo13232i11i4.l1Lll().toString(), strIL1Iii5});
            }
            String str7 = this.f30257ILL;
            if (str7 == null) {
                return "";
            }
            return str7;
        }
        String message = thIL1Iii.getMessage();
        if (message != null) {
            return message;
        }
        return thIL1Iii.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.core.C1
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo10428iILLL1() {
        int code = getCode();
        if (code != 969 && code != 1006) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m10429lIiI() {
        return (1 << ((getCode() % 100) / 33)) | (1 << ((getCode() / 100) + 3));
    }

    public iI1iI(int i) {
        super(4, "org.greenrobot.eclipse.jdt.core", i, "JavaModelStatus", null);
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
    }

    public iI1iI(int i, org.greenrobot.eclipse.jdt.core.I11L[] i11lArr) {
        super(4, "org.greenrobot.eclipse.jdt.core", i, "JavaModelStatus", null);
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = i11lArr;
        this.f15621il = null;
    }

    public iI1iI(int i, String str) {
        this(4, i, str);
    }

    public iI1iI(int i, int i2, String str) {
        super(i, "org.greenrobot.eclipse.jdt.core", i2, "JavaModelStatus", null);
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
        this.f15621il = null;
        this.f30257ILL = str;
    }

    public iI1iI(int i, Throwable th) {
        super(4, "org.greenrobot.eclipse.jdt.core", i, "JavaModelStatus", th);
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
    }

    public iI1iI(int i, org.greenrobot.eclipse.jdt.core.I11L i11l) {
        this(i, new org.greenrobot.eclipse.jdt.core.I11L[]{i11l});
    }

    public iI1iI(int i, org.greenrobot.eclipse.jdt.core.I11L i11l, InterfaceC1101 interfaceC1101) {
        this(i, new org.greenrobot.eclipse.jdt.core.I11L[]{i11l});
        this.f15621il = interfaceC1101;
    }

    public iI1iI(int i, int i2, org.greenrobot.eclipse.jdt.core.I11L i11l, InterfaceC1101 interfaceC1101, String str) {
        super(i, "org.greenrobot.eclipse.jdt.core", i2, "JavaModelStatus", null);
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[]{i11l};
        this.f15621il = interfaceC1101;
        this.f30257ILL = str;
    }

    public iI1iI(CoreException coreException) {
        super(4, "org.greenrobot.eclipse.jdt.core", 966, "JavaModelStatus", coreException);
        this.f15620L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];
        this.f15619Ll1 = f15618lIiI;
        this.f15620L11I = org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
    }
}
