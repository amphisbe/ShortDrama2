package p181ll1iI;

import java.lang.reflect.Field;
import java.util.ArrayList;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.iILLL1;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import p287I1.I1I;
import p287I1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii implements Cloneable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final lLi1LL f17756I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String[] f17757IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public p287I1.IL1Iii f17758ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final iILLL1[] f17759L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final iILLL1 f31927LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String[] f17760LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final boolean f17761iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final p276LL1i1.IL1Iii f17762ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String[] f17763lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f17764;

    public IL1Iii(p276LL1i1.IL1Iii iL1Iii, Class cls) {
        this.f17762ill = iL1Iii;
        try {
            this.f17764 = (String) cls.getField("TABLENAME").get(null);
            iILLL1[] iilll1ArrIlil = Ilil(cls);
            this.f17759L11 = iilll1ArrIlil;
            this.f17760LlIl = new String[iilll1ArrIlil.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            iILLL1 iilll1 = null;
            for (int i = 0; i < iilll1ArrIlil.length; i++) {
                iILLL1 iilll12 = iilll1ArrIlil[i];
                String str = iilll12.f32837Ilil;
                this.f17760LlIl[i] = str;
                if (iilll12.f18895IL) {
                    arrayList.add(str);
                    iilll1 = iilll12;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f17763lliiI1 = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.f17757IIiI = strArr;
            iILLL1 iilll13 = strArr.length == 1 ? iilll1 : null;
            this.f31927LLL = iilll13;
            this.f17756I1L11L = new lLi1LL(iL1Iii, this.f17764, this.f17760LlIl, strArr);
            if (iilll13 == null) {
                this.f17761iI1iI = false;
            } else {
                Class cls2 = iilll13.f32836ILil;
                this.f17761iI1iI = cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class);
            }
        } catch (Exception e) {
            throw new DaoException("Could not init DAOConfig", e);
        }
    }

    public static iILLL1[] Ilil(Class cls) throws IllegalAccessException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList<iILLL1> arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof iILLL1) {
                    arrayList.add((iILLL1) obj);
                }
            }
        }
        iILLL1[] iilll1Arr = new iILLL1[arrayList.size()];
        for (iILLL1 iilll1 : arrayList) {
            int i = iilll1.f32835IL1Iii;
            if (iilll1Arr[i] != null) {
                throw new DaoException("Duplicate property ordinals");
            }
            iilll1Arr[i] = iilll1;
        }
        return iilll1Arr;
    }

    public p287I1.IL1Iii I1I() {
        return this.f17758ILLIi;
    }

    public void IL1Iii() {
        p287I1.IL1Iii iL1Iii = this.f17758ILLIi;
        if (iL1Iii != null) {
            iL1Iii.clear();
        }
    }

    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public IL1Iii clone() {
        return new IL1Iii(this);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m13953IL(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.f17758ILLIi = null;
            return;
        }
        if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        }
        if (this.f17761iI1iI) {
            this.f17758ILLIi = new ILil();
        } else {
            this.f17758ILLIi = new I1I();
        }
    }

    public IL1Iii(IL1Iii iL1Iii) {
        this.f17762ill = iL1Iii.f17762ill;
        this.f17764 = iL1Iii.f17764;
        this.f17759L11 = iL1Iii.f17759L11;
        this.f17760LlIl = iL1Iii.f17760LlIl;
        this.f17757IIiI = iL1Iii.f17757IIiI;
        this.f17763lliiI1 = iL1Iii.f17763lliiI1;
        this.f31927LLL = iL1Iii.f31927LLL;
        this.f17756I1L11L = iL1Iii.f17756I1L11L;
        this.f17761iI1iI = iL1Iii.f17761iI1iI;
    }
}
