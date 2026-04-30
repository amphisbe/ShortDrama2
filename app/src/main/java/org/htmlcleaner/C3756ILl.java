package org.htmlcleaner;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import org.htmlcleaner.audit.ErrorType;

/* JADX INFO: renamed from: org.htmlcleaner.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3756ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static int f32858I1I = 4;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public org.htmlcleaner.lLi1LL f32859IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iILLL1 f32860ILil;

    /* JADX INFO: renamed from: org.htmlcleaner.IL丨丨l$I1I */
    public class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IL f32862IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ILil f32863ILil;

        public I1I() {
            this.f32862IL1Iii = C3756ILl.this.new IL();
            this.f32863ILil = new ILil();
        }

        public ILil IL1Iii() {
            return this.f32863ILil;
        }

        public IL ILil() {
            return this.f32862IL1Iii;
        }
    }

    /* JADX INFO: renamed from: org.htmlcleaner.IL丨丨l$ILil */
    public class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Stack f32865IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Stack f32866ILil;

        public ILil() {
            this.f32865IL1Iii = new Stack();
            this.f32866ILil = new Stack();
        }

        public String I1I() {
            return ((lLi1LL) this.f32866ILil.peek()).f32872ILil;
        }

        public void ILil(lLi1LL lli1ll, lLi1LL lli1ll2) {
            this.f32865IL1Iii.add(lli1ll);
            this.f32866ILil.add(lli1ll2);
        }

        public boolean Ilil() {
            return this.f32865IL1Iii.isEmpty();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int m15365IL() {
            if (this.f32866ILil.isEmpty()) {
                return -1;
            }
            return ((lLi1LL) this.f32866ILil.peek()).f32871IL1Iii;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public lLi1LL m15366lLi1LL() {
            this.f32866ILil.pop();
            return (lLi1LL) this.f32865IL1Iii.pop();
        }
    }

    /* JADX INFO: renamed from: org.htmlcleaner.IL丨丨l$I丨L, reason: invalid class name */
    public class IL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public lLi1LL f32869ILil;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f32868IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Set f32867I1I = new HashSet();

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final lLi1LL m15373ILl(String str) {
            if (str != null) {
                List list = this.f32868IL1Iii;
                ListIterator listIterator = list.listIterator(list.size());
                I11li1 tagInfo = C3756ILl.this.iIi1().getTagInfo(str);
                while (listIterator.hasPrevious()) {
                    if (!Thread.currentThread().isInterrupted()) {
                        lLi1LL lli1ll = (lLi1LL) listIterator.previous();
                        if (!str.equals(lli1ll.f32872ILil)) {
                            if (tagInfo != null && tagInfo.m15341lL(lli1ll.f32872ILil)) {
                                break;
                            }
                        } else {
                            return lli1ll;
                        }
                    } else {
                        C3756ILl.this.I11li1();
                        return null;
                    }
                }
            }
            return null;
        }

        public IL() {
        }

        public final lLi1LL LlLI1() {
            return this.f32869ILil;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m15374Ll1(String str, int i) {
            lLi1LL lli1ll = C3756ILl.this.new lLi1LL(i, str);
            this.f32869ILil = lli1ll;
            this.f32868IL1Iii.add(lli1ll);
            this.f32867I1I.add(str);
        }

        public final boolean iIi1(Set set) {
            Iterator it = this.f32868IL1Iii.iterator();
            while (it.hasNext()) {
                if (set.contains(((lLi1LL) it.next()).f32872ILil)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean iIlLiL(String str) {
            return this.f32867I1I.contains(str);
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final lLi1LL m15375lIiI() {
            if (this.f32868IL1Iii.isEmpty()) {
                return null;
            }
            return (lLi1LL) this.f32868IL1Iii.get(0);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void m15376lIlii(String str) {
            lLi1LL lli1ll;
            List list = this.f32868IL1Iii;
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (Thread.currentThread().isInterrupted()) {
                    C3756ILl.this.I11li1();
                    break;
                } else if (str.equals(((lLi1LL) listIterator.previous()).f32872ILil)) {
                    listIterator.remove();
                    break;
                }
            }
            if (this.f32868IL1Iii.isEmpty()) {
                lli1ll = null;
            } else {
                lli1ll = (lLi1LL) this.f32868IL1Iii.get(r3.size() - 1);
            }
            this.f32869ILil = lli1ll;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final boolean m15377llL1ii() {
            return this.f32868IL1Iii.isEmpty();
        }

        public final boolean I11li1(String str) {
            if (m15373ILl(str) != null) {
                return true;
            }
            return false;
        }

        public final lLi1LL Lil() {
            if (m15377llL1ii()) {
                return null;
            }
            List list = this.f32868IL1Iii;
            ListIterator listIterator = list.listIterator(list.size());
            lLi1LL lli1ll = null;
            while (true) {
                lLi1LL lli1ll2 = lli1ll;
                if (listIterator.hasPrevious()) {
                    if (Thread.currentThread().isInterrupted()) {
                        C3756ILl.this.I11li1();
                        return null;
                    }
                    lli1ll = (lLi1LL) listIterator.previous();
                    if (lli1ll.f32870I1I == null || lli1ll.f32870I1I.IL1Iii()) {
                        if (lli1ll2 != null) {
                            return lli1ll2;
                        }
                    }
                } else {
                    return lli1ll;
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.htmlcleaner.IL丨丨l$l丨Li1LL, reason: invalid class name */
    public class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public I11li1 f32870I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f32871IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f32872ILil;

        public lLi1LL(int i, String str) {
            this.f32871IL1Iii = i;
            this.f32872ILil = str;
            this.f32870I1I = C3756ILl.this.iIi1().getTagInfo(str);
        }
    }

    public C3756ILl() {
        this(null, null);
    }

    public static boolean llliI(lL lLVar, ListIterator listIterator) {
        int i = 0;
        int i2 = 0;
        while (listIterator.hasNext() && i < 3) {
            org.htmlcleaner.IL1Iii iL1Iii = (org.htmlcleaner.IL1Iii) listIterator.next();
            i++;
            if (!(iL1Iii instanceof lL)) {
                break;
            }
            lL lLVar2 = (lL) iL1Iii;
            if (!lLVar2.iIi1() || !m15345lLi1LL(lLVar2, lLVar)) {
                break;
            }
            i2++;
        }
        for (int i3 = 0; i3 < i; i3++) {
            listIterator.previous();
        }
        return i2 == 3;
    }

    public final void I11li1() {
    }

    public void Ilil(lL lLVar, org.htmlcleaner.IL il2) {
        lLVar.m15464L1l(true);
        il2.f32875ILL.add(lLVar);
    }

    public final boolean LL1IL(I11li1 i11li1, org.htmlcleaner.IL il2) {
        boolean z;
        lLi1LL lli1llM15373ILl;
        lLi1LL lli1llM15373ILl2;
        if (i11li1 == null || i11li1.LlLI1().isEmpty()) {
            return false;
        }
        int i = -1;
        for (String str : i11li1.m15331Ll1()) {
            if (str != null && (lli1llM15373ILl2 = LlLI1(il2).m15373ILl(str)) != null) {
                i = lli1llM15373ILl2.f32871IL1Iii;
            }
        }
        loop1: while (true) {
            z = true;
            for (String str2 : i11li1.LlLI1()) {
                if (str2 != null && (lli1llM15373ILl = LlLI1(il2).m15373ILl(str2)) != null) {
                    if (lli1llM15373ILl.f32871IL1Iii <= i) {
                        break;
                    }
                    z = false;
                }
            }
        }
        if (!z) {
            return false;
        }
        ListIterator listIterator = LlLI1(il2).f32868IL1Iii.listIterator(LlLI1(il2).f32868IL1Iii.size());
        while (listIterator.hasPrevious()) {
            lLi1LL lli1ll = (lLi1LL) listIterator.previous();
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return lli1ll.f32871IL1Iii <= i;
            }
            if (i11li1.m15342l(lli1ll.f32872ILil)) {
                return lli1ll.f32871IL1Iii <= i;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m15361l(I11li1 i11li1, org.htmlcleaner.IL il2) {
        if (i11li1 == null || i11li1.m15331Ll1().isEmpty()) {
            return true;
        }
        Iterator it = i11li1.m15331Ll1().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (LlLI1(il2).I11li1((String) it.next())) {
                z = true;
            }
        }
        return z;
    }

    public C3756ILl(LlLI1 llLI1, org.htmlcleaner.lLi1LL lli1ll) {
        lli1ll = lli1ll == null ? new org.htmlcleaner.lLi1LL() : lli1ll;
        this.f32859IL1Iii = lli1ll;
        if (llLI1 != null || lli1ll.m15437Ll1() != null) {
            if (llLI1 != null) {
                this.f32859IL1Iii.m15442ill(llLI1);
            }
        } else if (this.f32859IL1Iii.m15439L11I() == f32858I1I) {
            this.f32859IL1Iii.m15442ill(Ll1.f18949);
        } else {
            this.f32859IL1Iii.m15442ill(lIiI.f18955L11);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m15345lLi1LL(lL lLVar, lL lLVar2) {
        return lLVar.f32847I1I.equals(lLVar2.f32847I1I) && lLVar.m15463Ll1().equals(lLVar2.m15463Ll1());
    }

    public final boolean I1I(lL lLVar, org.htmlcleaner.IL il2) {
        Set<p023IlII.IL1Iii> set = il2.f18937il;
        if (set != null) {
            for (p023IlII.IL1Iii iL1Iii : set) {
                if (iL1Iii.IL1Iii(lLVar)) {
                    Ilil(lLVar, il2);
                    this.f32859IL1Iii.IL1Iii(iL1Iii, lLVar);
                    return true;
                }
            }
        }
        Set set2 = il2.f18932Ll1;
        if (set2 == null || set2.isEmpty()) {
            return false;
        }
        Iterator it = il2.f18932Ll1.iterator();
        while (it.hasNext()) {
            if (((p023IlII.IL1Iii) it.next()).IL1Iii(lLVar)) {
                return false;
            }
        }
        if (!lLVar.m15471lIlii()) {
            this.f32859IL1Iii.ILil(true, lLVar, ErrorType.NotAllowedTag);
        }
        Ilil(lLVar, il2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List ILL(java.util.List r9, org.htmlcleaner.C3756ILl.lLi1LL r10, java.lang.Object r11, org.htmlcleaner.IL r12) {
        /*
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r10 = org.htmlcleaner.C3756ILl.lLi1LL.ILil(r10)
            java.util.ListIterator r9 = r9.listIterator(r10)
            java.lang.Object r10 = r9.next()
            r1 = 0
            r2 = 0
            r4 = r1
            r3 = r2
        L15:
            if (r11 != 0) goto L19
            if (r3 == 0) goto L1d
        L19:
            if (r11 == 0) goto L9d
            if (r10 == r11) goto L9d
        L1d:
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            boolean r5 = r5.isInterrupted()
            if (r5 == 0) goto L2b
            r8.I11li1()
            return r0
        L2b:
            boolean r5 = r8.m153641(r10)
            if (r5 == 0) goto L84
            r5 = r10
            org.htmlcleaner.丨lL r5 = (org.htmlcleaner.lL) r5
            r0.add(r5)
            java.util.List r6 = r5.m15460ILl()
            if (r6 == 0) goto L50
            r8.m15362(r12)
            java.util.ListIterator r7 = r6.listIterator(r2)
            r8.m15352LlLLL(r6, r7, r12)
            r8.m15359il(r6, r12)
            r5.m15468l1IIi1(r1)
            r8.m15363LLlI1(r12)
        L50:
            org.htmlcleaner.丨lL r5 = r8.m15355lIiI(r5)
            java.lang.String r7 = r5.mo15327IL()
            org.htmlcleaner.I11li1 r7 = r8.m15357lIlii(r7, r12)
            r8.m15347IL(r7, r5, r12)
            if (r4 == 0) goto L6b
            r4.m15473lLi1LL(r6)
            r4.Ilil(r5)
            r9.set(r1)
            goto L77
        L6b:
            if (r6 == 0) goto L74
            r6.add(r5)
            r9.set(r6)
            goto L77
        L74:
            r9.set(r5)
        L77:
            org.htmlcleaner.IL丨丨l$I丨L r4 = r8.LlLI1(r12)
            java.lang.String r6 = r5.mo15327IL()
            org.htmlcleaner.C3756ILl.IL.Ilil(r4, r6)
            r4 = r5
            goto L8e
        L84:
            if (r4 == 0) goto L8e
            r9.set(r1)
            if (r10 == 0) goto L8e
            r4.Ilil(r10)
        L8e:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r10 = r9.next()
            goto L15
        L9a:
            r3 = 1
            goto L15
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.htmlcleaner.C3756ILl.ILL(java.util.List, org.htmlcleaner.IL丨丨l$l丨Li1LL, java.lang.Object, org.htmlcleaner.I丨L):java.util.List");
    }

    public final void ILil(lL lLVar, Map map) {
        if (map != null) {
            Map mapM15463Ll1 = lLVar.m15463Ll1();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (!mapM15463Ll1.containsKey(str)) {
                    lLVar.I1I(str, (String) entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final List m15346ILl(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof lL) {
                arrayList.add((lL) obj);
            } else if (obj instanceof List) {
                arrayList.addAll((List) obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15347IL(I11li1 i11li1, lL lLVar, org.htmlcleaner.IL il2) {
        if (i11li1 == null || lLVar == null) {
            return;
        }
        if (i11li1.llliI() || (i11li1.I11L() && il2.f32874IL1Iii && !il2.f32876ILil)) {
            il2.f32873I1I.add(lLVar);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final lL m15349L111(String str) {
        return new lL(str);
    }

    public final ILil Lil(org.htmlcleaner.IL il2) {
        return ((I1I) il2.f32877Ilil.peek()).IL1Iii();
    }

    public final IL LlLI1(org.htmlcleaner.IL il2) {
        return ((I1I) il2.f32877Ilil.peek()).ILil();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public lL m15351L11I(String str) {
        try {
            return m15348IiL(new StringReader(str), new org.htmlcleaner.IL());
        } catch (IOException e) {
            throw new HtmlCleanerException(e);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m15352LlLLL(List list, ListIterator listIterator, org.htmlcleaner.IL il2) {
        while (listIterator.hasNext()) {
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return;
            }
            org.htmlcleaner.IL1Iii iL1Iii = (org.htmlcleaner.IL1Iii) listIterator.next();
            if (iL1Iii instanceof ILL) {
                ILL ill = (ILL) iL1Iii;
                String strM15335lIiI = ill.f32847I1I;
                I11li1 i11li1M15357lIlii = m15357lIlii(strM15335lIiI, il2);
                if (i11li1M15357lIlii != null) {
                    strM15335lIiI = i11li1M15357lIlii.m15335lIiI();
                }
                if ((i11li1M15357lIlii == null && this.f32859IL1Iii.I11L() && !m15360lL(strM15335lIiI, il2)) || (i11li1M15357lIlii != null && i11li1M15357lIlii.I11li1() && this.f32859IL1Iii.I11li1())) {
                    listIterator.set(null);
                } else if (i11li1M15357lIlii == null || i11li1M15357lIlii.ILil()) {
                    lLi1LL lli1llM15373ILl = LlLI1(il2).m15373ILl(strM15335lIiI);
                    if (lli1llM15373ILl != null) {
                        List listILL = ILL(list, lli1llM15373ILl, ill, il2);
                        if (listILL.size() > 0 && ((lL) listILL.get(0)).m15472llL1ii("xmlns")) {
                            il2.f18935lIiI.pop();
                        }
                        listIterator.set(null);
                        for (int size = listILL.size() - 1; size >= 0; size--) {
                            lL lLVar = (lL) listILL.get(size);
                            if (size > 0 && i11li1M15357lIlii != null && i11li1M15357lIlii.iIi1(lLVar.mo15327IL())) {
                                lL lLVarI11L = lLVar.I11L();
                                lLVarI11L.LL1IL(true);
                                listIterator.add(lLVarI11L);
                                listIterator.previous();
                            }
                        }
                        if (!Lil(il2).Ilil()) {
                            while (lli1llM15373ILl.f32871IL1Iii < Lil(il2).m15365IL()) {
                                Lil(il2).m15366lLi1LL();
                            }
                        }
                        while (!Lil(il2).Ilil() && strM15335lIiI.equals(Lil(il2).I1I()) && lli1llM15373ILl.f32871IL1Iii == Lil(il2).m15365IL()) {
                            if (list.get(((lLi1LL) Lil(il2).f32865IL1Iii.peek()).f32871IL1Iii) != null) {
                                int i = Lil(il2).m15366lLi1LL().f32871IL1Iii;
                                Object obj = list.get(i);
                                if (obj instanceof lL) {
                                    llI(listIterator, (lL) obj, il2);
                                } else if (obj instanceof List) {
                                    for (lL lLVar2 : m15346ILl((List) obj)) {
                                        if (Thread.currentThread().isInterrupted()) {
                                            return;
                                        }
                                        listIterator.add(lLVar2);
                                        m15352LlLLL(list, list.listIterator(list.size() - 1), il2);
                                    }
                                    list.set(i, null);
                                } else {
                                    continue;
                                }
                            } else {
                                Lil(il2).m15366lLi1LL();
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    listIterator.set(null);
                }
            } else if (m153641(iL1Iii)) {
                lL lLVar3 = (lL) iL1Iii;
                String strMo15327IL = lLVar3.mo15327IL();
                I11li1 i11li1M15357lIlii2 = m15357lIlii(strMo15327IL, il2);
                lLi1LL lli1llLlLI1 = LlLI1(il2).m15377llL1ii() ? null : LlLI1(il2).LlLI1();
                I11li1 i11li1M15357lIlii3 = lli1llLlLI1 == null ? null : m15357lIlii(lli1llLlLI1.f32872ILil, il2);
                il2.f18930IL.add(strMo15327IL);
                if (lLVar3.m15472llL1ii("xmlns")) {
                    String strILL = lLVar3.ILL("xmlns");
                    if (strILL.equals("https://www.w3.org/1999/xhtml") || strILL.equals("http://w3.org/1999/xhtml")) {
                        Map mapM15463Ll1 = lLVar3.m15463Ll1();
                        strILL = "http://www.w3.org/1999/xhtml";
                        mapM15463Ll1.put("xmlns", "http://www.w3.org/1999/xhtml");
                        lLVar3.m15470lIII(mapM15463Ll1);
                    }
                    if (("html".equals(strMo15327IL) && strILL.equals("http://www.w3.org/TR/REC-html40")) || strILL.trim().isEmpty()) {
                        lLVar3.llliI("xmlns");
                    } else {
                        il2.f18935lIiI.push(strILL);
                        lLVar3.m15461IiL("", strILL);
                    }
                    if (!this.f32859IL1Iii.m15446lIlii()) {
                        lLVar3.llliI("xmlns");
                    }
                }
                if (m15360lL(strMo15327IL, il2)) {
                    lLVar3.m15479LLlI1(true);
                } else {
                    lLVar3.m15479LLlI1(false);
                }
                String strMo15327IL2 = lLVar3.mo15327IL();
                if ("html".equals(strMo15327IL2)) {
                    ILil(il2.f18936lLi1LL, lLVar3.m15463Ll1());
                    listIterator.set(null);
                } else if ("body".equals(strMo15327IL2)) {
                    il2.f32876ILil = true;
                    ILil(il2.f18934iILLL1, lLVar3.m15463Ll1());
                    listIterator.set(null);
                } else if ("head".equals(strMo15327IL2)) {
                    il2.f32874IL1Iii = true;
                    ILil(il2.f18931IiL, lLVar3.m15463Ll1());
                    listIterator.set(null);
                } else if (i11li1M15357lIlii2 == null && this.f32859IL1Iii.I11L() && !m15360lL(strMo15327IL2, il2)) {
                    listIterator.set(null);
                    this.f32859IL1Iii.I1I(true, lLVar3, ErrorType.Unknown);
                } else if (i11li1M15357lIlii2 != null && i11li1M15357lIlii2.I11li1() && this.f32859IL1Iii.I11li1()) {
                    listIterator.set(null);
                    this.f32859IL1Iii.I1I(true, lLVar3, ErrorType.Deprecated);
                } else if (i11li1M15357lIlii2 == null && i11li1M15357lIlii3 != null && !i11li1M15357lIlii3.IL1Iii()) {
                    ILL(list, lli1llLlLI1, lLVar3, il2);
                    listIterator.previous();
                } else if (i11li1M15357lIlii2 != null && i11li1M15357lIlii2.m15337lIlii() && LlLI1(il2).iIi1(i11li1M15357lIlii2.m15328ILl())) {
                    listIterator.set(null);
                } else if (i11li1M15357lIlii2 != null && i11li1M15357lIlii2.m15336lIII() && LlLI1(il2).iIlLiL(strMo15327IL2)) {
                    listIterator.set(null);
                    this.f32859IL1Iii.mo2223IL(true, lLVar3, ErrorType.UniqueTagDuplicated);
                } else if (!m15361l(i11li1M15357lIlii2, il2)) {
                    listIterator.set(null);
                    this.f32859IL1Iii.mo2223IL(true, lLVar3, ErrorType.FatalTagMissing);
                } else if (LL1IL(i11li1M15357lIlii2, il2)) {
                    lL lLVarM15349L111 = m15349L111((String) i11li1M15357lIlii2.LlLI1().iterator().next());
                    if (I11L(lLVarM15349L111, il2)) {
                        lLVarM15349L111.LL1IL(true);
                        listIterator.previous();
                        listIterator.add(lLVarM15349L111);
                        listIterator.previous();
                        this.f32859IL1Iii.mo2223IL(true, lLVar3, ErrorType.RequiredParentMissing);
                    } else {
                        m15354l1IIi1(list, iL1Iii, il2);
                        listIterator.set(null);
                    }
                } else if (i11li1M15357lIlii2 != null && lli1llLlLI1 != null && i11li1M15357lIlii2.m15333LlLLL(i11li1M15357lIlii3)) {
                    Lil(il2).ILil(lli1llLlLI1, new lLi1LL(listIterator.previousIndex(), i11li1M15357lIlii2.m15335lIiI()));
                    this.f32859IL1Iii.mo2223IL(!lLVar3.m15472llL1ii("id"), (lL) list.get(lli1llLlLI1.f32871IL1Iii), ErrorType.UnpermittedChild);
                    List listILL2 = ILL(list, lli1llLlLI1, lLVar3, il2);
                    int size2 = listILL2.size();
                    if (i11li1M15357lIlii2.m15338llL1ii() && size2 > 0) {
                        ListIterator listIterator2 = listILL2.listIterator(size2);
                        ArrayList arrayList = new ArrayList();
                        while (listIterator2.hasPrevious()) {
                            if (Thread.currentThread().isInterrupted()) {
                                return;
                            }
                            lL lLVar4 = (lL) listIterator2.previous();
                            if (!i11li1M15357lIlii2.iIlLiL(lLVar4.mo15327IL())) {
                                break;
                            } else {
                                arrayList.add(0, lLVar4);
                            }
                        }
                        if (arrayList.size() > 0) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (Thread.currentThread().isInterrupted()) {
                                    return;
                                }
                                lL lLVar5 = (lL) it.next();
                                if (llliI(lLVar5, listIterator)) {
                                    it.remove();
                                } else {
                                    listIterator.add(lLVar5.I11L());
                                }
                            }
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                listIterator.previous();
                            }
                        }
                    }
                    listIterator.previous();
                } else if (!I11L(iL1Iii, il2)) {
                    lLi1LL lli1llLlLI12 = LlLI1(il2).LlLI1();
                    if (lli1llLlLI12 == null || lli1llLlLI12.f32870I1I == null || lli1llLlLI12.f32870I1I.Lil() == null) {
                        m15354l1IIi1(list, iL1Iii, il2);
                        listIterator.set(null);
                    } else {
                        lL lLVarM15349L1112 = m15349L111(lli1llLlLI12.f32870I1I.Lil());
                        if (I11L(lLVarM15349L1112, il2) && m15357lIlii(lli1llLlLI12.f32870I1I.Lil(), il2).I1I(iL1Iii)) {
                            lLVarM15349L1112.LL1IL(true);
                            listIterator.previous();
                            listIterator.add(lLVarM15349L1112);
                            listIterator.previous();
                            this.f32859IL1Iii.mo2223IL(true, lLVar3, ErrorType.RequiredParentMissing);
                        } else {
                            m15354l1IIi1(list, iL1Iii, il2);
                            listIterator.set(null);
                        }
                    }
                } else if (i11li1M15357lIlii2 == null || i11li1M15357lIlii2.ILil()) {
                    LlLI1(il2).m15374Ll1(strMo15327IL2, listIterator.previousIndex());
                } else {
                    lL lLVarM15355lIiI = m15355lIiI(lLVar3);
                    m15347IL(i11li1M15357lIlii2, lLVarM15355lIiI, il2);
                    listIterator.set(lLVarM15355lIiI);
                }
            } else {
                if (il2.f32874IL1Iii && !il2.f32876ILil && this.f32859IL1Iii.m15447llL1ii()) {
                    if (iL1Iii instanceof IiL) {
                        if (LlLI1(il2).LlLI1() == null) {
                            il2.f32873I1I.add(new lIlii((IiL) iL1Iii, il2.f18934iILLL1));
                        }
                    } else if (iL1Iii instanceof L11I) {
                        L11I l11i = (L11I) iL1Iii;
                        if (l11i.m15409IL() && ((org.htmlcleaner.IL1Iii) list.get(list.size() - 1)) == iL1Iii) {
                            il2.f32873I1I.add(new lIlii(l11i, il2.f18934iILLL1));
                        }
                    }
                }
                if (!I11L(iL1Iii, il2)) {
                    m15354l1IIi1(list, iL1Iii, il2);
                    listIterator.set(null);
                }
            }
        }
    }

    public LlLI1 iIi1() {
        return this.f32859IL1Iii.m15437Ll1();
    }

    public iILLL1 iIlLiL() {
        return this.f32860ILil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15353iILLL1(org.htmlcleaner.IL il2, Set set) {
        il2.f18933L11I = il2.f18936lLi1LL;
        if (this.f32859IL1Iii.m15451lL()) {
            List listM15475il = il2.f18934iILLL1.m15475il();
            il2.f18933L11I = new lL(null);
            if (listM15475il != null) {
                Iterator it = listM15475il.iterator();
                while (it.hasNext()) {
                    il2.f18933L11I.Ilil(it.next());
                }
            }
        }
        Map mapM15463Ll1 = il2.f18933L11I.m15463Ll1();
        if (il2.f18933L11I.m15472llL1ii("xmlns")) {
            lL lLVar = il2.f18933L11I;
            lLVar.m15461IiL("", lLVar.ILL("xmlns"));
        }
        if (!this.f32859IL1Iii.m15446lIlii() || set == null) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return;
            }
            String str = (String) it2.next();
            String str2 = "xmlns:" + str;
            if (!mapM15463Ll1.containsKey(str2) && !str.equals("xml")) {
                il2.f18933L11I.I1I(str2, str);
            }
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public org.htmlcleaner.lLi1LL m15358llL1ii() {
        return this.f32859IL1Iii;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m15360lL(String str, org.htmlcleaner.IL il2) {
        String str2;
        if (!this.f32859IL1Iii.m15446lIlii() || str == null) {
            return false;
        }
        if (str.contains(":")) {
            return true;
        }
        Stack stack = il2.f18935lIiI;
        return (stack == null || stack.size() == 0 || (str2 = (String) il2.f18935lIiI.peek()) == null || str2.equals("http://www.w3.org/1999/xhtml")) ? false : true;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final I1I m15362(org.htmlcleaner.IL il2) {
        return (I1I) il2.f32877Ilil.push(new I1I());
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final I1I m15363LLlI1(org.htmlcleaner.IL il2) {
        return (I1I) il2.f32877Ilil.pop();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m153641(Object obj) {
        return (obj instanceof lL) && !((lL) obj).I11li1();
    }

    public final boolean I11L(org.htmlcleaner.IL1Iii iL1Iii, org.htmlcleaner.IL il2) {
        lLi1LL lli1llLlLI1 = LlLI1(il2).LlLI1();
        if (lli1llLlLI1 != null && lli1llLlLI1.f32870I1I != null) {
            return lli1llLlLI1.f32870I1I.I1I(iL1Iii);
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lL m15348IiL(Reader reader, org.htmlcleaner.IL il2) {
        m15362(il2);
        il2.f32874IL1Iii = false;
        il2.f32876ILil = false;
        il2.f32873I1I.clear();
        il2.f18930IL.clear();
        il2.f18937il = new HashSet(this.f32859IL1Iii.ILL());
        il2.f18932Ll1 = new HashSet(this.f32859IL1Iii.m15448lLi1LL());
        this.f32860ILil = this.f32859IL1Iii.m15432IiL();
        il2.f32875ILL.clear();
        il2.f18936lLi1LL = m15349L111("html");
        il2.f18934iILLL1 = m15349L111("body");
        lL lLVarM15349L111 = m15349L111("head");
        il2.f18931IiL = lLVarM15349L111;
        il2.f18933L11I = null;
        il2.f18936lLi1LL.Ilil(lLVarM15349L111);
        il2.f18936lLi1LL.Ilil(il2.f18934iILLL1);
        Lil lil = new Lil(this, reader, il2);
        lil.m15390l1IIi1();
        if (Thread.currentThread().isInterrupted()) {
            I11li1();
            return null;
        }
        List listM15397il = lil.m15397il();
        m15359il(listM15397il, il2);
        if (Thread.currentThread().isInterrupted()) {
            I11li1();
            return null;
        }
        m15350Ll1(listM15397il, il2);
        if (Thread.currentThread().isInterrupted()) {
            I11li1();
            return null;
        }
        m15353iILLL1(il2, lil.m15386L11I());
        if (Thread.currentThread().isInterrupted()) {
            I11li1();
            return null;
        }
        while (m15356lIII(listM15397il, il2)) {
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return null;
            }
        }
        Set set = il2.f32875ILL;
        if (set != null && !set.isEmpty()) {
            for (lL lLVar : il2.f32875ILL) {
                if (Thread.currentThread().isInterrupted()) {
                    I11li1();
                    return null;
                }
                lL lLVarLil = lLVar.Lil();
                if (lLVarLil != null) {
                    lLVarLil.m15477l(lLVar);
                }
            }
        }
        il2.f18933L11I.m15462L111(lil.m15381IiL());
        m15363LLlI1(il2);
        return il2.f18933L11I;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m15350Ll1(List list, org.htmlcleaner.IL il2) {
        boolean z;
        Iterator it = list.iterator();
        while (true) {
            boolean zEquals = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                if (next instanceof lL) {
                    lL lLVar = (lL) next;
                    m15347IL(iIi1().getTagInfo(lLVar.mo15327IL()), lLVar, il2);
                } else if (next instanceof L11I) {
                    zEquals = true ^ "".equals(next.toString());
                }
                if (zEquals) {
                    il2.f18934iILLL1.Ilil(next);
                }
            }
        }
        for (lL lLVar2 : il2.f32873I1I) {
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return;
            }
            lL lLVarLil = lLVar2.Lil();
            while (true) {
                if (lLVarLil != null) {
                    if (il2.f32873I1I.contains(lLVarLil)) {
                        z = false;
                        break;
                    }
                    lLVarLil = lLVarLil.Lil();
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                lLVar2.mo154241();
                il2.f18931IiL.Ilil(lLVar2);
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m15354l1IIi1(List list, Object obj, org.htmlcleaner.IL il2) {
        lLi1LL lli1llLil;
        lL lLVar;
        lLi1LL lli1llLlLI1 = LlLI1(il2).LlLI1();
        if ((lli1llLlLI1 == null || lli1llLlLI1.f32870I1I == null || !lli1llLlLI1.f32870I1I.m153431()) && (lli1llLil = LlLI1(il2).Lil()) != null && (lLVar = (lL) list.get(lli1llLil.f32871IL1Iii)) != null) {
            lLVar.m15467iILLL1(obj);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final lL m15355lIiI(lL lLVar) {
        lLVar.m15478();
        return lLVar;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final boolean m15356lIII(List list, org.htmlcleaner.IL il2) {
        boolean zM15356lIII = false;
        for (Object obj : list) {
            if ((obj instanceof lL) && !il2.f32875ILL.contains(obj)) {
                lL lLVar = (lL) obj;
                if (I1I(lLVar, il2)) {
                    zM15356lIII = true;
                } else if (!lLVar.iIlLiL()) {
                    zM15356lIII |= m15356lIII(lLVar.m15475il(), il2);
                }
            }
        }
        return zM15356lIII;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final I11li1 m15357lIlii(String str, org.htmlcleaner.IL il2) {
        if (!m15360lL(str, il2)) {
            return iIi1().getTagInfo(str);
        }
        return null;
    }

    public final void llI(ListIterator listIterator, lL lLVar, org.htmlcleaner.IL il2) {
        lL lLVarI11L = lLVar.I11L();
        lLVarI11L.LL1IL(true);
        lLVarI11L.llliI("id");
        listIterator.add(lLVarI11L);
        LlLI1(il2).m15374Ll1(lLVar.mo15327IL(), listIterator.previousIndex());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m15359il(List list, org.htmlcleaner.IL il2) {
        lLi1LL lli1llM15375lIiI = LlLI1(il2).m15375lIiI();
        for (lLi1LL lli1ll : LlLI1(il2).f32868IL1Iii) {
            if (Thread.currentThread().isInterrupted()) {
                I11li1();
                return;
            }
            this.f32859IL1Iii.mo2223IL(true, (lL) list.get(lli1ll.f32871IL1Iii), ErrorType.UnclosedTag);
        }
        if (lli1llM15375lIiI != null) {
            ILL(list, lli1llM15375lIiI, null, il2);
        }
    }
}
