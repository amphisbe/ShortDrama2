package com.google.common.collect;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.L11LlL;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IIi1II {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Collector f26500IL1Iii = Collector.of(new Supplier() { // from class: com.google.common.collect.IIi丨丨I
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableList.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.ILL丨Ii
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableList.IL1Iii) obj).IL1Iii(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.l丨丨i11
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableList.IL1Iii) obj).LlLI1((ImmutableList.IL1Iii) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.iIilII1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableList.IL1Iii) obj).Ilil();
        }
    }, new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Collector f26501ILil = Collector.of(new Supplier() { // from class: com.google.common.collect.i1
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableSet.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.ili丨11
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableSet.IL1Iii) obj).IL1Iii(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.LI丨l
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableSet.IL1Iii) obj).LlLI1((ImmutableSet.IL1Iii) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.iI
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableSet.IL1Iii) obj).Ilil();
        }
    }, new Collector.Characteristics[0]);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Collector f26499I1I = Collector.of(new Supplier() { // from class: com.google.common.collect.l丨liiI1
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableRangeSet.builder();
        }
    }, new BiConsumer() { // from class: com.google.common.collect.LLL
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableRangeSet.IL) obj).IL1Iii((Range) obj2);
        }
    }, new BinaryOperator() { // from class: com.google.common.collect.iI1i丨I
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableRangeSet.IL) obj).m6009IL((ImmutableRangeSet.IL) obj2);
        }
    }, new Function() { // from class: com.google.common.collect.I1L丨11L
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableRangeSet.IL) obj).I1I();
        }
    }, new Collector.Characteristics[0]);

    public static Collector I11L() {
        return f26500IL1Iii;
    }

    public static /* synthetic */ TreeMap ILL(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static /* synthetic */ ImmutableSortedMap.ILil ILil(Comparator comparator) {
        return new ImmutableSortedMap.ILil(comparator);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static Collector m5852L111() {
        return f26501ILil;
    }

    public static Collector LL1IL() {
        return f26499I1I;
    }

    public static Collector llliI(final Function function, final Function function2) {
        p016IiL.LlLI1.m415lIlii(function, "keyFunction");
        p016IiL.LlLI1.m415lIlii(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.丨1丨iIl
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableListMultimap.builder();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.LII
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableListMultimap.IL1Iii) obj).mo5987lLi1LL(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.LIlLi
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableListMultimap.IL1Iii) obj).m5983Ll1((ImmutableListMultimap.IL1Iii) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.lI1I1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableListMultimap.IL1Iii) obj).ILL();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ ImmutableSortedSet.IL1Iii m5862lLi1LL(Comparator comparator) {
        return new ImmutableSortedSet.IL1Iii(comparator);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static Collector m5867LLlI1(final Function function, final Function function2) {
        p016IiL.LlLI1.m415lIlii(function, "keyFunction");
        p016IiL.LlLI1.m415lIlii(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.li
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableSetMultimap.builder();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.丨IillIi
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSetMultimap.IL1Iii) obj).mo5987lLi1LL(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.iil1丨
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSetMultimap.IL1Iii) obj).m6015Ll1((ImmutableSetMultimap.IL1Iii) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.iIlL1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSetMultimap.IL1Iii) obj).ILL();
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector I11li1(final Function function, final Function function2, Supplier supplier) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        p016IiL.LlLI1.m416llL1ii(supplier);
        return Collector.of(supplier, new BiConsumer() { // from class: com.google.common.collect.iI1L1丨Ll
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                IIi1II.m5849ILl(function, function2, (Li1iLi) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.iLiLI丨
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return IIi1II.m5860lIlii((Li1iLi) obj, (Li1iLi) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static /* synthetic */ void m5849ILl(Function function, Function function2, Li1iLi li1iLi, Object obj) {
        final Collection<Object> collection = li1iLi.get(function.apply(obj));
        Stream streamIL1Iii = AbstractC2019lIII.IL1Iii(function2.apply(obj));
        Objects.requireNonNull(collection);
        streamIL1Iii.forEachOrdered(new Consumer() { // from class: com.google.common.collect.Li1丨IL1
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                collection.add(obj2);
            }
        });
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static Collector m5855LlLLL(final Function function, final ToIntFunction toIntFunction) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(toIntFunction);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.丨i1丨1i
            @Override // java.util.function.Supplier
            public final Object get() {
                return LinkedHashMultiset.create();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.L1iI1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((il1L) obj).add(p016IiL.LlLI1.m416llL1ii(function.apply(obj2)), toIntFunction.applyAsInt(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.lL
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return IIi1II.m5863il((il1L) obj, (il1L) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.l1Lll
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.copyFromEntries(((il1L) obj).entrySet());
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector iIi1(final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        Function function3 = new Function() { // from class: com.google.common.collect.LlLiL丨L丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return p016IiL.LlLI1.m416llL1ii(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.google.common.collect.I丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AbstractC2019lIII.IL1Iii(function2.apply(obj)).peek(new C2036ili());
            }
        };
        final L11LlL.iILLL1 iilll1IL1Iii = L11LlL.I1I().IL1Iii();
        Objects.requireNonNull(iilll1IL1Iii);
        return Collectors.collectingAndThen(I11li1(function3, function4, new Supplier() { // from class: com.google.common.collect.iiIIi丨11
            @Override // java.util.function.Supplier
            public final Object get() {
                return iilll1IL1Iii.mo6037iILLL1();
            }
        }), new Function() { // from class: com.google.common.collect.iI丨Li丨lI
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableListMultimap.copyOf((Li1iLi) obj);
            }
        });
    }

    public static Collector iIlLiL(final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        Function function3 = new Function() { // from class: com.google.common.collect.I1IILIIL
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return p016IiL.LlLI1.m416llL1ii(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.google.common.collect.ill1LI1l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AbstractC2019lIII.IL1Iii(function2.apply(obj)).peek(new C2036ili());
            }
        };
        final L11LlL.L11I l11iM6036IL = L11LlL.I1I().m6036IL();
        Objects.requireNonNull(l11iM6036IL);
        return Collectors.collectingAndThen(I11li1(function3, function4, new Supplier() { // from class: com.google.common.collect.lIIiIlL丨
            @Override // java.util.function.Supplier
            public final Object get() {
                return l11iM6036IL.mo6038iILLL1();
            }
        }), new Function() { // from class: com.google.common.collect.丨i1丨1丨LL
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSetMultimap.copyOf((Li1iLi) obj);
            }
        });
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static Collector m5857l1IIi1(final Comparator comparator) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.丨1
            @Override // java.util.function.Supplier
            public final Object get() {
                return IIi1II.m5862lLi1LL(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.i丨ILiiLl
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSortedSet.IL1Iii) obj).IL1Iii(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.ILI1Ll
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSortedSet.IL1Iii) obj).LlLI1((ImmutableSortedSet.IL1Iii) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.l丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSortedSet.IL1Iii) obj).Ilil();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static Collector m5859lIII(final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.il丨iiL丨
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableRangeMap.builder();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.丨丨
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableRangeMap.I1I) obj).I1I((Range) function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.llI
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableRangeMap.I1I) obj).ILil((ImmutableRangeMap.I1I) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.l1IIi1丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableRangeMap.I1I) obj).IL1Iii();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static /* synthetic */ Li1iLi m5860lIlii(Li1iLi li1iLi, Li1iLi li1iLi2) {
        li1iLi.putAll(li1iLi2);
        return li1iLi;
    }

    public static Collector llI(final Comparator comparator, Function function, Function function2, BinaryOperator binaryOperator) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        p016IiL.LlLI1.m416llL1ii(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.google.common.collect.iIl1il丨
            @Override // java.util.function.Supplier
            public final Object get() {
                return IIi1II.ILL(comparator);
            }
        }), new Function() { // from class: com.google.common.collect.LI11
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ il1L m5863il(il1L il1l, il1L il1l2) {
        il1l.addAll(il1l2);
        return il1l;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static Collector m5864lL(final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.il丨l丨
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableBiMap.IL1Iii();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.丨丨丨丨
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableBiMap.IL1Iii) obj).mo5967IiL(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.L11丨
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableBiMap.IL1Iii) obj).Ilil((ImmutableBiMap.IL1Iii) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.LlIl丨
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableBiMap.IL1Iii) obj).mo5966IL();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static Collector m5865l(final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.LiL1
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableMap.ILil();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.Liil1L1l
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableMap.ILil) obj).mo5967IiL(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.i丨1I1I1l
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableMap.ILil) obj).Ilil((ImmutableMap.ILil) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.iI丨1LI
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableMap.ILil) obj).mo5966IL();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static Collector m5866(final Comparator comparator, final Function function, final Function function2) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.L丨1l
            @Override // java.util.function.Supplier
            public final Object get() {
                return IIi1II.ILil(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.丨iI丨丨LLl
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSortedMap.ILil) obj).mo5967IiL(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.I丨Ii
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSortedMap.ILil) obj).LlLI1((ImmutableSortedMap.ILil) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.LI丨丨l丨l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSortedMap.ILil) obj).mo5966IL();
            }
        }, Collector.Characteristics.UNORDERED);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static Collector m58681(Function function, Function function2, BinaryOperator binaryOperator) {
        p016IiL.LlLI1.m416llL1ii(function);
        p016IiL.LlLI1.m416llL1ii(function2);
        p016IiL.LlLI1.m416llL1ii(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.google.common.collect.丨ILI
            @Override // java.util.function.Supplier
            public final Object get() {
                return new LinkedHashMap();
            }
        }), new Function() { // from class: com.google.common.collect.lLIL1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableMap.copyOf((Map) obj);
            }
        });
    }
}
