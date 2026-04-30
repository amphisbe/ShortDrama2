package com.google.protobuf;

import com.google.android.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class l1Lll {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final ByteBuffer EMPTY_BYTE_BUFFER;
    public static final AbstractC2082ILl EMPTY_CODED_INPUT_STREAM;
    static final Charset US_ASCII = Charset.forName("US-ASCII");
    static final Charset UTF_8 = Charset.forName("UTF-8");
    static final Charset ISO_8859_1 = Charset.forName(C.ISO88591_NAME);

    public interface I1I {
        int getNumber();
    }

    public interface IL1Iii extends InterfaceC2088il {
        void addBoolean(boolean z);

        boolean getBoolean(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        IL1Iii mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* bridge */ /* synthetic */ InterfaceC2088il mutableCopyWithCapacity(int i);

        boolean setBoolean(int i, boolean z);
    }

    public interface ILil extends InterfaceC2088il {
        void addDouble(double d);

        double getDouble(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        ILil mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* bridge */ /* synthetic */ InterfaceC2088il mutableCopyWithCapacity(int i);

        double setDouble(int i, double d);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$I丨L, reason: invalid class name */
    public interface IL {
        I1I findValueByNumber(int i);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$I丨iL, reason: invalid class name */
    public interface IiL extends InterfaceC2088il {
        void addInt(int i);

        int getInt(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        IiL mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* bridge */ /* synthetic */ InterfaceC2088il mutableCopyWithCapacity(int i);

        int setInt(int i, int i2);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$L丨1丨1丨I, reason: invalid class name */
    public interface L11I extends InterfaceC2088il {
        void addLong(long j);

        long getLong(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        L11I mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* bridge */ /* synthetic */ InterfaceC2088il mutableCopyWithCapacity(int i);

        long setLong(int i, long j);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$iI丨LLL1, reason: invalid class name */
    public interface iILLL1 extends InterfaceC2088il {
        void addFloat(float f);

        float getFloat(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ boolean isModifiable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* synthetic */ void makeImmutable();

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        iILLL1 mutableCopyWithCapacity(int i);

        @Override // com.google.protobuf.l1Lll.InterfaceC2088il
        /* bridge */ /* synthetic */ InterfaceC2088il mutableCopyWithCapacity(int i);

        float setFloat(int i, float f);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        boolean isInRange(int i);
    }

    /* JADX INFO: renamed from: com.google.protobuf.l1Lll$丨il, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC2088il extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        InterfaceC2088il mutableCopyWithCapacity(int i);
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static boolean equalsByteBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        LI11.clear(byteBufferDuplicate);
        ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
        LI11.clear(byteBufferDuplicate2);
        return byteBufferDuplicate.equals(byteBufferDuplicate2);
    }

    public static int hashBoolean(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int hashCode(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + hashCode(it.next());
        }
        return iHashCode;
    }

    public static int hashCodeByteBuffer(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iHashCodeByteBuffer = 1;
        while (it.hasNext()) {
            iHashCodeByteBuffer = (iHashCodeByteBuffer * 31) + hashCodeByteBuffer(it.next());
        }
        return iHashCodeByteBuffer;
    }

    public static int hashLong(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static boolean isValidUtf8(ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static int partialHash(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = AbstractC2082ILl.newInstance(bArr);
    }

    public static byte[] byteArrayDefaultValue(String str) {
        return str.getBytes(ISO_8859_1);
    }

    public static ByteString bytesDefaultValue(String str) {
        return ByteString.copyFrom(str.getBytes(ISO_8859_1));
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static <T extends iil1> T getDefaultInstance(Class<T> cls) {
        try {
            java.lang.reflect.Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get default instance for " + cls, e);
        }
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return iL11ll.isValidUtf8(bArr);
    }

    public static Object mergeMessage(Object obj, Object obj2) {
        return ((iil1) obj).toBuilder().mergeFrom((iil1) obj2).buildPartial();
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(ISO_8859_1), UTF_8);
    }

    public static byte[] toByteArray(String str) {
        return str.getBytes(UTF_8);
    }

    public static String toStringUtf8(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    private l1Lll() {
    }

    public static ByteBuffer byteBufferDefaultValue(String str) {
        return ByteBuffer.wrap(byteArrayDefaultValue(str));
    }

    public static ByteBuffer copyByteBuffer(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static boolean equals(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(byte[] bArr) {
        return hashCode(bArr, 0, bArr.length);
    }

    public static int hashCodeByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iPartialHash = partialHash(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (iPartialHash == 0) {
                return 1;
            }
            return iPartialHash;
        }
        int iCapacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        LI11.clear(byteBufferDuplicate);
        int iCapacity2 = byteBuffer.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = partialHash(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }

    public static int hashEnum(I1I i1i) {
        return i1i.getNumber();
    }

    public static int hashEnumList(List<? extends I1I> list) {
        Iterator<? extends I1I> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashCode(byte[] bArr, int i, int i2) {
        int iPartialHash = partialHash(i2, bArr, i, i2);
        if (iPartialHash == 0) {
            return 1;
        }
        return iPartialHash;
    }

    public static boolean equalsByteBuffer(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!equalsByteBuffer(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }
}
