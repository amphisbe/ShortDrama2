package iiiL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import p2841.C3832ill;

/* JADX INFO: renamed from: iiiL.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1058 extends lI1I1 implements org.greenrobot.eclipse.jdt.core.llliI {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int f15660ILl = 3;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.core.llliI[] f15661lIiI = new org.greenrobot.eclipse.jdt.core.llliI[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.core.llliI[] f30286I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Map f30287ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.core.I11L f30288Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public C3832ill f15662IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L f15663IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f15664Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L f15665L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15666iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iI1Lll.ILL[] f15667lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llliI[] f15668il;

    /* JADX INFO: renamed from: iiiL.丨丨丨丨$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final org.greenrobot.eclipse.jdt.core.I11L f30289IL1Iii;

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                return C1058.Lil(this.f30289IL1Iii, ((IL1Iii) obj).f30289IL1Iii);
            }
            return false;
        }

        public int hashCode() {
            return this.f30289IL1Iii.hashCode();
        }

        public IL1Iii(org.greenrobot.eclipse.jdt.core.I11L i11l) {
            this.f30289IL1Iii = i11l;
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m10502L111(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        m10515LLlI1(i11l, 0);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llliI[] m10508lIII(org.greenrobot.eclipse.jdt.core.llliI[] llliiArr, int i) {
        org.greenrobot.eclipse.jdt.core.llliI[] llliiArr2 = new org.greenrobot.eclipse.jdt.core.llliI[llliiArr.length - 1];
        if (i > 0) {
            System.arraycopy(llliiArr, 0, llliiArr2, 0, i);
        }
        int length = (llliiArr.length - i) - 1;
        if (length > 0) {
            System.arraycopy(llliiArr, i + 1, llliiArr2, i, length);
        }
        return llliiArr2;
    }

    public String toString() {
        return m10514(0);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m10511il(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        ILL(i11l, 0);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.llliI[] m105161(org.greenrobot.eclipse.jdt.core.llliI[] llliiArr, org.greenrobot.eclipse.jdt.core.llliI lllii) {
        org.greenrobot.eclipse.jdt.core.llliI[] llliiArr2 = new org.greenrobot.eclipse.jdt.core.llliI[llliiArr.length + 1];
        System.arraycopy(llliiArr, 0, llliiArr2, 0, llliiArr.length);
        llliiArr2[llliiArr.length] = lllii;
        return llliiArr2;
    }

    public org.greenrobot.eclipse.jdt.core.I11L I11L() {
        return this.f15663IiL;
    }

    public Integer I11li1(IL1Iii iL1Iii) {
        int length = this.f30286I1I.length;
        int i = 0;
        if (length < f15660ILl) {
            while (i < length) {
                if (Lil(iL1Iii.f30289IL1Iii, this.f30286I1I[i].getElement())) {
                    return Integer.valueOf(i);
                }
                i++;
            }
            return null;
        }
        if (this.f30287ILL == null) {
            this.f30287ILL = new HashMap();
            while (i < length) {
                this.f30287ILL.put(new IL1Iii(this.f30286I1I[i].getElement()), Integer.valueOf(i));
                i++;
            }
        }
        return (Integer) this.f30287ILL.get(iL1Iii);
    }

    @Override // org.greenrobot.eclipse.jdt.core.llliI
    public org.greenrobot.eclipse.jdt.core.llliI[] IL1Iii() {
        return this.f30286I1I;
    }

    public void ILL(org.greenrobot.eclipse.jdt.core.I11L i11l, int i) {
        C1058 c1058 = new C1058(i11l);
        c1058.ILil();
        c1058.f30271ILil = i | c1058.f30271ILil;
        m10505LlLLL(i11l, c1058);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m10501IiL(C1058 c1058) {
        this.f30286I1I = m105161(this.f30286I1I, c1058);
        Map map = this.f30287ILL;
        if (map != null) {
            map.put(new IL1Iii(c1058.getElement()), Integer.valueOf(this.f30286I1I.length - 1));
        }
    }

    public void LL1IL(IL1Iii iL1Iii, int i) {
        org.greenrobot.eclipse.jdt.core.llliI[] llliiArrM10508lIII = m10508lIII(this.f30286I1I, i);
        this.f30286I1I = llliiArrM10508lIII;
        Map map = this.f30287ILL;
        if (map != null) {
            int length = llliiArrM10508lIII.length;
            if (length < f15660ILl) {
                this.f30287ILL = null;
                return;
            }
            map.remove(iL1Iii);
            while (i < length) {
                this.f30287ILL.put(new IL1Iii(this.f30286I1I[i].getElement()), Integer.valueOf(i));
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public C1058 m10503Ll1(org.greenrobot.eclipse.jdt.core.I11L i11l, int i) {
        C1058 c1058 = new C1058(i11l);
        c1058.I1I(i);
        m10505LlLLL(i11l, c1058);
        return c1058;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m10504L11I(iI1Lll.ILL ill) {
        int i = this.f30270IL1Iii;
        if (i == 1 || i == 2) {
            return;
        }
        if (i != 4) {
            this.f30270IL1Iii = 4;
            this.f30271ILil |= 1;
        } else {
            this.f30271ILil |= 1;
        }
        iI1Lll.ILL[] illArr = this.f15667lLi1LL;
        if (illArr == null) {
            iI1Lll.ILL[] illArr2 = new iI1Lll.ILL[5];
            this.f15667lLi1LL = illArr2;
            int i2 = this.f15666iILLL1;
            this.f15666iILLL1 = i2 + 1;
            illArr2[i2] = ill;
            return;
        }
        int length = illArr.length;
        int i3 = this.f15666iILLL1;
        if (length == i3) {
            iI1Lll.ILL[] illArr3 = new iI1Lll.ILL[i3 * 2];
            this.f15667lLi1LL = illArr3;
            System.arraycopy(illArr, 0, illArr3, 0, i3);
        }
        iI1Lll.ILL[] illArr4 = this.f15667lLi1LL;
        int i4 = this.f15666iILLL1;
        this.f15666iILLL1 = i4 + 1;
        illArr4[i4] = ill;
    }

    @Override // org.greenrobot.eclipse.jdt.core.llliI
    public org.greenrobot.eclipse.jdt.core.I11L getElement() {
        return this.f30288Ilil;
    }

    public org.greenrobot.eclipse.jdt.core.llliI[] iIlLiL() {
        return this.f15668il;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10506iILLL1(C1058 c1058) {
        int i = this.f30270IL1Iii;
        if (i == 1 || i == 2) {
            return;
        }
        if (i != 4) {
            this.f30270IL1Iii = 4;
            this.f30271ILil |= 8;
        } else {
            this.f30271ILil |= 8;
        }
        if (this.f30288Ilil.mo103301iIl() >= 5) {
            m10509lIlii();
        }
        IL1Iii iL1Iii = new IL1Iii(c1058.getElement());
        Integer numI11li1 = I11li1(iL1Iii);
        if (numI11li1 == null) {
            m10501IiL(c1058);
            return;
        }
        C1058 c10582 = (C1058) this.f30286I1I[numI11li1.intValue()];
        int kind = c10582.getKind();
        if (kind == 1) {
            if (c1058.getKind() != 2) {
                return;
            }
            LL1IL(iL1Iii, numI11li1.intValue());
            return;
        }
        if (kind == 2) {
            if (c1058.getKind() != 1) {
                return;
            }
            c1058.f30270IL1Iii = 4;
            this.f30286I1I[numI11li1.intValue()] = c1058;
            return;
        }
        if (kind != 4) {
            int flags = c10582.getFlags();
            this.f30286I1I[numI11li1.intValue()] = c1058;
            c1058.f30271ILil = flags | c1058.f30271ILil;
            return;
        }
        int kind2 = c1058.getKind();
        if (kind2 == 1 || kind2 == 2) {
            this.f30286I1I[numI11li1.intValue()] = c1058;
            return;
        }
        if (kind2 != 4) {
            return;
        }
        for (org.greenrobot.eclipse.jdt.core.llliI lllii : c1058.IL1Iii()) {
            c10582.m10506iILLL1((C1058) lllii);
        }
        int i2 = c1058.f30271ILil;
        int i3 = c10582.f30271ILil;
        if ((i3 & 16384) != 0 && (i2 & 16384) == 0) {
            i2 &= -2;
        }
        c10582.f30271ILil = i2 | i3;
        iI1Lll.ILL[] illArrM10513l = c1058.m10513l();
        if (illArrM10513l != null) {
            c10582.f15667lLi1LL = illArrM10513l;
            c10582.f15666iILLL1 = c1058.f15666iILLL1;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m10507lIiI() {
        this.f30286I1I = f15661lIiI;
        this.f30287ILL = null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m10509lIlii() {
        I1I(16384);
    }

    public org.greenrobot.eclipse.jdt.core.I11L llliI() {
        return this.f15665L11I;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public C1058 m10510llL1ii(IL1Iii iL1Iii) {
        if (this.f30286I1I.length == 0) {
            return null;
        }
        Integer numI11li1 = I11li1(iL1Iii);
        if (numI11li1 != null) {
            return (C1058) this.f30286I1I[numI11li1.intValue()];
        }
        for (org.greenrobot.eclipse.jdt.core.llliI lllii : this.f30286I1I) {
            C1058 c1058M10510llL1ii = ((C1058) lllii).m10510llL1ii(iL1Iii);
            if (c1058M10510llL1ii != null) {
                return c1058M10510llL1ii;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public iI1Lll.ILL[] m10513l() {
        iI1Lll.ILL[] illArr = this.f15667lLi1LL;
        if (illArr == null) {
            return null;
        }
        int length = illArr.length;
        int i = this.f15666iILLL1;
        if (length != i) {
            iI1Lll.ILL[] illArr2 = new iI1Lll.ILL[i];
            this.f15667lLi1LL = illArr2;
            System.arraycopy(illArr, 0, illArr2, 0, i);
        }
        return this.f15667lLi1LL;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public String m10514(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append('\t');
        }
        stringBuffer.append(((org.greenrobot.eclipse.jdt.internal.core.LlLI1) getElement()).m15096LllI11());
        Ilil(stringBuffer);
        org.greenrobot.eclipse.jdt.core.llliI[] llliiArrIL1Iii = IL1Iii();
        if (llliiArrIL1Iii != null) {
            for (org.greenrobot.eclipse.jdt.core.llliI lllii : llliiArrIL1Iii) {
                stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuffer.append(((C1058) lllii).m10514(i + 1));
            }
        }
        if (this.f15666iILLL1 <= 0) {
            org.greenrobot.eclipse.jdt.core.llliI[] llliiArrIIlLiL = iIlLiL();
            if (llliiArrIIlLiL != null) {
                for (org.greenrobot.eclipse.jdt.core.llliI lllii2 : llliiArrIIlLiL) {
                    stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                    stringBuffer.append(((C1058) lllii2).m10514(i + 1));
                }
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
        for (int i3 = 0; i3 < i + 1; i3++) {
            stringBuffer.append('\t');
        }
        iI1Lll.ILL ill = this.f15667lLi1LL[0];
        throw null;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m10515LLlI1(org.greenrobot.eclipse.jdt.core.I11L i11l, int i) {
        m10505LlLLL(i11l, new C1058(i11l));
        C1058 c1058M10512lL = m10512lL(i11l);
        if (c1058M10512lL != null) {
            c1058M10512lL.m10483IL();
            c1058M10512lL.f30271ILil = i | c1058M10512lL.f30271ILil;
            c1058M10512lL.m10507lIiI();
        }
    }

    public C1058(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        org.greenrobot.eclipse.jdt.core.llliI[] llliiArr = f15661lIiI;
        this.f30286I1I = llliiArr;
        this.f15662IL = null;
        this.f15667lLi1LL = null;
        this.f15663IiL = null;
        this.f15665L11I = null;
        this.f15668il = llliiArr;
        this.f15664Ll1 = false;
        this.f30288Ilil = i11l;
    }

    public static boolean Lil(org.greenrobot.eclipse.jdt.core.I11L i11l, org.greenrobot.eclipse.jdt.core.I11L i11l2) {
        org.greenrobot.eclipse.jdt.core.I11L parent;
        if (i11l.equals(i11l2) && (parent = i11l.getParent()) != null && parent.equals(i11l2.getParent())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public C1058 m10500ILl(org.greenrobot.eclipse.jdt.core.I11L i11l, C1058 c1058) {
        ArrayList arrayListIIi1 = iIi1(i11l);
        if (arrayListIIi1 == null) {
            if (Lil(c1058.getElement(), getElement())) {
                this.f30270IL1Iii = c1058.f30270IL1Iii;
                this.f30271ILil = c1058.f30271ILil;
                this.f15665L11I = c1058.f15665L11I;
                this.f15663IiL = c1058.f15663IiL;
            }
            return c1058;
        }
        int size = arrayListIIi1.size();
        int i = 0;
        while (i < size) {
            C1058 c10582 = new C1058((org.greenrobot.eclipse.jdt.core.I11L) arrayListIIi1.get(i));
            c10582.m10506iILLL1(c1058);
            i++;
            c1058 = c10582;
        }
        return c1058;
    }

    public C1058 LlLI1(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        if (Lil(getElement(), i11l)) {
            return this;
        }
        return m10510llL1ii(new IL1Iii(i11l));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m10505LlLLL(org.greenrobot.eclipse.jdt.core.I11L i11l, C1058 c1058) {
        C1058 c1058M10500ILl = m10500ILl(i11l, c1058);
        if (!Lil(i11l, getElement())) {
            m10506iILLL1(c1058M10500ILl);
        }
    }

    public final ArrayList iIi1(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        org.greenrobot.eclipse.jdt.core.I11L parent = i11l.getParent();
        if (parent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (!parent.equals(this.f30288Ilil)) {
            arrayList.add(parent);
            parent = parent.getParent();
            if (parent == null) {
                return null;
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }

    @Override // iiiL.lI1I1
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo10484lLi1LL(StringBuffer stringBuffer, int i) {
        boolean zMo10484lLi1LL = super.mo10484lLi1LL(stringBuffer, i);
        if ((i & 8) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("CHILDREN");
            zMo10484lLi1LL = true;
        }
        if ((i & 1) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("CONTENT");
            zMo10484lLi1LL = true;
        }
        if ((i & 16) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("MOVED_FROM(" + ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) I11L()).m15093LLil() + ")");
            zMo10484lLi1LL = true;
        }
        if ((i & 32) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("MOVED_TO(" + ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) llliI()).m15093LLil() + ")");
            zMo10484lLi1LL = true;
        }
        if ((i & 64) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("ADDED TO CLASSPATH");
            zMo10484lLi1LL = true;
        }
        if ((i & 128) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("REMOVED FROM CLASSPATH");
            zMo10484lLi1LL = true;
        }
        if ((i & 256) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("REORDERED");
            zMo10484lLi1LL = true;
        }
        if ((32768 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("ARCHIVE CONTENT CHANGED");
            zMo10484lLi1LL = true;
        }
        if ((i & 4096) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("SOURCE ATTACHED");
            zMo10484lLi1LL = true;
        }
        if ((i & 8192) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("SOURCE DETACHED");
            zMo10484lLi1LL = true;
        }
        if ((i & 16384) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("FINE GRAINED");
            zMo10484lLi1LL = true;
        }
        if ((65536 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("PRIMARY WORKING COPY");
            zMo10484lLi1LL = true;
        }
        if ((131072 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("RAW CLASSPATH CHANGED");
            zMo10484lLi1LL = true;
        }
        if ((2097152 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("RESOLVED CLASSPATH CHANGED");
            zMo10484lLi1LL = true;
        }
        if ((262144 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("PRIMARY RESOURCE");
            zMo10484lLi1LL = true;
        }
        if ((i & 512) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("OPENED");
            zMo10484lLi1LL = true;
        }
        if ((i & 1024) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("CLOSED");
            zMo10484lLi1LL = true;
        }
        if ((524288 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("AST AFFECTED");
            zMo10484lLi1LL = true;
        }
        if ((1048576 & i) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("CATEGORIES");
            zMo10484lLi1LL = true;
        }
        if ((i & 4194304) != 0) {
            if (zMo10484lLi1LL) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append("ANNOTATIONS");
            return true;
        }
        return zMo10484lLi1LL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public C1058 m10512lL(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        return LlLI1(i11l);
    }
}
