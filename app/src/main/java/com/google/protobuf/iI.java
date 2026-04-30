package com.google.protobuf;

import com.google.protobuf.LiL1;
import com.google.protobuf.WireFormat;
import com.google.protobuf.iil1;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iI {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final iI DEFAULT_INSTANCE = new iI(true);
    private final LIiiILi fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    public interface I1I extends Comparable {
        l1Lll.IL getEnumType();

        WireFormat.JavaType getLiteJavaType();

        WireFormat.FieldType getLiteType();

        int getNumber();

        iil1.IL1Iii internalMergeFrom(iil1.IL1Iii iL1Iii, iil1 iil1Var);

        boolean isPacked();

        boolean isRepeated();
    }

    public static final class ILil {
        private LIiiILi fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        public /* synthetic */ ILil(IL1Iii iL1Iii) {
            this();
        }

        private static <T extends I1I> void replaceBuilders(LIiiILi lIiiILi, boolean z) {
            for (int i = 0; i < lIiiILi.getNumArrayEntries(); i++) {
                replaceBuilders(lIiiILi.getArrayEntryAt(i), z);
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = lIiiILi.getOverflowEntries().iterator();
            while (it.hasNext()) {
                replaceBuilders(it.next(), z);
            }
        }

        public iI build() {
            return buildImpl(false);
        }

        public iI buildPartial() {
            return buildImpl(true);
        }

        public boolean isInitialized() {
            for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
                if (!iI.isInitialized(this.fields.getArrayEntryAt(i))) {
                    return false;
                }
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = this.fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                if (!iI.isInitialized(it.next())) {
                    return false;
                }
            }
            return true;
        }

        private ILil() {
            this(LIiiILi.newFieldMap(16));
        }

        private iI buildImpl(boolean z) {
            if (this.fields.isEmpty()) {
                return iI.emptySet();
            }
            this.isMutable = false;
            LIiiILi lIiiILiCloneAllFieldsMap = this.fields;
            if (this.hasNestedBuilders) {
                lIiiILiCloneAllFieldsMap = iI.cloneAllFieldsMap(lIiiILiCloneAllFieldsMap, false);
                replaceBuilders(lIiiILiCloneAllFieldsMap, z);
            }
            iI iIVar = new iI(lIiiILiCloneAllFieldsMap, null);
            iIVar.hasLazyField = this.hasLazyField;
            return iIVar;
        }

        private void ensureIsMutable() {
            if (this.isMutable) {
                return;
            }
            this.fields = iI.cloneAllFieldsMap(this.fields, true);
            this.isMutable = true;
        }

        public static <T extends I1I> ILil fromFieldSet(iI iIVar) {
            ILil iLil = new ILil(iI.cloneAllFieldsMap(iIVar.fields, true));
            iLil.hasLazyField = iIVar.hasLazyField;
            return iLil;
        }

        private static Object replaceBuilder(Object obj, boolean z) {
            if (!(obj instanceof iil1.IL1Iii)) {
                return obj;
            }
            iil1.IL1Iii iL1Iii = (iil1.IL1Iii) obj;
            return z ? iL1Iii.buildPartial() : iL1Iii.build();
        }

        public Map<I1I, Object> getAllFields() {
            if (!this.hasLazyField) {
                return this.fields.isImmutable() ? this.fields : Collections.unmodifiableMap(this.fields);
            }
            LIiiILi lIiiILiCloneAllFieldsMap = iI.cloneAllFieldsMap(this.fields, false);
            if (this.fields.isImmutable()) {
                lIiiILiCloneAllFieldsMap.makeImmutable();
                return lIiiILiCloneAllFieldsMap;
            }
            replaceBuilders(lIiiILiCloneAllFieldsMap, true);
            return lIiiILiCloneAllFieldsMap;
        }

        public Object getFieldAllowBuilders(I1I i1i) {
            Object obj = this.fields.get(i1i);
            return obj instanceof LiL1 ? ((LiL1) obj).getValue() : obj;
        }

        public Object getRepeatedField(I1I i1i, int i) {
            if (this.hasNestedBuilders) {
                ensureIsMutable();
            }
            return replaceBuilder(getRepeatedFieldAllowBuilders(i1i, i), true);
        }

        private ILil(LIiiILi lIiiILi) {
            this.fields = lIiiILi;
            this.isMutable = true;
        }

        private void mergeFromField(Map.Entry<I1I, Object> entry) {
            I1I key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof LiL1) {
                value = ((LiL1) value).getValue();
            }
            if (key.isRepeated()) {
                List arrayList = (List) getFieldAllowBuilders(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.fields.put((Comparable<Object>) key, (Object) arrayList);
                }
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    arrayList.add(iI.cloneIfMutable(it.next()));
                }
                return;
            }
            if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
                Object fieldAllowBuilders = getFieldAllowBuilders(key);
                if (fieldAllowBuilders == null) {
                    this.fields.put((Comparable<Object>) key, iI.cloneIfMutable(value));
                    return;
                } else if (fieldAllowBuilders instanceof iil1.IL1Iii) {
                    key.internalMergeFrom((iil1.IL1Iii) fieldAllowBuilders, (iil1) value);
                    return;
                } else {
                    this.fields.put((Comparable<Object>) key, (Object) key.internalMergeFrom(((iil1) fieldAllowBuilders).toBuilder(), (iil1) value).build());
                    return;
                }
            }
            this.fields.put((Comparable<Object>) key, iI.cloneIfMutable(value));
        }

        private void verifyType(I1I i1i, Object obj) {
            if (!iI.isValidType(i1i.getLiteType(), obj)) {
                if (i1i.getLiteType().getJavaType() == WireFormat.JavaType.MESSAGE && (obj instanceof iil1.IL1Iii)) {
                } else {
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(i1i.getNumber()), i1i.getLiteType().getJavaType(), obj.getClass().getName()));
                }
            }
        }

        public void addRepeatedField(I1I i1i, Object obj) {
            boolean z;
            List arrayList;
            ensureIsMutable();
            if (i1i.isRepeated()) {
                if (!this.hasNestedBuilders && !(obj instanceof iil1.IL1Iii)) {
                    z = false;
                } else {
                    z = true;
                }
                this.hasNestedBuilders = z;
                verifyType(i1i, obj);
                Object fieldAllowBuilders = getFieldAllowBuilders(i1i);
                if (fieldAllowBuilders == null) {
                    arrayList = new ArrayList();
                    this.fields.put((Comparable<Object>) i1i, (Object) arrayList);
                } else {
                    arrayList = (List) fieldAllowBuilders;
                }
                arrayList.add(obj);
                return;
            }
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }

        public void clearField(I1I i1i) {
            ensureIsMutable();
            this.fields.remove(i1i);
            if (this.fields.isEmpty()) {
                this.hasLazyField = false;
            }
        }

        public Object getField(I1I i1i) {
            return replaceBuilders(i1i, getFieldAllowBuilders(i1i), true);
        }

        public Object getRepeatedFieldAllowBuilders(I1I i1i, int i) {
            if (i1i.isRepeated()) {
                Object fieldAllowBuilders = getFieldAllowBuilders(i1i);
                if (fieldAllowBuilders != null) {
                    return ((List) fieldAllowBuilders).get(i);
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        public int getRepeatedFieldCount(I1I i1i) {
            if (i1i.isRepeated()) {
                Object fieldAllowBuilders = getFieldAllowBuilders(i1i);
                if (fieldAllowBuilders == null) {
                    return 0;
                }
                return ((List) fieldAllowBuilders).size();
            }
            throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
        }

        public boolean hasField(I1I i1i) {
            if (!i1i.isRepeated()) {
                if (this.fields.get(i1i) != null) {
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void mergeFrom(iI iIVar) {
            ensureIsMutable();
            for (int i = 0; i < iIVar.fields.getNumArrayEntries(); i++) {
                mergeFromField(iIVar.fields.getArrayEntryAt(i));
            }
            Iterator<Map.Entry<Comparable<Object>, Object>> it = iIVar.fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                mergeFromField(it.next());
            }
        }

        public void setField(I1I i1i, Object obj) {
            boolean z;
            ensureIsMutable();
            boolean z2 = false;
            if (i1i.isRepeated()) {
                if (obj instanceof List) {
                    ArrayList arrayList = new ArrayList((List) obj);
                    for (Object obj2 : arrayList) {
                        verifyType(i1i, obj2);
                        if (!this.hasNestedBuilders && !(obj2 instanceof iil1.IL1Iii)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        this.hasNestedBuilders = z;
                    }
                    obj = arrayList;
                } else {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            } else {
                verifyType(i1i, obj);
            }
            if (obj instanceof LiL1) {
                this.hasLazyField = true;
            }
            if (this.hasNestedBuilders || (obj instanceof iil1.IL1Iii)) {
                z2 = true;
            }
            this.hasNestedBuilders = z2;
            this.fields.put((Comparable<Object>) i1i, obj);
        }

        public void setRepeatedField(I1I i1i, int i, Object obj) {
            boolean z;
            ensureIsMutable();
            if (i1i.isRepeated()) {
                if (!this.hasNestedBuilders && !(obj instanceof iil1.IL1Iii)) {
                    z = false;
                } else {
                    z = true;
                }
                this.hasNestedBuilders = z;
                Object fieldAllowBuilders = getFieldAllowBuilders(i1i);
                if (fieldAllowBuilders != null) {
                    verifyType(i1i, obj);
                    ((List) fieldAllowBuilders).set(i, obj);
                    return;
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }

        private static <T extends I1I> void replaceBuilders(Map.Entry<T, Object> entry, boolean z) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), z));
        }

        private static <T extends I1I> Object replaceBuilders(T t, Object obj, boolean z) {
            if (obj == null || t.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
                return obj;
            }
            if (t.isRepeated()) {
                if (obj instanceof List) {
                    List arrayList = (List) obj;
                    for (int i = 0; i < arrayList.size(); i++) {
                        Object obj2 = arrayList.get(i);
                        Object objReplaceBuilder = replaceBuilder(obj2, z);
                        if (objReplaceBuilder != obj2) {
                            if (arrayList == obj) {
                                arrayList = new ArrayList(arrayList);
                            }
                            arrayList.set(i, objReplaceBuilder);
                        }
                    }
                    return arrayList;
                }
                throw new IllegalStateException("Repeated field should contains a List but actually contains type: " + obj.getClass());
            }
            return replaceBuilder(obj, z);
        }
    }

    public /* synthetic */ iI(LIiiILi lIiiILi, IL1Iii iL1Iii) {
        this(lIiiILi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getMessageSetSerializedSize() {
        int messageSetSerializedSize = 0;
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            messageSetSerializedSize += getMessageSetSerializedSize(this.fields.getArrayEntryAt(i));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            messageSetSerializedSize += getMessageSetSerializedSize(it.next());
        }
        return messageSetSerializedSize;
    }

    public int getSerializedSize() {
        int iComputeFieldSize = 0;
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            iComputeFieldSize += computeFieldSize((I1I) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.fields.getOverflowEntries()) {
            iComputeFieldSize += computeFieldSize((I1I) entry.getKey(), entry.getValue());
        }
        return iComputeFieldSize;
    }

    public boolean isInitialized() {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i))) {
                return false;
            }
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            if (!isInitialized(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void mergeFrom(iI iIVar) {
        for (int i = 0; i < iIVar.fields.getNumArrayEntries(); i++) {
            mergeFromField(iIVar.fields.getArrayEntryAt(i));
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = iIVar.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            mergeFromField(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void writeMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i), codedOutputStream);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            writeMessageSetTo(it.next(), codedOutputStream);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            writeField((I1I) arrayEntryAt.getKey(), arrayEntryAt.getValue(), codedOutputStream);
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.fields.getOverflowEntries()) {
            writeField((I1I) entry.getKey(), entry.getValue(), codedOutputStream);
        }
    }

    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    private iI() {
        this.fields = LIiiILi.newFieldMap(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends I1I> LIiiILi cloneAllFieldsMap(LIiiILi lIiiILi, boolean z) {
        LIiiILi lIiiILiNewFieldMap = LIiiILi.newFieldMap(16);
        for (int i = 0; i < lIiiILi.getNumArrayEntries(); i++) {
            cloneFieldEntry(lIiiILiNewFieldMap, lIiiILi.getArrayEntryAt(i), z);
        }
        Iterator<Map.Entry<Comparable<Object>, Object>> it = lIiiILi.getOverflowEntries().iterator();
        while (it.hasNext()) {
            cloneFieldEntry(lIiiILiNewFieldMap, it.next(), z);
        }
        return lIiiILiNewFieldMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cloneIfMutable(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int computeElementSizeNoTag(WireFormat.FieldType fieldType, Object obj) {
        switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeGroupSizeNoTag((iil1) obj);
            case 10:
                return obj instanceof LiL1 ? CodedOutputStream.computeLazyFieldSizeNoTag((LiL1) obj) : CodedOutputStream.computeMessageSizeNoTag((iil1) obj);
            case 11:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 12:
                return obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 13:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 18:
                return obj instanceof l1Lll.I1I ? CodedOutputStream.computeEnumSizeNoTag(((l1Lll.I1I) obj).getNumber()) : CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends I1I> iI emptySet() {
        return DEFAULT_INSTANCE;
    }

    public static int getWireFormatForFieldType(WireFormat.FieldType fieldType, boolean z) {
        if (z) {
            return 2;
        }
        return fieldType.getWireType();
    }

    private static boolean isMessageFieldValueInitialized(Object obj) {
        if (obj instanceof iIlL1) {
            return ((iIlL1) obj).isInitialized();
        }
        if (obj instanceof LiL1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static <T extends I1I> ILil newBuilder() {
        return new ILil((IL1Iii) null);
    }

    public static <T extends I1I> iI newFieldSet() {
        return new iI();
    }

    public static Object readPrimitiveField(AbstractC2082ILl abstractC2082ILl, WireFormat.FieldType fieldType, boolean z) throws IOException {
        return z ? WireFormat.readPrimitiveField(abstractC2082ILl, fieldType, WireFormat.ILil.STRICT) : WireFormat.readPrimitiveField(abstractC2082ILl, fieldType, WireFormat.ILil.LOOSE);
    }

    public static void writeElement(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.GROUP) {
            codedOutputStream.writeGroup(i, (iil1) obj);
        } else {
            codedOutputStream.writeTag(i, getWireFormatForFieldType(fieldType, false));
            writeElementNoTag(codedOutputStream, fieldType, obj);
        }
    }

    public static void writeElementNoTag(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.writeGroupNoTag((iil1) obj);
                break;
            case 10:
                codedOutputStream.writeMessageNoTag((iil1) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case 13:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof l1Lll.I1I)) {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                } else {
                    codedOutputStream.writeEnumNoTag(((l1Lll.I1I) obj).getNumber());
                }
                break;
        }
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public void clearField(I1I i1i) {
        this.fields.remove(i1i);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public iI m6974clone() {
        iI iIVarNewFieldSet = newFieldSet();
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            iIVarNewFieldSet.setField((I1I) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Map.Entry<Comparable<Object>, Object> entry : this.fields.getOverflowEntries()) {
            iIVarNewFieldSet.setField((I1I) entry.getKey(), entry.getValue());
        }
        iIVarNewFieldSet.hasLazyField = this.hasLazyField;
        return iIVarNewFieldSet;
    }

    public Iterator<Map.Entry<I1I, Object>> descendingIterator() {
        return this.hasLazyField ? new LiL1.I1I(this.fields.descendingEntrySet().iterator()) : this.fields.descendingEntrySet().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iI) {
            return this.fields.equals(((iI) obj).fields);
        }
        return false;
    }

    public Map<I1I, Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : Collections.unmodifiableMap(this.fields);
        }
        LIiiILi lIiiILiCloneAllFieldsMap = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            lIiiILiCloneAllFieldsMap.makeImmutable();
        }
        return lIiiILiCloneAllFieldsMap;
    }

    public Object getField(I1I i1i) {
        Object obj = this.fields.get(i1i);
        return obj instanceof LiL1 ? ((LiL1) obj).getValue() : obj;
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    public boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public Iterator<Map.Entry<I1I, Object>> iterator() {
        return this.hasLazyField ? new LiL1.I1I(this.fields.entrySet().iterator()) : this.fields.entrySet().iterator();
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
        }
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Map.Entry<Comparable<Object>, Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            if (arrayEntryAt.getValue() instanceof GeneratedMessageLite) {
                ((GeneratedMessageLite) arrayEntryAt.getValue()).makeImmutable();
            }
        }
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    private static <T extends I1I> void cloneFieldEntry(Map<T, Object> map, Map.Entry<T, Object> entry, boolean z) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LiL1) {
            map.put(key, ((LiL1) value).getValue());
        } else if (z && (value instanceof List)) {
            map.put(key, new ArrayList((List) value));
        } else {
            map.put(key, value);
        }
    }

    public static int computeElementSize(WireFormat.FieldType fieldType, int i, Object obj) {
        int iComputeTagSize = CodedOutputStream.computeTagSize(i);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iComputeTagSize *= 2;
        }
        return iComputeTagSize + computeElementSizeNoTag(fieldType, obj);
    }

    public static int computeFieldSize(I1I i1i, Object obj) {
        WireFormat.FieldType liteType = i1i.getLiteType();
        int number = i1i.getNumber();
        if (i1i.isRepeated()) {
            List list = (List) obj;
            int iComputeElementSize = 0;
            if (i1i.isPacked()) {
                if (list.isEmpty()) {
                    return 0;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    iComputeElementSize += computeElementSizeNoTag(liteType, it.next());
                }
                return CodedOutputStream.computeTagSize(number) + iComputeElementSize + CodedOutputStream.computeUInt32SizeNoTag(iComputeElementSize);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                iComputeElementSize += computeElementSize(liteType, number, it2.next());
            }
            return iComputeElementSize;
        }
        return computeElementSize(liteType, number, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(WireFormat.FieldType fieldType, Object obj) {
        l1Lll.checkNotNull(obj);
        switch (IL1Iii.$SwitchMap$com$google$protobuf$WireFormat$JavaType[fieldType.getJavaType().ordinal()]) {
            case 7:
                if ((obj instanceof ByteString) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof l1Lll.I1I)) {
                }
                break;
            case 9:
                if ((obj instanceof iil1) || (obj instanceof LiL1)) {
                }
                break;
        }
        return false;
    }

    private void mergeFromField(Map.Entry<I1I, Object> entry) {
        I1I key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LiL1) {
            value = ((LiL1) value).getValue();
        }
        if (key.isRepeated()) {
            Object field = getField(key);
            if (field == null) {
                field = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) field).add(cloneIfMutable(it.next()));
            }
            this.fields.put((Comparable<Object>) key, field);
            return;
        }
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
            Object field2 = getField(key);
            if (field2 == null) {
                this.fields.put((Comparable<Object>) key, cloneIfMutable(value));
                return;
            } else {
                this.fields.put((Comparable<Object>) key, (Object) key.internalMergeFrom(((iil1) field2).toBuilder(), (iil1) value).build());
                return;
            }
        }
        this.fields.put((Comparable<Object>) key, cloneIfMutable(value));
    }

    private void verifyType(I1I i1i, Object obj) {
        if (isValidType(i1i.getLiteType(), obj)) {
        } else {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(i1i.getNumber()), i1i.getLiteType().getJavaType(), obj.getClass().getName()));
        }
    }

    public static void writeField(I1I i1i, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType liteType = i1i.getLiteType();
        int number = i1i.getNumber();
        if (i1i.isRepeated()) {
            List list = (List) obj;
            if (i1i.isPacked()) {
                if (!list.isEmpty()) {
                    codedOutputStream.writeTag(number, 2);
                    Iterator it = list.iterator();
                    int iComputeElementSizeNoTag = 0;
                    while (it.hasNext()) {
                        iComputeElementSizeNoTag += computeElementSizeNoTag(liteType, it.next());
                    }
                    codedOutputStream.writeUInt32NoTag(iComputeElementSizeNoTag);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        writeElementNoTag(codedOutputStream, liteType, it2.next());
                    }
                    return;
                }
                return;
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                writeElement(codedOutputStream, liteType, number, it3.next());
            }
            return;
        }
        if (obj instanceof LiL1) {
            writeElement(codedOutputStream, liteType, number, ((LiL1) obj).getValue());
        } else {
            writeElement(codedOutputStream, liteType, number, obj);
        }
    }

    public void addRepeatedField(I1I i1i, Object obj) {
        List arrayList;
        if (i1i.isRepeated()) {
            verifyType(i1i, obj);
            Object field = getField(i1i);
            if (field == null) {
                arrayList = new ArrayList();
                this.fields.put((Comparable<Object>) i1i, (Object) arrayList);
            } else {
                arrayList = (List) field;
            }
            arrayList.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public Object getRepeatedField(I1I i1i, int i) {
        if (i1i.isRepeated()) {
            Object field = getField(i1i);
            if (field != null) {
                return ((List) field).get(i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public int getRepeatedFieldCount(I1I i1i) {
        if (i1i.isRepeated()) {
            Object field = getField(i1i);
            if (field == null) {
                return 0;
            }
            return ((List) field).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public boolean hasField(I1I i1i) {
        if (!i1i.isRepeated()) {
            if (this.fields.get(i1i) != null) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
    }

    public void setField(I1I i1i, Object obj) {
        if (i1i.isRepeated()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    verifyType(i1i, it.next());
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            verifyType(i1i, obj);
        }
        if (obj instanceof LiL1) {
            this.hasLazyField = true;
        }
        this.fields.put((Comparable<Object>) i1i, obj);
    }

    public void setRepeatedField(I1I i1i, int i, Object obj) {
        if (i1i.isRepeated()) {
            Object field = getField(i1i);
            if (field != null) {
                verifyType(i1i, obj);
                ((List) field).set(i, obj);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    private iI(boolean z) {
        this(LIiiILi.newFieldMap(0));
        makeImmutable();
    }

    private int getMessageSetSerializedSize(Map.Entry<I1I, Object> entry) {
        I1I key = entry.getKey();
        Object value = entry.getValue();
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            if (value instanceof LiL1) {
                return CodedOutputStream.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (LiL1) value);
            }
            return CodedOutputStream.computeMessageSetExtensionSize(entry.getKey().getNumber(), (iil1) value);
        }
        return computeFieldSize(key, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends I1I> boolean isInitialized(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        if (key.isRepeated()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!isMessageFieldValueInitialized(it.next())) {
                    return false;
                }
            }
            return true;
        }
        return isMessageFieldValueInitialized(entry.getValue());
    }

    private void writeMessageSetTo(Map.Entry<I1I, Object> entry, CodedOutputStream codedOutputStream) throws IOException {
        I1I key = entry.getKey();
        if (key.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !key.isRepeated() && !key.isPacked()) {
            Object value = entry.getValue();
            if (value instanceof LiL1) {
                codedOutputStream.writeRawMessageSetExtension(entry.getKey().getNumber(), ((LiL1) value).toByteString());
                return;
            } else {
                codedOutputStream.writeMessageSetExtension(entry.getKey().getNumber(), (iil1) value);
                return;
            }
        }
        writeField(key, entry.getValue(), codedOutputStream);
    }

    private iI(LIiiILi lIiiILi) {
        this.fields = lIiiILi;
        makeImmutable();
    }
}
