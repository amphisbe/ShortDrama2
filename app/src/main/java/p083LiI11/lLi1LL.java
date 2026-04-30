package p083LiI11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.IL1Iii;
import org.greenrobot.greendao.iILLL1;
import p181ll1iI.IL;

/* JADX INFO: renamed from: L丨丨iI11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static boolean f23534ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean f2436Ll1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f23535I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f23536IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public StringBuilder f23537ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f23538Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f2437IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Integer f2438IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f2439L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Integer f2440iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f2441lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f2442il;

    public lLi1LL(IL1Iii iL1Iii) {
        this(iL1Iii, "T");
    }

    public final void ILL(String str, iILLL1... iilll1Arr) {
        String str2;
        for (iILLL1 iilll1 : iilll1Arr) {
            m2877iILLL1();
            IL1Iii(this.f23537ILil, iilll1);
            if (String.class.equals(iilll1.f32836ILil) && (str2 = this.f2442il) != null) {
                this.f23537ILil.append(str2);
            }
            this.f23537ILil.append(str);
        }
    }

    public lLi1LL(IL1Iii iL1Iii, String str) {
        this.f23538Ilil = iL1Iii;
        this.f2441lLi1LL = str;
        this.f23535I1I = new ArrayList();
        this.f2437IL = new ArrayList();
        this.f23536IL1Iii = new iILLL1(iL1Iii, str);
        this.f2442il = " COLLATE NOCASE";
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static lLi1LL m2872L11I(IL1Iii iL1Iii) {
        return new lLi1LL(iL1Iii);
    }

    public StringBuilder IL1Iii(StringBuilder sb, iILLL1 iilll1) {
        this.f23536IL1Iii.m2871IL(iilll1);
        sb.append(this.f2441lLi1LL);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append('\'');
        sb.append(iilll1.f32837Ilil);
        sb.append('\'');
        return sb;
    }

    public final void ILil(StringBuilder sb, String str) {
        this.f23535I1I.clear();
        Iterator it = this.f2437IL.iterator();
        if (it.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
            sb.append(" JOIN ");
            sb.append('\"');
            throw null;
        }
        if (!this.f23536IL1Iii.Ilil()) {
            sb.append(" WHERE ");
            this.f23536IL1Iii.ILil(sb, str, this.f23535I1I);
        }
        Iterator it2 = this.f2437IL.iterator();
        if (it2.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it2.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lLi1LL m2873ILl(IiL iiL, IiL... iiLArr) {
        this.f23536IL1Iii.IL1Iii(iiL, iiLArr);
        return this;
    }

    public final int Ilil(StringBuilder sb) {
        if (this.f2438IiL == null) {
            return -1;
        }
        if (this.f2440iILLL1 == null) {
            throw new IllegalStateException("Offset cannot be set without limit");
        }
        sb.append(" OFFSET ?");
        this.f23535I1I.add(this.f2438IiL);
        return this.f23535I1I.size() - 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m2874IL(StringBuilder sb) {
        if (this.f2440iILLL1 == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.f23535I1I.add(this.f2440iILLL1);
        return this.f23535I1I.size() - 1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final StringBuilder m2875IiL() {
        StringBuilder sb = new StringBuilder(IL.m13956Ll1(this.f23538Ilil.getTablename(), this.f2441lLi1LL, this.f23538Ilil.getAllColumns(), this.f2439L11I));
        ILil(sb, this.f2441lLi1LL);
        StringBuilder sb2 = this.f23537ILil;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f23537ILil);
        }
        return sb;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public lLi1LL m2876Ll1(iILLL1... iilll1Arr) {
        ILL(" DESC", iilll1Arr);
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2877iILLL1() {
        StringBuilder sb = this.f23537ILil;
        if (sb == null) {
            this.f23537ILil = new StringBuilder();
        } else if (sb.length() > 0) {
            this.f23537ILil.append(",");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2879lLi1LL(String str) {
        if (f23534ILL) {
            org.greenrobot.greendao.IL.IL1Iii("Built SQL for query: " + str);
        }
        if (f2436Ll1) {
            org.greenrobot.greendao.IL.IL1Iii("Values for query: " + this.f23535I1I);
        }
    }

    public IL I1I() {
        StringBuilder sbM2875IiL = m2875IiL();
        int iM2874IL = m2874IL(sbM2875IiL);
        int iIlil = Ilil(sbM2875IiL);
        String string = sbM2875IiL.toString();
        m2879lLi1LL(string);
        return IL.I1I(this.f23538Ilil, string, this.f23535I1I.toArray(), iM2874IL, iIlil);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Object m2878lIiI() {
        return I1I().m2869lLi1LL();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m2880il() {
        return I1I().Ilil();
    }
}
