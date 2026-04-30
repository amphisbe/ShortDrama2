package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.InterfaceC2008iiilI;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.common.collect.Lll丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class LllI11 extends l1iII {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int[] f6846I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final int[] f6847IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImmutableMap f6848L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final Object[][] f26580LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImmutableMap f6849LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final int[] f6850iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImmutableMap f6851ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final int[] f6852lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImmutableMap f6853;

    /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$I1I */
    public final class I1I extends IL {
        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return false;
        }

        public I1I() {
            super(LllI11.this.f6852lliiI1.length);
        }

        @Override // com.google.common.collect.LllI11.IL
        public ImmutableMap Ilil() {
            return LllI11.this.f6853;
        }

        @Override // com.google.common.collect.LllI11.IL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableMap I1I(int i) {
            return LllI11.this.new ILil(i);
        }

        @Override // com.google.common.collect.LllI11.IL, com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$ILil */
    public final class ILil extends IL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6856;

        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return true;
        }

        public ILil(int i) {
            super(LllI11.this.f6852lliiI1[i]);
            this.f6856 = i;
        }

        @Override // com.google.common.collect.LllI11.IL
        public Object I1I(int i) {
            return LllI11.this.f26580LLL[i][this.f6856];
        }

        @Override // com.google.common.collect.LllI11.IL
        public ImmutableMap Ilil() {
            return LllI11.this.f6851ill;
        }

        @Override // com.google.common.collect.LllI11.IL, com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$I丨L, reason: invalid class name */
    public static abstract class IL extends ImmutableMap.I1I {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f6857ill;

        /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$I丨L$IL1Iii */
        public class IL1Iii extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public int f6859L11 = -1;

            /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
            public final int f6860LlIl;

            public IL1Iii() {
                this.f6860LlIl = IL.this.Ilil().size();
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                int i = this.f6859L11;
                while (true) {
                    this.f6859L11 = i + 1;
                    int i2 = this.f6859L11;
                    if (i2 >= this.f6860LlIl) {
                        return (Map.Entry) ILil();
                    }
                    Object objI1I = IL.this.I1I(i2);
                    if (objI1I != null) {
                        return I1LilL.m5832L11I(IL.this.ILil(this.f6859L11), objI1I);
                    }
                    i = this.f6859L11;
                }
            }
        }

        public abstract Object I1I(int i);

        public abstract ImmutableMap Ilil();

        @Override // com.google.common.collect.ImmutableMap.I1I
        public liIlil IL1Iii() {
            return new IL1Iii();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean m6110IL() {
            return this.f6857ill == Ilil().size();
        }

        @Override // java.util.Map
        public int size() {
            return this.f6857ill;
        }

        public IL(int i) {
            this.f6857ill = i;
        }

        public Object ILil(int i) {
            return Ilil().keySet().asList().get(i);
        }

        @Override // com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public ImmutableSet createKeySet() {
            if (m6110IL()) {
                return Ilil().keySet();
            }
            return super.createKeySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) Ilil().get(obj);
            if (num == null) {
                return null;
            }
            return I1I(num.intValue());
        }

        @Override // com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends IL {
        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return false;
        }

        public iILLL1() {
            super(LllI11.this.f6847IIiI.length);
        }

        @Override // com.google.common.collect.LllI11.IL
        public ImmutableMap Ilil() {
            return LllI11.this.f6851ill;
        }

        @Override // com.google.common.collect.LllI11.IL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ImmutableMap I1I(int i) {
            return LllI11.this.new lLi1LL(i);
        }

        @Override // com.google.common.collect.LllI11.IL, com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Lll丨I11$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL extends IL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6863;

        @Override // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return true;
        }

        public lLi1LL(int i) {
            super(LllI11.this.f6847IIiI[i]);
            this.f6863 = i;
        }

        @Override // com.google.common.collect.LllI11.IL
        public Object I1I(int i) {
            return LllI11.this.f26580LLL[this.f6863][i];
        }

        @Override // com.google.common.collect.LllI11.IL
        public ImmutableMap Ilil() {
            return LllI11.this.f6853;
        }

        @Override // com.google.common.collect.LllI11.IL, com.google.common.collect.ImmutableMap.I1I, com.google.common.collect.ImmutableMap
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap columnMap() {
        return ImmutableMap.copyOf((Map) this.f6849LlIl);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public Object get(Object obj, Object obj2) {
        Integer num = (Integer) this.f6851ill.get(obj);
        Integer num2 = (Integer) this.f6853.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return this.f26580LLL[num.intValue()][num2.intValue()];
    }

    @Override // com.google.common.collect.l1iII
    public InterfaceC2008iiilI.IL1Iii getCell(int i) {
        int i2 = this.f6850iI1iI[i];
        int i3 = this.f6846I1L11L[i];
        E e = rowKeySet().asList().get(i2);
        E e2 = columnKeySet().asList().get(i3);
        Object obj = this.f26580LLL[i2][i3];
        Objects.requireNonNull(obj);
        return ImmutableTable.cellOf(e, e2, obj);
    }

    @Override // com.google.common.collect.l1iII
    public Object getValue(int i) {
        Object obj = this.f26580LLL[this.f6850iI1iI[i]][this.f6846I1L11L[i]];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public ImmutableMap rowMap() {
        return ImmutableMap.copyOf((Map) this.f6848L11);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.InterfaceC2008iiilI
    public int size() {
        return this.f6850iI1iI.length;
    }

    @Override // com.google.common.collect.l1iII, com.google.common.collect.ImmutableTable
    public Object writeReplace() {
        return ImmutableTable.ILil.IL1Iii(this, this.f6850iI1iI, this.f6846I1L11L);
    }

    public LllI11(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        this.f26580LLL = (Object[][]) Array.newInstance((Class<?>) Object.class, immutableSet.size(), immutableSet2.size());
        ImmutableMap immutableMapM5840il = I1LilL.m5840il(immutableSet);
        this.f6851ill = immutableMapM5840il;
        ImmutableMap immutableMapM5840il2 = I1LilL.m5840il(immutableSet2);
        this.f6853 = immutableMapM5840il2;
        this.f6847IIiI = new int[immutableMapM5840il.size()];
        this.f6852lliiI1 = new int[immutableMapM5840il2.size()];
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i = 0; i < immutableList.size(); i++) {
            InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) immutableList.get(i);
            Object objILil = iL1Iii.ILil();
            Object objIL1Iii = iL1Iii.IL1Iii();
            Integer num = (Integer) this.f6851ill.get(objILil);
            Objects.requireNonNull(num);
            int iIntValue = num.intValue();
            Integer num2 = (Integer) this.f6853.get(objIL1Iii);
            Objects.requireNonNull(num2);
            int iIntValue2 = num2.intValue();
            ILil(objILil, objIL1Iii, this.f26580LLL[iIntValue][iIntValue2], iL1Iii.getValue());
            this.f26580LLL[iIntValue][iIntValue2] = iL1Iii.getValue();
            int[] iArr3 = this.f6847IIiI;
            iArr3[iIntValue] = iArr3[iIntValue] + 1;
            int[] iArr4 = this.f6852lliiI1;
            iArr4[iIntValue2] = iArr4[iIntValue2] + 1;
            iArr[i] = iIntValue;
            iArr2[i] = iIntValue2;
        }
        this.f6850iI1iI = iArr;
        this.f6846I1L11L = iArr2;
        this.f6848L11 = new iILLL1();
        this.f6849LlIl = new I1I();
    }
}
