package p077Li1;

import LlIII.InterfaceC0066;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;
import p046LIIi.ILil;
import p077Li1.l1IIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class I11li1 implements l1IIi1.IL1Iii, InterfaceC0066 {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f2359IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public I1I f2360L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public l f2361LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f2362ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public char[] f2363;

    public static /* synthetic */ String ILil(String str) {
        return str;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public /* synthetic */ boolean mo2779LlLiLL(String str, Function function) {
        return llI.IL1Iii(this, str, function);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ l mo2780Ll1(char[] cArr) {
        return L111.ILil(this, cArr);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ boolean m2781L11I(char[] cArr) {
        return L111.m14693IL(this, cArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        I11li1 i11li1 = (I11li1) obj;
        String path = getPath();
        String path2 = i11li1.getPath();
        if (path == null) {
            if (path2 != null) {
                return false;
            }
        } else if (!path.equals(path2)) {
            return false;
        }
        return mo2783iILLL1() == i11li1.mo2783iILLL1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public /* synthetic */ l getModule() {
        return L111.IL1Iii(this);
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    public abstract String getPath();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract int mo2783iILLL1();

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public /* synthetic */ char[][] mo2784iil1() {
        return L111.I1I(this);
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public /* synthetic */ boolean mo2785ill() {
        return llI.ILil(this);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public char[][] m2789il(boolean z) {
        if (!z) {
            return null;
        }
        l lVar = this.f2361LlIl;
        return lVar != null ? new char[][]{lVar.name()} : new char[][]{ILL.f32416IiIllLI};
    }

    public List Ilil(Iterable iterable, Function function, Function function2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((String) function.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Collection m2778IiL(Set set, Collection collection, Function function) {
        Collection collectionIlil;
        if (collection != null) {
            HashSet hashSet = new HashSet(set);
            hashSet.retainAll(collection);
            collectionIlil = hashSet;
        } else {
            collectionIlil = Ilil(set, new Function() { // from class: L丨i1.iIi1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return I11li1.ILil((String) obj);
                }
            }, new Function() { // from class: L丨i1.iIlLiL
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return I11li1.I1I(this.f23463IL1Iii, (String) obj);
                }
            });
        }
        HashSet hashSet2 = new HashSet(collectionIlil);
        Iterator it = collectionIlil.iterator();
        while (it.hasNext()) {
            m2777IL((String) it.next(), hashSet2, function);
        }
        return hashSet2;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public Collection mo2782iIl1il(Collection collection, Function function) {
        l lVar = this.f2361LlIl;
        return lVar != null ? m2778IiL(Collections.singleton(String.valueOf(lVar.name())), collection, function) : Collections.EMPTY_LIST;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean mo2786lIIiIlL() {
        l lVar = this.f2361LlIl;
        if (lVar == null) {
            return false;
        }
        return lVar.mo2635();
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public Collection mo2787lIII(Collection collection) {
        return mo2782iIl1il(collection, new Function() { // from class: L丨i1.lI丨lii
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return I11li1.IL1Iii(this.f23466IL1Iii, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL1Iii m2788lLi1LL(String str) {
        if (this.f2360L11 == null) {
            return null;
        }
        char[] charArray = str.substring(0, str.length() - InterfaceC0066.f23175ILil.length).toCharArray();
        char c = File.separatorChar;
        if (c == '\\') {
            ILil.m1942ILLIi(charArray, c, IOUtils.DIR_SEPARATOR_UNIX);
        }
        return this.f2360L11.ILil(charArray);
    }

    public I11li1(I1I i1i, String str) {
        this.f2360L11 = i1i;
        this.f2359IIiI = str;
    }

    public static /* synthetic */ l I1I(I11li1 i11li1, String str) {
        i11li1.getClass();
        return i11li1.mo2780Ll1(str.toCharArray());
    }

    public static /* synthetic */ l IL1Iii(I11li1 i11li1, String str) {
        i11li1.getClass();
        return i11li1.mo2780Ll1(str.toCharArray());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2777IL(String str, Set set, Function function) {
        l lVarMo2780Ll1 = mo2780Ll1(str.toCharArray());
        if (lVarMo2780Ll1 != null) {
            for (l.IL1Iii iL1Iii : lVarMo2780Ll1.llliI()) {
                l lVar = (l) function.apply(new String(iL1Iii.name()));
                if (lVar != null) {
                    String strValueOf = String.valueOf(lVar.name());
                    if (set.add(strValueOf)) {
                        m2777IL(strValueOf, set, function);
                    }
                }
            }
        }
    }

    public int hashCode() {
        int iHashCode;
        int iMo2783iILLL1 = (mo2783iILLL1() + 31) * 31;
        String str = this.f2362ill;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return iMo2783iILLL1 + iHashCode;
    }

    @Override // p077Li1.l1IIi1.IL1Iii
    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean mo2790LLlI1(String str, String str2) {
        if (mo2791I1L11L(str, str2) != null) {
            return true;
        }
        return false;
    }
}
