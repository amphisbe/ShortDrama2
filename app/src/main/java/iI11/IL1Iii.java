package iI11;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eclipse.jface.text.BadLocationException;
import org.greenrobot.eclipse.jface.text.BadPositionCategoryException;
import p165lil.IIi;
import p165lil.ILLIi;
import p165lil.LlLLL;
import p165lil.l1IIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii implements ILL, Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IIi f29870I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public llL1ii f29871IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public InterfaceC3353ILl f29873ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IiL f15156ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IIi f29874Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IIi f15157IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List f15158IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Map f29875Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public L11I f29876LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List f15160L11I;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public String f29878iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Map f15161iILLL1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public long f15163lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public List f15164llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map f15165lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f15166il = 0;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f29872ILL = 0;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f15159Ll1 = true;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f15162lIiI = 0;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public long f29877iIi1 = -1;

    /* JADX INFO: renamed from: iI11.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1033IL1Iii implements l1IIi1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Exception f29879IL1Iii;

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
        }

        public C1033IL1Iii(Exception exc) {
            this.f29879IL1Iii = exc;
        }

        @Override // p165lil.l1IIi1
        public void run() throws Exception {
            throw this.f29879IL1Iii;
        }
    }

    @Override // iI11.Ll1
    public String Ilil() {
        String strMo10024IL;
        try {
            strMo10024IL = mo10024IL(0);
        } catch (BadLocationException unused) {
            strMo10024IL = null;
        }
        if (strMo10024IL != null) {
            return strMo10024IL;
        }
        String str = this.f29878iIlLiL;
        if (str != null) {
            return str;
        }
        String strLineSeparator = System.lineSeparator();
        String[] strArrMo10039lLi1LL = mo10039lLi1LL();
        LlLLL.Ilil(strArrMo10039lLi1LL.length > 0);
        int length = strArrMo10039lLi1LL.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (strArrMo10039lLi1LL[i].equals(strLineSeparator)) {
                strMo10024IL = strLineSeparator;
                break;
            }
            i++;
        }
        return strMo10024IL == null ? strArrMo10039lLi1LL[0] : strMo10024IL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m10038llL1ii(List list, int i) {
        return m10037lIlii(list, i, true);
    }

    public static void llI(Exception exc) {
        ILLIi.Ilil(new C1033IL1Iii(exc));
    }

    public final void I11L() {
        Iterator it;
        if (this.f29872ILL > 0) {
            return;
        }
        do {
            List list = this.f15160L11I;
            if (list == null) {
                return;
            }
            this.f15160L11I = null;
            it = list.iterator();
        } while (!it.hasNext());
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }

    @Override // iI11.ILL
    public void IL1Iii(int i, int i2, String str) throws BadLocationException {
        if (i2 == 0 && (str == null || str.isEmpty())) {
            m10029L1l(i, i2, str, ILL());
        } else {
            m10029L1l(i, i2, str, m10036lIII());
        }
    }

    @Override // iI11.Ll1
    public long ILL() {
        return this.f15163lIlii;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m10022ILl(String str) {
        if (str == null || iIi1(str)) {
            return;
        }
        this.f15165lLi1LL.put(str, new ArrayList());
        this.f15161iILLL1.put(str, new ArrayList());
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m10023IIi(llL1ii lll1ii) {
        this.f29871IL1Iii = lll1ii;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public llL1ii m10026L111() {
        LlLLL.I1I(this.f29871IL1Iii);
        return this.f29871IL1Iii;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m10027LIll(IiL iiL) {
        if (this.f29875Lil != null) {
            this.f29876LlLI1 = new L11I(this);
            Iterator it = this.f29875Lil.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(entry.getValue());
                throw null;
            }
        }
        if (this.f15165lLi1LL.isEmpty()) {
            return;
        }
        m10033ill(iiL);
    }

    public final int LL1IL(boolean z, iIlLiL iillil) {
        return (z || iillil.ILil() == 0) ? iillil.I1I() : (iillil.I1I() + iillil.ILil()) - 1;
    }

    public void Lil(Lil lil) {
        m10044(lil, this.f15158IiL.size());
    }

    public void LlLI1() {
        this.f15165lLi1LL = new HashMap();
        this.f15161iILLL1 = new HashMap();
        this.f15158IiL = new ArrayList();
        this.f29870I1I = new IIi(1);
        this.f15157IL = new IIi(1);
        this.f29874Ilil = new IIi(1);
        this.f15164llL1ii = new ArrayList();
        m10022ILl("__dflt_position_category");
        Lil(new lLi1LL("__dflt_position_category"));
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void mo10028Ll1(String str, iIlLiL iillil) throws BadPositionCategoryException {
        if (iillil == null) {
            return;
        }
        if (str == null) {
            throw new BadPositionCategoryException();
        }
        List list = (List) this.f15165lLi1LL.get(str);
        if (list == null) {
            throw new BadPositionCategoryException();
        }
        m10034l1IIi1(list, iillil, true);
        List list2 = (List) this.f15161iILLL1.get(str);
        if (list2 == null) {
            throw new BadPositionCategoryException();
        }
        m10034l1IIi1(list2, iillil, false);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m10029L1l(int i, int i2, String str, long j) throws BadLocationException {
        if (i < 0 || i2 < 0 || i + i2 > getLength()) {
            throw new BadLocationException();
        }
        IiL iiL = new IiL(this, i, i2, str);
        llliI(iiL);
        m10026L111().IL1Iii(i, i2, str);
        m10045LLlI1().IL1Iii(i, i2, str);
        this.f15163lIlii = j;
        this.f29877iIi1 = Math.max(j, this.f29877iIi1);
        iiL.f29895Ilil = this.f15163lIlii;
        m10043l(iiL);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m10031LlLLL() {
        List list = this.f15160L11I;
        if (list != null) {
            list.clear();
        }
    }

    public boolean iIi1(String str) {
        if (str != null) {
            return this.f15165lLi1LL.containsKey(str);
        }
        return false;
    }

    public void iIlLiL(IiL iiL) {
        L11I l11i = this.f29876LlLI1;
        boolean z = (l11i == null || l11i.ILil()) ? false : true;
        I11li1(iiL, z, z ? this.f29876LlLI1.IL1Iii() : null);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m10033ill(IiL iiL) {
        Iterator it = new ArrayList(this.f15158IiL).iterator();
        while (it.hasNext()) {
            ((Lil) it.next()).IL1Iii(iiL);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m10035lIiI(String str, iIlLiL iillil) throws BadPositionCategoryException, BadLocationException {
        int i;
        int i2 = iillil.f29901IL1Iii;
        if (i2 < 0 || (i = iillil.f29902ILil) < 0 || i2 + i > getLength()) {
            throw new BadLocationException();
        }
        if (str == null) {
            throw new BadPositionCategoryException();
        }
        List list = (List) this.f15165lLi1LL.get(str);
        if (list == null) {
            throw new BadPositionCategoryException();
        }
        list.add(m10038llL1ii(list, iillil.f29901IL1Iii), iillil);
        List list2 = (List) this.f15161iILLL1.get(str);
        if (list2 == null) {
            throw new BadPositionCategoryException();
        }
        list2.add(m10037lIlii(list2, (iillil.f29901IL1Iii + iillil.f29902ILil) - 1, false), iillil);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final long m10036lIII() {
        long j = this.f29877iIi1;
        if (j == Long.MAX_VALUE || j == -1) {
            this.f29877iIi1 = 0L;
        } else {
            this.f29877iIi1 = j + 1;
        }
        return this.f29877iIi1;
    }

    public void llliI(IiL iiL) {
        if (this.f15166il == 0) {
            m10031LlLLL();
        }
        Map map = this.f29875Lil;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                try {
                    throw null;
                } catch (Exception e) {
                    llI(e);
                }
            }
        }
        Iterator it2 = this.f15157IL.iterator();
        while (it2.hasNext()) {
            try {
                ((lIiI) it2.next()).ILil(iiL);
            } catch (Exception e2) {
                llI(e2);
            }
        }
        Iterator it3 = this.f29870I1I.iterator();
        while (it3.hasNext()) {
            try {
                ((lIiI) it3.next()).ILil(iiL);
            } catch (Exception e3) {
                llI(e3);
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m10040iILLl(InterfaceC3353ILl interfaceC3353ILl) {
        this.f29873ILil = interfaceC3353ILl;
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iIlLiL[] mo10041il(String str) throws BadPositionCategoryException {
        if (str == null) {
            throw new BadPositionCategoryException();
        }
        List list = (List) this.f15165lLi1LL.get(str);
        if (list == null) {
            throw new BadPositionCategoryException();
        }
        iIlLiL[] iillilArr = new iIlLiL[list.size()];
        list.toArray(iillilArr);
        return iillilArr;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m10042lL(IiL iiL) {
        L11I l11i = this.f29876LlLI1;
        this.f29876LlLI1 = null;
        if (l11i != null && !l11i.ILil()) {
            m100461(l11i);
        }
        Iterator it = this.f15157IL.iterator();
        while (it.hasNext()) {
            try {
                ((lIiI) it.next()).IL1Iii(iiL);
            } catch (Exception e) {
                llI(e);
            }
        }
        Iterator it2 = this.f29870I1I.iterator();
        while (it2.hasNext()) {
            try {
                ((lIiI) it2.next()).IL1Iii(iiL);
            } catch (Exception e2) {
                llI(e2);
            }
        }
        int i = this.f15166il + 1;
        this.f15166il = i;
        if (i == 1) {
            try {
                I11L();
            } finally {
                this.f15166il--;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m10044(Lil lil, int i) {
        for (int size = this.f15158IiL.size() - 1; size >= 0; size--) {
            if (this.f15158IiL.get(size) == lil) {
                return;
            }
        }
        if (i == this.f15158IiL.size()) {
            this.f15158IiL.add(lil);
        } else {
            this.f15158IiL.add(i, lil);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public InterfaceC3353ILl m10045LLlI1() {
        LlLLL.I1I(this.f29873ILil);
        return this.f29873ILil;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m100461(L11I l11i) {
        IIi iIi = this.f29874Ilil;
        if (iIi == null) {
            return;
        }
        Iterator it = iIi.iterator();
        while (it.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
            try {
                throw null;
            } catch (Exception e) {
                llI(e);
            }
        }
    }

    public IL1Iii() {
        this.f15163lIlii = -1L;
        this.f15163lIlii = m10036lIII();
    }

    public void I11li1(IiL iiL, boolean z, LlLI1 llLI1) {
        m10042lL(iiL);
    }

    @Override // iI11.ILL
    public int I1I(int i) {
        return m10045LLlI1().I1I(i);
    }

    @Override // iI11.ILL
    public String ILil(int i, int i2) throws BadLocationException {
        int length = getLength();
        if (i >= 0 && i2 >= 0 && i + i2 <= length) {
            return m10026L111().ILil(i, i2);
        }
        throw new BadLocationException();
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String mo10024IL(int i) {
        return m10045LLlI1().mo10000IL(i);
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo10025IiL(lIiI liii) {
        LlLLL.I1I(liii);
        this.f29870I1I.IL1Iii(liii);
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo10030L11I(lIiI liii) {
        LlLLL.I1I(liii);
        this.f29870I1I.ILil(liii);
    }

    @Override // iI11.ILL
    public String get() {
        return m10026L111().ILil(0, getLength());
    }

    @Override // iI11.ILL
    public int getLength() {
        return m10026L111().getLength();
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int mo10032iILLL1(int i) {
        return m10045LLlI1().mo10006L11I(i);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m10034l1IIi1(List list, iIlLiL iillil, boolean z) {
        int size = list.size();
        int i = iillil.f29901IL1Iii;
        if (!z) {
            i = (i + iillil.f29902ILil) - 1;
        }
        int iM10037lIlii = m10037lIlii(list, i, z);
        if (iM10037lIlii < size && list.get(iM10037lIlii) == iillil) {
            list.remove(iM10037lIlii);
            return;
        }
        int i2 = iM10037lIlii - 1;
        do {
            iM10037lIlii++;
            do {
                if (i2 < 0 && iM10037lIlii >= size) {
                    return;
                }
                if (i2 >= 0) {
                    if (iillil == list.get(i2)) {
                        list.remove(i2);
                        return;
                    }
                    i2--;
                }
            } while (iM10037lIlii >= size);
        } while (iillil != list.get(iM10037lIlii));
        list.remove(iM10037lIlii);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int m10037lIlii(List list, int i, boolean z) {
        boolean z2 = false;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 < size) {
            int i3 = (i2 + size) / 2;
            int iLL1IL = LL1IL(z, (iIlLiL) list.get(i3));
            if (i < iLL1IL) {
                if (i2 == i3) {
                    size = i2;
                } else {
                    size = i3 - 1;
                }
            } else if (i > iLL1IL) {
                if (size == i3) {
                    i2 = size;
                } else {
                    i2 = i3 + 1;
                }
            } else if (i == iLL1IL) {
                i2 = i3;
                size = i2;
            }
        }
        if (i <= LL1IL(z, (iIlLiL) list.get(i2))) {
            while (true) {
                int i4 = i2 - 1;
                if (i4 < 0 || i != LL1IL(z, (iIlLiL) list.get(i4))) {
                    break;
                }
                i2 = i4;
            }
        } else {
            i2++;
        }
        if (i2 >= 0 && i2 <= list.size()) {
            z2 = true;
        }
        LlLLL.Ilil(z2);
        return i2;
    }

    @Override // iI11.ILL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String[] mo10039lLi1LL() {
        return m10045LLlI1().mo10051lLi1LL();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m10043l(IiL iiL) {
        m10027LIll(iiL);
        if (this.f15162lIiI == 0) {
            iIlLiL(iiL);
        } else {
            this.f15156ILl = iiL;
        }
    }
}
