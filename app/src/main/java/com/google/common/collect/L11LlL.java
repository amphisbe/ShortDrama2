package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class L11LlL {

    public class I1I extends IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Comparator f26553IL1Iii;

        public I1I(Comparator comparator) {
            this.f26553IL1Iii = comparator;
        }

        @Override // com.google.common.collect.L11LlL.IiL
        public Map I1I() {
            return new TreeMap(this.f26553IL1Iii);
        }
    }

    public class IL1Iii extends IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f26554IL1Iii;

        public IL1Iii(int i) {
            this.f26554IL1Iii = i;
        }

        @Override // com.google.common.collect.L11LlL.IiL
        public Map I1I() {
            return lilI1.m6238IL(this.f26554IL1Iii);
        }
    }

    public class ILil extends IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ int f26555IL1Iii;

        public ILil(int i) {
            this.f26555IL1Iii = i;
        }

        @Override // com.google.common.collect.L11LlL.IiL
        public Map I1I() {
            return lilI1.m6242lLi1LL(this.f26555IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.L11LlL$I丨L, reason: invalid class name */
    public static final class IL implements p016IiL.lL, Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6738ill;

        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.f6738ill);
        }

        public IL(int i) {
            this.f6738ill = AbstractC2034i.ILil(i, "expectedValuesPerKey");
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.L11LlL$I丨iL, reason: invalid class name */
    public static abstract class IiL {

        /* JADX INFO: renamed from: com.google.common.collect.L11LlL$I丨iL$IL1Iii */
        public class IL1Iii extends iILLL1 {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ int f26556IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ IiL f26557ILil;

            public IL1Iii(IiL iiL, int i) {
                this.f26556IL1Iii = i;
                this.f26557ILil = iiL;
            }

            @Override // com.google.common.collect.L11LlL.iILLL1
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
            public Lii1ii mo6037iILLL1() {
                return lIiILl1.ILil(this.f26557ILil.I1I(), new IL(this.f26556IL1Iii));
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.L11LlL$I丨iL$ILil */
        public class ILil extends L11I {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ int f26558IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ IiL f26559ILil;

            public ILil(IiL iiL, int i) {
                this.f26558IL1Iii = i;
                this.f26559ILil = iiL;
            }

            @Override // com.google.common.collect.L11LlL.L11I
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
            public LillIL mo6038iILLL1() {
                return lIiILl1.I1I(this.f26559ILil.I1I(), new lLi1LL(this.f26558IL1Iii));
            }
        }

        public abstract Map I1I();

        public iILLL1 IL1Iii() {
            return ILil(2);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public L11I m6036IL() {
            return Ilil(2);
        }

        public iILLL1 ILil(int i) {
            AbstractC2034i.ILil(i, "expectedValuesPerKey");
            return new IL1Iii(this, i);
        }

        public L11I Ilil(int i) {
            AbstractC2034i.ILil(i, "expectedValuesPerKey");
            return new ILil(this, i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.L11LlL$L丨1丨1丨I, reason: invalid class name */
    public static abstract class L11I extends L11LlL {
        public L11I() {
            super(null);
        }

        /* JADX INFO: renamed from: iI丨LLL1 */
        public abstract LillIL mo6038iILLL1();
    }

    /* JADX INFO: renamed from: com.google.common.collect.L11LlL$iI丨LLL1, reason: invalid class name */
    public static abstract class iILLL1 extends L11LlL {
        public iILLL1() {
            super(null);
        }

        /* JADX INFO: renamed from: iI丨LLL1 */
        public abstract Lii1ii mo6037iILLL1();
    }

    /* JADX INFO: renamed from: com.google.common.collect.L11LlL$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements p016IiL.lL, Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6739ill;

        @Override // p016IiL.lL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Set get() {
            return lilI1.m6241iILLL1(this.f6739ill);
        }

        public lLi1LL(int i) {
            this.f6739ill = AbstractC2034i.ILil(i, "expectedValuesPerKey");
        }
    }

    public /* synthetic */ L11LlL(IL1Iii iL1Iii) {
        this();
    }

    public L11LlL() {
    }

    public static IiL I1I() {
        return m6034IL(8);
    }

    public static IiL IL1Iii() {
        return ILil(8);
    }

    public static IiL ILil(int i) {
        AbstractC2034i.ILil(i, "expectedKeys");
        return new IL1Iii(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IiL m6034IL(int i) {
        AbstractC2034i.ILil(i, "expectedKeys");
        return new ILil(i);
    }

    public static IiL Ilil() {
        return m6035lLi1LL(AbstractC2026llL1.m6249lLi1LL());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IiL m6035lLi1LL(Comparator comparator) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        return new I1I(comparator);
    }
}
