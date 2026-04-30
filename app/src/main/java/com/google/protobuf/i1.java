package com.google.protobuf;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class i1 implements Comparable {
    private final java.lang.reflect.Field cachedSizeField;
    private final boolean enforceUtf8;
    private final l1Lll.lLi1LL enumVerifier;
    private final java.lang.reflect.Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class<?> messageClass;
    private final L1li1 oneof;
    private final Class<?> oneofStoredType;
    private final java.lang.reflect.Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    public static final class ILil {
        private java.lang.reflect.Field cachedSizeField;
        private boolean enforceUtf8;
        private l1Lll.lLi1LL enumVerifier;
        private java.lang.reflect.Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private L1li1 oneof;
        private Class<?> oneofStoredType;
        private java.lang.reflect.Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        public /* synthetic */ ILil(IL1Iii iL1Iii) {
            this();
        }

        private ILil() {
        }

        public i1 build() {
            L1li1 l1li1 = this.oneof;
            if (l1li1 != null) {
                return i1.forOneofMemberField(this.fieldNumber, this.type, l1li1, this.oneofStoredType, this.enforceUtf8, this.enumVerifier);
            }
            Object obj = this.mapDefaultEntry;
            if (obj != null) {
                return i1.forMapField(this.field, this.fieldNumber, obj, this.enumVerifier);
            }
            java.lang.reflect.Field field = this.presenceField;
            if (field != null) {
                return this.required ? i1.forLegacyRequiredField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier) : i1.forExplicitPresenceField(this.field, this.fieldNumber, this.type, field, this.presenceMask, this.enforceUtf8, this.enumVerifier);
            }
            l1Lll.lLi1LL lli1ll = this.enumVerifier;
            if (lli1ll != null) {
                java.lang.reflect.Field field2 = this.cachedSizeField;
                return field2 == null ? i1.forFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, lli1ll) : i1.forPackedFieldWithEnumVerifier(this.field, this.fieldNumber, this.type, lli1ll, field2);
            }
            java.lang.reflect.Field field3 = this.cachedSizeField;
            return field3 == null ? i1.forField(this.field, this.fieldNumber, this.type, this.enforceUtf8) : i1.forPackedField(this.field, this.fieldNumber, this.type, field3);
        }

        public ILil withCachedSizeField(java.lang.reflect.Field field) {
            this.cachedSizeField = field;
            return this;
        }

        public ILil withEnforceUtf8(boolean z) {
            this.enforceUtf8 = z;
            return this;
        }

        public ILil withEnumVerifier(l1Lll.lLi1LL lli1ll) {
            this.enumVerifier = lli1ll;
            return this;
        }

        public ILil withField(java.lang.reflect.Field field) {
            if (this.oneof != null) {
                throw new IllegalStateException("Cannot set field when building a oneof.");
            }
            this.field = field;
            return this;
        }

        public ILil withFieldNumber(int i) {
            this.fieldNumber = i;
            return this;
        }

        public ILil withMapDefaultEntry(Object obj) {
            this.mapDefaultEntry = obj;
            return this;
        }

        public ILil withOneof(L1li1 l1li1, Class<?> cls) {
            if (this.field != null || this.presenceField != null) {
                throw new IllegalStateException("Cannot set oneof when field or presenceField have been provided");
            }
            this.oneof = l1li1;
            this.oneofStoredType = cls;
            return this;
        }

        public ILil withPresence(java.lang.reflect.Field field, int i) {
            this.presenceField = (java.lang.reflect.Field) l1Lll.checkNotNull(field, "presenceField");
            this.presenceMask = i;
            return this;
        }

        public ILil withRequired(boolean z) {
            this.required = z;
            return this;
        }

        public ILil withType(FieldType fieldType) {
            this.type = fieldType;
            return this;
        }
    }

    private static boolean isExactlyOneBitSet(int i) {
        return i != 0 && (i & (i + (-1))) == 0;
    }

    public static /* synthetic */ class IL1Iii {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType;

        static {
            int[] iArr = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$FieldType = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static void checkFieldNumber(int i) {
        if (i > 0) {
            return;
        }
        throw new IllegalArgumentException("fieldNumber must be positive: " + i);
    }

    public static i1 forExplicitPresenceField(java.lang.reflect.Field field, int i, FieldType fieldType, java.lang.reflect.Field field2, int i2, boolean z, l1Lll.lLi1LL lli1ll) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        l1Lll.checkNotNull(fieldType, "fieldType");
        l1Lll.checkNotNull(field2, "presenceField");
        if (field2 == null || isExactlyOneBitSet(i2)) {
            return new i1(field, i, fieldType, null, field2, i2, false, z, null, null, null, lli1ll, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
    }

    public static i1 forField(java.lang.reflect.Field field, int i, FieldType fieldType, boolean z) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        l1Lll.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new i1(field, i, fieldType, null, null, 0, false, z, null, null, null, null, null);
    }

    public static i1 forLegacyRequiredField(java.lang.reflect.Field field, int i, FieldType fieldType, java.lang.reflect.Field field2, int i2, boolean z, l1Lll.lLi1LL lli1ll) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        l1Lll.checkNotNull(fieldType, "fieldType");
        l1Lll.checkNotNull(field2, "presenceField");
        if (field2 == null || isExactlyOneBitSet(i2)) {
            return new i1(field, i, fieldType, null, field2, i2, true, z, null, null, null, lli1ll, null);
        }
        throw new IllegalArgumentException("presenceMask must have exactly one bit set: " + i2);
    }

    public static i1 forMapField(java.lang.reflect.Field field, int i, Object obj, l1Lll.lLi1LL lli1ll) {
        l1Lll.checkNotNull(obj, "mapDefaultEntry");
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        return new i1(field, i, FieldType.MAP, null, null, 0, false, true, null, null, obj, lli1ll, null);
    }

    public static i1 forPackedField(java.lang.reflect.Field field, int i, FieldType fieldType, java.lang.reflect.Field field2) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        l1Lll.checkNotNull(fieldType, "fieldType");
        if (fieldType == FieldType.MESSAGE_LIST || fieldType == FieldType.GROUP_LIST) {
            throw new IllegalStateException("Shouldn't be called for repeated message fields.");
        }
        return new i1(field, i, fieldType, null, null, 0, false, false, null, null, null, null, field2);
    }

    public static ILil newBuilder() {
        return new ILil(null);
    }

    @Override // java.lang.Comparable
    public int compareTo(i1 i1Var) {
        return this.fieldNumber - i1Var.fieldNumber;
    }

    public java.lang.reflect.Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public l1Lll.lLi1LL getEnumVerifier() {
        return this.enumVerifier;
    }

    public java.lang.reflect.Field getField() {
        return this.field;
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class<?> getListElementType() {
        return this.messageClass;
    }

    public Object getMapDefaultEntry() {
        return this.mapDefaultEntry;
    }

    public Class<?> getMessageFieldClass() {
        int i = IL1Iii.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()];
        if (i == 1 || i == 2) {
            java.lang.reflect.Field field = this.field;
            return field != null ? field.getType() : this.oneofStoredType;
        }
        if (i == 3 || i == 4) {
            return this.messageClass;
        }
        return null;
    }

    public L1li1 getOneof() {
        return this.oneof;
    }

    public Class<?> getOneofStoredType() {
        return this.oneofStoredType;
    }

    public java.lang.reflect.Field getPresenceField() {
        return this.presenceField;
    }

    public int getPresenceMask() {
        return this.presenceMask;
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
        return this.enforceUtf8;
    }

    public boolean isRequired() {
        return this.required;
    }

    private i1(java.lang.reflect.Field field, int i, FieldType fieldType, Class<?> cls, java.lang.reflect.Field field2, int i2, boolean z, boolean z2, L1li1 l1li1, Class<?> cls2, Object obj, l1Lll.lLi1LL lli1ll, java.lang.reflect.Field field3) {
        this.field = field;
        this.type = fieldType;
        this.messageClass = cls;
        this.fieldNumber = i;
        this.presenceField = field2;
        this.presenceMask = i2;
        this.required = z;
        this.enforceUtf8 = z2;
        this.oneof = l1li1;
        this.oneofStoredType = cls2;
        this.mapDefaultEntry = obj;
        this.enumVerifier = lli1ll;
        this.cachedSizeField = field3;
    }

    public static i1 forFieldWithEnumVerifier(java.lang.reflect.Field field, int i, FieldType fieldType, l1Lll.lLi1LL lli1ll) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        return new i1(field, i, fieldType, null, null, 0, false, false, null, null, null, lli1ll, null);
    }

    public static i1 forOneofMemberField(int i, FieldType fieldType, L1li1 l1li1, Class<?> cls, boolean z, l1Lll.lLi1LL lli1ll) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(fieldType, "fieldType");
        l1Lll.checkNotNull(l1li1, "oneof");
        l1Lll.checkNotNull(cls, "oneofStoredType");
        if (fieldType.isScalar()) {
            return new i1(null, i, fieldType, null, null, 0, false, z, l1li1, cls, null, lli1ll, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i + " is of type " + fieldType);
    }

    public static i1 forPackedFieldWithEnumVerifier(java.lang.reflect.Field field, int i, FieldType fieldType, l1Lll.lLi1LL lli1ll, java.lang.reflect.Field field2) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        return new i1(field, i, fieldType, null, null, 0, false, false, null, null, null, lli1ll, field2);
    }

    public static i1 forRepeatedMessageField(java.lang.reflect.Field field, int i, FieldType fieldType, Class<?> cls) {
        checkFieldNumber(i);
        l1Lll.checkNotNull(field, "field");
        l1Lll.checkNotNull(fieldType, "fieldType");
        l1Lll.checkNotNull(cls, "messageClass");
        return new i1(field, i, fieldType, cls, null, 0, false, false, null, null, null, null, null);
    }
}
