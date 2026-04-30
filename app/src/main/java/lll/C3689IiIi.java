package lll;

import com.google.android.gms.internal.ads.AbstractC1933ILl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.greenrobot.eclipse.jdt.internal.formatter.Token;
import org.greenrobot.eclipse.jdt.internal.formatter.lLi1LL;
import p210IlL.ii1;
import p2841.AbstractC3824IiL;
import p2841.C3848l;
import p2841.I;
import p2841.L1iI1;
import p2841.LlLLL;
import p2841.iILilI;
import p2841.il1L;
import p2841.lIiILl1;

/* JADX INFO: renamed from: lll.丨IiIi, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3689IiIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f31582I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f31583IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p210IlL.lI11lLL f31584ILil;

    /* JADX INFO: renamed from: lll.丨IiIi$IL1Iii */
    public interface IL1Iii {
        Optional<Integer> IL1Iii(AbstractC3824IiL abstractC3824IiL);
    }

    /* JADX INFO: renamed from: lll.丨IiIi$ILil */
    public class ILil extends ii1 {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f31585ILL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int f17417Ll1;

        public ILil() {
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int m13594Ll1(int i, int i2) {
            this.f33183IL1Iii = C3689IiIi.this.f31582I1I.m15317lL(i);
            this.f31585ILL = i2;
            this.f17417Ll1 = 0;
            C3689IiIi.this.f31582I1I.m15300IIi(i, this);
            return this.f17417Ll1;
        }

        @Override // p210IlL.ii1
        /* JADX INFO: renamed from: 丨il */
        public boolean mo13569il(Token token, int i) {
            if (i == this.f31585ILL) {
                return false;
            }
            if (I1I() > 0) {
                this.f33183IL1Iii = C3689IiIi.this.f31582I1I.m15317lL(i);
            }
            if (token.m15281L11I() > 0) {
                this.f33183IL1Iii = token.m15281L11I();
            }
            int i2 = this.f33183IL1Iii;
            this.f33183IL1Iii = i2 + C3689IiIi.this.f31582I1I.iIlLiL(token, i2);
            if (m15668iILLL1() && ILil() == 0) {
                this.f33183IL1Iii++;
            }
            this.f17417Ll1 = Math.max(this.f17417Ll1, this.f33183IL1Iii);
            return true;
        }
    }

    public final boolean LL1IL(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2) {
        if (abstractC3824IiL2 == null) {
            return true;
        }
        int iLL1IL = this.f31582I1I.LL1IL(abstractC3824IiL2, -1);
        int iM15304Ll1 = this.f31582I1I.m15304Ll1(abstractC3824IiL, -1);
        Token tokenLlLI1 = this.f31582I1I.LlLI1(iLL1IL);
        int i = iLL1IL + 1;
        int i2 = 0;
        while (i <= iM15304Ll1) {
            Token tokenLlLI12 = this.f31582I1I.LlLI1(i);
            int iMax = Math.max(tokenLlLI1.m15286lIiI(), tokenLlLI12.m15272ILl());
            if (tokenLlLI1.I11li1() && tokenLlLI12.m15293lL()) {
                iMax = Math.max(iMax, Math.min(this.f31582I1I.Ilil(tokenLlLI1, tokenLlLI12), this.f31584ILil.f33286iI1ILI + 1));
            }
            i2 += iMax;
            i++;
            tokenLlLI1 = tokenLlLI12;
        }
        return i2 > this.f31584ILil.f19415LlIl;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ boolean m13581lIiI(C3689IiIi c3689IiIi, AbstractC3824IiL abstractC3824IiL) {
        return c3689IiIi.f31582I1I.Lil(abstractC3824IiL, -1).m15272ILl() == 0;
    }

    public final void I11li1(List list) {
        List listM13591 = m13591(list, new Function() { // from class: lll.LL丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f31569IL1Iii.m13592LLlI1((AbstractC3824IiL) obj, il1L.class);
            }
        });
        this.f31583IL1Iii.addAll(listM13591);
        final IL1Iii iL1Iii = new IL1Iii() { // from class: lll.丨IL1i丨LI
            @Override // lll.C3689IiIi.IL1Iii
            public final Optional IL1Iii(AbstractC3824IiL abstractC3824IiL) {
                return C3689IiIi.m13579L11I(this.f31581IL1Iii, (il1L) abstractC3824IiL);
            }
        };
        listM13591.forEach(new Consumer() { // from class: lll.丨li1Ii1i
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17420ill.m13589lL((List) obj, iL1Iii);
            }
        });
        final IL1Iii iL1Iii2 = new IL1Iii() { // from class: lll.lI11lLL
            @Override // lll.C3689IiIi.IL1Iii
            public final Optional IL1Iii(AbstractC3824IiL abstractC3824IiL) {
                return C3689IiIi.m13584lLi1LL(this.f31578IL1Iii, (il1L) abstractC3824IiL);
            }
        };
        listM13591.forEach(new Consumer() { // from class: lll.i丨LI
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17414ill.m13589lL((List) obj, iL1Iii2);
            }
        });
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m13586L111(int i) {
        return this.f31584ILil.f19395L11 ? i : this.f31582I1I.llI(i, false);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m13587LlLLL(List list) {
        if (!this.f31584ILil.f19402LIll || I11L(list)) {
            return;
        }
        List listM13591 = m13591(list, new Function() { // from class: lll.lLIL1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f31580IL1Iii.m13592LLlI1((AbstractC3824IiL) obj, L1iI1.class);
            }
        });
        this.f31583IL1Iii.addAll(listM13591);
        final IL1Iii iL1Iii = new IL1Iii() { // from class: lll.iI1L1丨Ll
            @Override // lll.C3689IiIi.IL1Iii
            public final Optional IL1Iii(AbstractC3824IiL abstractC3824IiL) {
                return C3689IiIi.m13583llL1ii(this.f31572IL1Iii, (L1iI1) abstractC3824IiL);
            }
        };
        listM13591.forEach(new Consumer() { // from class: lll.iLiLI丨
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17411ill.m13589lL((List) obj, iL1Iii);
            }
        });
        final IL1Iii iL1Iii2 = new IL1Iii() { // from class: lll.丨ili丨
            @Override // lll.C3689IiIi.IL1Iii
            public final Optional IL1Iii(AbstractC3824IiL abstractC3824IiL) {
                return C3689IiIi.I1I(this.f31588IL1Iii, (L1iI1) abstractC3824IiL);
            }
        };
        listM13591.forEach(new Consumer() { // from class: lll.Li1丨IL1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17409ill.m13589lL((List) obj, iL1Iii2);
            }
        });
    }

    public final void iIi1(List list) {
        List listM13591 = m13591(list, new Function() { // from class: lll.il丨iiL丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f31573IL1Iii.m13592LLlI1((AbstractC3824IiL) obj, iILilI.class).filter(new Predicate() { // from class: lll.Lll丨I11
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return C3689IiIi.ILil((iILilI) obj2);
                    }
                });
            }
        });
        this.f31583IL1Iii.addAll(listM13591);
        final IL1Iii iL1Iii = new IL1Iii() { // from class: lll.L1li1
            @Override // lll.C3689IiIi.IL1Iii
            public final Optional IL1Iii(AbstractC3824IiL abstractC3824IiL) {
                return C3689IiIi.Ilil(this.f31559IL1Iii, (iILilI) abstractC3824IiL);
            }
        };
        listM13591.forEach(new Consumer() { // from class: lll.IL11L丨
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17392ill.m13589lL((List) obj, iL1Iii);
            }
        });
        p210IlL.lI11lLL li11lll = this.f31584ILil;
        if (li11lll.f19395L11 || li11lll.f33294iL != 1) {
            Iterator it = listM13591.iterator();
            while (it.hasNext()) {
                List<Token> list2 = (List) ((List) it.next()).stream().map(new Function() { // from class: lll.Li1l
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return iL1Iii.IL1Iii((iILilI) obj);
                    }
                }).filter(new Predicate() { // from class: lll.丨ll丨I11I
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return ((Optional) obj).isPresent();
                    }
                }).map(new Function() { // from class: lll.IIi1II
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return this.f31549IL1Iii.f31582I1I.LlLI1(((Integer) ((Optional) obj).get()).intValue());
                    }
                }).collect(Collectors.toList());
                int iOrElse = list2.stream().mapToInt(new ToIntFunction() { // from class: lll.丨i
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((Token) obj).m15283iILLL1();
                    }
                }).max().orElse(0);
                for (Token token : list2) {
                    token.LL1IL((token.m15281L11I() + iOrElse) - token.m15283iILLL1());
                }
            }
        }
    }

    public void iIlLiL() {
        boolean z = this.f31584ILil.f19465iLI;
        ILil iLil = new ILil();
        for (List<AbstractC3824IiL> list : this.f31583IL1Iii) {
            int iMax = 0;
            for (AbstractC3824IiL abstractC3824IiL : list) {
                iMax = Math.max(iMax, iLil.m13594Ll1(m13590l(abstractC3824IiL), this.f31582I1I.LL1IL(abstractC3824IiL, -1) + 1));
            }
            int iM13586L111 = m13586L111(iMax);
            for (AbstractC3824IiL abstractC3824IiL2 : list) {
                int iM13590l = m13590l(abstractC3824IiL2);
                int iMin = Math.min(this.f31582I1I.LL1IL(abstractC3824IiL2, -1), this.f31582I1I.size() - 2);
                while (iM13590l <= iMin) {
                    Token tokenLlLI1 = this.f31582I1I.LlLI1(iM13590l);
                    int i = iM13590l + 1;
                    Token tokenLlLI12 = this.f31582I1I.LlLI1(i);
                    if (tokenLlLI1.m15286lIiI() <= 0 && tokenLlLI12.m15272ILl() <= 0) {
                        int i2 = tokenLlLI12.f32803I1I;
                        if ((i2 == 1001 && !z) || (i2 == 1002 && iM13590l == iMin)) {
                            tokenLlLI12.LL1IL(iM13586L111);
                        }
                    } else if (tokenLlLI1.f32803I1I == 1002) {
                        tokenLlLI1.LL1IL(iM13586L111);
                    } else if (!z) {
                        this.f31582I1I.ILil(iM13590l, iM13586L111);
                    }
                    iM13590l = i;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final int m13590l(AbstractC3824IiL abstractC3824IiL) {
        if (abstractC3824IiL instanceof L1iI1) {
            return this.f31582I1I.m15314lLi1LL(this.f31582I1I.m15304Ll1(((L1iI1) abstractC3824IiL).m17350lIIiIlL(), -1));
        }
        if (abstractC3824IiL instanceof il1L) {
            return this.f31582I1I.m15314lLi1LL(this.f31582I1I.m15304Ll1(((il1L) abstractC3824IiL).m17641I(), -1));
        }
        if (abstractC3824IiL instanceof iILilI) {
            return this.f31582I1I.m15304Ll1(abstractC3824IiL, -1);
        }
        throw new IllegalArgumentException(abstractC3824IiL.getClass().getName());
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final List m13591(List list, Function function) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        AbstractC3824IiL abstractC3824IiL = null;
        while (it.hasNext()) {
            AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) it.next();
            Optional optionalIL1Iii = AbstractC1933ILl.IL1Iii(function.apply(abstractC3824IiL2));
            if (optionalIL1Iii.isPresent()) {
                if (LL1IL(abstractC3824IiL2, abstractC3824IiL)) {
                    arrayList.add(arrayList2);
                    arrayList2 = new ArrayList();
                }
                arrayList2.add((AbstractC3824IiL) optionalIL1Iii.get());
            }
            abstractC3824IiL = (AbstractC3824IiL) optionalIL1Iii.orElse(null);
        }
        arrayList.add(arrayList2);
        arrayList.removeIf(new Predicate() { // from class: lll.IL1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C3689IiIi.m13577IiL((List) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Optional m135931(lIiILl1 liiill1) {
        return Optional.of(Integer.valueOf(this.f31582I1I.m15304Ll1(liiill1.m17335iILilI(), 22)));
    }

    public C3689IiIi(lLi1LL lli1ll, p210IlL.lI11lLL li11lll) {
        this.f31582I1I = lli1ll;
        this.f31584ILil = li11lll;
    }

    public static /* synthetic */ Optional I1I(C3689IiIi c3689IiIi, L1iI1 l1iI1) {
        c3689IiIi.getClass();
        return c3689IiIi.llliI((lIiILl1) l1iI1.ill1LI1l().get(0));
    }

    public static /* synthetic */ boolean ILil(iILilI iilili) {
        return iilili.iI() instanceof C3848l;
    }

    public static /* synthetic */ Optional Ilil(C3689IiIi c3689IiIi, iILilI iilili) {
        c3689IiIi.getClass();
        int iILL = c3689IiIi.f31582I1I.ILL(((C3848l) iilili.iI()).m17795iiIIi11(), -1);
        while (c3689IiIi.f31582I1I.LlLI1(iILL).iIi1()) {
            iILL--;
        }
        return Optional.of(Integer.valueOf(iILL));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ boolean m13577IiL(List list) {
        if (list.size() < 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ Optional m13579L11I(C3689IiIi c3689IiIi, il1L il1l) {
        c3689IiIi.getClass();
        return c3689IiIi.m135931((lIiILl1) il1l.iI().get(0));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static /* synthetic */ Optional m13583llL1ii(C3689IiIi c3689IiIi, L1iI1 l1iI1) {
        c3689IiIi.getClass();
        return c3689IiIi.m135931((lIiILl1) l1iI1.ill1LI1l().get(0));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ Optional m13584lLi1LL(C3689IiIi c3689IiIi, il1L il1l) {
        c3689IiIi.getClass();
        return c3689IiIi.llliI((lIiILl1) il1l.iI().get(0));
    }

    public final boolean I11L(List list) {
        return list.stream().allMatch(new Predicate() { // from class: lll.I11II丨i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C3689IiIi.m13581lIiI(this.f31548IL1Iii, (AbstractC3824IiL) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m13588lIII(LlLLL llLLL) {
        List listM17437LlLiLL = llLLL.m17437LlLiLL();
        if (!I11L(listM17437LlLiLL)) {
            if (this.f31584ILil.f19457ill) {
                I11li1(listM17437LlLiLL);
            }
            if (this.f31584ILil.f19572) {
                iIi1(listM17437LlLiLL);
            }
        }
    }

    public final Optional llliI(lIiILl1 liiill1) {
        return Optional.ofNullable(liiill1.m17336iiIIi11()).map(new Function() { // from class: lll.丨IlL1ll1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(this.f31586IL1Iii.f31582I1I.ILL((I) obj, 73));
            }
        });
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m13589lL(List list, final IL1Iii iL1Iii) {
        Stream stream = list.stream();
        iL1Iii.getClass();
        int[] array = stream.map(new Function() { // from class: lll.丨iI丨Ii丨1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return iL1Iii.IL1Iii((AbstractC3824IiL) obj);
            }
        }).filter(new Predicate() { // from class: lll.丨丨l丨1L
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Optional) obj).isPresent();
            }
        }).mapToInt(new ToIntFunction() { // from class: lll.LLi丨l
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((Integer) ((Optional) obj).get()).intValue();
            }
        }).toArray();
        IntStream intStreamOf = IntStream.of(array);
        final lLi1LL lli1ll = this.f31582I1I;
        lli1ll.getClass();
        OptionalInt optionalIntMax = intStreamOf.map(new IntUnaryOperator() { // from class: lll.lIlIl
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return lli1ll.m15317lL(i);
            }
        }).max();
        if (optionalIntMax.isPresent()) {
            int iM13586L111 = m13586L111(optionalIntMax.getAsInt());
            for (int i : array) {
                this.f31582I1I.LlLI1(i).LL1IL(iM13586L111);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final Optional m13592LLlI1(AbstractC3824IiL abstractC3824IiL, final Class cls) {
        Optional optionalOf = Optional.of(abstractC3824IiL);
        cls.getClass();
        return optionalOf.filter(new Predicate() { // from class: lll.Ll1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((AbstractC3824IiL) obj);
            }
        }).map(new Function() { // from class: lll.LIiiILi
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (AbstractC3824IiL) cls.cast((AbstractC3824IiL) obj);
            }
        });
    }
}
