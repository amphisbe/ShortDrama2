package com.google.common.collect;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class Ii11i {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class I1I {
        public static final I1I ANY_PRESENT = new IL1Iii("ANY_PRESENT", 0);
        public static final I1I LAST_PRESENT = new ILil("LAST_PRESENT", 1);
        public static final I1I FIRST_PRESENT = new C0403I1I("FIRST_PRESENT", 2);
        public static final I1I FIRST_AFTER = new IL("FIRST_AFTER", 3);
        public static final I1I LAST_BEFORE = new lLi1LL("LAST_BEFORE", 4);
        private static final /* synthetic */ I1I[] $VALUES = IL1Iii();

        /* JADX INFO: renamed from: com.google.common.collect.Ii11i$I1I$I1I, reason: collision with other inner class name */
        public enum C0403I1I extends I1I {
            public C0403I1I(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.I1I
            public int resultIndex(Comparator comparator, Object obj, List list, int i) {
                int i2 = 0;
                while (i2 < i) {
                    int i3 = (i2 + i) >>> 1;
                    if (comparator.compare(list.get(i3), obj) < 0) {
                        i2 = i3 + 1;
                    } else {
                        i = i3;
                    }
                }
                return i2;
            }
        }

        public enum IL1Iii extends I1I {
            public IL1Iii(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.I1I
            public int resultIndex(Comparator comparator, Object obj, List list, int i) {
                return i;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii11i$I1I$I丨L, reason: invalid class name */
        public enum IL extends I1I {
            public IL(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.I1I
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                return I1I.LAST_PRESENT.resultIndex(comparator, e, list, i) + 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii11i$I1I$l丨Li1LL, reason: invalid class name */
        public enum lLi1LL extends I1I {
            public lLi1LL(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.I1I
            public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i) {
                return I1I.FIRST_PRESENT.resultIndex(comparator, e, list, i) - 1;
            }
        }

        public I1I(String str, int i) {
        }

        public static /* synthetic */ I1I[] IL1Iii() {
            return new I1I[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
        }

        public abstract int resultIndex(Comparator comparator, Object obj, List list, int i);

        public enum ILil extends I1I {
            public ILil(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.I1I
            public int resultIndex(Comparator comparator, Object obj, List list, int i) {
                int size = list.size() - 1;
                while (i < size) {
                    int i2 = ((i + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i2), obj) > 0) {
                        size = i2 - 1;
                    } else {
                        i = i2;
                    }
                }
                return i;
            }
        }

        public static I1I valueOf(String str) {
            return (I1I) Enum.valueOf(I1I.class, str);
        }

        public static I1I[] values() {
            return (I1I[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class ILil {
        public static final ILil NEXT_LOWER = new IL1Iii("NEXT_LOWER", 0);
        public static final ILil NEXT_HIGHER = new C0404ILil("NEXT_HIGHER", 1);
        public static final ILil INVERTED_INSERTION_INDEX = new I1I("INVERTED_INSERTION_INDEX", 2);
        private static final /* synthetic */ ILil[] $VALUES = IL1Iii();

        public enum I1I extends ILil {
            public I1I(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.ILil
            public int resultIndex(int i) {
                return ~i;
            }
        }

        public enum IL1Iii extends ILil {
            public IL1Iii(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.ILil
            public int resultIndex(int i) {
                return i - 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii11i$ILil$ILil, reason: collision with other inner class name */
        public enum C0404ILil extends ILil {
            public C0404ILil(String str, int i) {
                super(str, i);
            }

            @Override // com.google.common.collect.Ii11i.ILil
            public int resultIndex(int i) {
                return i;
            }
        }

        public ILil(String str, int i) {
        }

        public static /* synthetic */ ILil[] IL1Iii() {
            return new ILil[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
        }

        public abstract int resultIndex(int i);

        public static ILil valueOf(String str) {
            return (ILil) Enum.valueOf(ILil.class, str);
        }

        public static ILil[] values() {
            return (ILil[]) $VALUES.clone();
        }
    }

    public static int I1I(List list, Object obj, Comparator comparator, I1I i1i, ILil iLil) {
        p016IiL.LlLI1.m416llL1ii(comparator);
        p016IiL.LlLI1.m416llL1ii(list);
        p016IiL.LlLI1.m416llL1ii(i1i);
        p016IiL.LlLI1.m416llL1ii(iLil);
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            int iCompare = comparator.compare(obj, list.get(i2));
            if (iCompare < 0) {
                size = i2 - 1;
            } else if (iCompare > 0) {
                i = i2 + 1;
            } else {
                return i + i1i.resultIndex(comparator, obj, list.subList(i, size + 1), i2 - i);
            }
        }
        return iLil.resultIndex(i);
    }

    public static int IL1Iii(List list, L11I l11i, Comparable comparable, I1I i1i, ILil iLil) {
        p016IiL.LlLI1.m416llL1ii(comparable);
        return ILil(list, l11i, comparable, AbstractC2026llL1.m6249lLi1LL(), i1i, iLil);
    }

    public static int ILil(List list, L11I l11i, Object obj, Comparator comparator, I1I i1i, ILil iLil) {
        return I1I(LLIIllII.m6055ILl(list, l11i), obj, comparator, i1i, iLil);
    }
}
