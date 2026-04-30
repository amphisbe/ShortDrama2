package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.l1Lll;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IiL {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int decodeExtension(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.IiL iiL, i1lL1l i1ll1l, ILil iLil) throws IOException {
        int i4;
        int i5;
        iI iIVar = extendableMessage.extensions;
        int i6 = i >>> 3;
        if (iiL.descriptor.isRepeated() && iiL.descriptor.isPacked()) {
            switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iiL.getLiteType().ordinal()]) {
                case 1:
                    C2086ill c2086ill = new C2086ill();
                    int iDecodePackedDoubleList = decodePackedDoubleList(bArr, i2, c2086ill, iLil);
                    iIVar.setField(iiL.descriptor, c2086ill);
                    return iDecodePackedDoubleList;
                case 2:
                    LlLiLL llLiLL = new LlLiLL();
                    int iDecodePackedFloatList = decodePackedFloatList(bArr, i2, llLiLL, iLil);
                    iIVar.setField(iiL.descriptor, llLiLL);
                    return iDecodePackedFloatList;
                case 3:
                case 4:
                    ILI1Ll iLI1Ll = new ILI1Ll();
                    int iDecodePackedVarint64List = decodePackedVarint64List(bArr, i2, iLI1Ll, iLil);
                    iIVar.setField(iiL.descriptor, iLI1Ll);
                    return iDecodePackedVarint64List;
                case 5:
                case 6:
                    L1iI1 l1iI1 = new L1iI1();
                    int iDecodePackedVarint32List = decodePackedVarint32List(bArr, i2, l1iI1, iLil);
                    iIVar.setField(iiL.descriptor, l1iI1);
                    return iDecodePackedVarint32List;
                case 7:
                case 8:
                    ILI1Ll iLI1Ll2 = new ILI1Ll();
                    int iDecodePackedFixed64List = decodePackedFixed64List(bArr, i2, iLI1Ll2, iLil);
                    iIVar.setField(iiL.descriptor, iLI1Ll2);
                    return iDecodePackedFixed64List;
                case 9:
                case 10:
                    L1iI1 l1iI12 = new L1iI1();
                    int iDecodePackedFixed32List = decodePackedFixed32List(bArr, i2, l1iI12, iLil);
                    iIVar.setField(iiL.descriptor, l1iI12);
                    return iDecodePackedFixed32List;
                case 11:
                    C2096il c2096il = new C2096il();
                    int iDecodePackedBoolList = decodePackedBoolList(bArr, i2, c2096il, iLil);
                    iIVar.setField(iiL.descriptor, c2096il);
                    return iDecodePackedBoolList;
                case 12:
                    L1iI1 l1iI13 = new L1iI1();
                    int iDecodePackedSInt32List = decodePackedSInt32List(bArr, i2, l1iI13, iLil);
                    iIVar.setField(iiL.descriptor, l1iI13);
                    return iDecodePackedSInt32List;
                case 13:
                    ILI1Ll iLI1Ll3 = new ILI1Ll();
                    int iDecodePackedSInt64List = decodePackedSInt64List(bArr, i2, iLI1Ll3, iLil);
                    iIVar.setField(iiL.descriptor, iLI1Ll3);
                    return iDecodePackedSInt64List;
                case 14:
                    L1iI1 l1iI14 = new L1iI1();
                    int iDecodePackedVarint32List2 = decodePackedVarint32List(bArr, i2, l1iI14, iLil);
                    Ll1.filterUnknownEnumList(extendableMessage, i6, l1iI14, iiL.descriptor.getEnumType(), (Object) null, i1ll1l);
                    iIVar.setField(iiL.descriptor, l1iI14);
                    return iDecodePackedVarint32List2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + iiL.descriptor.getLiteType());
            }
        }
        Object objValueOf = null;
        if (iiL.getLiteType() == WireFormat.FieldType.ENUM) {
            i2 = decodeVarint32(bArr, i2, iLil);
            if (iiL.descriptor.getEnumType().findValueByNumber(iLil.int1) == null) {
                Ll1.storeUnknownEnum(extendableMessage, i6, iLil.int1, null, i1ll1l);
                return i2;
            }
            objValueOf = Integer.valueOf(iLil.int1);
        } else {
            switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[iiL.getLiteType().ordinal()]) {
                case 1:
                    i4 = i2;
                    objValueOf = Double.valueOf(decodeDouble(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 2:
                    i5 = i2;
                    objValueOf = Float.valueOf(decodeFloat(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 3:
                case 4:
                    i2 = decodeVarint64(bArr, i2, iLil);
                    objValueOf = Long.valueOf(iLil.long1);
                    break;
                case 5:
                case 6:
                    i2 = decodeVarint32(bArr, i2, iLil);
                    objValueOf = Integer.valueOf(iLil.int1);
                    break;
                case 7:
                case 8:
                    i4 = i2;
                    objValueOf = Long.valueOf(decodeFixed64(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 9:
                case 10:
                    i5 = i2;
                    objValueOf = Integer.valueOf(decodeFixed32(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 11:
                    i2 = decodeVarint64(bArr, i2, iLil);
                    objValueOf = Boolean.valueOf(iLil.long1 != 0);
                    break;
                case 12:
                    i2 = decodeVarint32(bArr, i2, iLil);
                    objValueOf = Integer.valueOf(AbstractC2082ILl.decodeZigZag32(iLil.int1));
                    break;
                case 13:
                    i2 = decodeVarint64(bArr, i2, iLil);
                    objValueOf = Long.valueOf(AbstractC2082ILl.decodeZigZag64(iLil.long1));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = decodeBytes(bArr, i2, iLil);
                    objValueOf = iLil.object1;
                    break;
                case 16:
                    i2 = decodeString(bArr, i2, iLil);
                    objValueOf = iLil.object1;
                    break;
                case 17:
                    int i7 = (i6 << 3) | 4;
                    LllI11 lllI11SchemaFor = I11IIi.getInstance().schemaFor((Class) iiL.getMessageDefaultInstance().getClass());
                    if (iiL.isRepeated()) {
                        int iDecodeGroupField = decodeGroupField(lllI11SchemaFor, bArr, i2, i3, i7, iLil);
                        iIVar.addRepeatedField(iiL.descriptor, iLil.object1);
                        return iDecodeGroupField;
                    }
                    Object field = iIVar.getField(iiL.descriptor);
                    if (field == null) {
                        field = lllI11SchemaFor.newInstance();
                        iIVar.setField(iiL.descriptor, field);
                    }
                    return mergeGroupField(field, lllI11SchemaFor, bArr, i2, i3, i7, iLil);
                case 18:
                    LllI11 lllI11SchemaFor2 = I11IIi.getInstance().schemaFor((Class) iiL.getMessageDefaultInstance().getClass());
                    if (iiL.isRepeated()) {
                        int iDecodeMessageField = decodeMessageField(lllI11SchemaFor2, bArr, i2, i3, iLil);
                        iIVar.addRepeatedField(iiL.descriptor, iLil.object1);
                        return iDecodeMessageField;
                    }
                    Object field2 = iIVar.getField(iiL.descriptor);
                    if (field2 == null) {
                        field2 = lllI11SchemaFor2.newInstance();
                        iIVar.setField(iiL.descriptor, field2);
                    }
                    return mergeMessageField(field2, lllI11SchemaFor2, bArr, i2, i3, iLil);
            }
        }
        if (iiL.isRepeated()) {
            iIVar.addRepeatedField(iiL.descriptor, objValueOf);
            return i2;
        }
        iIVar.setField(iiL.descriptor, objValueOf);
        return i2;
    }

    public static int decodeVarint32(byte[] bArr, int i, ILil iLil) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return decodeVarint32(b, bArr, i2, iLil);
        }
        iLil.int1 = b;
        return i2;
    }

    public static int decodeVarint64(byte[] bArr, int i, ILil iLil) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return decodeVarint64(j, bArr, i2, iLil);
        }
        iLil.long1 = j;
        return i2;
    }

    /* JADX INFO: renamed from: com.google.protobuf.I丨iL$IL1Iii */
    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I丨iL$ILil */
    public static final class ILil {
        public final I1L11L extensionRegistry;
        public int int1;
        public long long1;
        public Object object1;
        public int recursionDepth;

        public ILil() {
            this.extensionRegistry = I1L11L.getEmptyRegistry();
        }

        public ILil(I1L11L i1l11l) {
            i1l11l.getClass();
            this.extensionRegistry = i1l11l;
        }
    }

    private static void checkRecursionLimit(int i) throws InvalidProtocolBufferException {
        if (i >= recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public static int decodeBoolList(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        C2096il c2096il = (C2096il) interfaceC2088il;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, iLil);
        c2096il.addBoolean(iLil.long1 != 0);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            c2096il.addBoolean(iLil.long1 != 0);
        }
        return iDecodeVarint64;
    }

    public static int decodeDoubleList(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        C2086ill c2086ill = (C2086ill) interfaceC2088il;
        c2086ill.addDouble(decodeDouble(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, iLil);
            if (i != iLil.int1) {
                break;
            }
            c2086ill.addDouble(decodeDouble(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    public static int decodeExtensionOrUnknownField(int i, byte[] bArr, int i2, int i3, Object obj, iil1 iil1Var, i1lL1l i1ll1l, ILil iLil) throws IOException {
        GeneratedMessageLite.IiL iiLFindLiteExtensionByNumber = iLil.extensionRegistry.findLiteExtensionByNumber(iil1Var, i >>> 3);
        if (iiLFindLiteExtensionByNumber == null) {
            return decodeUnknownField(i, bArr, i2, i3, lLIL1.getMutableUnknownFields(obj), iLil);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.ensureExtensionsAreMutable();
        return decodeExtension(i, bArr, i2, i3, extendableMessage, iiLFindLiteExtensionByNumber, i1ll1l, iLil);
    }

    public static int decodeFixed32(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int decodeFixed32List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        l1iI1.addInt(decodeFixed32(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, iLil);
            if (i != iLil.int1) {
                break;
            }
            l1iI1.addInt(decodeFixed32(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static long decodeFixed64(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int decodeFixed64List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        iLI1Ll.addLong(decodeFixed64(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, iLil);
            if (i != iLil.int1) {
                break;
            }
            iLI1Ll.addLong(decodeFixed64(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 8;
        }
        return i4;
    }

    public static int decodeFloatList(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        LlLiLL llLiLL = (LlLiLL) interfaceC2088il;
        llLiLL.addFloat(decodeFloat(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, i4, iLil);
            if (i != iLil.int1) {
                break;
            }
            llLiLL.addFloat(decodeFloat(bArr, iDecodeVarint32));
            i4 = iDecodeVarint32 + 4;
        }
        return i4;
    }

    public static int decodeGroupList(LllI11 lllI11, int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iDecodeGroupField = decodeGroupField(lllI11, bArr, i2, i3, i4, iLil);
        interfaceC2088il.add(iLil.object1);
        while (iDecodeGroupField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeGroupField, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeGroupField = decodeGroupField(lllI11, bArr, iDecodeVarint32, i3, i4, iLil);
            interfaceC2088il.add(iLil.object1);
        }
        return iDecodeGroupField;
    }

    public static int decodePackedBoolList(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        C2096il c2096il = (C2096il) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            c2096il.addBoolean(iLil.long1 != 0);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedDoubleList(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        C2086ill c2086ill = (C2086ill) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            c2086ill.addDouble(decodeDouble(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed32List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            l1iI1.addInt(decodeFixed32(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFixed64List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iLI1Ll.addLong(decodeFixed64(bArr, iDecodeVarint32));
            iDecodeVarint32 += 8;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedFloatList(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        LlLiLL llLiLL = (LlLiLL) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            llLiLL.addFloat(decodeFloat(bArr, iDecodeVarint32));
            iDecodeVarint32 += 4;
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt32List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, iLil);
            l1iI1.addInt(AbstractC2082ILl.decodeZigZag32(iLil.int1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedSInt64List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            iLI1Ll.addLong(AbstractC2082ILl.decodeZigZag64(iLil.long1));
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint32List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint32, iLil);
            l1iI1.addInt(iLil.int1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodePackedVarint64List(byte[] bArr, int i, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1 + iDecodeVarint32;
        while (iDecodeVarint32 < i2) {
            iDecodeVarint32 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            iLI1Ll.addLong(iLil.long1);
        }
        if (iDecodeVarint32 == i2) {
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int decodeSInt32List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
        l1iI1.addInt(AbstractC2082ILl.decodeZigZag32(iLil.int1));
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, iLil);
            l1iI1.addInt(AbstractC2082ILl.decodeZigZag32(iLil.int1));
        }
        return iDecodeVarint32;
    }

    public static int decodeSInt64List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, iLil);
        iLI1Ll.addLong(AbstractC2082ILl.decodeZigZag64(iLil.long1));
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            iLI1Ll.addLong(AbstractC2082ILl.decodeZigZag64(iLil.long1));
        }
        return iDecodeVarint64;
    }

    public static int decodeVarint32List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        L1iI1 l1iI1 = (L1iI1) interfaceC2088il;
        int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
        l1iI1.addInt(iLil.int1);
        while (iDecodeVarint32 < i3) {
            int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, iLil);
            l1iI1.addInt(iLil.int1);
        }
        return iDecodeVarint32;
    }

    public static int decodeVarint64List(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) {
        ILI1Ll iLI1Ll = (ILI1Ll) interfaceC2088il;
        int iDecodeVarint64 = decodeVarint64(bArr, i2, iLil);
        iLI1Ll.addLong(iLil.long1);
        while (iDecodeVarint64 < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint64, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeVarint64 = decodeVarint64(bArr, iDecodeVarint32, iLil);
            iLI1Ll.addLong(iLil.long1);
        }
        return iDecodeVarint64;
    }

    public static int mergeGroupField(Object obj, LllI11 lllI11, byte[] bArr, int i, int i2, int i3, ILil iLil) throws IOException {
        int i4 = iLil.recursionDepth + 1;
        iLil.recursionDepth = i4;
        checkRecursionLimit(i4);
        int message = ((lLIL1) lllI11).parseMessage(obj, bArr, i, i2, i3, iLil);
        iLil.recursionDepth--;
        iLil.object1 = obj;
        return message;
    }

    public static int mergeMessageField(Object obj, LllI11 lllI11, byte[] bArr, int i, int i2, ILil iLil) throws IOException {
        int iDecodeVarint32 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iDecodeVarint32 = decodeVarint32(i3, bArr, iDecodeVarint32, iLil);
            i3 = iLil.int1;
        }
        int i4 = iDecodeVarint32;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i5 = iLil.recursionDepth + 1;
        iLil.recursionDepth = i5;
        checkRecursionLimit(i5);
        int i6 = i4 + i3;
        lllI11.mergeFrom(obj, bArr, i4, i6, iLil);
        iLil.recursionDepth--;
        iLil.object1 = obj;
        return i6;
    }

    public static void setRecursionLimit(int i) {
        recursionLimit = i;
    }

    private IiL() {
    }

    public static int decodeBytes(byte[] bArr, int i, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1;
        if (i2 >= 0) {
            if (i2 <= bArr.length - iDecodeVarint32) {
                if (i2 == 0) {
                    iLil.object1 = ByteString.EMPTY;
                    return iDecodeVarint32;
                }
                iLil.object1 = ByteString.copyFrom(bArr, iDecodeVarint32, i2);
                return iDecodeVarint32 + i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeBytesList(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
        int i4 = iLil.int1;
        if (i4 >= 0) {
            if (i4 <= bArr.length - iDecodeVarint32) {
                if (i4 == 0) {
                    interfaceC2088il.add(ByteString.EMPTY);
                } else {
                    interfaceC2088il.add(ByteString.copyFrom(bArr, iDecodeVarint32, i4));
                    iDecodeVarint32 += i4;
                }
                while (iDecodeVarint32 < i3) {
                    int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, iLil);
                    if (i != iLil.int1) {
                        break;
                    }
                    iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, iLil);
                    int i5 = iLil.int1;
                    if (i5 >= 0) {
                        if (i5 <= bArr.length - iDecodeVarint32) {
                            if (i5 == 0) {
                                interfaceC2088il.add(ByteString.EMPTY);
                            } else {
                                interfaceC2088il.add(ByteString.copyFrom(bArr, iDecodeVarint32, i5));
                                iDecodeVarint32 += i5;
                            }
                        } else {
                            throw InvalidProtocolBufferException.truncatedMessage();
                        }
                    } else {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                }
                return iDecodeVarint32;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static double decodeDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(decodeFixed64(bArr, i));
    }

    public static float decodeFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(decodeFixed32(bArr, i));
    }

    public static int decodeGroupField(LllI11 lllI11, byte[] bArr, int i, int i2, int i3, ILil iLil) throws IOException {
        Object objNewInstance = lllI11.newInstance();
        int iMergeGroupField = mergeGroupField(objNewInstance, lllI11, bArr, i, i2, i3, iLil);
        lllI11.makeImmutable(objNewInstance);
        iLil.object1 = objNewInstance;
        return iMergeGroupField;
    }

    public static int decodeMessageField(LllI11 lllI11, byte[] bArr, int i, int i2, ILil iLil) throws IOException {
        Object objNewInstance = lllI11.newInstance();
        int iMergeMessageField = mergeMessageField(objNewInstance, lllI11, bArr, i, i2, iLil);
        lllI11.makeImmutable(objNewInstance);
        iLil.object1 = objNewInstance;
        return iMergeMessageField;
    }

    public static int decodeMessageList(LllI11 lllI11, int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws IOException {
        int iDecodeMessageField = decodeMessageField(lllI11, bArr, i2, i3, iLil);
        interfaceC2088il.add(iLil.object1);
        while (iDecodeMessageField < i3) {
            int iDecodeVarint32 = decodeVarint32(bArr, iDecodeMessageField, iLil);
            if (i != iLil.int1) {
                break;
            }
            iDecodeMessageField = decodeMessageField(lllI11, bArr, iDecodeVarint32, i3, iLil);
            interfaceC2088il.add(iLil.object1);
        }
        return iDecodeMessageField;
    }

    public static int decodeString(byte[] bArr, int i, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                iLil.object1 = "";
                return iDecodeVarint32;
            }
            iLil.object1 = new String(bArr, iDecodeVarint32, i2, l1Lll.UTF_8);
            return iDecodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringList(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
        int i4 = iLil.int1;
        if (i4 >= 0) {
            if (i4 == 0) {
                interfaceC2088il.add("");
            } else {
                interfaceC2088il.add(new String(bArr, iDecodeVarint32, i4, l1Lll.UTF_8));
                iDecodeVarint32 += i4;
            }
            while (iDecodeVarint32 < i3) {
                int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, iLil);
                if (i != iLil.int1) {
                    break;
                }
                iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, iLil);
                int i5 = iLil.int1;
                if (i5 >= 0) {
                    if (i5 == 0) {
                        interfaceC2088il.add("");
                    } else {
                        interfaceC2088il.add(new String(bArr, iDecodeVarint32, i5, l1Lll.UTF_8));
                        iDecodeVarint32 += i5;
                    }
                } else {
                    throw InvalidProtocolBufferException.negativeSize();
                }
            }
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringListRequireUtf8(int i, byte[] bArr, int i2, int i3, l1Lll.InterfaceC2088il interfaceC2088il, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
        int i4 = iLil.int1;
        if (i4 >= 0) {
            if (i4 == 0) {
                interfaceC2088il.add("");
            } else {
                int i5 = iDecodeVarint32 + i4;
                if (iL11ll.isValidUtf8(bArr, iDecodeVarint32, i5)) {
                    interfaceC2088il.add(new String(bArr, iDecodeVarint32, i4, l1Lll.UTF_8));
                    iDecodeVarint32 = i5;
                } else {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
            }
            while (iDecodeVarint32 < i3) {
                int iDecodeVarint322 = decodeVarint32(bArr, iDecodeVarint32, iLil);
                if (i != iLil.int1) {
                    break;
                }
                iDecodeVarint32 = decodeVarint32(bArr, iDecodeVarint322, iLil);
                int i6 = iLil.int1;
                if (i6 >= 0) {
                    if (i6 == 0) {
                        interfaceC2088il.add("");
                    } else {
                        int i7 = iDecodeVarint32 + i6;
                        if (iL11ll.isValidUtf8(bArr, iDecodeVarint32, i7)) {
                            interfaceC2088il.add(new String(bArr, iDecodeVarint32, i6, l1Lll.UTF_8));
                            iDecodeVarint32 = i7;
                        } else {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                    }
                } else {
                    throw InvalidProtocolBufferException.negativeSize();
                }
            }
            return iDecodeVarint32;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeStringRequireUtf8(byte[] bArr, int i, ILil iLil) throws InvalidProtocolBufferException {
        int iDecodeVarint32 = decodeVarint32(bArr, i, iLil);
        int i2 = iLil.int1;
        if (i2 >= 0) {
            if (i2 == 0) {
                iLil.object1 = "";
                return iDecodeVarint32;
            }
            iLil.object1 = iL11ll.decodeUtf8(bArr, iDecodeVarint32, i2);
            return iDecodeVarint32 + i2;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public static int decodeUnknownField(int i, byte[] bArr, int i2, int i3, C2101Lii c2101Lii, ILil iLil) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                c2101Lii.storeField(i, Integer.valueOf(decodeFixed32(bArr, i2)));
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        C2101Lii c2101LiiNewInstance = C2101Lii.newInstance();
                        int i4 = (i & (-8)) | 4;
                        int i5 = iLil.recursionDepth + 1;
                        iLil.recursionDepth = i5;
                        checkRecursionLimit(i5);
                        int i6 = 0;
                        while (true) {
                            if (i2 >= i3) {
                                break;
                            }
                            int iDecodeVarint32 = decodeVarint32(bArr, i2, iLil);
                            i6 = iLil.int1;
                            if (i6 == i4) {
                                i2 = iDecodeVarint32;
                                break;
                            }
                            i2 = decodeUnknownField(i6, bArr, iDecodeVarint32, i3, c2101LiiNewInstance, iLil);
                        }
                        iLil.recursionDepth--;
                        if (i2 <= i3 && i6 == i4) {
                            c2101Lii.storeField(i, c2101LiiNewInstance);
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    int iDecodeVarint322 = decodeVarint32(bArr, i2, iLil);
                    int i7 = iLil.int1;
                    if (i7 >= 0) {
                        if (i7 <= bArr.length - iDecodeVarint322) {
                            if (i7 == 0) {
                                c2101Lii.storeField(i, ByteString.EMPTY);
                            } else {
                                c2101Lii.storeField(i, ByteString.copyFrom(bArr, iDecodeVarint322, i7));
                            }
                            return iDecodeVarint322 + i7;
                        }
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    throw InvalidProtocolBufferException.negativeSize();
                }
                c2101Lii.storeField(i, Long.valueOf(decodeFixed64(bArr, i2)));
                return i2 + 8;
            }
            int iDecodeVarint64 = decodeVarint64(bArr, i2, iLil);
            c2101Lii.storeField(i, Long.valueOf(iLil.long1));
            return iDecodeVarint64;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int skipField(int i, byte[] bArr, int i2, int i3, ILil iLil) throws InvalidProtocolBufferException {
        if (WireFormat.getTagFieldNumber(i) != 0) {
            int tagWireType = WireFormat.getTagWireType(i);
            if (tagWireType != 0) {
                if (tagWireType != 1) {
                    if (tagWireType != 2) {
                        if (tagWireType != 3) {
                            if (tagWireType == 5) {
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.invalidTag();
                        }
                        int i4 = (i & (-8)) | 4;
                        int i5 = 0;
                        while (i2 < i3) {
                            i2 = decodeVarint32(bArr, i2, iLil);
                            i5 = iLil.int1;
                            if (i5 == i4) {
                                break;
                            }
                            i2 = skipField(i5, bArr, i2, i3, iLil);
                        }
                        if (i2 <= i3 && i5 == i4) {
                            return i2;
                        }
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    return decodeVarint32(bArr, i2, iLil) + iLil.int1;
                }
                return i2 + 8;
            }
            return decodeVarint64(bArr, i2, iLil);
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int decodeVarint32(int i, byte[] bArr, int i2, ILil iLil) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            iLil.int1 = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            iLil.int1 = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            iLil.int1 = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            iLil.int1 = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                iLil.int1 = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int decodeVarint64(long j, byte[] bArr, int i, ILil iLil) {
        int i2 = i + 1;
        byte b = bArr[i];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i3 = 7;
        while (b < 0) {
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b2 & 127)) << i3;
            i2 = i4;
            b = b2;
        }
        iLil.long1 = j2;
        return i2;
    }
}
