package p277LLl;

import androidx.webkit.ProxyConfig;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;
import org.greenrobot.osgi.framework.InvalidSyntaxException;
import org.greenrobot.osgi.framework.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL1Iii implements org.greenrobot.osgi.framework.IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public transient String f34052IL1Iii;

    public static class I1I extends lLi1LL {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String f20403IL;

        /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$I1I$IL1Iii, reason: collision with other inner class name */
        public class C1146IL1Iii implements PrivilegedAction {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ AccessibleObject f34053IL1Iii;

            public C1146IL1Iii(AccessibleObject accessibleObject) {
                this.f34053IL1Iii = accessibleObject;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Void run() {
                this.f34053IL1Iii.setAccessible(true);
                return null;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean mo17128L11I(char c) {
            try {
                return mo17133l(Character.compare(c, this.f20403IL.charAt(0)));
            } catch (IndexOutOfBoundsException unused) {
                return false;
            }
        }

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public Object m17129LlLLL(Class cls) {
            try {
                Method method = cls.getMethod("valueOf", String.class);
                if (Modifier.isStatic(method.getModifiers()) && cls.isAssignableFrom(method.getReturnType())) {
                    m171241(method);
                    try {
                        return method.invoke(null, this.f20403IL.trim());
                    } catch (Error e) {
                        throw e;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Constructor constructor = cls.getConstructor(String.class);
                m171241(constructor);
                try {
                    return constructor.newInstance(this.f20403IL.trim());
                } catch (Error e2) {
                    throw e2;
                } catch (Throwable unused3) {
                    return null;
                }
            } catch (NoSuchMethodException unused4) {
                return null;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "EQUAL";
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean I11li1(lIiI liii) {
            try {
                return mo17133l(liii.compareTo(lIiI.Ilil(this.f20403IL)));
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public boolean mo17125ILl(int i) {
            try {
                return mo17133l(Integer.compare(i, Integer.parseInt(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append('=');
            StringBuilder sbM17136lL = lLi1LL.m17136lL(sb, this.f20403IL);
            sbM17136lL.append(')');
            return sbM17136lL;
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public boolean mo17126IiL(byte b) {
            try {
                return mo17133l(Byte.compare(b, Byte.parseByte(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean Lil(long j) {
            try {
                return mo17133l(Long.compare(j, Long.parseLong(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public boolean mo17127Ll1(double d) {
            try {
                return mo17133l(Double.compare(d, Double.parseDouble(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean iIi1(String str) {
            String str2 = this.f20403IL;
            return mo17133l(str == str2 ? 0 : str.compareTo(str2));
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean mo17130iILLL1(boolean z) {
            return mo17133l(Boolean.compare(z, Boolean.parseBoolean(this.f20403IL.trim())));
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public boolean mo17131lIiI(float f) {
            try {
                return mo17133l(Float.compare(f, Float.parseFloat(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public boolean mo17132lIlii(short s) {
            try {
                return mo17133l(Short.compare(s, Short.parseShort(this.f20403IL.trim())));
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public String llliI() {
            return this.f20403IL;
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public boolean mo17133l(int i) {
            return i == 0;
        }

        public I1I(String str, String str2, boolean z) {
            super(str, z);
            this.f20403IL = str2;
        }

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public static void m171241(AccessibleObject accessibleObject) {
            if (!accessibleObject.isAccessible()) {
                AccessController.doPrivileged(new C1146IL1Iii(accessibleObject));
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean ILL(Comparable comparable) {
            Object objM17129LlLLL = m17129LlLLL(comparable.getClass());
            if (objM17129LlLLL == null) {
                return false;
            }
            try {
                return mo17133l(comparable.compareTo(objM17129LlLLL));
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean iIlLiL(Object obj) {
            Object objM17129LlLLL = m17129LlLLL(obj.getClass());
            if (objM17129LlLLL == null) {
                return false;
            }
            try {
                return obj.equals(objM17129LlLLL);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C1147IL1Iii extends IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IL1Iii[] f34054ILil;

        @Override // p277LLl.IL1Iii
        public boolean ILil(Map map) {
            for (IL1Iii iL1Iii : this.f34054ILil) {
                if (!iL1Iii.ILil(map)) {
                    return false;
                }
            }
            return true;
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(Typography.amp);
            for (IL1Iii iL1Iii : this.f34054ILil) {
                iL1Iii.Ilil(sb);
            }
            sb.append(')');
            return sb;
        }

        public C1147IL1Iii(IL1Iii[] iL1IiiArr) {
            this.f34054ILil = iL1IiiArr;
        }
    }

    public static final class ILL extends lLi1LL {
        @Override // p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "PRESENT";
        }

        @Override // p277LLl.IL1Iii.lLi1LL, p277LLl.IL1Iii
        public boolean ILil(Map map) {
            if (this.f34059ILil) {
                Ii1LlI.IL1Iii.IL1Iii("PRESENT(" + this.f34058I1I + ")");
            }
            return map.get(this.f34058I1I) != null;
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append('=');
            sb.append('*');
            sb.append(')');
            return sb;
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public String llliI() {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }

        public ILL(String str, boolean z) {
            super(str, z);
        }
    }

    public static final class ILil extends I1I {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final String f34055Ilil;

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public boolean mo17128L11I(char c) {
            try {
                char cCharAt = this.f34055Ilil.charAt(0);
                return c == cCharAt || Character.toUpperCase(c) == Character.toUpperCase(cCharAt) || Character.toLowerCase(c) == Character.toLowerCase(cCharAt);
            } catch (IndexOutOfBoundsException unused) {
                return false;
            }
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "APPROX";
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append('~');
            sb.append('=');
            StringBuilder sbM17136lL = lLi1LL.m17136lL(sb, this.f34055Ilil);
            sbM17136lL.append(')');
            return sbM17136lL;
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        public String llliI() {
            return this.f34055Ilil;
        }

        public ILil(String str, String str2, boolean z) {
            super(str, str2, z);
            this.f34055Ilil = m17134lIII(str2);
        }

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public static String m17134lIII(String str) {
            char[] charArray = str.toCharArray();
            boolean z = false;
            int i = 0;
            for (char c : charArray) {
                if (Character.isWhitespace(c)) {
                    z = true;
                } else {
                    charArray[i] = c;
                    i++;
                }
            }
            if (z) {
                return new String(charArray, 0, i);
            }
            return str;
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        public boolean iIi1(String str) {
            return m17134lIII(str).equalsIgnoreCase(this.f34055Ilil);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL extends I1I {
        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "GREATER";
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append(Typography.greater);
            sb.append('=');
            StringBuilder sbM17136lL = lLi1LL.m17136lL(sb, this.f20403IL);
            sbM17136lL.append(')');
            return sbM17136lL;
        }

        @Override // 丨丨LLl.IL1Iii.I1I
        /* JADX INFO: renamed from: 丨l丨 */
        public boolean mo17133l(int i) {
            return i >= 0;
        }

        public IL(String str, String str2, boolean z) {
            super(str, str2, z);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL extends IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IL1Iii f34056ILil;

        @Override // p277LLl.IL1Iii
        public boolean ILil(Map map) {
            return !this.f34056ILil.ILil(map);
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append('!');
            this.f34056ILil.Ilil(sb);
            sb.append(')');
            return sb;
        }

        public IiL(IL1Iii iL1Iii) {
            this.f34056ILil = iL1Iii;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$Ll丨1, reason: invalid class name */
    public static final class Ll1 extends lLi1LL {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String[] f20404IL;

        @Override // p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "SUBSTRING";
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append('=');
            StringBuilder sbM17135l = m17135l(sb);
            sbM17135l.append(')');
            return sbM17135l;
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public boolean iIi1(String str) {
            int length = this.f20404IL.length;
            int i = 0;
            int length2 = 0;
            while (i < length) {
                String[] strArr = this.f20404IL;
                String str2 = strArr[i];
                int i2 = i + 1;
                if (i2 >= length) {
                    if (str2 == null) {
                        return true;
                    }
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii("regionMatches(" + length2 + "," + str2 + ")");
                    }
                    return str.endsWith(str2);
                }
                if (str2 == null) {
                    String str3 = strArr[i2];
                    if (str3 != null) {
                        if (this.f34059ILil) {
                            Ii1LlI.IL1Iii.IL1Iii("indexOf(\"" + str3 + "\"," + length2 + ")");
                        }
                        int iIndexOf = str.indexOf(str3, length2);
                        if (iIndexOf == -1) {
                            return false;
                        }
                        length2 = iIndexOf + str3.length();
                        if (i + 2 < length) {
                            i = i2;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int length3 = str2.length();
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii("regionMatches(" + length2 + ",\"" + str2 + "\")");
                    }
                    if (!str.regionMatches(length2, str2, 0, length3)) {
                        return false;
                    }
                    length2 += length3;
                }
                i++;
            }
            return true;
        }

        @Override // p277LLl.IL1Iii.lLi1LL
        public String llliI() {
            return m17135l(new StringBuilder()).toString();
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public final StringBuilder m17135l(StringBuilder sb) {
            for (String str : this.f20404IL) {
                if (str == null) {
                    sb.append('*');
                } else {
                    lLi1LL.m17136lL(sb, str);
                }
            }
            return sb;
        }

        public Ll1(String str, String[] strArr, boolean z) {
            super(str, z);
            this.f20404IL = strArr;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IL1Iii[] f34057ILil;

        @Override // p277LLl.IL1Iii
        public boolean ILil(Map map) {
            for (IL1Iii iL1Iii : this.f34057ILil) {
                if (iL1Iii.ILil(map)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append('|');
            for (IL1Iii iL1Iii : this.f34057ILil) {
                iL1Iii.Ilil(sb);
            }
            sb.append(')');
            return sb;
        }

        public L11I(IL1Iii[] iL1IiiArr) {
            this.f34057ILil = iL1IiiArr;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends I1I {
        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii.lLi1LL
        public String I11L() {
            return "LESS";
        }

        @Override // 丨丨LLl.IL1Iii.I1I, p277LLl.IL1Iii
        public StringBuilder Ilil(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f34058I1I);
            sb.append(Typography.less);
            sb.append('=');
            StringBuilder sbM17136lL = lLi1LL.m17136lL(sb, this.f20403IL);
            sbM17136lL.append(')');
            return sbM17136lL;
        }

        @Override // 丨丨LLl.IL1Iii.I1I
        /* JADX INFO: renamed from: 丨l丨 */
        public boolean mo17133l(int i) {
            return i <= 0;
        }

        public iILLL1(String str, String str2, boolean z) {
            super(str, str2, z);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL extends IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f34058I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f34059ILil;

        public abstract String I11L();

        public boolean I11li1(lIiI liii) {
            return false;
        }

        public boolean ILL(Comparable comparable) {
            return false;
        }

        /* JADX INFO: renamed from: IL丨丨l */
        public boolean mo17125ILl(int i) {
            return false;
        }

        /* JADX INFO: renamed from: I丨iL */
        public boolean mo17126IiL(byte b) {
            return false;
        }

        public boolean Lil(long j) {
            return false;
        }

        public final boolean LlLI1(Object[] objArr) {
            for (Object obj : objArr) {
                if (m17138lLi1LL(obj)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: Ll丨1 */
        public boolean mo17127Ll1(double d) {
            return false;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public boolean mo17128L11I(char c) {
            return false;
        }

        public boolean iIi1(String str) {
            return false;
        }

        public boolean iIlLiL(Object obj) {
            return false;
        }

        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo17130iILLL1(boolean z) {
            return false;
        }

        /* JADX INFO: renamed from: lIi丨I */
        public boolean mo17131lIiI(float f) {
            return false;
        }

        /* JADX INFO: renamed from: lI丨lii */
        public boolean mo17132lIlii(short s) {
            return false;
        }

        public abstract String llliI();

        @Override // p277LLl.IL1Iii
        public boolean ILil(Map map) {
            return m17138lLi1LL(map.get(this.f34058I1I));
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final boolean m17137llL1ii(Class cls, Object obj) {
            if (Integer.TYPE.isAssignableFrom(cls)) {
                for (int i : (int[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + i + "," + llliI() + ")");
                    }
                    if (mo17125ILl(i)) {
                        return true;
                    }
                }
                return false;
            }
            if (Long.TYPE.isAssignableFrom(cls)) {
                for (long j : (long[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + j + "," + llliI() + ")");
                    }
                    if (Lil(j)) {
                        return true;
                    }
                }
                return false;
            }
            if (Byte.TYPE.isAssignableFrom(cls)) {
                for (byte b : (byte[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + ((int) b) + "," + llliI() + ")");
                    }
                    if (mo17126IiL(b)) {
                        return true;
                    }
                }
                return false;
            }
            if (Short.TYPE.isAssignableFrom(cls)) {
                for (short s : (short[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + ((int) s) + "," + llliI() + ")");
                    }
                    if (mo17132lIlii(s)) {
                        return true;
                    }
                }
                return false;
            }
            if (Character.TYPE.isAssignableFrom(cls)) {
                for (char c : (char[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + c + "," + llliI() + ")");
                    }
                    if (mo17128L11I(c)) {
                        return true;
                    }
                }
                return false;
            }
            if (Float.TYPE.isAssignableFrom(cls)) {
                for (float f : (float[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + f + "," + llliI() + ")");
                    }
                    if (mo17131lIiI(f)) {
                        return true;
                    }
                }
                return false;
            }
            if (Double.TYPE.isAssignableFrom(cls)) {
                for (double d : (double[]) obj) {
                    if (this.f34059ILil) {
                        Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + d + "," + llliI() + ")");
                    }
                    if (mo17127Ll1(d)) {
                        return true;
                    }
                }
                return false;
            }
            if (!Boolean.TYPE.isAssignableFrom(cls)) {
                return false;
            }
            for (boolean z : (boolean[]) obj) {
                if (this.f34059ILil) {
                    Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + z + "," + llliI() + ")");
                }
                if (mo17130iILLL1(z)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final boolean m17138lLi1LL(Object obj) {
            if (this.f34059ILil) {
                if (obj == null) {
                    Ii1LlI.IL1Iii.IL1Iii("compare(" + obj + "," + llliI() + ")");
                } else if (!obj.getClass().isArray() && !(obj instanceof Collection)) {
                    Ii1LlI.IL1Iii.IL1Iii(String.valueOf(I11L()) + "(" + obj + "," + llliI() + ")");
                }
            }
            if (obj == null) {
                return false;
            }
            if (obj instanceof String) {
                return iIi1((String) obj);
            }
            if (obj instanceof lIiI) {
                return I11li1((lIiI) obj);
            }
            Class<?> cls = obj.getClass();
            if (!cls.isArray()) {
                return obj instanceof Collection ? m17139il((Collection) obj) : obj instanceof Integer ? mo17125ILl(((Integer) obj).intValue()) : obj instanceof Long ? Lil(((Long) obj).longValue()) : obj instanceof Byte ? mo17126IiL(((Byte) obj).byteValue()) : obj instanceof Short ? mo17132lIlii(((Short) obj).shortValue()) : obj instanceof Character ? mo17128L11I(((Character) obj).charValue()) : obj instanceof Float ? mo17131lIiI(((Float) obj).floatValue()) : obj instanceof Double ? mo17127Ll1(((Double) obj).doubleValue()) : obj instanceof Boolean ? mo17130iILLL1(((Boolean) obj).booleanValue()) : obj instanceof Comparable ? ILL((Comparable) obj) : iIlLiL(obj);
            }
            Class<?> componentType = cls.getComponentType();
            return componentType.isPrimitive() ? m17137llL1ii(componentType, obj) : LlLI1((Object[]) obj);
        }

        public lLi1LL(String str, boolean z) {
            this.f34058I1I = str;
            this.f34059ILil = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.StringBuilder m17136lL(java.lang.StringBuilder r4, java.lang.String r5) {
            /*
                int r0 = r5.length()
                r1 = 0
            L5:
                if (r1 < r0) goto L8
                return r4
            L8:
                char r2 = r5.charAt(r1)
                r3 = 92
                if (r2 == r3) goto L14
                switch(r2) {
                    case 40: goto L14;
                    case 41: goto L14;
                    case 42: goto L14;
                    default: goto L13;
                }
            L13:
                goto L17
            L14:
                r4.append(r3)
            L17:
                r4.append(r2)
                int r1 = r1 + 1
                goto L5
            */
            throw new UnsupportedOperationException("Method not decompiled: p277LLl.IL1Iii.lLi1LL.m17136lL(java.lang.StringBuilder, java.lang.String):java.lang.StringBuilder");
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final boolean m17139il(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (m17138lLi1LL(it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨丨LLl.IL1Iii$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C3820il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final char[] f34060I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f34061IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f34062ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f20405IL = 0;

        public final void ILL() {
            int length = this.f34060I1I.length;
            while (true) {
                int i = this.f20405IL;
                if (i >= length || !Character.isWhitespace(this.f34060I1I[i])) {
                    return;
                } else {
                    this.f20405IL++;
                }
            }
        }

        public final IL1Iii ILil() {
            int i = this.f20405IL;
            ILL();
            if (this.f34060I1I[this.f20405IL] != '(') {
                this.f20405IL = i - 1;
                return m17144lLi1LL();
            }
            ArrayList arrayList = new ArrayList(10);
            while (this.f34060I1I[this.f20405IL] == '(') {
                arrayList.add(m17140IL());
            }
            return new C1147IL1Iii((IL1Iii[]) arrayList.toArray(new IL1Iii[0]));
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final IL1Iii m17141IiL() {
            int i = this.f20405IL;
            ILL();
            if (this.f34060I1I[this.f20405IL] != '(') {
                this.f20405IL = i - 1;
                return m17144lLi1LL();
            }
            ArrayList arrayList = new ArrayList(10);
            while (this.f34060I1I[this.f20405IL] == '(') {
                arrayList.add(m17140IL());
            }
            return new L11I((IL1Iii[]) arrayList.toArray(new IL1Iii[0]));
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final String[] m17142L11I() throws InvalidSyntaxException {
            StringBuilder sb = new StringBuilder(this.f34060I1I.length - this.f20405IL);
            ArrayList arrayList = new ArrayList(10);
            while (true) {
                char[] cArr = this.f34060I1I;
                int i = this.f20405IL;
                char c = cArr[i];
                if (c != '\\') {
                    switch (c) {
                        case '(':
                            throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f33385ILL, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
                        case ')':
                            if (sb.length() > 0) {
                                arrayList.add(sb.toString());
                            }
                            return (String[]) arrayList.toArray(new String[0]);
                        case '*':
                            if (sb.length() > 0) {
                                arrayList.add(sb.toString());
                            }
                            sb.setLength(0);
                            arrayList.add(null);
                            this.f20405IL++;
                            continue;
                    }
                } else {
                    int i2 = i + 1;
                    this.f20405IL = i2;
                    c = cArr[i2];
                }
                sb.append(c);
                this.f20405IL++;
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final IL1Iii m17143iILLL1() {
            int i = this.f20405IL;
            ILL();
            if (this.f34060I1I[this.f20405IL] == '(') {
                return new IiL(m17140IL());
            }
            this.f20405IL = i - 1;
            return m17144lLi1LL();
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final String m17145il() throws InvalidSyntaxException {
            StringBuilder sb = new StringBuilder(this.f34060I1I.length - this.f20405IL);
            while (true) {
                char[] cArr = this.f34060I1I;
                int i = this.f20405IL;
                char c = cArr[i];
                if (c == '(') {
                    throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f33385ILL, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
                }
                if (c == ')') {
                    if (sb.length() != 0) {
                        return sb.toString();
                    }
                    throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19642Ll1, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
                }
                if (c == '\\') {
                    int i2 = i + 1;
                    this.f20405IL = i2;
                    c = cArr[i2];
                }
                sb.append(c);
                this.f20405IL++;
            }
        }

        public C3820il(String str, boolean z) {
            this.f34061IL1Iii = z;
            this.f34062ILil = str;
            this.f34060I1I = str.toCharArray();
        }

        public final String I1I() throws InvalidSyntaxException {
            ILL();
            int i = this.f20405IL;
            char c = this.f34060I1I[i];
            int i2 = i;
            while (c != '~' && c != '<' && c != '>' && c != '=' && c != '(' && c != ')') {
                this.f20405IL++;
                if (!Character.isWhitespace(c)) {
                    i2 = this.f20405IL;
                }
                c = this.f34060I1I[this.f20405IL];
            }
            int i3 = i2 - i;
            if (i3 != 0) {
                return new String(this.f34060I1I, i, i3);
            }
            throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19646il, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
        }

        public IL1Iii IL1Iii() throws InvalidSyntaxException {
            try {
                IL1Iii iL1IiiM17140IL = m17140IL();
                if (this.f20405IL == this.f34060I1I.length) {
                    return iL1IiiM17140IL;
                }
                throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19645lLi1LL, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new InvalidSyntaxException(p219L1lL.IL1Iii.f33386Ilil, this.f34062ILil, e);
            }
        }

        public final IL1Iii Ilil() {
            ILL();
            char[] cArr = this.f34060I1I;
            int i = this.f20405IL;
            char c = cArr[i];
            if (c != '!') {
                if (c != '&') {
                    if (c != '|') {
                        return m17144lLi1LL();
                    }
                    this.f20405IL = i + 1;
                    return m17141IiL();
                }
                this.f20405IL = i + 1;
                return ILil();
            }
            this.f20405IL = i + 1;
            return m17143iILLL1();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final IL1Iii m17140IL() throws InvalidSyntaxException {
            ILL();
            char[] cArr = this.f34060I1I;
            int i = this.f20405IL;
            if (cArr[i] == '(') {
                this.f20405IL = i + 1;
                IL1Iii iL1IiiIlil = Ilil();
                ILL();
                char[] cArr2 = this.f34060I1I;
                int i2 = this.f20405IL;
                if (cArr2[i2] == ')') {
                    this.f20405IL = i2 + 1;
                    ILL();
                    return iL1IiiIlil;
                }
                throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19641IiL, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
            }
            throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19644iILLL1, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final IL1Iii m17144lLi1LL() throws InvalidSyntaxException {
            String str;
            String strI1I = I1I();
            ILL();
            char[] cArr = this.f34060I1I;
            int i = this.f20405IL;
            char c = cArr[i];
            if (c != '~') {
                switch (c) {
                    case '<':
                        if (cArr[i + 1] == '=') {
                            this.f20405IL = i + 2;
                            return new iILLL1(strI1I, m17145il(), this.f34061IL1Iii);
                        }
                        break;
                    case '=':
                        if (cArr[i + 1] == '*') {
                            this.f20405IL = i + 2;
                            ILL();
                            if (this.f34060I1I[this.f20405IL] == ')') {
                                return new ILL(strI1I, this.f34061IL1Iii);
                            }
                            this.f20405IL = i;
                        }
                        this.f20405IL++;
                        String[] strArrM17142L11I = m17142L11I();
                        int length = strArrM17142L11I.length;
                        if (length == 0) {
                            return new I1I(strI1I, "", this.f34061IL1Iii);
                        }
                        if (length == 1 && (str = strArrM17142L11I[0]) != null) {
                            return new I1I(strI1I, str, this.f34061IL1Iii);
                        }
                        return new Ll1(strI1I, strArrM17142L11I, this.f34061IL1Iii);
                    case '>':
                        if (cArr[i + 1] == '=') {
                            this.f20405IL = i + 2;
                            return new IL(strI1I, m17145il(), this.f34061IL1Iii);
                        }
                        break;
                }
            } else if (cArr[i + 1] == '=') {
                this.f20405IL = i + 2;
                return new ILil(strI1I, m17145il(), this.f34061IL1Iii);
            }
            throw new InvalidSyntaxException(p240iIl.IL1Iii.IL1Iii(p219L1lL.IL1Iii.f19643L11I, this.f34062ILil.substring(this.f20405IL)), this.f34062ILil);
        }
    }

    public static IL1Iii I1I(String str) {
        return m17123IL(str, false);
    }

    public abstract boolean ILil(Map map);

    public abstract StringBuilder Ilil(StringBuilder sb);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m17123IL(String str, boolean z) {
        return new C3820il(str, z).IL1Iii();
    }

    @Override // org.greenrobot.osgi.framework.IiL
    public boolean IL1Iii(Map map) {
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return ILil(map);
    }

    @Override // org.greenrobot.osgi.framework.IiL
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof org.greenrobot.osgi.framework.IiL) {
            return toString().equals(obj.toString());
        }
        return false;
    }

    @Override // org.greenrobot.osgi.framework.IiL
    public String toString() {
        String str = this.f34052IL1Iii;
        if (str != null) {
            return str;
        }
        String string = Ilil(new StringBuilder()).toString();
        this.f34052IL1Iii = string;
        return string;
    }

    public int hashCode() {
        return toString().hashCode();
    }
}
