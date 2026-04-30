package LlILli11;

import LlIII.llI;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3739il;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;

/* JADX INFO: renamed from: LlILli11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lLi1LL {
    public static String I1I(Ll1 ll1) {
        StringBuffer stringBuffer = new StringBuffer();
        m2628IL(stringBuffer, ll1);
        return stringBuffer.toString();
    }

    public static String IL1Iii(L11I l11i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('@');
        stringBuffer.append(l11i.getTypeName());
        InterfaceC3739il[] interfaceC3739ilArrMo2555IiL = l11i.mo2555IiL();
        if (interfaceC3739ilArrMo2555IiL != null) {
            stringBuffer.append('(');
            stringBuffer.append("\n\t");
            int length = interfaceC3739ilArrMo2555IiL.length;
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    stringBuffer.append(",\n\t");
                }
                stringBuffer.append(interfaceC3739ilArrMo2555IiL[i]);
            }
            stringBuffer.append(')');
        }
        return stringBuffer.toString();
    }

    public static String ILil(org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1 llLI1) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(llLI1.getAnnotation());
        stringBuffer.append(' ');
        stringBuffer.append("target_type=");
        stringBuffer.append(llLI1.mo2625lIII());
        stringBuffer.append(", info=");
        stringBuffer.append(llLI1.mo26271());
        stringBuffer.append(", info2=");
        stringBuffer.append(llLI1.mo2624iILLL1());
        int[] iArrMo2626lIlii = llLI1.mo2626lIlii();
        if (iArrMo2626lIlii != null && iArrMo2626lIlii.length != 0) {
            stringBuffer.append(", location=[");
            int length = iArrMo2626lIlii.length;
            for (int i = 0; i < length; i += 2) {
                if (i > 0) {
                    stringBuffer.append(", ");
                }
                int i2 = iArrMo2626lIlii[i];
                if (i2 == 0) {
                    stringBuffer.append("ARRAY");
                } else if (i2 == 1) {
                    stringBuffer.append("INNER_TYPE");
                } else if (i2 == 2) {
                    stringBuffer.append("WILDCARD");
                } else if (i2 == 3) {
                    stringBuffer.append("TYPE_ARGUMENT(");
                    stringBuffer.append(iArrMo2626lIlii[i + 1]);
                    stringBuffer.append(')');
                }
            }
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m2628IL(StringBuffer stringBuffer, Ll1 ll1) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int length;
        int length2;
        int modifiers = ll1.getModifiers();
        char[] cArrMo2615IL = ll1.mo2615IL();
        if (cArrMo2615IL == null) {
            cArrMo2615IL = ll1.mo2622iILLl();
        }
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        if ((1048576 & modifiers) != 0) {
            str = "deprecated ";
        } else {
            str = llI.f2057;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str));
        if ((modifiers & 1) == 1) {
            str2 = "public ";
        } else {
            str2 = llI.f2057;
        }
        sb.append(str2);
        if ((modifiers & 2) == 2) {
            str3 = "private ";
        } else {
            str3 = llI.f2057;
        }
        sb.append(str3);
        if ((modifiers & 4) == 4) {
            str4 = "protected ";
        } else {
            str4 = llI.f2057;
        }
        sb.append(str4);
        if ((modifiers & 8) == 8) {
            str5 = "static ";
        } else {
            str5 = llI.f2057;
        }
        sb.append(str5);
        if ((modifiers & 16) == 16) {
            str6 = "final ";
        } else {
            str6 = llI.f2057;
        }
        sb.append(str6);
        if ((modifiers & 64) == 64) {
            str7 = "bridge ";
        } else {
            str7 = llI.f2057;
        }
        sb.append(str7);
        if ((modifiers & 128) == 128) {
            str8 = "varargs ";
        } else {
            str8 = llI.f2057;
        }
        sb.append(str8);
        stringBuffer.append(sb.toString());
        stringBuffer.append(ll1.getSelector());
        stringBuffer.append(cArrMo2615IL);
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
        Object defaultValue = ll1.getDefaultValue();
        if (defaultValue != null) {
            stringBuffer.append(" default ");
            if (defaultValue instanceof Object[]) {
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
                Object[] objArr = (Object[]) defaultValue;
                int length3 = objArr.length;
                for (int i = 0; i < length3; i++) {
                    if (i > 0) {
                        stringBuffer.append(", ");
                    }
                    stringBuffer.append(objArr[i]);
                }
                stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
            } else {
                stringBuffer.append(defaultValue);
            }
            stringBuffer.append('\n');
        }
        L11I[] annotations = ll1.getAnnotations();
        if (annotations == null) {
            length = 0;
        } else {
            length = annotations.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            stringBuffer.append(annotations[i2]);
            stringBuffer.append('\n');
        }
        int iII = ll1.iI();
        for (int i3 = 0; i3 < iII; i3++) {
            StringBuilder sb2 = new StringBuilder("param");
            sb2.append(i3 - 1);
            stringBuffer.append(sb2.toString());
            stringBuffer.append('\n');
            L11I[] l11iArrMo2603llL1ii = ll1.mo2603llL1ii(i3, new char[0]);
            if (l11iArrMo2603llL1ii == null) {
                length2 = 0;
            } else {
                length2 = l11iArrMo2603llL1ii.length;
            }
            for (int i4 = 0; i4 < length2; i4++) {
                stringBuffer.append(l11iArrMo2603llL1ii[i4]);
                stringBuffer.append('\n');
            }
        }
    }
}
