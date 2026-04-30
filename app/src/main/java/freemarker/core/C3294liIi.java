package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.C1;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.SimpleSequence;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ListIterator;

/* JADX INFO: renamed from: freemarker.core.liIi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C3294liIi extends ii111i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int f14848I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ArrayList f29660LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ArrayList f14849iI1iI;

    /* JADX INFO: renamed from: freemarker.core.liIi$IL1Iii */
    public class IL1Iii implements C1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public freemarker.template.iIi1 f14850L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public HashMap f14852ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public freemarker.template.iIi1 f14853;

        /* JADX INFO: renamed from: freemarker.core.liIi$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1025IL1Iii implements C1.ILil {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final InterfaceC1030 f29662IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final InterfaceC1030 f29663ILil;

            /* JADX INFO: renamed from: freemarker.core.liIi$IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C1026IL1Iii implements C1.IL1Iii {

                /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
                public final L111 f29665IL1Iii;

                /* JADX INFO: renamed from: ILil, reason: collision with root package name */
                public final L111 f29666ILil;

                public C1026IL1Iii() {
                    this.f29665IL1Iii = C1025IL1Iii.this.f29662IL1Iii.next();
                    this.f29666ILil = C1025IL1Iii.this.f29663ILil.next();
                }

                @Override // freemarker.template.C1.IL1Iii
                public L111 getKey() {
                    return this.f29665IL1Iii;
                }

                @Override // freemarker.template.C1.IL1Iii
                public L111 getValue() {
                    return this.f29666ILil;
                }
            }

            public C1025IL1Iii() {
                this.f29662IL1Iii = IL1Iii.this.keys().iterator();
                this.f29663ILil = IL1Iii.this.values().iterator();
            }

            @Override // freemarker.template.C1.ILil
            public boolean hasNext() {
                return this.f29662IL1Iii.hasNext();
            }

            @Override // freemarker.template.C1.ILil
            public C1.IL1Iii next() {
                return new C1026IL1Iii();
            }
        }

        public IL1Iii(Environment environment) throws InvalidReferenceException {
            int i = 0;
            if (IIiI.m9933il(C3294liIi.this) >= IIiI.f15064IL) {
                this.f14852ill = new LinkedHashMap();
                while (i < C3294liIi.this.f14848I1L11L) {
                    ii111i ii111iVar = (ii111i) C3294liIi.this.f29660LLL.get(i);
                    ii111i ii111iVar2 = (ii111i) C3294liIi.this.f14849iI1iI.get(i);
                    String strMo9769iIl1il = ii111iVar.mo9769iIl1il(environment);
                    L111 l111M9833i11LL = ii111iVar2.m9833i11LL(environment);
                    if (environment == null || !environment.lI1I1()) {
                        ii111iVar2.lL(l111M9833i11LL, environment);
                    }
                    this.f14852ill.put(strMo9769iIl1il, l111M9833i11LL);
                    i++;
                }
                return;
            }
            this.f14852ill = new HashMap();
            ArrayList arrayList = new ArrayList(C3294liIi.this.f14848I1L11L);
            ArrayList arrayList2 = new ArrayList(C3294liIi.this.f14848I1L11L);
            while (i < C3294liIi.this.f14848I1L11L) {
                ii111i ii111iVar3 = (ii111i) C3294liIi.this.f29660LLL.get(i);
                ii111i ii111iVar4 = (ii111i) C3294liIi.this.f14849iI1iI.get(i);
                String strMo9769iIl1il2 = ii111iVar3.mo9769iIl1il(environment);
                L111 l111M9833i11LL2 = ii111iVar4.m9833i11LL(environment);
                if (environment == null || !environment.lI1I1()) {
                    ii111iVar4.lL(l111M9833i11LL2, environment);
                }
                this.f14852ill.put(strMo9769iIl1il2, l111M9833i11LL2);
                arrayList.add(strMo9769iIl1il2);
                arrayList2.add(l111M9833i11LL2);
                i++;
            }
            this.f14853 = new CollectionAndSequence(new SimpleSequence(arrayList));
            this.f14850L11 = new CollectionAndSequence(new SimpleSequence(arrayList2));
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            return (L111) this.f14852ill.get(str);
        }

        @Override // freemarker.template.l
        public boolean isEmpty() {
            return C3294liIi.this.f14848I1L11L == 0;
        }

        @Override // freemarker.template.C1
        public C1.ILil keyValuePairIterator() {
            return new C1025IL1Iii();
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 keys() {
            if (this.f14853 == null) {
                this.f14853 = new CollectionAndSequence(new SimpleSequence(this.f14852ill.keySet()));
            }
            return this.f14853;
        }

        @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            return C3294liIi.this.f14848I1L11L;
        }

        public String toString() {
            return C3294liIi.this.mo9438L111();
        }

        @Override // freemarker.template.LlLLL
        public freemarker.template.iIi1 values() {
            if (this.f14850L11 == null) {
                this.f14850L11 = new CollectionAndSequence(new SimpleSequence(this.f14852ill.values()));
            }
            return this.f14850L11;
        }
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    private void m9782IillIi(int i) {
        if (i >= this.f14848I1L11L * 2) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return new IL1Iii(environment);
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        if (this.f14952lliiI1 != null) {
            return true;
        }
        for (int i = 0; i < this.f14848I1L11L; i++) {
            ii111i ii111iVar = (ii111i) this.f29660LLL.get(i);
            ii111i ii111iVar2 = (ii111i) this.f14849iI1iI.get(i);
            if (!ii111iVar.ILI1Ll() || !ii111iVar2.ILI1Ll()) {
                return false;
            }
        }
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < this.f14848I1L11L; i++) {
            ii111i ii111iVar = (ii111i) this.f29660LLL.get(i);
            ii111i ii111iVar2 = (ii111i) this.f14849iI1iI.get(i);
            sb.append(ii111iVar.mo9438L111());
            sb.append(": ");
            sb.append(ii111iVar2.mo9438L111());
            if (i != this.f14848I1L11L - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "{...}";
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        ArrayList arrayList = (ArrayList) this.f29660LLL.clone();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.set(((ii111i) listIterator.next()).I1IILIIL(str, ii111iVar, iL1Iii));
        }
        ArrayList arrayList2 = (ArrayList) this.f14849iI1iI.clone();
        ListIterator listIterator2 = arrayList2.listIterator();
        while (listIterator2.hasNext()) {
            listIterator2.set(((ii111i) listIterator2.next()).I1IILIIL(str, ii111iVar, iL1Iii));
        }
        return new C3294liIi(arrayList, arrayList2);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return this.f14848I1L11L * 2;
    }

    public C3294liIi(ArrayList arrayList, ArrayList arrayList2) {
        this.f29660LLL = arrayList;
        this.f14849iI1iI = arrayList2;
        this.f14848I1L11L = arrayList.size();
        arrayList.trimToSize();
        arrayList2.trimToSize();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        m9782IillIi(i);
        if (i % 2 == 0) {
            return C3310ILlLl.f14914iILLL1;
        }
        return C3310ILlLl.f14920lLi1LL;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        ArrayList arrayList;
        m9782IillIi(i);
        if (i % 2 == 0) {
            arrayList = this.f29660LLL;
        } else {
            arrayList = this.f14849iI1iI;
        }
        return arrayList.get(i / 2);
    }
}
