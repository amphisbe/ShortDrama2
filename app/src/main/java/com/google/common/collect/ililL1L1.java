package com.google.common.collect;

import com.google.common.collect.ii111i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ililL1L1 extends ImmutableBiMap {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ililL1L1 f6941lliiI1 = new ililL1L1();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final transient ililL1L1 f6942IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final transient int f6943L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final transient int f6944LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object f6945ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient Object[] f6946;

    public ililL1L1() {
        this.f6945ill = null;
        this.f6946 = new Object[0];
        this.f6943L11 = 0;
        this.f6944LlIl = 0;
        this.f6942IIiI = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new ii111i.IL1Iii(this, this.f6946, this.f6943L11, this.f6944LlIl);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new ii111i.ILil(this, new ii111i.I1I(this.f6946, this.f6943L11, this.f6944LlIl));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objIlil = ii111i.Ilil(this.f6945ill, this.f6946, this.f6944LlIl, this.f6943L11, obj);
        if (objIlil == null) {
            return null;
        }
        return objIlil;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.I11li1
    public ImmutableBiMap inverse() {
        return this.f6942IIiI;
    }

    @Override // java.util.Map
    public int size() {
        return this.f6944LlIl;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }

    public ililL1L1(Object[] objArr, int i) {
        this.f6946 = objArr;
        this.f6944LlIl = i;
        this.f6943L11 = 0;
        int iChooseTableSize = i >= 2 ? ImmutableSet.chooseTableSize(i) : 0;
        this.f6945ill = ii111i.m6285IL(objArr, i, iChooseTableSize, 0);
        this.f6942IIiI = new ililL1L1(ii111i.m6285IL(objArr, i, iChooseTableSize, 1), objArr, i, this);
    }

    public ililL1L1(Object obj, Object[] objArr, int i, ililL1L1 ilill1l1) {
        this.f6945ill = obj;
        this.f6946 = objArr;
        this.f6943L11 = 1;
        this.f6944LlIl = i;
        this.f6942IIiI = ilill1l1;
    }
}
