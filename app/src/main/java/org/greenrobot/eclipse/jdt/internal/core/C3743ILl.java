package org.greenrobot.eclipse.jdt.internal.core;

import com.safedk.android.analytics.brandsafety.m;
import iiiL.C1058;
import iiiL.LLL;
import iiiL.LlIl;
import iiiL.ili11;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.ElementChangedEvent;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.llL1ii;
import p165lil.IIiI;
import p165lil.ILLIi;
import p165lil.InterfaceC1101;
import p165lil.l1IIi1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3743ILl {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static boolean f32636ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean f18658Ll1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean f18659il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIiI f32638IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public JavaModelManager f32639ILil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Map f18661IiL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public List f32637I1I = new ArrayList();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f18660IL = new HashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f32640Ilil = true;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ili11 f18664lLi1LL = new ili11();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Set f18663iILLL1 = new HashSet();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f18662L11I = -1;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.IL丨丨l$IL1Iii */
    public class IL1Iii implements l1IIi1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ ElementChangedEvent f32641I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ llL1ii f32643ILil;

        public IL1Iii(llL1ii lll1ii, ElementChangedEvent elementChangedEvent) {
            this.f32643ILil = lll1ii;
            this.f32641I1I = elementChangedEvent;
        }

        @Override // p165lil.l1IIi1
        public void handleException(Throwable th) {
            p172ll1lLI.LlLI1.m13657(th, "Exception occurred in listener of Java element change notification");
        }

        @Override // p165lil.l1IIi1
        public void run() {
            IIiI iIiIIlil;
            if (C3743ILl.f18658Ll1) {
                iIiIIlil = IIiI.Ilil("org.eclipse.jdt.core/perf/javadeltalistener", this.f32643ILil);
                iIiIIlil.m13209iILLL1();
            } else {
                iIiIIlil = null;
            }
            this.f32643ILil.IL1Iii(this.f32641I1I);
            if (C3743ILl.f18658Ll1) {
                iIiIIlil.I1I();
            }
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.IL丨丨l$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final lIlii f32644I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final char[][] f32645IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final char[][] f32646ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f32647Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final InterfaceC1101 f18665IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public LIll f18666iILLL1 = IL1Iii();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Ll1[] f18667lLi1LL;

        public LIll IL1Iii() {
            LlIl.m10397IlLLl(this.f18665IL, false);
            return this.f32644I1I.LLlIiil(lIlii.m15133IlLLl(new p165lil.LlIl(this.f18665IL.mo13234LLlI1())), this.f18667lLi1LL);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("project=");
            lIlii lilii = this.f32644I1I;
            if (lilii == null) {
                stringBuffer.append(AbstractJsonLexerKt.NULL);
            } else {
                stringBuffer.append(lilii.IL1Iii());
            }
            stringBuffer.append("\npath=");
            InterfaceC1101 interfaceC1101 = this.f18665IL;
            if (interfaceC1101 == null) {
                stringBuffer.append(AbstractJsonLexerKt.NULL);
            } else {
                stringBuffer.append(interfaceC1101.toString());
            }
            stringBuffer.append("\nincluding=");
            char[][] cArr = this.f32645IL1Iii;
            if (cArr == null) {
                stringBuffer.append(AbstractJsonLexerKt.NULL);
            } else {
                int length = cArr.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(new String(this.f32645IL1Iii[i]));
                    if (i < length - 1) {
                        stringBuffer.append("|");
                    }
                }
            }
            stringBuffer.append("\nexcluding=");
            char[][] cArr2 = this.f32646ILil;
            if (cArr2 == null) {
                stringBuffer.append(AbstractJsonLexerKt.NULL);
            } else {
                int length2 = cArr2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    stringBuffer.append(new String(this.f32646ILil[i2]));
                    if (i2 < length2 - 1) {
                        stringBuffer.append("|");
                    }
                }
            }
            return stringBuffer.toString();
        }

        public ILil(lIlii lilii, InterfaceC1101 interfaceC1101, char[][] cArr, char[][] cArr2, org.greenrobot.eclipse.jdt.core.Lil lil) {
            this.f32644I1I = lilii;
            this.f18665IL = interfaceC1101;
            this.f32645IL1Iii = cArr;
            this.f32646ILil = cArr2;
            this.f32647Ilil = lil.mo14468lLi1LL();
            this.f18667lLi1LL = lil.mo14465IiL();
        }
    }

    public final void I1I(org.greenrobot.eclipse.jdt.core.llliI lllii, llL1ii[] lll1iiArr, int[] iArr, int i) {
        if (f18659il) {
            System.out.println("FIRING POST_CHANGE Delta [" + Thread.currentThread() + "]:");
            System.out.println(lllii == null ? "<NONE>" : lllii.toString());
        }
        if (lllii != null) {
            Ilil();
            LLL.I11L("hasModifiedResource", null);
            m14999iILLL1(lllii, 1, lll1iiArr, iArr, i);
        }
    }

    public void ILil(org.greenrobot.eclipse.jdt.core.llliI lllii, int i) {
        llL1ii[] lll1iiArr;
        int[] iArr;
        int i2;
        if (this.f32640Ilil) {
            if (f18659il) {
                System.out.println("-----------------------------------------------------------------------------------------------------------------------");
            }
            if (lllii == null) {
                lllii = m15000lLi1LL(this.f32637I1I);
            }
            if (lllii != null) {
                Iterator it = this.f32639ILil.f18691L1l.keySet().iterator();
                while (it.hasNext()) {
                    ((p055LLiII.ILil) it.next()).I1I(lllii, i);
                }
                p055LLiII.ILL ill = this.f32639ILil.f18701llL1ii;
            }
            synchronized (this.f32638IL1Iii) {
                lIiI liii = this.f32638IL1Iii;
                lll1iiArr = liii.f32725IL1Iii;
                iArr = liii.f32727ILil;
                i2 = liii.f32724I1I;
            }
            if (i == 0 || i == 1) {
                I1I(lllii, lll1iiArr, iArr, i2);
                m14996IL(lll1iiArr, iArr, i2);
            }
        }
    }

    public void Ilil() {
        this.f32637I1I = new ArrayList();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m14996IL(llL1ii[] lll1iiArr, int[] iArr, int i) {
        org.greenrobot.eclipse.jdt.core.llliI llliiM15000lLi1LL = m15000lLi1LL(this.f18660IL.values());
        if (f18659il) {
            System.out.println("FIRING POST_RECONCILE Delta [" + Thread.currentThread() + "]:");
            System.out.println(llliiM15000lLi1LL == null ? "<NONE>" : llliiM15000lLi1LL.toString());
        }
        if (llliiM15000lLi1LL != null) {
            this.f18660IL = new HashMap();
            m14999iILLL1(llliiM15000lLi1LL, 4, lll1iiArr, iArr, i);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m14997IiL(org.greenrobot.eclipse.jdt.core.llliI lllii) {
        this.f32637I1I.add(lllii);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m14998L11I() {
        if (this.f18663iILLL1.isEmpty()) {
            return;
        }
        JavaModelManager.m15021().LII();
        Map map = this.f32638IL1Iii.f18769lIiI;
        Set hashSet = new HashSet();
        for (lIlii lilii : this.f18663iILLL1) {
            lilii.ii1();
            IL1Iii(lilii, map, hashSet);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((lIlii) it.next()).ii1();
        }
        this.f18663iILLL1.clear();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m14999iILLL1(org.greenrobot.eclipse.jdt.core.llliI lllii, int i, llL1ii[] lll1iiArr, int[] iArr, int i2) {
        long jCurrentTimeMillis;
        ElementChangedEvent elementChangedEvent = new ElementChangedEvent(lllii, i);
        for (int i3 = 0; i3 < i2; i3++) {
            if ((iArr[i3] & i) != 0) {
                llL1ii lll1ii = lll1iiArr[i3];
                if (f32636ILL) {
                    System.out.print("Listener #" + (i3 + 1) + m.ae + lll1ii.toString());
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = -1;
                }
                ILLIi.Ilil(new IL1Iii(lll1ii, elementChangedEvent));
                if (f32636ILL) {
                    System.out.println(" -> " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15001il(org.greenrobot.eclipse.jdt.core.llliI lllii) {
        if (lllii != null) {
            this.f18664lLi1LL.m10481lLi1LL(lllii);
            return;
        }
        int size = this.f32637I1I.size();
        for (int i = 0; i < size; i++) {
            this.f18664lLi1LL.m10481lLi1LL((org.greenrobot.eclipse.jdt.core.llliI) this.f32637I1I.get(i));
        }
    }

    public C3743ILl(lIiI liii, JavaModelManager javaModelManager) {
        this.f32638IL1Iii = liii;
        this.f32639ILil = javaModelManager;
    }

    public final void IL1Iii(LlLLL llLLL, Map map, Set set) {
        LlLLL[] llLLLArr = (LlLLL[]) map.get(llLLL);
        if (llLLLArr != null) {
            for (LlLLL llLLL2 : llLLLArr) {
                if (!set.contains(llLLL2)) {
                    set.add(llLLL2);
                    IL1Iii(llLLL2, map, set);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.core.llliI m15000lLi1LL(Collection collection) {
        if (collection.size() == 0) {
            return null;
        }
        if (collection.size() == 1) {
            return (org.greenrobot.eclipse.jdt.core.llliI) collection.iterator().next();
        }
        if (f32636ILL) {
            System.out.println("MERGING " + collection.size() + " DELTAS [" + Thread.currentThread() + "]");
        }
        Iterator it = collection.iterator();
        C1058 c1058 = new C1058(this.f32639ILil.f32661IL1Iii);
        boolean z = false;
        while (it.hasNext()) {
            C1058 c10582 = (C1058) it.next();
            if (f32636ILL) {
                System.out.println(c10582.toString());
            }
            org.greenrobot.eclipse.jdt.core.I11L element = c10582.getElement();
            if (this.f32639ILil.f32661IL1Iii.equals(element)) {
                org.greenrobot.eclipse.jdt.core.llliI[] llliiArrIL1Iii = c10582.IL1Iii();
                int i = 0;
                while (i < llliiArrIL1Iii.length) {
                    C1058 c10583 = (C1058) llliiArrIL1Iii[i];
                    c1058.m10505LlLLL(c10583.getElement(), c10583);
                    i++;
                    z = true;
                }
                iI1Lll.ILL[] illArrM10513l = c10582.m10513l();
                if (illArrM10513l != null) {
                    int length = illArrM10513l.length;
                    int i2 = 0;
                    while (i2 < length) {
                        iI1Lll.ILL ill = illArrM10513l[i2];
                        c1058.m10504L11I(null);
                        i2++;
                        z = true;
                    }
                }
            } else {
                c1058.m10505LlLLL(element, c10582);
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return c1058;
    }
}
