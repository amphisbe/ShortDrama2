package com.google.protobuf;

import com.google.protobuf.l1Lll;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class C1 {
    private static final C1 FULL_INSTANCE;
    private static final C1 LITE_INSTANCE;

    /* JADX INFO: renamed from: com.google.protobuf.丨1$ILil */
    public static final class ILil extends C1 {
        private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private ILil() {
            super();
        }

        @Override // com.google.protobuf.C1
        public <L> List<L> mutableListAt(Object obj, long j) {
            return mutableListAt(obj, j, 10);
        }

        private static <L> List<L> mutableListAt(Object obj, long j, int i) {
            List<L> list = getList(obj, j);
            if (list.isEmpty()) {
                List<L> i1i1i1l = list instanceof iI1LI ? new i1I1I1l(i) : ((list instanceof llI11I) && (list instanceof l1Lll.InterfaceC2088il)) ? ((l1Lll.InterfaceC2088il) list).mutableCopyWithCapacity(i) : new ArrayList<>(i);
                iiLL.putObject(obj, j, i1i1i1l);
                return i1i1i1l;
            }
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i);
                arrayList.addAll(list);
                iiLL.putObject(obj, j, arrayList);
                return arrayList;
            }
            if (list instanceof ii1) {
                i1I1I1l i1i1i1l2 = new i1I1I1l(list.size() + i);
                i1i1i1l2.addAll((ii1) list);
                iiLL.putObject(obj, j, i1i1i1l2);
                return i1i1i1l2;
            }
            if ((list instanceof llI11I) && (list instanceof l1Lll.InterfaceC2088il)) {
                l1Lll.InterfaceC2088il interfaceC2088il = (l1Lll.InterfaceC2088il) list;
                if (!interfaceC2088il.isModifiable()) {
                    l1Lll.InterfaceC2088il interfaceC2088ilMutableCopyWithCapacity = interfaceC2088il.mutableCopyWithCapacity(list.size() + i);
                    iiLL.putObject(obj, j, interfaceC2088ilMutableCopyWithCapacity);
                    return interfaceC2088ilMutableCopyWithCapacity;
                }
            }
            return list;
        }

        public static <E> List<E> getList(Object obj, long j) {
            return (List) iiLL.getObject(obj, j);
        }

        @Override // com.google.protobuf.C1
        public void makeImmutableListAt(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) iiLL.getObject(obj, j);
            if (list instanceof iI1LI) {
                objUnmodifiableList = ((iI1LI) list).getUnmodifiableView();
            } else if (!UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                if ((list instanceof llI11I) && (list instanceof l1Lll.InterfaceC2088il)) {
                    l1Lll.InterfaceC2088il interfaceC2088il = (l1Lll.InterfaceC2088il) list;
                    if (interfaceC2088il.isModifiable()) {
                        interfaceC2088il.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            } else {
                return;
            }
            iiLL.putObject(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.C1
        public <E> void mergeListsAt(Object obj, Object obj2, long j) {
            List list = getList(obj2, j);
            List listMutableListAt = mutableListAt(obj, j, list.size());
            int size = listMutableListAt.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listMutableListAt.addAll(list);
            }
            if (size > 0) {
                list = listMutableListAt;
            }
            iiLL.putObject(obj, j, list);
        }
    }

    public abstract void makeImmutableListAt(Object obj, long j);

    public abstract <L> void mergeListsAt(Object obj, Object obj2, long j);

    public abstract <L> List<L> mutableListAt(Object obj, long j);

    /* JADX INFO: renamed from: com.google.protobuf.丨1$I1I */
    public static final class I1I extends C1 {
        private I1I() {
            super();
        }

        public static <E> l1Lll.InterfaceC2088il getProtobufList(Object obj, long j) {
            return (l1Lll.InterfaceC2088il) iiLL.getObject(obj, j);
        }

        @Override // com.google.protobuf.C1
        public void makeImmutableListAt(Object obj, long j) {
            getProtobufList(obj, j).makeImmutable();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.protobuf.l1Lll$丨il, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.protobuf.C1
        public <E> void mergeListsAt(Object obj, Object obj2, long j) {
            l1Lll.InterfaceC2088il protobufList = getProtobufList(obj, j);
            ?? protobufList2 = getProtobufList(obj2, j);
            int size = protobufList.size();
            int size2 = protobufList2.size();
            ?? r0 = protobufList;
            r0 = protobufList;
            if (size > 0 && size2 > 0) {
                boolean zIsModifiable = protobufList.isModifiable();
                ?? MutableCopyWithCapacity = protobufList;
                if (!zIsModifiable) {
                    MutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(size2 + size);
                }
                MutableCopyWithCapacity.addAll(protobufList2);
                r0 = MutableCopyWithCapacity;
            }
            if (size > 0) {
                protobufList2 = r0;
            }
            iiLL.putObject(obj, j, (Object) protobufList2);
        }

        @Override // com.google.protobuf.C1
        public <L> List<L> mutableListAt(Object obj, long j) {
            int i;
            l1Lll.InterfaceC2088il protobufList = getProtobufList(obj, j);
            if (!protobufList.isModifiable()) {
                int size = protobufList.size();
                if (size == 0) {
                    i = 10;
                } else {
                    i = size * 2;
                }
                l1Lll.InterfaceC2088il interfaceC2088ilMutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(i);
                iiLL.putObject(obj, j, interfaceC2088ilMutableCopyWithCapacity);
                return interfaceC2088ilMutableCopyWithCapacity;
            }
            return protobufList;
        }
    }

    static {
        FULL_INSTANCE = new ILil();
        LITE_INSTANCE = new I1I();
    }

    private C1() {
    }

    public static C1 full() {
        return FULL_INSTANCE;
    }

    public static C1 lite() {
        return LITE_INSTANCE;
    }
}
