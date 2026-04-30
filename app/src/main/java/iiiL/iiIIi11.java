package iiiL;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: renamed from: iiiL.iiIIi丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iiIIi11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIlii f30265IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f30266ILil = new HashMap();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m10475iILLL1(org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArr) {
            if (lil.mo14468lLi1LL() != 3 && !((ClasspathEntry) lil).llI()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Set m10474IiL(lIlii lilii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        org.greenrobot.eclipse.jdt.core.llI lliMo14478iILLL1;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (m10475iILLL1(lilArr) && (lliMo14478iILLL1 = lilii.mo14478iILLL1()) != null) {
            linkedHashSet.add(lliMo14478iILLL1.IL1Iii());
        }
        for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArr) {
            if (lil.mo14468lLi1LL() == 2) {
                LlIl.m10397IlLLl(lil.getPath(), true);
            }
        }
        return linkedHashSet;
    }

    public void I1I(String str, Consumer consumer, IUpdatableModule.UpdateKind updateKind) {
        IUpdatableModule.I1I i1i = (IUpdatableModule.I1I) this.f30266ILil.get(str);
        if (i1i == null) {
            Map map = this.f30266ILil;
            IUpdatableModule.I1I i1i2 = new IUpdatableModule.I1I();
            map.put(str, i1i2);
            i1i = i1i2;
        }
        i1i.ILil(updateKind, true).add(consumer);
    }

    public iiIIi11(lIlii lilii) {
        this.f30265IL1Iii = lilii;
    }

    public void Ilil(IUpdatableModule iUpdatableModule, IUpdatableModule.UpdateKind updateKind) {
        IUpdatableModule.I1I i1i;
        char[] cArrName = iUpdatableModule.name();
        if (cArrName != org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32416IiIllLI && (i1i = (IUpdatableModule.I1I) this.f30266ILil.get(String.valueOf(cArrName))) != null) {
            Iterator it = i1i.ILil(updateKind, false).iterator();
            while (it.hasNext()) {
                androidx.core.util.IL1Iii.IL1Iii(it.next()).accept(iUpdatableModule);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m10476IL(lIlii lilii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        Iterator it = m10474IiL(lilii, lilArr).iterator();
        while (it.hasNext()) {
            I1I((String) it.next(), new Consumer() { // from class: iiiL.I丨
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((IUpdatableModule) obj).ILil(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f18378l);
                }
            }, IUpdatableModule.UpdateKind.MODULE);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10477lLi1LL(org.greenrobot.eclipse.jdt.core.Lil lil) throws JavaModelException {
        for (Ll1 ll1 : lil.mo14465IiL()) {
            String name = ll1.getName();
            final String value = ll1.getValue();
            if (name.equals("add-exports")) {
                String[] strArrSplit = value.split(":");
                for (String str : strArrSplit) {
                    int iIndexOf = str.indexOf(47);
                    int iIndexOf2 = str.indexOf(61);
                    if (iIndexOf != -1 && iIndexOf2 != -1) {
                        I1I(str.substring(0, iIndexOf), new IUpdatableModule.IL1Iii(str.substring(iIndexOf + 1, iIndexOf2).toCharArray(), p046LIIi.ILil.m1962ili11(AbstractJsonLexerKt.COMMA, str.substring(iIndexOf2 + 1).toCharArray())), IUpdatableModule.UpdateKind.PACKAGE);
                    } else {
                        p172ll1lLI.LlLI1.m13636L111(2, "Invalid argument to add-exports: " + str);
                    }
                }
            } else if (name.equals("add-reads")) {
                String[] strArrSplit2 = value.split(":");
                for (String str2 : strArrSplit2) {
                    int iIndexOf3 = str2.indexOf(61);
                    if (iIndexOf3 != -1) {
                        I1I(str2.substring(0, iIndexOf3), new IUpdatableModule.ILil(str2.substring(iIndexOf3 + 1).toCharArray()), IUpdatableModule.UpdateKind.MODULE);
                    } else {
                        p172ll1lLI.LlLI1.m13636L111(2, "Invalid argument to add-reads: " + str2);
                    }
                }
            } else if (name.equals("module-main-class")) {
                org.greenrobot.eclipse.jdt.core.llI lliMo14478iILLL1 = this.f30265IL1Iii.mo14478iILLL1();
                if (lliMo14478iILLL1 != null) {
                    I1I(lliMo14478iILLL1.IL1Iii(), new Consumer() { // from class: iiiL.LlLiL丨L丨
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((IUpdatableModule) obj).mo14692IL(value.toCharArray());
                        }
                    }, IUpdatableModule.UpdateKind.MODULE);
                } else {
                    throw new JavaModelException((C1) new iI1iI(969));
                }
            } else {
                continue;
            }
        }
    }
}
