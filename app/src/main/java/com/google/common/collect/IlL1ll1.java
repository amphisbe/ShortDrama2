package com.google.common.collect;

import com.google.common.base.Optional;
import java.util.Iterator;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: com.google.common.collect.丨IlL1ll1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IlL1ll1 implements Iterable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Optional f7049ill;

    /* JADX INFO: renamed from: com.google.common.collect.丨IlL1ll1$IL1Iii */
    public class IL1Iii extends IlL1ll1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable f7050;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.f7050 = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f7050.iterator();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨IlL1ll1$ILil */
    public class ILil extends IlL1ll1 {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable[] f7051;

        /* JADX INFO: renamed from: com.google.common.collect.丨IlL1ll1$ILil$IL1Iii */
        public class IL1Iii extends com.google.common.collect.ILil {
            public IL1Iii(int i) {
                super(i);
            }

            @Override // com.google.common.collect.ILil
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public Iterator IL1Iii(int i) {
                return ILil.this.f7051[i].iterator();
            }
        }

        public ILil(Iterable[] iterableArr) {
            this.f7051 = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return lILIlI.Ilil(new IL1Iii(this.f7051.length));
        }
    }

    public IlL1ll1() {
        this.f7049ill = Optional.absent();
    }

    public static IlL1ll1 IL1Iii(Iterable iterable, Iterable iterable2) {
        return ILil(iterable, iterable2);
    }

    public static IlL1ll1 ILil(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            p016IiL.LlLI1.m416llL1ii(iterable);
        }
        return new ILil(iterableArr);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IlL1ll1 m6272IL(Iterable iterable) {
        return iterable instanceof IlL1ll1 ? (IlL1ll1) iterable : new IL1Iii(iterable, iterable);
    }

    public final Iterable Ilil() {
        return (Iterable) this.f7049ill.or(this);
    }

    public IlL1ll1(Iterable iterable) {
        this.f7049ill = Optional.of(iterable);
    }

    public final IlL1ll1 I1I(llL1ii lll1ii) {
        return m6272IL(LllL.Ilil(Ilil(), lll1ii));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ImmutableSet m6273lLi1LL() {
        return ImmutableSet.copyOf(Ilil());
    }

    public String toString() {
        return LllL.m6325lIlii(Ilil());
    }
}
