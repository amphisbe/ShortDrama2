package com.google.common.collect;

import com.google.common.collect.C1lIii;
import com.google.common.collect.ILIIiI;
import com.google.common.collect.ImmutableTable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: renamed from: com.google.common.collect.丨丨1lIii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class C1lIii {

    /* JADX INFO: renamed from: com.google.common.collect.丨丨1lIii$I1I */
    public static final class I1I extends ILIIiI.ILil {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f7087L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f7088ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object f7089;

        public void I1I(Object obj, BinaryOperator binaryOperator) {
            p016IiL.LlLI1.m415lIlii(obj, "value");
            this.f7087L11 = p016IiL.LlLI1.m415lIlii(binaryOperator.apply(this.f7087L11, obj), "mergeFunction.apply");
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object IL1Iii() {
            return this.f7089;
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object ILil() {
            return this.f7088ill;
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object getValue() {
            return this.f7087L11;
        }

        public I1I(Object obj, Object obj2, Object obj3) {
            this.f7088ill = p016IiL.LlLI1.m415lIlii(obj, "row");
            this.f7089 = p016IiL.LlLI1.m415lIlii(obj2, "column");
            this.f7087L11 = p016IiL.LlLI1.m415lIlii(obj3, "value");
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨丨1lIii$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26619IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final InterfaceC2008iiilI f26620ILil;

        public ILil() {
            this.f26619IL1Iii = new ArrayList();
            this.f26620ILil = HashBasedTable.create();
        }

        public ImmutableTable I1I() {
            return ImmutableTable.copyOf(this.f26619IL1Iii);
        }

        public ILil IL1Iii(ILil iLil, BinaryOperator binaryOperator) {
            for (I1I i1i : iLil.f26619IL1Iii) {
                ILil(i1i.ILil(), i1i.IL1Iii(), i1i.getValue(), binaryOperator);
            }
            return this;
        }

        public void ILil(Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
            I1I i1i = (I1I) this.f26620ILil.get(obj, obj2);
            if (i1i != null) {
                i1i.I1I(obj3, binaryOperator);
                return;
            }
            I1I i1i2 = new I1I(obj, obj2, obj3);
            this.f26619IL1Iii.add(i1i2);
            this.f26620ILil.put(obj, obj2, i1i2);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ ILil m6300IL() {
        return new ILil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Collector m6301iILLL1(final Function function, final Function function2, final Function function3, final BinaryOperator binaryOperator) {
        p016IiL.LlLI1.m415lIlii(function, "rowFunction");
        p016IiL.LlLI1.m415lIlii(function2, "columnFunction");
        p016IiL.LlLI1.m415lIlii(function3, "valueFunction");
        p016IiL.LlLI1.m415lIlii(binaryOperator, "mergeFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.ll1i
            @Override // java.util.function.Supplier
            public final Object get() {
                return C1lIii.m6300IL();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.丨L1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                C1lIii.ILil iLil = (C1lIii.ILil) obj;
                iLil.ILil(function.apply(obj2), function2.apply(obj2), function3.apply(obj2), binaryOperator);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.丨丨1l1丨
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((C1lIii.ILil) obj).IL1Iii((C1lIii.ILil) obj2, binaryOperator);
            }
        }, new Function() { // from class: com.google.common.collect.丨lI
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C1lIii.ILil) obj).I1I();
            }
        }, new Collector.Characteristics[0]);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Collector m6302lLi1LL(final Function function, final Function function2, final Function function3) {
        p016IiL.LlLI1.m415lIlii(function, "rowFunction");
        p016IiL.LlLI1.m415lIlii(function2, "columnFunction");
        p016IiL.LlLI1.m415lIlii(function3, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.google.common.collect.丨1ILLL1
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableTable.IL1Iii();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.i丨li丨
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableTable.IL1Iii) obj).Ilil(function.apply(obj2), function2.apply(obj2), function3.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.Ll11
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableTable.IL1Iii) obj).I1I((ImmutableTable.IL1Iii) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.丨l丨l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableTable.IL1Iii) obj).IL1Iii();
            }
        }, new Collector.Characteristics[0]);
    }
}
