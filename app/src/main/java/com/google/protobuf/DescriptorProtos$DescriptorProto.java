package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$EnumDescriptorProto;
import com.google.protobuf.DescriptorProtos$ExtensionRangeOptions;
import com.google.protobuf.DescriptorProtos$FieldDescriptorProto;
import com.google.protobuf.DescriptorProtos$MessageOptions;
import com.google.protobuf.DescriptorProtos$OneofDescriptorProto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DescriptorProtos$DescriptorProto extends GeneratedMessageLite implements lIlii {
    private static final DescriptorProtos$DescriptorProto DEFAULT_INSTANCE;
    public static final int ENUM_TYPE_FIELD_NUMBER = 4;
    public static final int EXTENSION_FIELD_NUMBER = 6;
    public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NESTED_TYPE_FIELD_NUMBER = 3;
    public static final int ONEOF_DECL_FIELD_NUMBER = 8;
    public static final int OPTIONS_FIELD_NUMBER = 7;
    private static volatile Li1l PARSER = null;
    public static final int RESERVED_NAME_FIELD_NUMBER = 10;
    public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
    private int bitField0_;
    private DescriptorProtos$MessageOptions options_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private l1Lll.InterfaceC2088il field_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il extension_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il nestedType_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il enumType_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il extensionRange_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il oneofDecl_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il reservedRange_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il reservedName_ = GeneratedMessageLite.emptyProtobufList();

    public static final class ExtensionRange extends GeneratedMessageLite implements ILil {
        private static final ExtensionRange DEFAULT_INSTANCE;
        public static final int END_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile Li1l PARSER = null;
        public static final int START_FIELD_NUMBER = 1;
        private int bitField0_;
        private int end_;
        private byte memoizedIsInitialized = 2;
        private DescriptorProtos$ExtensionRangeOptions options_;
        private int start_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(llL1ii lll1ii) {
                this();
            }

            public IL1Iii setOptions(DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions) {
                copyOnWrite();
                ((ExtensionRange) this.instance).setOptions(descriptorProtos$ExtensionRangeOptions);
                return this;
            }

            private IL1Iii() {
                super(ExtensionRange.DEFAULT_INSTANCE);
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public int getEnd() {
                return ((ExtensionRange) this.instance).getEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public DescriptorProtos$ExtensionRangeOptions getOptions() {
                return ((ExtensionRange) this.instance).getOptions();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public int getStart() {
                return ((ExtensionRange) this.instance).getStart();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public boolean hasEnd() {
                return ((ExtensionRange) this.instance).hasEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public boolean hasOptions() {
                return ((ExtensionRange) this.instance).hasOptions();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
            public boolean hasStart() {
                return ((ExtensionRange) this.instance).hasStart();
            }

            public IL1Iii clearEnd() {
                copyOnWrite();
                ((ExtensionRange) this.instance).clearEnd();
                return this;
            }

            public IL1Iii clearOptions() {
                copyOnWrite();
                ((ExtensionRange) this.instance).clearOptions();
                return this;
            }

            public IL1Iii clearStart() {
                copyOnWrite();
                ((ExtensionRange) this.instance).clearStart();
                return this;
            }

            public IL1Iii mergeOptions(DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions) {
                copyOnWrite();
                ((ExtensionRange) this.instance).mergeOptions(descriptorProtos$ExtensionRangeOptions);
                return this;
            }

            public IL1Iii setEnd(int i) {
                copyOnWrite();
                ((ExtensionRange) this.instance).setEnd(i);
                return this;
            }

            public IL1Iii setOptions(DescriptorProtos$ExtensionRangeOptions.IL1Iii iL1Iii) {
                copyOnWrite();
                ((ExtensionRange) this.instance).setOptions((DescriptorProtos$ExtensionRangeOptions) iL1Iii.build());
                return this;
            }

            public IL1Iii setStart(int i) {
                copyOnWrite();
                ((ExtensionRange) this.instance).setStart(i);
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -5;
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static ExtensionRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExtensionRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            llL1ii lll1ii = null;
            switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ExtensionRange();
                case 2:
                    return new IL1Iii(lll1ii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "start_", "end_", "options_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (ExtensionRange.class) {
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
            ExtensionRange extensionRange = new ExtensionRange();
            DEFAULT_INSTANCE = extensionRange;
            GeneratedMessageLite.registerDefaultInstance(ExtensionRange.class, extensionRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnd() {
            this.bitField0_ &= -3;
            this.end_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStart() {
            this.bitField0_ &= -2;
            this.start_ = 0;
        }

        public static ExtensionRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(ExtensionRange extensionRange) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(extensionRange);
        }

        public static ExtensionRange parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ExtensionRange parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnd(int i) {
            this.bitField0_ |= 2;
            this.end_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStart(int i) {
            this.bitField0_ |= 1;
            this.start_ = i;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public int getEnd() {
            return this.end_;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public DescriptorProtos$ExtensionRangeOptions getOptions() {
            DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions = this.options_;
            return descriptorProtos$ExtensionRangeOptions == null ? DescriptorProtos$ExtensionRangeOptions.getDefaultInstance() : descriptorProtos$ExtensionRangeOptions;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public int getStart() {
            return this.start_;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public boolean hasEnd() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.ILil
        public boolean hasStart() {
            return (this.bitField0_ & 1) != 0;
        }

        private ExtensionRange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOptions(DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions) {
            descriptorProtos$ExtensionRangeOptions.getClass();
            DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions2 = this.options_;
            if (descriptorProtos$ExtensionRangeOptions2 != null && descriptorProtos$ExtensionRangeOptions2 != DescriptorProtos$ExtensionRangeOptions.getDefaultInstance()) {
                this.options_ = (DescriptorProtos$ExtensionRangeOptions) ((DescriptorProtos$ExtensionRangeOptions.IL1Iii) DescriptorProtos$ExtensionRangeOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$ExtensionRangeOptions)).buildPartial();
            } else {
                this.options_ = descriptorProtos$ExtensionRangeOptions;
            }
            this.bitField0_ |= 4;
        }

        public static ExtensionRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions) {
            descriptorProtos$ExtensionRangeOptions.getClass();
            this.options_ = descriptorProtos$ExtensionRangeOptions;
            this.bitField0_ |= 4;
        }

        public static ExtensionRange parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static ExtensionRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExtensionRange parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static ExtensionRange parseFrom(InputStream inputStream) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExtensionRange parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ExtensionRange parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static ExtensionRange parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (ExtensionRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public interface I1I extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        int getEnd();

        int getStart();

        boolean hasEnd();

        boolean hasStart();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements lIlii {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addEnumType(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addEnumType(descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii addExtension(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtension(descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addExtensionRange(ExtensionRange extensionRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtensionRange(extensionRange);
            return this;
        }

        public IL1Iii addField(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addField(descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addNestedType(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addNestedType(descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii addOneofDecl(DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addOneofDecl(descriptorProtos$OneofDescriptorProto);
            return this;
        }

        public IL1Iii addReservedRange(ReservedRange reservedRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedRange(reservedRange);
            return this;
        }

        public IL1Iii setEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setEnumType(i, descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii setExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setExtension(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii setExtensionRange(int i, ExtensionRange extensionRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setExtensionRange(i, extensionRange);
            return this;
        }

        public IL1Iii setField(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setField(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii setNestedType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setNestedType(i, descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii setOneofDecl(int i, DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setOneofDecl(i, descriptorProtos$OneofDescriptorProto);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$MessageOptions descriptorProtos$MessageOptions) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setOptions(descriptorProtos$MessageOptions);
            return this;
        }

        public IL1Iii setReservedRange(int i, ReservedRange reservedRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setReservedRange(i, reservedRange);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$DescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$EnumDescriptorProto getEnumType(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getEnumType(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getEnumTypeCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getEnumTypeCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<DescriptorProtos$EnumDescriptorProto> getEnumTypeList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getEnumTypeList());
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$FieldDescriptorProto getExtension(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getExtension(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getExtensionCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getExtensionCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<DescriptorProtos$FieldDescriptorProto> getExtensionList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getExtensionList());
        }

        @Override // com.google.protobuf.lIlii
        public ExtensionRange getExtensionRange(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getExtensionRange(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getExtensionRangeCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getExtensionRangeCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<ExtensionRange> getExtensionRangeList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getExtensionRangeList());
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$FieldDescriptorProto getField(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getField(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getFieldCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getFieldCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<DescriptorProtos$FieldDescriptorProto> getFieldList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getFieldList());
        }

        @Override // com.google.protobuf.lIlii
        public String getName() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.lIlii
        public ByteString getNameBytes() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$DescriptorProto getNestedType(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getNestedType(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getNestedTypeCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getNestedTypeCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<DescriptorProtos$DescriptorProto> getNestedTypeList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getNestedTypeList());
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$OneofDescriptorProto getOneofDecl(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getOneofDecl(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getOneofDeclCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getOneofDeclCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<DescriptorProtos$OneofDescriptorProto> getOneofDeclList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getOneofDeclList());
        }

        @Override // com.google.protobuf.lIlii
        public DescriptorProtos$MessageOptions getOptions() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.lIlii
        public String getReservedName(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getReservedName(i);
        }

        @Override // com.google.protobuf.lIlii
        public ByteString getReservedNameBytes(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getReservedNameBytes(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getReservedNameCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getReservedNameCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<String> getReservedNameList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getReservedNameList());
        }

        @Override // com.google.protobuf.lIlii
        public ReservedRange getReservedRange(int i) {
            return ((DescriptorProtos$DescriptorProto) this.instance).getReservedRange(i);
        }

        @Override // com.google.protobuf.lIlii
        public int getReservedRangeCount() {
            return ((DescriptorProtos$DescriptorProto) this.instance).getReservedRangeCount();
        }

        @Override // com.google.protobuf.lIlii
        public List<ReservedRange> getReservedRangeList() {
            return Collections.unmodifiableList(((DescriptorProtos$DescriptorProto) this.instance).getReservedRangeList());
        }

        @Override // com.google.protobuf.lIlii
        public boolean hasName() {
            return ((DescriptorProtos$DescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.lIlii
        public boolean hasOptions() {
            return ((DescriptorProtos$DescriptorProto) this.instance).hasOptions();
        }

        public IL1Iii addAllEnumType(Iterable<? extends DescriptorProtos$EnumDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllEnumType(iterable);
            return this;
        }

        public IL1Iii addAllExtension(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllExtension(iterable);
            return this;
        }

        public IL1Iii addAllExtensionRange(Iterable<? extends ExtensionRange> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllExtensionRange(iterable);
            return this;
        }

        public IL1Iii addAllField(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllField(iterable);
            return this;
        }

        public IL1Iii addAllNestedType(Iterable<? extends DescriptorProtos$DescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllNestedType(iterable);
            return this;
        }

        public IL1Iii addAllOneofDecl(Iterable<? extends DescriptorProtos$OneofDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllOneofDecl(iterable);
            return this;
        }

        public IL1Iii addAllReservedName(Iterable<String> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllReservedName(iterable);
            return this;
        }

        public IL1Iii addAllReservedRange(Iterable<? extends ReservedRange> iterable) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addAllReservedRange(iterable);
            return this;
        }

        public IL1Iii addEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addEnumType(i, descriptorProtos$EnumDescriptorProto);
            return this;
        }

        public IL1Iii addExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtension(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addExtensionRange(int i, ExtensionRange extensionRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtensionRange(i, extensionRange);
            return this;
        }

        public IL1Iii addField(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addField(i, descriptorProtos$FieldDescriptorProto);
            return this;
        }

        public IL1Iii addNestedType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addNestedType(i, descriptorProtos$DescriptorProto);
            return this;
        }

        public IL1Iii addOneofDecl(int i, DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addOneofDecl(i, descriptorProtos$OneofDescriptorProto);
            return this;
        }

        public IL1Iii addReservedName(String str) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedName(str);
            return this;
        }

        public IL1Iii addReservedNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedNameBytes(byteString);
            return this;
        }

        public IL1Iii addReservedRange(int i, ReservedRange reservedRange) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedRange(i, reservedRange);
            return this;
        }

        public IL1Iii clearEnumType() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearEnumType();
            return this;
        }

        public IL1Iii clearExtension() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearExtension();
            return this;
        }

        public IL1Iii clearExtensionRange() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearExtensionRange();
            return this;
        }

        public IL1Iii clearField() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearField();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearNestedType() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearNestedType();
            return this;
        }

        public IL1Iii clearOneofDecl() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearOneofDecl();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii clearReservedName() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearReservedName();
            return this;
        }

        public IL1Iii clearReservedRange() {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).clearReservedRange();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$MessageOptions descriptorProtos$MessageOptions) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).mergeOptions(descriptorProtos$MessageOptions);
            return this;
        }

        public IL1Iii removeEnumType(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeEnumType(i);
            return this;
        }

        public IL1Iii removeExtension(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeExtension(i);
            return this;
        }

        public IL1Iii removeExtensionRange(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeExtensionRange(i);
            return this;
        }

        public IL1Iii removeField(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeField(i);
            return this;
        }

        public IL1Iii removeNestedType(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeNestedType(i);
            return this;
        }

        public IL1Iii removeOneofDecl(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeOneofDecl(i);
            return this;
        }

        public IL1Iii removeReservedRange(int i) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).removeReservedRange(i);
            return this;
        }

        public IL1Iii setEnumType(int i, DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setEnumType(i, (DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setExtension(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setExtension(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setExtensionRange(int i, ExtensionRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setExtensionRange(i, (ExtensionRange) iL1Iii.build());
            return this;
        }

        public IL1Iii setField(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setField(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setNestedType(int i, IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setNestedType(i, (DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setOneofDecl(int i, DescriptorProtos$OneofDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setOneofDecl(i, (DescriptorProtos$OneofDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$MessageOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setOptions((DescriptorProtos$MessageOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii setReservedName(int i, String str) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setReservedName(i, str);
            return this;
        }

        public IL1Iii setReservedRange(int i, ReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).setReservedRange(i, (ReservedRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addEnumType(DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addEnumType((DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtension(DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtension((DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtensionRange(ExtensionRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtensionRange((ExtensionRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addField(DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addField((DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addNestedType(IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addNestedType((DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addOneofDecl(DescriptorProtos$OneofDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addOneofDecl((DescriptorProtos$OneofDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addReservedRange(ReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedRange((ReservedRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addEnumType(int i, DescriptorProtos$EnumDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addEnumType(i, (DescriptorProtos$EnumDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtension(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtension(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addExtensionRange(int i, ExtensionRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addExtensionRange(i, (ExtensionRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addField(int i, DescriptorProtos$FieldDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addField(i, (DescriptorProtos$FieldDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addNestedType(int i, IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addNestedType(i, (DescriptorProtos$DescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addOneofDecl(int i, DescriptorProtos$OneofDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addOneofDecl(i, (DescriptorProtos$OneofDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addReservedRange(int i, ReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$DescriptorProto) this.instance).addReservedRange(i, (ReservedRange) iL1Iii.build());
            return this;
        }
    }

    public interface ILil extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        int getEnd();

        DescriptorProtos$ExtensionRangeOptions getOptions();

        int getStart();

        boolean hasEnd();

        boolean hasOptions();

        boolean hasStart();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    public static final class ReservedRange extends GeneratedMessageLite implements I1I {
        private static final ReservedRange DEFAULT_INSTANCE;
        public static final int END_FIELD_NUMBER = 2;
        private static volatile Li1l PARSER = null;
        public static final int START_FIELD_NUMBER = 1;
        private int bitField0_;
        private int end_;
        private int start_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements I1I {
            public /* synthetic */ IL1Iii(llL1ii lll1ii) {
                this();
            }

            private IL1Iii() {
                super(ReservedRange.DEFAULT_INSTANCE);
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
            public int getEnd() {
                return ((ReservedRange) this.instance).getEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
            public int getStart() {
                return ((ReservedRange) this.instance).getStart();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
            public boolean hasEnd() {
                return ((ReservedRange) this.instance).hasEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
            public boolean hasStart() {
                return ((ReservedRange) this.instance).hasStart();
            }

            public IL1Iii clearEnd() {
                copyOnWrite();
                ((ReservedRange) this.instance).clearEnd();
                return this;
            }

            public IL1Iii clearStart() {
                copyOnWrite();
                ((ReservedRange) this.instance).clearStart();
                return this;
            }

            public IL1Iii setEnd(int i) {
                copyOnWrite();
                ((ReservedRange) this.instance).setEnd(i);
                return this;
            }

            public IL1Iii setStart(int i) {
                copyOnWrite();
                ((ReservedRange) this.instance).setStart(i);
                return this;
            }
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static ReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            llL1ii lll1ii = null;
            switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ReservedRange();
                case 2:
                    return new IL1Iii(lll1ii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"bitField0_", "start_", "end_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (ReservedRange.class) {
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ReservedRange reservedRange = new ReservedRange();
            DEFAULT_INSTANCE = reservedRange;
            GeneratedMessageLite.registerDefaultInstance(ReservedRange.class, reservedRange);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnd() {
            this.bitField0_ &= -3;
            this.end_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStart() {
            this.bitField0_ &= -2;
            this.start_ = 0;
        }

        public static ReservedRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(ReservedRange reservedRange) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(reservedRange);
        }

        public static ReservedRange parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ReservedRange parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnd(int i) {
            this.bitField0_ |= 2;
            this.end_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStart(int i) {
            this.bitField0_ |= 1;
            this.start_ = i;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
        public int getEnd() {
            return this.end_;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
        public int getStart() {
            return this.start_;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
        public boolean hasEnd() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$DescriptorProto.I1I
        public boolean hasStart() {
            return (this.bitField0_ & 1) != 0;
        }

        private ReservedRange() {
        }

        public static ReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ReservedRange parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static ReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ReservedRange parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static ReservedRange parseFrom(InputStream inputStream) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ReservedRange parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static ReservedRange parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static ReservedRange parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (ReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumType(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.add(descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtension(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.add(descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtensionRange(ExtensionRange extensionRange) {
        extensionRange.getClass();
        ensureExtensionRangeIsMutable();
        this.extensionRange_.add(extensionRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addField(DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureFieldIsMutable();
        this.field_.add(descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNestedType(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureNestedTypeIsMutable();
        this.nestedType_.add(descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOneofDecl(DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
        descriptorProtos$OneofDescriptorProto.getClass();
        ensureOneofDeclIsMutable();
        this.oneofDecl_.add(descriptorProtos$OneofDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedRange(ReservedRange reservedRange) {
        reservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.add(reservedRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -3;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$DescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$DescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\n\u0000\u0001\u0001\n\n\u0000\b\u0007\u0001ဈ\u0000\u0002Л\u0003Л\u0004Л\u0005Л\u0006Л\u0007ᐉ\u0001\bЛ\t\u001b\n\u001a", new Object[]{"bitField0_", "name_", "field_", DescriptorProtos$FieldDescriptorProto.class, "nestedType_", DescriptorProtos$DescriptorProto.class, "enumType_", DescriptorProtos$EnumDescriptorProto.class, "extensionRange_", ExtensionRange.class, "extension_", DescriptorProtos$FieldDescriptorProto.class, "options_", "oneofDecl_", DescriptorProtos$OneofDescriptorProto.class, "reservedRange_", ReservedRange.class, "reservedName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$DescriptorProto.class) {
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
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto = new DescriptorProtos$DescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$DescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$DescriptorProto.class, descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    private void ensureEnumTypeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.enumType_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.enumType_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureExtensionIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.extension_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.extension_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureExtensionRangeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.extensionRange_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.extensionRange_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureFieldIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.field_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.field_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureNestedTypeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.nestedType_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.nestedType_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureOneofDeclIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.oneofDecl_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.oneofDecl_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureReservedNameIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.reservedName_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.reservedName_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    private void ensureReservedRangeIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.reservedRange_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.reservedRange_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DescriptorProtos$DescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$DescriptorProto);
    }

    public static DescriptorProtos$DescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$EnumDescriptorProto getEnumType(int i) {
        return (DescriptorProtos$EnumDescriptorProto) this.enumType_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getEnumTypeCount() {
        return this.enumType_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<DescriptorProtos$EnumDescriptorProto> getEnumTypeList() {
        return this.enumType_;
    }

    public iIi1 getEnumTypeOrBuilder(int i) {
        return (iIi1) this.enumType_.get(i);
    }

    public List<? extends iIi1> getEnumTypeOrBuilderList() {
        return this.enumType_;
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$FieldDescriptorProto getExtension(int i) {
        return (DescriptorProtos$FieldDescriptorProto) this.extension_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getExtensionCount() {
        return this.extension_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<DescriptorProtos$FieldDescriptorProto> getExtensionList() {
        return this.extension_;
    }

    public llliI getExtensionOrBuilder(int i) {
        return (llliI) this.extension_.get(i);
    }

    public List<? extends llliI> getExtensionOrBuilderList() {
        return this.extension_;
    }

    @Override // com.google.protobuf.lIlii
    public ExtensionRange getExtensionRange(int i) {
        return (ExtensionRange) this.extensionRange_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getExtensionRangeCount() {
        return this.extensionRange_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<ExtensionRange> getExtensionRangeList() {
        return this.extensionRange_;
    }

    public ILil getExtensionRangeOrBuilder(int i) {
        return (ILil) this.extensionRange_.get(i);
    }

    public List<? extends ILil> getExtensionRangeOrBuilderList() {
        return this.extensionRange_;
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$FieldDescriptorProto getField(int i) {
        return (DescriptorProtos$FieldDescriptorProto) this.field_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getFieldCount() {
        return this.field_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<DescriptorProtos$FieldDescriptorProto> getFieldList() {
        return this.field_;
    }

    public llliI getFieldOrBuilder(int i) {
        return (llliI) this.field_.get(i);
    }

    public List<? extends llliI> getFieldOrBuilderList() {
        return this.field_;
    }

    @Override // com.google.protobuf.lIlii
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.lIlii
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$DescriptorProto getNestedType(int i) {
        return (DescriptorProtos$DescriptorProto) this.nestedType_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getNestedTypeCount() {
        return this.nestedType_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<DescriptorProtos$DescriptorProto> getNestedTypeList() {
        return this.nestedType_;
    }

    public lIlii getNestedTypeOrBuilder(int i) {
        return (lIlii) this.nestedType_.get(i);
    }

    public List<? extends lIlii> getNestedTypeOrBuilderList() {
        return this.nestedType_;
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$OneofDescriptorProto getOneofDecl(int i) {
        return (DescriptorProtos$OneofDescriptorProto) this.oneofDecl_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getOneofDeclCount() {
        return this.oneofDecl_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<DescriptorProtos$OneofDescriptorProto> getOneofDeclList() {
        return this.oneofDecl_;
    }

    public llI getOneofDeclOrBuilder(int i) {
        return (llI) this.oneofDecl_.get(i);
    }

    public List<? extends llI> getOneofDeclOrBuilderList() {
        return this.oneofDecl_;
    }

    @Override // com.google.protobuf.lIlii
    public DescriptorProtos$MessageOptions getOptions() {
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = this.options_;
        return descriptorProtos$MessageOptions == null ? DescriptorProtos$MessageOptions.getDefaultInstance() : descriptorProtos$MessageOptions;
    }

    @Override // com.google.protobuf.lIlii
    public String getReservedName(int i) {
        return (String) this.reservedName_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public ByteString getReservedNameBytes(int i) {
        return ByteString.copyFromUtf8((String) this.reservedName_.get(i));
    }

    @Override // com.google.protobuf.lIlii
    public int getReservedNameCount() {
        return this.reservedName_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<String> getReservedNameList() {
        return this.reservedName_;
    }

    @Override // com.google.protobuf.lIlii
    public ReservedRange getReservedRange(int i) {
        return (ReservedRange) this.reservedRange_.get(i);
    }

    @Override // com.google.protobuf.lIlii
    public int getReservedRangeCount() {
        return this.reservedRange_.size();
    }

    @Override // com.google.protobuf.lIlii
    public List<ReservedRange> getReservedRangeList() {
        return this.reservedRange_;
    }

    public I1I getReservedRangeOrBuilder(int i) {
        return (I1I) this.reservedRange_.get(i);
    }

    public List<? extends I1I> getReservedRangeOrBuilderList() {
        return this.reservedRange_;
    }

    @Override // com.google.protobuf.lIlii
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.lIlii
    public boolean hasOptions() {
        return (this.bitField0_ & 2) != 0;
    }

    private DescriptorProtos$DescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEnumType(Iterable<? extends DescriptorProtos$EnumDescriptorProto> iterable) {
        ensureEnumTypeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.enumType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExtension(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
        ensureExtensionIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.extension_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExtensionRange(Iterable<? extends ExtensionRange> iterable) {
        ensureExtensionRangeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.extensionRange_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllField(Iterable<? extends DescriptorProtos$FieldDescriptorProto> iterable) {
        ensureFieldIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.field_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllNestedType(Iterable<? extends DescriptorProtos$DescriptorProto> iterable) {
        ensureNestedTypeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.nestedType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOneofDecl(Iterable<? extends DescriptorProtos$OneofDescriptorProto> iterable) {
        ensureOneofDeclIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.oneofDecl_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReservedName(Iterable<String> iterable) {
        ensureReservedNameIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.reservedName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReservedRange(Iterable<? extends ReservedRange> iterable) {
        ensureReservedRangeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.reservedRange_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedName(String str) {
        str.getClass();
        ensureReservedNameIsMutable();
        this.reservedName_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedNameBytes(ByteString byteString) {
        ensureReservedNameIsMutable();
        this.reservedName_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnumType() {
        this.enumType_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtensionRange() {
        this.extensionRange_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearField() {
        this.field_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNestedType() {
        this.nestedType_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOneofDecl() {
        this.oneofDecl_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReservedName() {
        this.reservedName_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReservedRange() {
        this.reservedRange_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$MessageOptions descriptorProtos$MessageOptions) {
        descriptorProtos$MessageOptions.getClass();
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions2 = this.options_;
        if (descriptorProtos$MessageOptions2 != null && descriptorProtos$MessageOptions2 != DescriptorProtos$MessageOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$MessageOptions) ((DescriptorProtos$MessageOptions.IL1Iii) DescriptorProtos$MessageOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$MessageOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$MessageOptions;
        }
        this.bitField0_ |= 2;
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEnumType(int i) {
        ensureEnumTypeIsMutable();
        this.enumType_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeExtension(int i) {
        ensureExtensionIsMutable();
        this.extension_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeExtensionRange(int i) {
        ensureExtensionRangeIsMutable();
        this.extensionRange_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeField(int i) {
        ensureFieldIsMutable();
        this.field_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNestedType(int i) {
        ensureNestedTypeIsMutable();
        this.nestedType_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOneofDecl(int i) {
        ensureOneofDeclIsMutable();
        this.oneofDecl_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeReservedRange(int i) {
        ensureReservedRangeIsMutable();
        this.reservedRange_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.set(i, descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.set(i, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtensionRange(int i, ExtensionRange extensionRange) {
        extensionRange.getClass();
        ensureExtensionRangeIsMutable();
        this.extensionRange_.set(i, extensionRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setField(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureFieldIsMutable();
        this.field_.set(i, descriptorProtos$FieldDescriptorProto);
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
    public void setNestedType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureNestedTypeIsMutable();
        this.nestedType_.set(i, descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOneofDecl(int i, DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
        descriptorProtos$OneofDescriptorProto.getClass();
        ensureOneofDeclIsMutable();
        this.oneofDecl_.set(i, descriptorProtos$OneofDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(DescriptorProtos$MessageOptions descriptorProtos$MessageOptions) {
        descriptorProtos$MessageOptions.getClass();
        this.options_ = descriptorProtos$MessageOptions;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReservedName(int i, String str) {
        str.getClass();
        ensureReservedNameIsMutable();
        this.reservedName_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReservedRange(int i, ReservedRange reservedRange) {
        reservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.set(i, reservedRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumType(int i, DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        descriptorProtos$EnumDescriptorProto.getClass();
        ensureEnumTypeIsMutable();
        this.enumType_.add(i, descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtension(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureExtensionIsMutable();
        this.extension_.add(i, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExtensionRange(int i, ExtensionRange extensionRange) {
        extensionRange.getClass();
        ensureExtensionRangeIsMutable();
        this.extensionRange_.add(i, extensionRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addField(int i, DescriptorProtos$FieldDescriptorProto descriptorProtos$FieldDescriptorProto) {
        descriptorProtos$FieldDescriptorProto.getClass();
        ensureFieldIsMutable();
        this.field_.add(i, descriptorProtos$FieldDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNestedType(int i, DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        descriptorProtos$DescriptorProto.getClass();
        ensureNestedTypeIsMutable();
        this.nestedType_.add(i, descriptorProtos$DescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOneofDecl(int i, DescriptorProtos$OneofDescriptorProto descriptorProtos$OneofDescriptorProto) {
        descriptorProtos$OneofDescriptorProto.getClass();
        ensureOneofDeclIsMutable();
        this.oneofDecl_.add(i, descriptorProtos$OneofDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedRange(int i, ReservedRange reservedRange) {
        reservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.add(i, reservedRange);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
