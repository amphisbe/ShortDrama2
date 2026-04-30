package freemarker.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.thinkup.core.common.n.mo;
import freemarker.core.IlLLII1I;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I11IIi {

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$I1I */
    public static abstract class I1I extends freemarker.core.iIi1 {

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public final int f29482iIilII1;

        public final L111 IIi1II(InterfaceC3345ill interfaceC3345ill, Environment environment) throws TemplateModelException {
            L111 l111 = null;
            for (int i = 0; i < interfaceC3345ill.size(); i++) {
                L111 l1112 = interfaceC3345ill.get(i);
                if (l1112 != null && (l111 == null || ililL1L1.m9627il(l1112, null, this.f29482iIilII1, null, l111, null, this, true, false, false, false, environment))) {
                    l111 = l1112;
                }
            }
            return l111;
        }

        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws _TemplateModelException, NonSequenceOrCollectionException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if (l111M9833i11LL instanceof freemarker.template.iIi1) {
                I11IIi.m9416IL(l111M9833i11LL);
                return m9419iliiL((freemarker.template.iIi1) l111M9833i11LL, environment);
            }
            if (l111M9833i11LL instanceof InterfaceC3345ill) {
                return IIi1II((InterfaceC3345ill) l111M9833i11LL, environment);
            }
            throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
        }

        public I1I(int i) {
            this.f29482iIilII1 = i;
        }

        @Override // freemarker.core.iIi1
        /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
        public void mo9418Li1IL1(ii111i ii111iVar) {
            super.mo9418Li1IL1(ii111iVar);
            ii111iVar.mo9434lIIiIlL();
        }

        /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
        public final L111 m9419iliiL(freemarker.template.iIi1 iii1, Environment environment) throws TemplateModelException {
            Environment environment2;
            InterfaceC1030 it = iii1.iterator();
            L111 l111 = null;
            while (it.hasNext()) {
                L111 next = it.next();
                if (next != null) {
                    if (l111 != null) {
                        environment2 = environment;
                        if (ililL1L1.m9627il(next, null, this.f29482iIilII1, null, l111, null, this, true, false, false, false, environment2)) {
                        }
                    } else {
                        environment2 = environment;
                    }
                    l111 = next;
                } else {
                    environment2 = environment;
                }
                environment = environment2;
            }
            return l111;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C3237ILl extends LL1IL {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$IL丨丨l$IL1Iii */
        public static class IL1Iii implements InterfaceC3345ill {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final InterfaceC3345ill f14534ill;

            @Override // freemarker.template.InterfaceC3345ill
            public L111 get(int i) {
                return this.f14534ill.get((r0.size() - 1) - i);
            }

            @Override // freemarker.template.InterfaceC3345ill
            public int size() {
                return this.f14534ill.size();
            }

            public IL1Iii(InterfaceC3345ill interfaceC3345ill) {
                this.f14534ill = interfaceC3345ill;
            }
        }

        @Override // freemarker.core.LL1IL
        /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
        public L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill) {
            return interfaceC3345ill instanceof IL1Iii ? ((IL1Iii) interfaceC3345ill).f14534ill : new IL1Iii(interfaceC3345ill);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$I丨L, reason: invalid class name */
    public static class IL extends LL1IL {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$I丨L$IL1Iii */
        public class IL1Iii implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final InterfaceC3345ill f14535ill;

            public IL1Iii(InterfaceC3345ill interfaceC3345ill) {
                this.f14535ill = interfaceC3345ill;
            }

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public Object IL1Iii(List list) throws TemplateModelException {
                IL.this.m9551IillIi(list, 1, 2);
                int iIntValue = IL.this.m9549iil1(list, 0).intValue();
                if (iIntValue < 1) {
                    throw new _TemplateModelException("The 1st argument to ?", IL.this.f14705iI1iI, " (...) must be at least 1.");
                }
                return new ILil(this.f14535ill, iIntValue, list.size() > 1 ? (L111) list.get(1) : null);
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$I丨L$ILil */
        public static class ILil implements InterfaceC3345ill {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final L111 f14537L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final int f14538LlIl;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final InterfaceC3345ill f14539ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final int f14540;

            /* JADX INFO: renamed from: freemarker.core.I11II丨i$I丨L$ILil$IL1Iii */
            public class IL1Iii implements InterfaceC3345ill {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final int f14542ill;

                /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
                public final /* synthetic */ int f14543;

                public IL1Iii(int i) {
                    this.f14543 = i;
                    this.f14542ill = i * ILil.this.f14540;
                }

                @Override // freemarker.template.InterfaceC3345ill
                public L111 get(int i) {
                    int i2 = this.f14542ill + i;
                    if (i2 < ILil.this.f14539ill.size()) {
                        return ILil.this.f14539ill.get(i2);
                    }
                    if (i2 < ILil.this.f14538LlIl * ILil.this.f14540) {
                        return ILil.this.f14537L11;
                    }
                    return null;
                }

                @Override // freemarker.template.InterfaceC3345ill
                public int size() {
                    return (ILil.this.f14537L11 != null || this.f14543 + 1 < ILil.this.f14538LlIl) ? ILil.this.f14540 : ILil.this.f14539ill.size() - this.f14542ill;
                }
            }

            public ILil(InterfaceC3345ill interfaceC3345ill, int i, L111 l111) {
                this.f14539ill = interfaceC3345ill;
                this.f14540 = i;
                this.f14537L11 = l111;
                this.f14538LlIl = ((interfaceC3345ill.size() + i) - 1) / i;
            }

            @Override // freemarker.template.InterfaceC3345ill
            public L111 get(int i) {
                if (i >= this.f14538LlIl) {
                    return null;
                }
                return new IL1Iii(i);
            }

            @Override // freemarker.template.InterfaceC3345ill
            public int size() {
                return this.f14538LlIl;
            }
        }

        @Override // freemarker.core.LL1IL
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill) {
            return new IL1Iii(interfaceC3345ill);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$I丨iL, reason: invalid class name */
    public static class IiL extends freemarker.core.iIi1 {
        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws NonSequenceOrCollectionException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if ((l111M9833i11LL instanceof InterfaceC3345ill) && !I11IIi.Ilil(l111M9833i11LL)) {
                return IIi1II((InterfaceC3345ill) l111M9833i11LL);
            }
            if (l111M9833i11LL instanceof freemarker.template.iIi1) {
                return m9426iliiL((freemarker.template.iIi1) l111M9833i11LL);
            }
            throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
        }

        public final L111 IIi1II(InterfaceC3345ill interfaceC3345ill) {
            if (interfaceC3345ill.size() == 0) {
                return null;
            }
            return interfaceC3345ill.get(0);
        }

        @Override // freemarker.core.iIi1
        /* JADX INFO: renamed from: Li1丨IL1 */
        public void mo9418Li1IL1(ii111i ii111iVar) {
            super.mo9418Li1IL1(ii111iVar);
            ii111iVar.mo9434lIIiIlL();
        }

        /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
        public final L111 m9426iliiL(freemarker.template.iIi1 iii1) throws TemplateModelException {
            InterfaceC1030 it = iii1.iterator();
            if (!it.hasNext()) {
                return null;
            }
            return it.next();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$Lil */
    public static class Lil extends AbstractC3339LLlI1 {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$Lil$IL1Iii */
        public class IL1Iii implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public freemarker.template.iIi1 f14545ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public Environment f14546;

            public IL1Iii(freemarker.template.iIi1 iii1, Environment environment) {
                this.f14545ill = iii1;
                this.f14546 = environment;
            }

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public Object IL1Iii(List list) throws TemplateModelException {
                Lil.this.li(list, 1);
                int i = 0;
                L111 l111 = (L111) list.get(0);
                InterfaceC1030 it = this.f14545ill.iterator();
                while (it.hasNext()) {
                    if (I11IIi.m9417lLi1LL(i, it.next(), l111, this.f14546)) {
                        return freemarker.template.lIlii.f15111iILLL1;
                    }
                    i++;
                }
                return freemarker.template.lIlii.f15112lLi1LL;
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$Lil$ILil */
        public class ILil implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public InterfaceC3345ill f14548ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public Environment f14549;

            public ILil(InterfaceC3345ill interfaceC3345ill, Environment environment) {
                this.f14548ill = interfaceC3345ill;
                this.f14549 = environment;
            }

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public Object IL1Iii(List list) throws TemplateModelException {
                Lil.this.li(list, 1);
                L111 l111 = (L111) list.get(0);
                int size = this.f14548ill.size();
                for (int i = 0; i < size; i++) {
                    if (I11IIi.m9417lLi1LL(i, this.f14548ill.get(i), l111, this.f14549)) {
                        return freemarker.template.lIlii.f15111iILLL1;
                    }
                }
                return freemarker.template.lIlii.f15112lLi1LL;
            }
        }

        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws NonSequenceOrCollectionException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if ((l111M9833i11LL instanceof InterfaceC3345ill) && !I11IIi.Ilil(l111M9833i11LL)) {
                return new ILil((InterfaceC3345ill) l111M9833i11LL, environment);
            }
            if (l111M9833i11LL instanceof freemarker.template.iIi1) {
                return new IL1Iii((freemarker.template.iIi1) l111M9833i11LL, environment);
            }
            throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
        }

        @Override // freemarker.core.AbstractC3339LLlI1
        /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
        public void mo9427iliiL() {
            this.f29568LLL.mo9434lIIiIlL();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$LlLI1 */
    public static class LlLI1 extends AbstractC3339LLlI1 {

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public boolean f29483iIilII1;

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$LlLI1$IL1Iii */
        public class IL1Iii implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Environment f14550L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final InterfaceC3345ill f14552ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final freemarker.template.iIi1 f14553;

            public int I1I(L111 l111) {
                return m9430iILLL1(l111, 0, Integer.MAX_VALUE);
            }

            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
            public int m9430iILLL1(L111 l111, int i, int i2) throws TemplateModelException {
                int i3 = -1;
                if (i2 < 0) {
                    return -1;
                }
                InterfaceC1030 it = this.f14553.iterator();
                for (int i4 = 0; it.hasNext() && i4 <= i2; i4++) {
                    L111 next = it.next();
                    if (i4 >= i && I11IIi.m9417lLi1LL(i4, next, l111, this.f14550L11)) {
                        if (LlLI1.this.f29483iIilII1) {
                            return i4;
                        }
                        i3 = i4;
                    }
                }
                return i3;
            }

            public IL1Iii(Environment environment) throws NonSequenceOrCollectionException {
                L111 l111M9833i11LL = LlLI1.this.f29568LLL.m9833i11LL(environment);
                freemarker.template.iIi1 iii1 = null;
                InterfaceC3345ill interfaceC3345ill = (!(l111M9833i11LL instanceof InterfaceC3345ill) || I11IIi.Ilil(l111M9833i11LL)) ? null : (InterfaceC3345ill) l111M9833i11LL;
                this.f14552ill = interfaceC3345ill;
                if (interfaceC3345ill == null && (l111M9833i11LL instanceof freemarker.template.iIi1)) {
                    iii1 = (freemarker.template.iIi1) l111M9833i11LL;
                }
                this.f14553 = iii1;
                if (interfaceC3345ill == null && iii1 == null) {
                    throw new NonSequenceOrCollectionException(LlLI1.this.f29568LLL, l111M9833i11LL, environment);
                }
                this.f14550L11 = environment;
            }

            public final int ILL(L111 l111, int i) throws TemplateModelException {
                int size = this.f14552ill.size();
                if (!LlLI1.this.f29483iIilII1) {
                    if (i >= size) {
                        i = size - 1;
                    }
                    if (i < 0) {
                        return -1;
                    }
                } else {
                    if (i >= size) {
                        return -1;
                    }
                    if (i < 0) {
                        i = 0;
                    }
                }
                return m9429Ll1(l111, i, size);
            }

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public int m9428IiL(L111 l111) throws TemplateModelException {
                int size = this.f14552ill.size();
                return m9429Ll1(l111, LlLI1.this.f29483iIilII1 ? 0 : size - 1, size);
            }

            /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
            public final int m9429Ll1(L111 l111, int i, int i2) {
                if (LlLI1.this.f29483iIilII1) {
                    while (i < i2) {
                        if (I11IIi.m9417lLi1LL(i, this.f14552ill.get(i), l111, this.f14550L11)) {
                            return i;
                        }
                        i++;
                    }
                    return -1;
                }
                while (i >= 0) {
                    if (I11IIi.m9417lLi1LL(i, this.f14552ill.get(i), l111, this.f14550L11)) {
                        return i;
                    }
                    i--;
                }
                return -1;
            }

            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
            public int m9431lLi1LL(L111 l111, int i) {
                return LlLI1.this.f29483iIilII1 ? m9430iILLL1(l111, i, Integer.MAX_VALUE) : m9430iILLL1(l111, 0, i);
            }

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public final Object IL1Iii(List list) throws TemplateModelException {
                int iI1I;
                int size = list.size();
                LlLI1.this.lI1I1(size, 1, 2);
                L111 l111 = (L111) list.get(0);
                if (size > 1) {
                    int iIntValue = LlLI1.this.m9549iil1(list, 1).intValue();
                    if (this.f14552ill != null) {
                        iI1I = ILL(l111, iIntValue);
                    } else {
                        iI1I = m9431lLi1LL(l111, iIntValue);
                    }
                } else if (this.f14552ill != null) {
                    iI1I = m9428IiL(l111);
                } else {
                    iI1I = I1I(l111);
                }
                if (iI1I == -1) {
                    return li1.llliI.f17023lLi1LL;
                }
                return new SimpleNumber(iI1I);
            }
        }

        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) {
            return new IL1Iii(environment);
        }

        @Override // freemarker.core.AbstractC3339LLlI1
        /* JADX INFO: renamed from: il丨iiL丨 */
        public void mo9427iliiL() {
            this.f29568LLL.mo9434lIIiIlL();
        }

        public LlLI1(boolean z) {
            this.f29483iIilII1 = z;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$Ll丨1, reason: invalid class name */
    public static class Ll1 extends I1I {
        public Ll1() {
            super(4);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends AbstractC3339LLlI1 {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$L丨1丨1丨I$IL1Iii */
        public class IL1Iii implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final Environment f14555ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final freemarker.template.iIi1 f14556;

            public IL1Iii(Environment environment, freemarker.template.iIi1 iii1) {
                this.f14555ill = environment;
                this.f14556 = iii1;
            }

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public Object IL1Iii(List list) throws TemplateModelException {
                L11I.this.m9551IillIi(list, 1, 3);
                String strLLIL1 = L11I.this.lLIL1(list, 0);
                String strM9550ILI = L11I.this.m9550ILI(list, 1);
                String strM9550ILI2 = L11I.this.m9550ILI(list, 2);
                StringBuilder sb = new StringBuilder();
                InterfaceC1030 it = this.f14556.iterator();
                boolean z = false;
                int i = 0;
                while (it.hasNext()) {
                    L111 next = it.next();
                    if (next != null) {
                        if (z) {
                            sb.append(strLLIL1);
                        } else {
                            z = true;
                        }
                        try {
                            sb.append(ililL1L1.m9622iILLL1(next, null, null, this.f14555ill));
                        } catch (TemplateException e) {
                            throw new _TemplateModelException(e, "\"?", L11I.this.f14705iI1iI, "\" failed at index ", Integer.valueOf(i), " with this error:\n\n", "---begin-message---\n", new LiI1III(e), "\n---end-message---");
                        }
                    }
                    i++;
                }
                if (z) {
                    if (strM9550ILI2 != null) {
                        sb.append(strM9550ILI2);
                    }
                } else if (strM9550ILI != null) {
                    sb.append(strM9550ILI);
                }
                return new SimpleScalar(sb.toString());
            }
        }

        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws _TemplateModelException, NonSequenceOrCollectionException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if (l111M9833i11LL instanceof freemarker.template.iIi1) {
                I11IIi.m9416IL(l111M9833i11LL);
                return new IL1Iii(environment, (freemarker.template.iIi1) l111M9833i11LL);
            }
            if (l111M9833i11LL instanceof InterfaceC3345ill) {
                return new IL1Iii(environment, new CollectionAndSequence((InterfaceC3345ill) l111M9833i11LL));
            }
            throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
        }

        @Override // freemarker.core.AbstractC3339LLlI1
        /* JADX INFO: renamed from: il丨iiL丨 */
        public void mo9427iliiL() {
            this.f29568LLL.mo9434lIIiIlL();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$iIi1 */
    public static class iIi1 extends lIlii {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$iIi1$IL1Iii */
        public class IL1Iii implements freemarker.template.LL1IL {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public InterfaceC3345ill f14557ill;

            @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
            public Object IL1Iii(List list) throws TemplateModelException {
                String[] strArr;
                if (list.size() < 1) {
                    throw AbstractC3317LI.m9824il("?" + iIi1.this.f14705iI1iI, list.size(), 1);
                }
                Object obj = list.get(0);
                if (obj instanceof LIll) {
                    strArr = new String[]{((LIll) obj).getAsString()};
                } else {
                    if (!(obj instanceof InterfaceC3345ill)) {
                        throw new _TemplateModelException("The argument to ?", iIi1.this.f14705iI1iI, "(key) must be a string (the name of the subvariable), or a sequence of strings (the \"path\" to the subvariable).");
                    }
                    InterfaceC3345ill interfaceC3345ill = (InterfaceC3345ill) obj;
                    int size = interfaceC3345ill.size();
                    String[] strArr2 = new String[size];
                    for (int i = 0; i < size; i++) {
                        L111 l111 = interfaceC3345ill.get(i);
                        try {
                            strArr2[i] = ((LIll) l111).getAsString();
                        } catch (ClassCastException unused) {
                            if (!(l111 instanceof LIll)) {
                                throw new _TemplateModelException("The argument to ?", iIi1.this.f14705iI1iI, "(key), when it's a sequence, must be a sequence of strings, but the item at index ", Integer.valueOf(i), " is not a string.");
                            }
                        }
                    }
                    strArr = strArr2;
                }
                return lIlii.m9433i(this.f14557ill, strArr);
            }

            public IL1Iii(InterfaceC3345ill interfaceC3345ill) {
                this.f14557ill = interfaceC3345ill;
            }
        }

        @Override // freemarker.core.I11IIi.lIlii, freemarker.core.LL1IL
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill) {
            return new IL1Iii(interfaceC3345ill);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$lIi丨I, reason: invalid class name */
    public static class lIiI extends I1I {
        public lIiI() {
            super(3);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii, reason: invalid class name */
    public static class lIlii extends LL1IL {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii$I1I */
        public static class I1I {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public Object f29486IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public Object f29487ILil;

            public I1I(Object obj, Object obj2) {
                this.f29486IL1Iii = obj;
                this.f29487ILil = obj2;
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii$IL1Iii */
        public static class IL1Iii implements Comparator, Serializable {
            public IL1Iii() {
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                boolean zBooleanValue = ((Boolean) ((I1I) obj).f29486IL1Iii).booleanValue();
                boolean zBooleanValue2 = ((Boolean) ((I1I) obj2).f29486IL1Iii).booleanValue();
                return zBooleanValue ? !zBooleanValue2 ? 1 : 0 : zBooleanValue2 ? -1 : 0;
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii$ILil */
        public static class ILil implements Comparator, Serializable {
            public ILil() {
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return ((Date) ((I1I) obj).f29486IL1Iii).compareTo((Date) ((I1I) obj2).f29486IL1Iii);
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii$I丨L, reason: invalid class name */
        public static class IL implements Comparator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public Collator f14571ill;

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return this.f14571ill.compare(((I1I) obj).f29486IL1Iii, ((I1I) obj2).f29486IL1Iii);
            }

            public IL(Collator collator) {
                this.f14571ill = collator;
            }
        }

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$lI丨lii$l丨Li1LL, reason: invalid class name */
        public static class lLi1LL implements Comparator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public freemarker.core.IL f14572ill;

            public lLi1LL(freemarker.core.IL il2) {
                this.f14572ill = il2;
            }

            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                try {
                    return this.f14572ill.mo9499IL((Number) ((I1I) obj).f29486IL1Iii, (Number) ((I1I) obj2).f29486IL1Iii);
                } catch (TemplateException e) {
                    throw new ClassCastException("Failed to compare numbers: " + e);
                }
            }
        }

        @Override // freemarker.core.LL1IL
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill) {
            return m9433i(interfaceC3345ill, null);
        }

        public static TemplateModelException IIi1II(int i, String str, String str2, int i2, L111 l111) {
            String str3;
            String str4;
            if (i == 0) {
                str3 = "value";
                str4 = "values";
            } else {
                str3 = "key value";
                str4 = "key values";
            }
            return new _TemplateModelException(m9432IL11L(i, i2), "All ", str4, " in the sequence must be ", str2, ", because the first ", str3, " was that. However, the ", str3, " of the current item isn't a ", str, " but a ", new C3275iilIl(l111), mo.ono);
        }

        /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
        public static Object[] m9432IL11L(int i, int i2) {
            return new Object[]{i == 0 ? "?sort" : "?sort_by(...)", " failed at sequence index ", Integer.valueOf(i2), i2 == 0 ? ": " : " (0-based): "};
        }

        public static Object[] L1li1(int i) {
            return new Object[]{i == 0 ? "?sort" : "?sort_by(...)", " failed: "};
        }

        /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
        public static InterfaceC3345ill m9433i(InterfaceC3345ill interfaceC3345ill, String[] strArr) throws TemplateModelException {
            char c;
            char c2;
            char c3;
            int size = interfaceC3345ill.size();
            if (size == 0) {
                return interfaceC3345ill;
            }
            ArrayList arrayList = new ArrayList(size);
            int length = strArr == null ? 0 : strArr.length;
            Comparator iL1Iii = null;
            char c4 = 0;
            for (int i = 0; i < size; i++) {
                L111 l111 = interfaceC3345ill.get(i);
                L111 l1112 = l111;
                for (int i2 = 0; i2 < length; i2++) {
                    try {
                        c3 = 2;
                    } catch (ClassCastException e) {
                        e = e;
                        c3 = 2;
                    }
                    try {
                        l1112 = ((l) l1112).get(strArr[i2]);
                        if (l1112 == null) {
                            throw new _TemplateModelException(m9432IL11L(length, i), "The " + IIi.llI(strArr[i2]), " subvariable was null or missing.");
                        }
                    } catch (ClassCastException e2) {
                        e = e2;
                        if (l1112 instanceof l) {
                            throw e;
                        }
                        Object[] objArrM9432IL11L = m9432IL11L(length, i);
                        String str = i2 == 0 ? "Sequence items must be hashes when using ?sort_by. " : "The " + IIi.llI(strArr[i2 - 1]);
                        IllIli1 illIli1 = new IllIli1(strArr[i2]);
                        Object[] objArr = new Object[6];
                        objArr[0] = objArrM9432IL11L;
                        objArr[1] = str;
                        objArr[c3] = " subvariable is not a hash, so ?sort_by ";
                        objArr[3] = "can't proceed with getting the ";
                        objArr[4] = illIli1;
                        objArr[5] = " subvariable.";
                        throw new _TemplateModelException(objArr);
                    }
                }
                if (c4 == 0) {
                    if (l1112 instanceof LIll) {
                        iL1Iii = new IL(Environment.LLii1I().m9408IiL());
                        c2 = 1;
                        c4 = 1;
                    } else if (l1112 instanceof freemarker.template.IIi) {
                        iL1Iii = new lLi1LL(Environment.LLii1I().Lil());
                        c2 = 1;
                        c = 2;
                        c4 = 2;
                    } else {
                        if (l1112 instanceof freemarker.template.I11li1) {
                            iL1Iii = new ILil();
                            c4 = 3;
                        } else {
                            if (!(l1112 instanceof freemarker.template.lIlii)) {
                                throw new _TemplateModelException(m9432IL11L(length, i), "Values used for sorting must be numbers, strings, date/times or booleans.");
                            }
                            iL1Iii = new IL1Iii();
                            c4 = 4;
                        }
                        c2 = 1;
                    }
                    c = 2;
                } else {
                    c = 2;
                    c2 = 1;
                }
                if (c4 == c2) {
                    try {
                        arrayList.add(new I1I(((LIll) l1112).getAsString(), l111));
                    } catch (ClassCastException e3) {
                        if (l1112 instanceof LIll) {
                            throw e3;
                        }
                        throw IIi1II(length, "string", "strings", i, l1112);
                    }
                } else if (c4 == c) {
                    try {
                        arrayList.add(new I1I(((freemarker.template.IIi) l1112).getAsNumber(), l111));
                    } catch (ClassCastException unused) {
                        if (!(l1112 instanceof freemarker.template.IIi)) {
                            throw IIi1II(length, "number", "numbers", i, l1112);
                        }
                    }
                } else if (c4 == 3) {
                    try {
                        arrayList.add(new I1I(((freemarker.template.I11li1) l1112).mo1758il(), l111));
                    } catch (ClassCastException unused2) {
                        if (!(l1112 instanceof freemarker.template.I11li1)) {
                            throw IIi1II(length, "date/time", "date/times", i, l1112);
                        }
                    }
                } else {
                    if (c4 != 4) {
                        throw new BugException("Unexpected key type");
                    }
                    try {
                        arrayList.add(new I1I(Boolean.valueOf(((freemarker.template.lIlii) l1112).getAsBoolean()), l111));
                    } catch (ClassCastException unused3) {
                        if (!(l1112 instanceof freemarker.template.lIlii)) {
                            throw IIi1II(length, TypedValues.Custom.S_BOOLEAN, "booleans", i, l1112);
                        }
                    }
                }
            }
            try {
                Collections.sort(arrayList, iL1Iii);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.set(i3, ((I1I) arrayList.get(i3)).f29487ILil);
                }
                return new freemarker.template.llI(arrayList);
            } catch (Exception e4) {
                throw new _TemplateModelException(e4, L1li1(length), "Unexpected error while sorting:" + e4);
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$ll丨L1ii, reason: invalid class name */
    public static class llL1ii extends freemarker.core.iIi1 {

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public boolean f29488iIilII1;

        @Override // freemarker.core.ii111i
        /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
        public void mo9434lIIiIlL() {
            this.f29488iIilII1 = true;
        }

        @Override // freemarker.core.ii111i
        public L111 I1(Environment environment) throws TemplateModelException, NonSequenceOrCollectionException {
            L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
            if ((l111M9833i11LL instanceof InterfaceC3345ill) && !I11IIi.Ilil(l111M9833i11LL)) {
                return l111M9833i11LL;
            }
            if (!(l111M9833i11LL instanceof freemarker.template.iIi1)) {
                throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
            }
            freemarker.template.iIi1 iii1 = (freemarker.template.iIi1) l111M9833i11LL;
            if (this.f29488iIilII1) {
                return iii1 instanceof C1lIii ? ((C1lIii) iii1).m9894IiL() : iii1 instanceof freemarker.template.iIlLiL ? new LLi(new C3298li1(iii1), (freemarker.template.iIlLiL) iii1, true) : new i11LI(new C3298li1(iii1), true);
            }
            SimpleSequence simpleSequence = iii1 instanceof freemarker.template.iIlLiL ? new SimpleSequence(((freemarker.template.iIlLiL) iii1).size()) : new SimpleSequence();
            InterfaceC1030 it = iii1.iterator();
            while (it.hasNext()) {
                simpleSequence.add(it.next());
            }
            return simpleSequence;
        }

        @Override // freemarker.core.iIi1
        /* JADX INFO: renamed from: Li1丨IL1 */
        public void mo9418Li1IL1(ii111i ii111iVar) {
            super.mo9418Li1IL1(ii111iVar);
            ii111iVar.mo9434lIIiIlL();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m9417lLi1LL(int i, L111 l111, L111 l1112, Environment environment) throws _TemplateModelException {
        try {
            return ililL1L1.m9627il(l111, null, 1, null, l1112, null, null, false, true, true, true, environment);
        } catch (TemplateException e) {
            throw new _TemplateModelException(e, "This error has occurred when comparing sequence item at 0-based index ", Integer.valueOf(i), " to the searched item:\n", new Li(e));
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$ILL */
    public static class ILL extends IlLLII1I {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$ILL$IL1Iii */
        public class IL1Iii implements InterfaceC1030 {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ Environment f14530L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ InterfaceC1030 f14532ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ IlLLII1I.IL1Iii f14533;

            public IL1Iii(InterfaceC1030 interfaceC1030, IlLLII1I.IL1Iii iL1Iii, Environment environment) {
                this.f14532ill = interfaceC1030;
                this.f14533 = iL1Iii;
                this.f14530L11 = environment;
            }

            @Override // freemarker.template.InterfaceC1030
            public boolean hasNext() {
                return this.f14532ill.hasNext();
            }

            @Override // freemarker.template.InterfaceC1030
            public L111 next() throws _TemplateModelException {
                try {
                    return ILL.this.m9421iLI(this.f14532ill, this.f14533, this.f14530L11);
                } catch (TemplateException e) {
                    throw new _TemplateModelException(e, this.f14530L11, "Failed to transform element");
                }
            }
        }

        @Override // freemarker.core.IlLLII1I
        /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
        public L111 mo9420I11IIi(InterfaceC1030 interfaceC1030, L111 l111, boolean z, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            if (!m9489li1Ii1i()) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC1030.hasNext()) {
                        arrayList.add(m9421iLI(interfaceC1030, iL1Iii, environment));
                    }
                    return new freemarker.template.llI(arrayList);
                }
                throw AbstractC3317LI.m9822llL1ii(this);
            }
            IL1Iii iL1Iii2 = new IL1Iii(interfaceC1030, iL1Iii, environment);
            if (l111 instanceof freemarker.template.iIlLiL) {
                return new LLi(iL1Iii2, (freemarker.template.iIlLiL) l111, z);
            }
            if (l111 instanceof InterfaceC3345ill) {
                return new L11Li(iL1Iii2, (InterfaceC3345ill) l111);
            }
            return new i11LI(iL1Iii2, z);
        }

        /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
        public final L111 m9421iLI(InterfaceC1030 interfaceC1030, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            L111 l111IL1Iii = iL1Iii.IL1Iii(interfaceC1030.next(), environment);
            if (l111IL1Iii != null) {
                return l111IL1Iii;
            }
            throw new _TemplateModelException(m9487IL1iLI(), environment, "The element mapper function has returned no return value (has returned null).");
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$ILil */
    public static abstract class ILil extends IlLLII1I {
        public ILil() {
        }

        public final boolean lI11lLL(L111 l111, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            L111 l111IL1Iii = iL1Iii.IL1Iii(l111, environment);
            if (!(l111IL1Iii instanceof freemarker.template.lIlii)) {
                if (l111IL1Iii == null) {
                    throw new _TemplateModelException(m9487IL1iLI(), environment, "The filter expression has returned no value (has returned null), rather than a boolean.");
                }
                throw new _TemplateModelException(m9487IL1iLI(), environment, "The filter expression had to return a boolean value, but it returned ", new iL1II(new C3275iilIl(l111IL1Iii)), " instead.");
            }
            return ((freemarker.template.lIlii) l111IL1Iii).getAsBoolean();
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$iIlLiL */
    public static class iIlLiL extends ILil {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$iIlLiL$IL1Iii */
        public class IL1Iii implements InterfaceC1030 {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ IlLLII1I.IL1Iii f14559IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public boolean f14560L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ InterfaceC1030 f14561LlIl;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public boolean f14562ill;

            /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
            public final /* synthetic */ Environment f14563lliiI1;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public L111 f14564;

            public IL1Iii(InterfaceC1030 interfaceC1030, IlLLII1I.IL1Iii iL1Iii, Environment environment) {
                this.f14561LlIl = interfaceC1030;
                this.f14559IIiI = iL1Iii;
                this.f14563lliiI1 = environment;
            }

            private void IL1Iii() throws TemplateModelException {
                if (this.f14562ill) {
                    return;
                }
                if (this.f14561LlIl.hasNext()) {
                    L111 next = this.f14561LlIl.next();
                    try {
                        if (iIlLiL.this.lI11lLL(next, this.f14559IIiI, this.f14563lliiI1)) {
                            this.f14564 = next;
                        } else {
                            this.f14560L11 = true;
                            this.f14564 = null;
                        }
                    } catch (TemplateException e) {
                        throw new _TemplateModelException(e, this.f14563lliiI1, "Failed to transform element");
                    }
                } else {
                    this.f14560L11 = true;
                    this.f14564 = null;
                }
                this.f14562ill = true;
            }

            @Override // freemarker.template.InterfaceC1030
            public boolean hasNext() throws TemplateModelException {
                IL1Iii();
                return !this.f14560L11;
            }

            @Override // freemarker.template.InterfaceC1030
            public L111 next() throws TemplateModelException {
                IL1Iii();
                if (!this.f14560L11) {
                    this.f14562ill = false;
                    return this.f14564;
                }
                throw new IllegalStateException("next() was called when hasNext() is false");
            }
        }

        public iIlLiL() {
            super();
        }

        @Override // freemarker.core.IlLLII1I
        /* JADX INFO: renamed from: I11II丨i */
        public L111 mo9420I11IIi(InterfaceC1030 interfaceC1030, L111 l111, boolean z, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            if (!m9489li1Ii1i()) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC1030.hasNext()) {
                        L111 next = interfaceC1030.next();
                        if (!lI11lLL(next, iL1Iii, environment)) {
                            break;
                        }
                        arrayList.add(next);
                    }
                    return new freemarker.template.llI(arrayList);
                }
                throw AbstractC3317LI.m9822llL1ii(this);
            }
            return new i11LI(new IL1Iii(interfaceC1030, iL1Iii, environment), z);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends ILil {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$iI丨LLL1$IL1Iii */
        public class IL1Iii implements InterfaceC1030 {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ IlLLII1I.IL1Iii f14565IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public boolean f14566L11;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final /* synthetic */ InterfaceC1030 f14567LlIl;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public boolean f14568ill;

            /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
            public final /* synthetic */ Environment f14569lliiI1;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public L111 f14570;

            public IL1Iii(InterfaceC1030 interfaceC1030, IlLLII1I.IL1Iii iL1Iii, Environment environment) {
                this.f14567LlIl = interfaceC1030;
                this.f14565IIiI = iL1Iii;
                this.f14569lliiI1 = environment;
            }

            private void IL1Iii() throws TemplateModelException {
                if (this.f14568ill) {
                    return;
                }
                boolean z = false;
                do {
                    if (this.f14567LlIl.hasNext()) {
                        L111 next = this.f14567LlIl.next();
                        try {
                            if (iILLL1.this.lI11lLL(next, this.f14565IIiI, this.f14569lliiI1)) {
                                this.f14570 = next;
                            }
                        } catch (TemplateException e) {
                            throw new _TemplateModelException(e, this.f14569lliiI1, "Failed to transform element");
                        }
                    } else {
                        this.f14566L11 = true;
                        this.f14570 = null;
                    }
                    z = true;
                } while (!z);
                this.f14568ill = true;
            }

            @Override // freemarker.template.InterfaceC1030
            public boolean hasNext() throws TemplateModelException {
                IL1Iii();
                return !this.f14566L11;
            }

            @Override // freemarker.template.InterfaceC1030
            public L111 next() throws TemplateModelException {
                IL1Iii();
                if (!this.f14566L11) {
                    this.f14568ill = false;
                    return this.f14570;
                }
                throw new IllegalStateException("next() was called when hasNext() is false");
            }
        }

        public iILLL1() {
            super();
        }

        @Override // freemarker.core.IlLLII1I
        /* JADX INFO: renamed from: I11II丨i */
        public L111 mo9420I11IIi(InterfaceC1030 interfaceC1030, L111 l111, boolean z, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            if (!m9489li1Ii1i()) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC1030.hasNext()) {
                        L111 next = interfaceC1030.next();
                        if (lI11lLL(next, iL1Iii, environment)) {
                            arrayList.add(next);
                        }
                    }
                    return new freemarker.template.llI(arrayList);
                }
                throw AbstractC3317LI.m9822llL1ii(this);
            }
            return new i11LI(new IL1Iii(interfaceC1030, iL1Iii, environment), z);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends ILil {

        /* JADX INFO: renamed from: freemarker.core.I11II丨i$l丨Li1LL$IL1Iii */
        public class IL1Iii implements InterfaceC1030 {

            /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
            public final /* synthetic */ InterfaceC1030 f14573IIiI;

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public L111 f14574L11;

            /* JADX INFO: renamed from: LLL, reason: collision with root package name */
            public final /* synthetic */ Environment f29489LLL;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public boolean f14575LlIl;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public boolean f14577ill = true;

            /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
            public final /* synthetic */ IlLLII1I.IL1Iii f14578lliiI1;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public boolean f14579;

            public IL1Iii(InterfaceC1030 interfaceC1030, IlLLII1I.IL1Iii iL1Iii, Environment environment) {
                this.f14573IIiI = interfaceC1030;
                this.f14578lliiI1 = iL1Iii;
                this.f29489LLL = environment;
            }

            /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
            
                r7.f14574L11 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
            
                r0 = true;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void IL1Iii() throws freemarker.template.TemplateModelException {
                /*
                    r7 = this;
                    boolean r0 = r7.f14579
                    if (r0 == 0) goto L5
                    return
                L5:
                    boolean r0 = r7.f14577ill
                    r1 = 0
                    r2 = 1
                    if (r0 == 0) goto L3f
                Lb:
                    freemarker.template.丨丨 r0 = r7.f14573IIiI
                    boolean r0 = r0.hasNext()
                    r3 = 0
                    if (r0 == 0) goto L35
                    freemarker.template.丨丨 r0 = r7.f14573IIiI
                    freemarker.template.L11丨丨丨1 r0 = r0.next()
                    freemarker.core.I11II丨i$l丨Li1LL r4 = freemarker.core.I11IIi.lLi1LL.this     // Catch: freemarker.template.TemplateException -> L2a
                    freemarker.core.IlLLII1I$IL1Iii r5 = r7.f14578lliiI1     // Catch: freemarker.template.TemplateException -> L2a
                    freemarker.core.Environment r6 = r7.f29489LLL     // Catch: freemarker.template.TemplateException -> L2a
                    boolean r4 = r4.lI11lLL(r0, r5, r6)     // Catch: freemarker.template.TemplateException -> L2a
                    if (r4 != 0) goto Lb
                    r7.f14574L11 = r0     // Catch: freemarker.template.TemplateException -> L2a
                    r0 = r2
                    goto L36
                L2a:
                    r0 = move-exception
                    freemarker.core._TemplateModelException r1 = new freemarker.core._TemplateModelException
                    freemarker.core.Environment r2 = r7.f29489LLL
                    java.lang.String r3 = "Failed to transform element"
                    r1.<init>(r0, r2, r3)
                    throw r1
                L35:
                    r0 = r3
                L36:
                    r7.f14577ill = r3
                    if (r0 != 0) goto L54
                    r7.f14575LlIl = r2
                    r7.f14574L11 = r1
                    goto L54
                L3f:
                    freemarker.template.丨丨 r0 = r7.f14573IIiI
                    boolean r0 = r0.hasNext()
                    if (r0 == 0) goto L50
                    freemarker.template.丨丨 r0 = r7.f14573IIiI
                    freemarker.template.L11丨丨丨1 r0 = r0.next()
                    r7.f14574L11 = r0
                    goto L54
                L50:
                    r7.f14575LlIl = r2
                    r7.f14574L11 = r1
                L54:
                    r7.f14579 = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: freemarker.core.I11IIi.lLi1LL.IL1Iii.IL1Iii():void");
            }

            @Override // freemarker.template.InterfaceC1030
            public boolean hasNext() throws TemplateModelException {
                IL1Iii();
                return !this.f14575LlIl;
            }

            @Override // freemarker.template.InterfaceC1030
            public L111 next() throws TemplateModelException {
                IL1Iii();
                if (!this.f14575LlIl) {
                    this.f14579 = false;
                    return this.f14574L11;
                }
                throw new IllegalStateException("next() was called when hasNext() is false");
            }
        }

        public lLi1LL() {
            super();
        }

        @Override // freemarker.core.IlLLII1I
        /* JADX INFO: renamed from: I11II丨i */
        public L111 mo9420I11IIi(InterfaceC1030 interfaceC1030, L111 l111, boolean z, IlLLII1I.IL1Iii iL1Iii, Environment environment) throws TemplateException {
            if (!m9489li1Ii1i()) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        if (!interfaceC1030.hasNext()) {
                            break;
                        }
                        L111 next = interfaceC1030.next();
                        if (!lI11lLL(next, iL1Iii, environment)) {
                            arrayList.add(next);
                            while (interfaceC1030.hasNext()) {
                                arrayList.add(interfaceC1030.next());
                            }
                        }
                    }
                    return new freemarker.template.llI(arrayList);
                }
                throw AbstractC3317LI.m9822llL1ii(this);
            }
            return new i11LI(new IL1Iii(interfaceC1030, iL1Iii, environment), z);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.I11II丨i$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C3238il extends LL1IL {
        @Override // freemarker.core.LL1IL
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9422iliiL(InterfaceC3345ill interfaceC3345ill) throws TemplateModelException {
            int size = interfaceC3345ill.size();
            if (size == 0) {
                return null;
            }
            return interfaceC3345ill.get(size - 1);
        }
    }

    public static boolean Ilil(L111 l111) {
        return (l111 instanceof p042L1ll.lIlii) && !((p042L1ll.lIlii) l111).LlLI1();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m9416IL(L111 l111) throws _TemplateModelException {
        if (l111 instanceof AbstractC3306lll) {
            throw new _TemplateModelException("The input sequence is a right-unbounded numerical range, thus, it's infinitely long, and can't processed with this built-in.");
        }
    }
}
