package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.collect.IiLi;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p016IiL.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LLlIiil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f26568IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public IiLi.LlLI1 f26570Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IiLi.LlLI1 f6773IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Equivalence f6774lLi1LL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f26569ILil = -1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f26567I1I = -1;

    public int I1I() {
        int i = this.f26569ILil;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public LLlIiil IL1Iii(int i) {
        int i2 = this.f26567I1I;
        p016IiL.LlLI1.llliI(i2 == -1, "concurrency level was already set to %s", i2);
        p016IiL.LlLI1.m409IL(i > 0);
        this.f26567I1I = i;
        return this;
    }

    public LLlIiil ILL(IiLi.LlLI1 llLI1) {
        IiLi.LlLI1 llLI12 = this.f26570Ilil;
        p016IiL.LlLI1.m420l(llLI12 == null, "Value strength was already set to %s", llLI12);
        this.f26570Ilil = (IiLi.LlLI1) p016IiL.LlLI1.m416llL1ii(llLI1);
        if (llLI1 != IiLi.LlLI1.STRONG) {
            this.f26568IL1Iii = true;
        }
        return this;
    }

    public int ILil() {
        int i = this.f26567I1I;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public IiLi.LlLI1 Ilil() {
        return (IiLi.LlLI1) p016IiL.ILL.IL1Iii(this.f6773IL, IiLi.LlLI1.STRONG);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Equivalence m6064IL() {
        return (Equivalence) p016IiL.ILL.IL1Iii(this.f6774lLi1LL, Ilil().ILil());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LLlIiil m6065IiL(Equivalence equivalence) {
        Equivalence equivalence2 = this.f6774lLi1LL;
        p016IiL.LlLI1.m420l(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f6774lLi1LL = (Equivalence) p016IiL.LlLI1.m416llL1ii(equivalence);
        this.f26568IL1Iii = true;
        return this;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public LLlIiil m6066Ll1() {
        return m6070il(IiLi.LlLI1.WEAK);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ConcurrentMap m6067L11I() {
        return !this.f26568IL1Iii ? new ConcurrentHashMap(I1I(), 0.75f, ILil()) : IiLi.IL1Iii(this);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public LLlIiil m6068iILLL1(int i) {
        int i2 = this.f26569ILil;
        p016IiL.LlLI1.llliI(i2 == -1, "initial capacity was already set to %s", i2);
        p016IiL.LlLI1.m409IL(i >= 0);
        this.f26569ILil = i;
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IiLi.LlLI1 m6069lLi1LL() {
        return (IiLi.LlLI1) p016IiL.ILL.IL1Iii(this.f26570Ilil, IiLi.LlLI1.STRONG);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public LLlIiil m6070il(IiLi.LlLI1 llLI1) {
        IiLi.LlLI1 llLI12 = this.f6773IL;
        p016IiL.LlLI1.m420l(llLI12 == null, "Key strength was already set to %s", llLI12);
        this.f6773IL = (IiLi.LlLI1) p016IiL.LlLI1.m416llL1ii(llLI1);
        if (llLI1 != IiLi.LlLI1.STRONG) {
            this.f26568IL1Iii = true;
        }
        return this;
    }

    public String toString() {
        ILL.ILil ILil2 = p016IiL.ILL.ILil(this);
        int i = this.f26569ILil;
        if (i != -1) {
            ILil2.ILil("initialCapacity", i);
        }
        int i2 = this.f26567I1I;
        if (i2 != -1) {
            ILil2.ILil("concurrencyLevel", i2);
        }
        IiLi.LlLI1 llLI1 = this.f6773IL;
        if (llLI1 != null) {
            ILil2.m395IL("keyStrength", p016IiL.I1I.Ilil(llLI1.toString()));
        }
        IiLi.LlLI1 llLI12 = this.f26570Ilil;
        if (llLI12 != null) {
            ILil2.m395IL("valueStrength", p016IiL.I1I.Ilil(llLI12.toString()));
        }
        if (this.f6774lLi1LL != null) {
            ILil2.ILL("keyEquivalence");
        }
        return ILil2.toString();
    }
}
