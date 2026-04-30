package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import kotlin.UShort;

/* JADX INFO: renamed from: com.google.common.collect.丨ii丨111i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ii111i extends ImmutableMap {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final ImmutableMap f7063LlIl = new ii111i(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final transient int f7064L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient Object f7065ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient Object[] f7066;

    /* JADX INFO: renamed from: com.google.common.collect.丨ii丨111i$I1I */
    public static final class I1I extends ImmutableList {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final transient int f7067L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient Object[] f7068ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final transient int f7069;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i) {
            p016IiL.LlLI1.Lil(i, this.f7067L11);
            Object obj = this.f7068ill[(i * 2) + this.f7069];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f7067L11;
        }

        public I1I(Object[] objArr, int i, int i2) {
            this.f7068ill = objArr;
            this.f7069 = i;
            this.f7067L11 = i2;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨ii丨111i$IL1Iii */
    public static class IL1Iii extends ImmutableSet {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final transient int f7070L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final transient int f7071LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient ImmutableMap f7072ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final transient Object[] f7073;

        /* JADX INFO: renamed from: com.google.common.collect.丨ii丨111i$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0413IL1Iii extends ImmutableList {
            @Override // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            public C0413IL1Iii() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i) {
                p016IiL.LlLI1.Lil(i, IL1Iii.this.f7071LlIl);
                int i2 = i * 2;
                Object obj = IL1Iii.this.f7073[IL1Iii.this.f7070L11 + i2];
                Objects.requireNonNull(obj);
                Object obj2 = IL1Iii.this.f7073[i2 + (IL1Iii.this.f7070L11 ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return IL1Iii.this.f7071LlIl;
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f7072ill.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet
        public ImmutableList createAsList() {
            return new C0413IL1Iii();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return asList().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f7071LlIl;
        }

        public IL1Iii(ImmutableMap immutableMap, Object[] objArr, int i, int i2) {
            this.f7072ill = immutableMap;
            this.f7073 = objArr;
            this.f7070L11 = i;
            this.f7071LlIl = i2;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i) {
            return asList().copyIntoArray(objArr, i);
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨ii丨111i$ILil */
    public static final class ILil extends ImmutableSet {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient ImmutableMap f7075ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final transient ImmutableList f7076;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList asList() {
            return this.f7076;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f7075ill.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return asList().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f7075ill.size();
        }

        public ILil(ImmutableMap immutableMap, ImmutableList immutableList) {
            this.f7075ill = immutableMap;
            this.f7076 = immutableList;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i) {
            return asList().copyIntoArray(objArr, i);
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static Object I1I(Object[] objArr, int i, int i2, int i3) {
        int i4;
        ImmutableMap.ILil.IL1Iii iL1Iii = null;
        int i5 = 1;
        if (i == 1) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj2);
            AbstractC2034i.IL1Iii(obj, obj2);
            return null;
        }
        int i6 = i2 - 1;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i7 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = (i8 * 2) + i3;
                int i10 = (i7 * 2) + i3;
                Object obj3 = objArr[i9];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i9 ^ 1];
                Objects.requireNonNull(obj4);
                AbstractC2034i.IL1Iii(obj3, obj4);
                int iI1I = AbstractC2016l11.I1I(obj3.hashCode());
                while (true) {
                    int i11 = iI1I & i6;
                    int i12 = bArr[i11] & 255;
                    if (i12 == 255) {
                        bArr[i11] = (byte) i10;
                        if (i7 < i8) {
                            objArr[i10] = obj3;
                            objArr[i10 ^ 1] = obj4;
                        }
                        i7++;
                    } else {
                        if (obj3.equals(objArr[i12])) {
                            int i13 = i12 ^ 1;
                            Object obj5 = objArr[i13];
                            Objects.requireNonNull(obj5);
                            iL1Iii = new ImmutableMap.ILil.IL1Iii(obj3, obj4, obj5);
                            objArr[i13] = obj4;
                            break;
                        }
                        iI1I = i11 + 1;
                    }
                }
            }
            return i7 == i ? bArr : new Object[]{bArr, Integer.valueOf(i7), iL1Iii};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                int i16 = (i15 * 2) + i3;
                int i17 = (i14 * 2) + i3;
                Object obj6 = objArr[i16];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj7);
                AbstractC2034i.IL1Iii(obj6, obj7);
                int iI1I2 = AbstractC2016l11.I1I(obj6.hashCode());
                while (true) {
                    int i18 = iI1I2 & i6;
                    int i19 = sArr[i18] & UShort.MAX_VALUE;
                    if (i19 == 65535) {
                        sArr[i18] = (short) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj6;
                            objArr[i17 ^ 1] = obj7;
                        }
                        i14++;
                    } else {
                        if (obj6.equals(objArr[i19])) {
                            int i20 = i19 ^ 1;
                            Object obj8 = objArr[i20];
                            Objects.requireNonNull(obj8);
                            iL1Iii = new ImmutableMap.ILil.IL1Iii(obj6, obj7, obj8);
                            objArr[i20] = obj7;
                            break;
                        }
                        iI1I2 = i18 + 1;
                    }
                }
            }
            return i14 == i ? sArr : new Object[]{sArr, Integer.valueOf(i14), iL1Iii};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i21 = 0;
        int i22 = 0;
        while (i21 < i) {
            int i23 = (i21 * 2) + i3;
            int i24 = (i22 * 2) + i3;
            Object obj9 = objArr[i23];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i23 ^ i5];
            Objects.requireNonNull(obj10);
            AbstractC2034i.IL1Iii(obj9, obj10);
            int iI1I3 = AbstractC2016l11.I1I(obj9.hashCode());
            while (true) {
                int i25 = iI1I3 & i6;
                int i26 = iArr[i25];
                if (i26 == -1) {
                    iArr[i25] = i24;
                    if (i22 < i21) {
                        objArr[i24] = obj9;
                        objArr[i24 ^ 1] = obj10;
                    }
                    i22++;
                    i4 = i5;
                } else {
                    i4 = i5;
                    if (obj9.equals(objArr[i26])) {
                        int i27 = i26 ^ 1;
                        Object obj11 = objArr[i27];
                        Objects.requireNonNull(obj11);
                        iL1Iii = new ImmutableMap.ILil.IL1Iii(obj9, obj10, obj11);
                        objArr[i27] = obj10;
                        break;
                    }
                    iI1I3 = i25 + 1;
                    i5 = i4;
                }
            }
            i21++;
            i5 = i4;
        }
        int i28 = i5;
        if (i22 == i) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i28] = Integer.valueOf(i22);
        objArr2[2] = iL1Iii;
        return objArr2;
    }

    public static ii111i IL1Iii(int i, Object[] objArr) {
        return ILil(i, objArr, null);
    }

    public static Object Ilil(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iI1I = AbstractC2016l11.I1I(obj2.hashCode());
            while (true) {
                int i3 = iI1I & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iI1I = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iI1I2 = AbstractC2016l11.I1I(obj2.hashCode());
            while (true) {
                int i5 = iI1I2 & length2;
                int i6 = sArr[i5] & UShort.MAX_VALUE;
                if (i6 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iI1I2 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iI1I3 = AbstractC2016l11.I1I(obj2.hashCode());
            while (true) {
                int i7 = iI1I3 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iI1I3 = i7 + 1;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    public static ii111i ILil(int i, Object[] objArr, ImmutableMap.ILil iLil) {
        if (i == 0) {
            return (ii111i) f7063LlIl;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            AbstractC2034i.IL1Iii(obj, obj2);
            return new ii111i(null, objArr, 1);
        }
        p016IiL.LlLI1.iIi1(i, objArr.length >> 1);
        Object objI1I = I1I(objArr, i, ImmutableSet.chooseTableSize(i), 0);
        if (objI1I instanceof Object[]) {
            Object[] objArr2 = (Object[]) objI1I;
            ImmutableMap.ILil.IL1Iii iL1Iii = (ImmutableMap.ILil.IL1Iii) objArr2[2];
            if (iLil == null) {
                throw iL1Iii.IL1Iii();
            }
            iLil.f26532Ilil = iL1Iii;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objI1I = obj3;
            i = iIntValue;
        }
        return new ii111i(objI1I, objArr, i);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new IL1Iii(this, this.f7066, 0, this.f7064L11);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new ILil(this, new I1I(this.f7066, 0, this.f7064L11));
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableCollection createValues() {
        return new I1I(this.f7066, 1, this.f7064L11);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        Object objIlil = Ilil(this.f7065ill, this.f7066, this.f7064L11, 0, obj);
        if (objIlil == null) {
            return null;
        }
        return objIlil;
    }

    @Override // java.util.Map
    public int size() {
        return this.f7064L11;
    }

    public ii111i(Object obj, Object[] objArr, int i) {
        this.f7065ill = obj;
        this.f7066 = objArr;
        this.f7064L11 = i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object m6285IL(Object[] objArr, int i, int i2, int i3) {
        Object objI1I = I1I(objArr, i, i2, i3);
        if (!(objI1I instanceof Object[])) {
            return objI1I;
        }
        throw ((ImmutableMap.ILil.IL1Iii) ((Object[]) objI1I)[2]).IL1Iii();
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }
}
