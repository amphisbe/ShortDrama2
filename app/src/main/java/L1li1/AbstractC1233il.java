package L1li1;

import L1li1.ILil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: L1li1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC1233il {
    public abstract Map I1I();

    /* JADX INFO: renamed from: IL丨丨l */
    public abstract String mo1650ILl();

    public abstract L11I Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract Integer mo1651IL();

    /* JADX INFO: renamed from: I丨iL */
    public abstract byte[] mo1652IiL();

    public abstract long Lil();

    /* JADX INFO: renamed from: Ll丨1 */
    public abstract Integer mo1653Ll1();

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract byte[] mo1654iILLL1();

    /* JADX INFO: renamed from: lIi丨I */
    public abstract String mo1655lIiI();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract long mo1656lLi1LL();

    /* JADX INFO: renamed from: L1li1.丨il$IL1Iii */
    public static abstract class IL1Iii {
        public abstract IL1Iii ILL(byte[] bArr);

        /* JADX INFO: renamed from: IL丨丨l */
        public abstract IL1Iii mo1657ILl(String str);

        public abstract Map Ilil();

        /* JADX INFO: renamed from: I丨L */
        public abstract AbstractC1233il mo1658IL();

        /* JADX INFO: renamed from: I丨iL */
        public abstract IL1Iii mo1659IiL(L11I l11i);

        public abstract IL1Iii Lil(long j);

        /* JADX INFO: renamed from: Ll丨1 */
        public abstract IL1Iii mo1660Ll1(Integer num);

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public abstract IL1Iii mo1661L11I(long j);

        /* JADX INFO: renamed from: iI丨LLL1 */
        public abstract IL1Iii mo1662iILLL1(Integer num);

        /* JADX INFO: renamed from: lIi丨I */
        public abstract IL1Iii mo1663lIiI(String str);

        /* JADX INFO: renamed from: l丨Li1LL */
        public abstract IL1Iii mo1664lLi1LL(Map map);

        /* JADX INFO: renamed from: 丨il */
        public abstract IL1Iii mo1665il(byte[] bArr);

        public final IL1Iii I1I(String str, String str2) {
            Ilil().put(str, str2);
            return this;
        }

        public final IL1Iii IL1Iii(String str, int i) {
            Ilil().put(str, String.valueOf(i));
            return this;
        }

        public final IL1Iii ILil(String str, long j) {
            Ilil().put(str, String.valueOf(j));
            return this;
        }
    }

    public static IL1Iii IL1Iii() {
        return new ILil.C0036ILil().mo1664lLi1LL(new HashMap());
    }

    public IL1Iii LlLI1() {
        return new ILil.C0036ILil().mo1657ILl(mo1650ILl()).mo1662iILLL1(mo1651IL()).mo1660Ll1(mo1653Ll1()).mo1663lIiI(mo1655lIiI()).mo1665il(mo1654iILLL1()).ILL(mo1652IiL()).mo1659IiL(Ilil()).mo1661L11I(mo1656lLi1LL()).Lil(Lil()).mo1664lLi1LL(new HashMap(I1I()));
    }

    public final Map ILL() {
        return Collections.unmodifiableMap(I1I());
    }

    public final String ILil(String str) {
        String str2 = (String) I1I().get(str);
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m1672L11I(String str) {
        String str2 = (String) I1I().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final long m1673il(String str) {
        String str2 = (String) I1I().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }
}
