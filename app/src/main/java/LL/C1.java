package ll;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import p233L1.iILLL1;
import p2841.AbstractC3824IiL;
import p2841.IlLLl;

/* JADX INFO: renamed from: ll.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class C1 {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f17302IiL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f31457IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ILil f31458ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f31456I1I = null;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map f17305lLi1LL = null;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Set f17304iILLL1 = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f17303IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Map f31459Ilil = null;

    /* JADX INFO: renamed from: ll.丨丨丨1丨$I1I */
    public class I1I implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Iterator f17307L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Iterator f17308LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Iterator f17309ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Iterator f17310;

        public I1I() {
            this.f17309ill = C1.this.f31457IL1Iii.keySet().iterator();
            List list = C1.this.f17303IL;
            if (list != null) {
                this.f17310 = list.iterator();
            } else {
                this.f17310 = Collections.EMPTY_LIST.iterator();
            }
            Map map = C1.this.f31459Ilil;
            if (map != null) {
                this.f17307L11 = map.keySet().iterator();
            } else {
                this.f17307L11 = Collections.EMPTY_LIST.iterator();
            }
            Map map2 = C1.this.f17305lLi1LL;
            if (map2 != null) {
                this.f17308LlIl = map2.keySet().iterator();
            } else {
                this.f17308LlIl = Collections.EMPTY_LIST.iterator();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f17309ill.hasNext() || this.f17310.hasNext() || this.f17307L11.hasNext() || this.f17308LlIl.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f17309ill.hasNext()) {
                return this.f17309ill.next();
            }
            if (this.f17310.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f17310.next());
                throw null;
            }
            if (!this.f17307L11.hasNext()) {
                return this.f17308LlIl.next();
            }
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f17307L11.next());
            throw null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ll.丨丨丨1丨$IL1Iii */
    public static class IL1Iii implements Comparable {
    }

    /* JADX INFO: renamed from: ll.丨丨丨1丨$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final l f31460I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AbstractC3824IiL f31461IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IlLLl f31462ILil;

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f31461IL1Iii);
            stringBuffer.append(" - ");
            stringBuffer.append(this.f31462ILil.IL1Iii());
            stringBuffer.append(": ");
            stringBuffer.append(this.f31460I1I);
            stringBuffer.append('\n');
            return stringBuffer.toString();
        }

        public ILil(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl, l lVar) {
            this.f31461IL1Iii = abstractC3824IiL;
            this.f31462ILil = ilLLl;
            this.f31460I1I = lVar;
        }
    }

    public void I11li1() {
        if (this.f31459Ilil != null) {
            iIlLiL();
        }
    }

    public Iterator I1I() {
        return new I1I();
    }

    public final iILLL1 ILL(AbstractC3824IiL abstractC3824IiL) {
        Map map = this.f17305lLi1LL;
        if (map != null) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(map.get(abstractC3824IiL));
        }
        return null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m13392ILl(AbstractC3824IiL abstractC3824IiL) {
        Set set = this.f17304iILLL1;
        if (set != null) {
            return set.contains(abstractC3824IiL);
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m13393IL(AbstractC3824IiL abstractC3824IiL) {
        ArrayList arrayList = new ArrayList();
        List list = (List) this.f31457IL1Iii.get(abstractC3824IiL);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                ILil iLil = (ILil) list.get(i);
                if (iLil.f31460I1I.IL1Iii() != 0) {
                    arrayList.add(iLil.f31460I1I);
                }
            }
        }
        return arrayList;
    }

    public final boolean LlLI1(AbstractC3824IiL abstractC3824IiL) {
        return abstractC3824IiL.iIi1("rewrite_internal_placeholder") != null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m13395Ll1(AbstractC3824IiL abstractC3824IiL) {
        List list = (List) this.f31457IL1Iii.get(abstractC3824IiL);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (((ILil) list.get(i)).f31460I1I.IL1Iii() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii[] m13396L11I(AbstractC3824IiL abstractC3824IiL) {
        List list = this.f17303IL;
        if (list == null) {
            return null;
        }
        return m13398lIiI(list, abstractC3824IiL);
    }

    public final void iIi1() {
        if (this.f17303IL.size() <= 0) {
            return;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f17303IL.get(0));
        throw null;
    }

    public final void iIlLiL() {
        Iterator it = this.f31459Ilil.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            new HashSet();
            List list = (List) entry.getValue();
            if (list.size() <= 0) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(entry.getKey());
                throw null;
            }
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(list.get(0));
            throw null;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IL1Iii[] m13398lIiI(List list, AbstractC3824IiL abstractC3824IiL) {
        ArrayList arrayList = new ArrayList(3);
        if (list.size() > 0) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(list.get(0));
            throw null;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        IL1Iii[] iL1IiiArr = (IL1Iii[]) arrayList.toArray(new IL1Iii[arrayList.size()]);
        Arrays.sort(iL1IiiArr);
        return iL1IiiArr;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m13399lIlii(p151lIiI11i.I1I i1i) {
        Iterator it = this.f31459Ilil.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Collections.sort((List) entry.getValue());
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(entry.getKey());
            throw null;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m13400llL1ii(p151lIiI11i.I1I i1i) {
        if (this.f17303IL != null) {
            iIi1();
        }
        if (this.f31459Ilil != null) {
            m13399lIlii(i1i);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLL1 m13401lLi1LL(l lVar) {
        Map map = this.f31456I1I;
        if (map == null) {
            return null;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(map.get(lVar));
        return null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (List list : this.f31457IL1Iii.values()) {
            for (int i = 0; i < list.size(); i++) {
                stringBuffer.append(list.get(i).toString());
                stringBuffer.append('\n');
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m13403lL(AbstractC3824IiL abstractC3824IiL) {
        if (this.f17304iILLL1 == null) {
            this.f17304iILLL1 = new HashSet();
        }
        this.f17304iILLL1.add(abstractC3824IiL);
    }

    public static boolean Lil(AbstractC3824IiL abstractC3824IiL) {
        if ((abstractC3824IiL.m17317lIiI() & 2) == 0) {
            return true;
        }
        return false;
    }

    public final void I11L(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        if (abstractC3824IiL.m17300IIiI().contains(ilLLl)) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(ILLIi.LL1IL(abstractC3824IiL.getClass().getName())) + " has no property " + ilLLl.IL1Iii());
    }

    public final Object IL1Iii(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        return abstractC3824IiL.m17322lL(ilLLl);
    }

    public void ILil(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl, l lVar) {
        I11L(abstractC3824IiL, ilLLl);
        if (lVar.Ilil()) {
            llliI(ilLLl);
        }
        ILil iLil = new ILil(abstractC3824IiL, ilLLl, lVar);
        List arrayList = (List) this.f31457IL1Iii.get(abstractC3824IiL);
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ILil) arrayList.get(i)).f31462ILil == ilLLl) {
                    arrayList.set(i, iLil);
                    this.f31458ILil = null;
                    return;
                }
            }
        } else {
            arrayList = new ArrayList(3);
            this.f31457IL1Iii.put(abstractC3824IiL, arrayList);
        }
        arrayList.add(iLil);
    }

    public l Ilil(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        I11L(abstractC3824IiL, ilLLl);
        ILil iLil = this.f31458ILil;
        if (iLil != null && iLil.f31461IL1Iii == abstractC3824IiL && iLil.f31462ILil == ilLLl) {
            return iLil.f31460I1I;
        }
        List list = (List) this.f31457IL1Iii.get(abstractC3824IiL);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                ILil iLil2 = (ILil) list.get(i);
                if (iLil2.f31462ILil == ilLLl) {
                    this.f31458ILil = iLil2;
                    return iLil2.f31460I1I;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object m13394IiL(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        l lVarIlil = Ilil(abstractC3824IiL, ilLLl);
        if (lVarIlil != null) {
            return lVarIlil.I1I();
        }
        return IL1Iii(abstractC3824IiL, ilLLl);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lL m13397iILLL1(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl, boolean z) {
        llliI(ilLLl);
        lL lLVar = (lL) Ilil(abstractC3824IiL, ilLLl);
        if (lLVar == null && z) {
            lL lLVar2 = new lL((List) IL1Iii(abstractC3824IiL, ilLLl));
            ILil(abstractC3824IiL, ilLLl, lLVar2);
            return lLVar2;
        }
        return lLVar;
    }

    public final void llliI(IlLLl ilLLl) {
        if (ilLLl.I1I()) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(ilLLl.IL1Iii()) + " is not a list property");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Object m13402il(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        l lVarIlil = Ilil(abstractC3824IiL, ilLLl);
        if (lVarIlil != null) {
            return lVarIlil.mo13324IL();
        }
        return IL1Iii(abstractC3824IiL, ilLLl);
    }
}
