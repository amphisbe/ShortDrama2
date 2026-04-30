package p083LiI11;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.iILLL1;
import p181ll1iI.IL;

/* JADX INFO: renamed from: L丨丨iI11.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface IiL {

    /* JADX INFO: renamed from: L丨丨iI11.I丨iL$IL1Iii */
    public static abstract class IL1Iii implements IiL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f23529ILil;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f23528IL1Iii = true;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Object[] f23527I1I = null;

        @Override // p083LiI11.IiL
        public void ILil(List list) {
            if (this.f23528IL1Iii) {
                list.add(this.f23529ILil);
                return;
            }
            Object[] objArr = this.f23527I1I;
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        public IL1Iii(Object obj) {
            this.f23529ILil = obj;
        }
    }

    /* JADX INFO: renamed from: L丨丨iI11.I丨iL$ILil */
    public static class ILil extends IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final String f23530Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final iILLL1 f2435IL;

        public static Object I1I(iILLL1 iilll1, Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
            Class cls = iilll1.f32836ILil;
            if (cls == Date.class) {
                if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                }
                if (obj instanceof Long) {
                    return obj;
                }
                throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof Number) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                    }
                } else if (obj instanceof String) {
                    String str = (String) obj;
                    if ("TRUE".equalsIgnoreCase(str)) {
                        return 1;
                    }
                    if ("FALSE".equalsIgnoreCase(str)) {
                        return 0;
                    }
                    throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                }
            }
            return obj;
        }

        @Override // p083LiI11.IiL
        public void IL1Iii(StringBuilder sb, String str) {
            IL.m13955IiL(sb, str, this.f2435IL).append(this.f23530Ilil);
        }

        public ILil(iILLL1 iilll1, String str, Object obj) {
            super(I1I(iilll1, obj));
            this.f2435IL = iilll1;
            this.f23530Ilil = str;
        }
    }

    void IL1Iii(StringBuilder sb, String str);

    void ILil(List<Object> list);
}
