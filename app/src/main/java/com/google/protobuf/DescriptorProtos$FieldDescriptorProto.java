package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$FieldOptions;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DescriptorProtos$FieldDescriptorProto extends GeneratedMessageLite implements llliI {
    private static final DescriptorProtos$FieldDescriptorProto DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 7;
    public static final int EXTENDEE_FIELD_NUMBER = 2;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int LABEL_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 9;
    public static final int OPTIONS_FIELD_NUMBER = 8;
    private static volatile Li1l PARSER = null;
    public static final int PROTO3_OPTIONAL_FIELD_NUMBER = 17;
    public static final int TYPE_FIELD_NUMBER = 5;
    public static final int TYPE_NAME_FIELD_NUMBER = 6;
    private int bitField0_;
    private int number_;
    private int oneofIndex_;
    private DescriptorProtos$FieldOptions options_;
    private boolean proto3Optional_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private int label_ = 1;
    private int type_ = 1;
    private String typeName_ = "";
    private String extendee_ = "";
    private String defaultValue_ = "";
    private String jsonName_ = "";

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements llliI {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii setOptions(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setOptions(descriptorProtos$FieldOptions);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$FieldDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.llliI
        public String getDefaultValue() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getDefaultValue();
        }

        @Override // com.google.protobuf.llliI
        public ByteString getDefaultValueBytes() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getDefaultValueBytes();
        }

        @Override // com.google.protobuf.llliI
        public String getExtendee() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getExtendee();
        }

        @Override // com.google.protobuf.llliI
        public ByteString getExtendeeBytes() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getExtendeeBytes();
        }

        @Override // com.google.protobuf.llliI
        public String getJsonName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getJsonName();
        }

        @Override // com.google.protobuf.llliI
        public ByteString getJsonNameBytes() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getJsonNameBytes();
        }

        @Override // com.google.protobuf.llliI
        public Label getLabel() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getLabel();
        }

        @Override // com.google.protobuf.llliI
        public String getName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.llliI
        public ByteString getNameBytes() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.llliI
        public int getNumber() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getNumber();
        }

        @Override // com.google.protobuf.llliI
        public int getOneofIndex() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getOneofIndex();
        }

        @Override // com.google.protobuf.llliI
        public DescriptorProtos$FieldOptions getOptions() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.llliI
        public boolean getProto3Optional() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getProto3Optional();
        }

        @Override // com.google.protobuf.llliI
        public Type getType() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getType();
        }

        @Override // com.google.protobuf.llliI
        public String getTypeName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getTypeName();
        }

        @Override // com.google.protobuf.llliI
        public ByteString getTypeNameBytes() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).getTypeNameBytes();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasDefaultValue() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasDefaultValue();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasExtendee() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasExtendee();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasJsonName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasJsonName();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasLabel() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasLabel();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasNumber() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasNumber();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasOneofIndex() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasOneofIndex();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasOptions() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasOptions();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasProto3Optional() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasProto3Optional();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasType() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasType();
        }

        @Override // com.google.protobuf.llliI
        public boolean hasTypeName() {
            return ((DescriptorProtos$FieldDescriptorProto) this.instance).hasTypeName();
        }

        public IL1Iii clearDefaultValue() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearDefaultValue();
            return this;
        }

        public IL1Iii clearExtendee() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearExtendee();
            return this;
        }

        public IL1Iii clearJsonName() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearJsonName();
            return this;
        }

        public IL1Iii clearLabel() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearLabel();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearNumber() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearNumber();
            return this;
        }

        public IL1Iii clearOneofIndex() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearOneofIndex();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii clearProto3Optional() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearProto3Optional();
            return this;
        }

        public IL1Iii clearType() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearType();
            return this;
        }

        public IL1Iii clearTypeName() {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).clearTypeName();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).mergeOptions(descriptorProtos$FieldOptions);
            return this;
        }

        public IL1Iii setDefaultValue(String str) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setDefaultValue(str);
            return this;
        }

        public IL1Iii setDefaultValueBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setDefaultValueBytes(byteString);
            return this;
        }

        public IL1Iii setExtendee(String str) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setExtendee(str);
            return this;
        }

        public IL1Iii setExtendeeBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setExtendeeBytes(byteString);
            return this;
        }

        public IL1Iii setJsonName(String str) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setJsonName(str);
            return this;
        }

        public IL1Iii setJsonNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setJsonNameBytes(byteString);
            return this;
        }

        public IL1Iii setLabel(Label label) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setLabel(label);
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setNumber(int i) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setNumber(i);
            return this;
        }

        public IL1Iii setOneofIndex(int i) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setOneofIndex(i);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$FieldOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setOptions((DescriptorProtos$FieldOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii setProto3Optional(boolean z) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setProto3Optional(z);
            return this;
        }

        public IL1Iii setType(Type type) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setType(type);
            return this;
        }

        public IL1Iii setTypeName(String str) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setTypeName(str);
            return this;
        }

        public IL1Iii setTypeNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$FieldDescriptorProto) this.instance).setTypeNameBytes(byteString);
            return this;
        }
    }

    public enum Label implements l1Lll.I1I {
        LABEL_OPTIONAL(1),
        LABEL_REQUIRED(2),
        LABEL_REPEATED(3);

        public static final int LABEL_OPTIONAL_VALUE = 1;
        public static final int LABEL_REPEATED_VALUE = 3;
        public static final int LABEL_REQUIRED_VALUE = 2;
        private static final l1Lll.IL internalValueMap = new IL1Iii();
        private final int value;

        public class IL1Iii implements l1Lll.IL {
            @Override // com.google.protobuf.l1Lll.IL
            public Label findValueByNumber(int i) {
                return Label.forNumber(i);
            }
        }

        public static Label forNumber(int i) {
            if (i == 1) {
                return LABEL_OPTIONAL;
            }
            if (i == 2) {
                return LABEL_REQUIRED;
            }
            if (i != 3) {
                return null;
            }
            return LABEL_REPEATED;
        }

        public static final class ILil implements l1Lll.lLi1LL {
            static final l1Lll.lLi1LL INSTANCE = new ILil();

            private ILil() {
            }

            @Override // com.google.protobuf.l1Lll.lLi1LL
            public boolean isInRange(int i) {
                if (Label.forNumber(i) != null) {
                    return true;
                }
                return false;
            }
        }

        public static l1Lll.IL internalGetValueMap() {
            return internalValueMap;
        }

        public static l1Lll.lLi1LL internalGetVerifier() {
            return ILil.INSTANCE;
        }

        @Deprecated
        public static Label valueOf(int i) {
            return forNumber(i);
        }

        @Override // com.google.protobuf.l1Lll.I1I
        public final int getNumber() {
            return this.value;
        }

        Label(int i) {
            this.value = i;
        }
    }

    public enum Type implements l1Lll.I1I {
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18);

        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_UINT64_VALUE = 4;
        private static final l1Lll.IL internalValueMap = new IL1Iii();
        private final int value;

        public class IL1Iii implements l1Lll.IL {
            @Override // com.google.protobuf.l1Lll.IL
            public Type findValueByNumber(int i) {
                return Type.forNumber(i);
            }
        }

        public static final class ILil implements l1Lll.lLi1LL {
            static final l1Lll.lLi1LL INSTANCE = new ILil();

            private ILil() {
            }

            @Override // com.google.protobuf.l1Lll.lLi1LL
            public boolean isInRange(int i) {
                if (Type.forNumber(i) != null) {
                    return true;
                }
                return false;
            }
        }

        public static l1Lll.IL internalGetValueMap() {
            return internalValueMap;
        }

        public static l1Lll.lLi1LL internalGetVerifier() {
            return ILil.INSTANCE;
        }

        @Deprecated
        public static Type valueOf(int i) {
            return forNumber(i);
        }

        @Override // com.google.protobuf.l1Lll.I1I
        public final int getNumber() {
            return this.value;
        }

        Type(int i) {
            this.value = i;
        }

        public static Type forNumber(int i) {
            switch (i) {
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -513;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$FieldDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$FieldDescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0001\u0001\u0011\u000b\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0005\u0003င\u0001\u0004ဌ\u0002\u0005ဌ\u0003\u0006ဈ\u0004\u0007ဈ\u0006\bᐉ\t\tင\u0007\nဈ\b\u0011ဇ\n", new Object[]{"bitField0_", "name_", "extendee_", "number_", "label_", Label.internalGetVerifier(), "type_", Type.internalGetVerifier(), "typeName_", "defaultValue_", "options_", "oneofIndex_", "jsonName_", "proto3Optional_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$FieldDescriptorProto.class) {
                    try {
                        i1i = PARSER;
                        if (i1i == null) {
                            i1i = new GeneratedMessageLite.I1I(DEFAULT_INSTANCE);
                            PARSER = i1i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return i1i;
            case 6:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 7:
                this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto = new DescriptorProtos$FieldDescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$FieldDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$FieldDescriptorProto.class, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDefaultValue() {
        this.bitField0_ &= -65;
        this.defaultValue_ = getDefaultInstance().getDefaultValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtendee() {
        this.bitField0_ &= -33;
        this.extendee_ = getDefaultInstance().getExtendee();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearJsonName() {
        this.bitField0_ &= -257;
        this.jsonName_ = getDefaultInstance().getJsonName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLabel() {
        this.bitField0_ &= -5;
        this.label_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.bitField0_ &= -3;
        this.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOneofIndex() {
        this.bitField0_ &= -129;
        this.oneofIndex_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProto3Optional() {
        this.bitField0_ &= -1025;
        this.proto3Optional_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.bitField0_ &= -9;
        this.type_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeName() {
        this.bitField0_ &= -17;
        this.typeName_ = getDefaultInstance().getTypeName();
    }

    public static DescriptorProtos$FieldDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$FieldDescriptorProto);
    }

    public static DescriptorProtos$FieldDescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(int i) {
        this.bitField0_ |= 2;
        this.number_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOneofIndex(int i) {
        this.bitField0_ |= 128;
        this.oneofIndex_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProto3Optional(boolean z) {
        this.bitField0_ |= 1024;
        this.proto3Optional_ = z;
    }

    @Override // com.google.protobuf.llliI
    public String getDefaultValue() {
        return this.defaultValue_;
    }

    @Override // com.google.protobuf.llliI
    public ByteString getDefaultValueBytes() {
        return ByteString.copyFromUtf8(this.defaultValue_);
    }

    @Override // com.google.protobuf.llliI
    public String getExtendee() {
        return this.extendee_;
    }

    @Override // com.google.protobuf.llliI
    public ByteString getExtendeeBytes() {
        return ByteString.copyFromUtf8(this.extendee_);
    }

    @Override // com.google.protobuf.llliI
    public String getJsonName() {
        return this.jsonName_;
    }

    @Override // com.google.protobuf.llliI
    public ByteString getJsonNameBytes() {
        return ByteString.copyFromUtf8(this.jsonName_);
    }

    @Override // com.google.protobuf.llliI
    public Label getLabel() {
        Label labelForNumber = Label.forNumber(this.label_);
        return labelForNumber == null ? Label.LABEL_OPTIONAL : labelForNumber;
    }

    @Override // com.google.protobuf.llliI
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.llliI
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.llliI
    public int getNumber() {
        return this.number_;
    }

    @Override // com.google.protobuf.llliI
    public int getOneofIndex() {
        return this.oneofIndex_;
    }

    @Override // com.google.protobuf.llliI
    public DescriptorProtos$FieldOptions getOptions() {
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions = this.options_;
        return descriptorProtos$FieldOptions == null ? DescriptorProtos$FieldOptions.getDefaultInstance() : descriptorProtos$FieldOptions;
    }

    @Override // com.google.protobuf.llliI
    public boolean getProto3Optional() {
        return this.proto3Optional_;
    }

    @Override // com.google.protobuf.llliI
    public Type getType() {
        Type typeForNumber = Type.forNumber(this.type_);
        return typeForNumber == null ? Type.TYPE_DOUBLE : typeForNumber;
    }

    @Override // com.google.protobuf.llliI
    public String getTypeName() {
        return this.typeName_;
    }

    @Override // com.google.protobuf.llliI
    public ByteString getTypeNameBytes() {
        return ByteString.copyFromUtf8(this.typeName_);
    }

    @Override // com.google.protobuf.llliI
    public boolean hasDefaultValue() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasExtendee() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasJsonName() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasLabel() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasNumber() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasOneofIndex() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasOptions() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasProto3Optional() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasType() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.llliI
    public boolean hasTypeName() {
        return (this.bitField0_ & 16) != 0;
    }

    private DescriptorProtos$FieldDescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
        descriptorProtos$FieldOptions.getClass();
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions2 = this.options_;
        if (descriptorProtos$FieldOptions2 != null && descriptorProtos$FieldOptions2 != DescriptorProtos$FieldOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$FieldOptions) ((DescriptorProtos$FieldOptions.IL1Iii) DescriptorProtos$FieldOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$FieldOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$FieldOptions;
        }
        this.bitField0_ |= 512;
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultValue(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.defaultValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultValueBytes(ByteString byteString) {
        this.defaultValue_ = byteString.toStringUtf8();
        this.bitField0_ |= 64;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtendee(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.extendee_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtendeeBytes(ByteString byteString) {
        this.extendee_ = byteString.toStringUtf8();
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonName(String str) {
        str.getClass();
        this.bitField0_ |= 256;
        this.jsonName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsonNameBytes(ByteString byteString) {
        this.jsonName_ = byteString.toStringUtf8();
        this.bitField0_ |= 256;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(Label label) {
        this.label_ = label.getNumber();
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        this.name_ = byteString.toStringUtf8();
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
        descriptorProtos$FieldOptions.getClass();
        this.options_ = descriptorProtos$FieldOptions;
        this.bitField0_ |= 512;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(Type type) {
        this.type_ = type.getNumber();
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeName(String str) {
        str.getClass();
        this.bitField0_ |= 16;
        this.typeName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeNameBytes(ByteString byteString) {
        this.typeName_ = byteString.toStringUtf8();
        this.bitField0_ |= 16;
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$FieldDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$FieldDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
