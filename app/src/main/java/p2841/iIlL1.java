package p2841;

import Il1iLLi.ILil;
import Il1iLLi.LlLLL;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iIlL1 implements i11LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C38551 f34277I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public iILLL1 f34278IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Object f34279ILil = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final iIlL1[] f20672IL = new iIlL1[0];

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Object f34276Ilil = new Object();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Object[] f20673lLi1LL = new Object[0];

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object m17489IL(Object obj, C38551 c38551) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof p18811.iILLL1) {
            p18811.iILLL1 iilll1 = (p18811.iILLL1) obj;
            switch (iilll1.mo15564()) {
                case 2:
                    return Character.valueOf(iilll1.mo15560IL());
                case 3:
                    return Byte.valueOf(iilll1.ILil());
                case 4:
                    return Short.valueOf(iilll1.mo15561L111());
                case 5:
                    return Boolean.valueOf(iilll1.IL1Iii());
                case 6:
                default:
                    return iilll1.mo15565LLlI1();
                case 7:
                    return Long.valueOf(iilll1.LL1IL());
                case 8:
                    return new Double(iilll1.mo15563l());
                case 9:
                    return new Float(iilll1.mo155661());
                case 10:
                    return Integer.valueOf(iilll1.mo15562lIII());
            }
        }
        if (obj instanceof Lil) {
            return c38551.Ilil((Lil) obj);
        }
        if (obj instanceof ILil) {
            return c38551.IL1Iii((ILil) obj);
        }
        if (obj instanceof LlLLL) {
            return c38551.mo17468iILLL1((LlLLL) obj);
        }
        if (!(obj instanceof Object[])) {
            return null;
        }
        Object[] objArr = (Object[]) obj;
        int length = objArr.length;
        Object[] objArr2 = length == 0 ? f20673lLi1LL : new Object[length];
        for (int i = 0; i < length; i++) {
            objArr2[i] = m17489IL(objArr[i], c38551);
        }
        return objArr2;
    }

    public static void I1I(Object obj, StringBuffer stringBuffer) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof LiL1)) {
                stringBuffer.append(obj);
                return;
            } else {
                stringBuffer.append(((LiL1) obj).getName());
                stringBuffer.append(".class");
                return;
            }
        }
        Object[] objArr = (Object[]) obj;
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                stringBuffer.append(", ");
            }
            I1I(objArr[i], stringBuffer);
        }
        stringBuffer.append(AbstractJsonLexerKt.END_OBJ);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object m17490IiL() {
        if (this.f34279ILil == null) {
            m17491L11I();
        }
        Object obj = this.f34279ILil;
        if (obj == f34276Ilil) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m17491L11I() {
        Object objM17489IL = m17489IL(this.f34278IL1Iii.I1I(), this.f34277I1I);
        this.f34279ILil = objM17489IL;
        if (objM17489IL == null) {
            this.f34279ILil = f34276Ilil;
        }
        if (!m17492iILLL1().getReturnType().ILil() || this.f34279ILil.getClass().isArray()) {
            return;
        }
        this.f34279ILil = new Object[]{this.f34279ILil};
    }

    public String getName() {
        char[] cArrILil;
        iILLL1 iilll1 = this.f34278IL1Iii;
        if (iilll1 == null || (cArrILil = iilll1.ILil()) == null) {
            return null;
        }
        return new String(cArrILil);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iIl1il m17492iILLL1() {
        return this.f34277I1I.mo17462IL(this.f34278IL1Iii.IL1Iii());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getName());
        stringBuffer.append(" = ");
        I1I(m17490IiL(), stringBuffer);
        return stringBuffer.toString();
    }

    public iIlL1(iILLL1 iilll1, C38551 c38551) {
        this.f34278IL1Iii = iilll1;
        this.f34277I1I = c38551;
    }
}
