package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DescriptorProtos$UninterpretedOption extends GeneratedMessageLite implements LIll {
    public static final int AGGREGATE_VALUE_FIELD_NUMBER = 8;
    private static final DescriptorProtos$UninterpretedOption DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 6;
    public static final int IDENTIFIER_VALUE_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 2;
    public static final int NEGATIVE_INT_VALUE_FIELD_NUMBER = 5;
    private static volatile Li1l PARSER = null;
    public static final int POSITIVE_INT_VALUE_FIELD_NUMBER = 4;
    public static final int STRING_VALUE_FIELD_NUMBER = 7;
    private int bitField0_;
    private double doubleValue_;
    private long negativeIntValue_;
    private long positiveIntValue_;
    private byte memoizedIsInitialized = 2;
    private l1Lll.InterfaceC2088il name_ = GeneratedMessageLite.emptyProtobufList();
    private String identifierValue_ = "";
    private ByteString stringValue_ = ByteString.EMPTY;
    private String aggregateValue_ = "";

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements LIll {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addName(NamePart namePart) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).addName(namePart);
            return this;
        }

        public IL1Iii setName(int i, NamePart namePart) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setName(i, namePart);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$UninterpretedOption.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.LIll
        public String getAggregateValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getAggregateValue();
        }

        @Override // com.google.protobuf.LIll
        public ByteString getAggregateValueBytes() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getAggregateValueBytes();
        }

        @Override // com.google.protobuf.LIll
        public double getDoubleValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getDoubleValue();
        }

        @Override // com.google.protobuf.LIll
        public String getIdentifierValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getIdentifierValue();
        }

        @Override // com.google.protobuf.LIll
        public ByteString getIdentifierValueBytes() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getIdentifierValueBytes();
        }

        @Override // com.google.protobuf.LIll
        public NamePart getName(int i) {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getName(i);
        }

        @Override // com.google.protobuf.LIll
        public int getNameCount() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getNameCount();
        }

        @Override // com.google.protobuf.LIll
        public List<NamePart> getNameList() {
            return Collections.unmodifiableList(((DescriptorProtos$UninterpretedOption) this.instance).getNameList());
        }

        @Override // com.google.protobuf.LIll
        public long getNegativeIntValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getNegativeIntValue();
        }

        @Override // com.google.protobuf.LIll
        public long getPositiveIntValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getPositiveIntValue();
        }

        @Override // com.google.protobuf.LIll
        public ByteString getStringValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).getStringValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasAggregateValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasAggregateValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasDoubleValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasDoubleValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasIdentifierValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasIdentifierValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasNegativeIntValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasNegativeIntValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasPositiveIntValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasPositiveIntValue();
        }

        @Override // com.google.protobuf.LIll
        public boolean hasStringValue() {
            return ((DescriptorProtos$UninterpretedOption) this.instance).hasStringValue();
        }

        public IL1Iii addAllName(Iterable<? extends NamePart> iterable) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).addAllName(iterable);
            return this;
        }

        public IL1Iii addName(int i, NamePart namePart) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).addName(i, namePart);
            return this;
        }

        public IL1Iii clearAggregateValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearAggregateValue();
            return this;
        }

        public IL1Iii clearDoubleValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearDoubleValue();
            return this;
        }

        public IL1Iii clearIdentifierValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearIdentifierValue();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearName();
            return this;
        }

        public IL1Iii clearNegativeIntValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearNegativeIntValue();
            return this;
        }

        public IL1Iii clearPositiveIntValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearPositiveIntValue();
            return this;
        }

        public IL1Iii clearStringValue() {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).clearStringValue();
            return this;
        }

        public IL1Iii removeName(int i) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).removeName(i);
            return this;
        }

        public IL1Iii setAggregateValue(String str) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setAggregateValue(str);
            return this;
        }

        public IL1Iii setAggregateValueBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setAggregateValueBytes(byteString);
            return this;
        }

        public IL1Iii setDoubleValue(double d) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setDoubleValue(d);
            return this;
        }

        public IL1Iii setIdentifierValue(String str) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setIdentifierValue(str);
            return this;
        }

        public IL1Iii setIdentifierValueBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setIdentifierValueBytes(byteString);
            return this;
        }

        public IL1Iii setName(int i, NamePart.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setName(i, (NamePart) iL1Iii.build());
            return this;
        }

        public IL1Iii setNegativeIntValue(long j) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setNegativeIntValue(j);
            return this;
        }

        public IL1Iii setPositiveIntValue(long j) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setPositiveIntValue(j);
            return this;
        }

        public IL1Iii setStringValue(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).setStringValue(byteString);
            return this;
        }

        public IL1Iii addName(NamePart.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).addName((NamePart) iL1Iii.build());
            return this;
        }

        public IL1Iii addName(int i, NamePart.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$UninterpretedOption) this.instance).addName(i, (NamePart) iL1Iii.build());
            return this;
        }
    }

    public interface ILil extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        boolean getIsExtension();

        String getNamePart();

        ByteString getNamePartBytes();

        boolean hasIsExtension();

        boolean hasNamePart();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    public static final class NamePart extends GeneratedMessageLite implements ILil {
        private static final NamePart DEFAULT_INSTANCE;
        public static final int IS_EXTENSION_FIELD_NUMBER = 2;
        public static final int NAME_PART_FIELD_NUMBER = 1;
        private static volatile Li1l PARSER;
        private int bitField0_;
        private boolean isExtension_;
        private byte memoizedIsInitialized = 2;
        private String namePart_ = "";

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(llL1ii lll1ii) {
                this();
            }

            private IL1Iii() {
                super(NamePart.DEFAULT_INSTANCE);
            }

            @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
            public boolean getIsExtension() {
                return ((NamePart) this.instance).getIsExtension();
            }

            @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
            public String getNamePart() {
                return ((NamePart) this.instance).getNamePart();
            }

            @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
            public ByteString getNamePartBytes() {
                return ((NamePart) this.instance).getNamePartBytes();
            }

            @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
            public boolean hasIsExtension() {
                return ((NamePart) this.instance).hasIsExtension();
            }

            @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
            public boolean hasNamePart() {
                return ((NamePart) this.instance).hasNamePart();
            }

            public IL1Iii clearIsExtension() {
                copyOnWrite();
                ((NamePart) this.instance).clearIsExtension();
                return this;
            }

            public IL1Iii clearNamePart() {
                copyOnWrite();
                ((NamePart) this.instance).clearNamePart();
                return this;
            }

            public IL1Iii setIsExtension(boolean z) {
                copyOnWrite();
                ((NamePart) this.instance).setIsExtension(z);
                return this;
            }

            public IL1Iii setNamePart(String str) {
                copyOnWrite();
                ((NamePart) this.instance).setNamePart(str);
                return this;
            }

            public IL1Iii setNamePartBytes(ByteString byteString) {
                copyOnWrite();
                ((NamePart) this.instance).setNamePartBytes(byteString);
                return this;
            }
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static NamePart parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NamePart) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NamePart parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            llL1ii lll1ii = null;
            switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new NamePart();
                case 2:
                    return new IL1Iii(lll1ii);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔇ\u0001", new Object[]{"bitField0_", "namePart_", "isExtension_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Li1l li1l = PARSER;
                    if (li1l != null) {
                        return li1l;
                    }
                    synchronized (NamePart.class) {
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
            NamePart namePart = new NamePart();
            DEFAULT_INSTANCE = namePart;
            GeneratedMessageLite.registerDefaultInstance(NamePart.class, namePart);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsExtension() {
            this.bitField0_ &= -3;
            this.isExtension_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNamePart() {
            this.bitField0_ &= -2;
            this.namePart_ = getDefaultInstance().getNamePart();
        }

        public static NamePart getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(NamePart namePart) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(namePart);
        }

        public static NamePart parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (NamePart) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static NamePart parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
        }

        public static Li1l parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsExtension(boolean z) {
            this.bitField0_ |= 2;
            this.isExtension_ = z;
        }

        @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
        public boolean getIsExtension() {
            return this.isExtension_;
        }

        @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
        public String getNamePart() {
            return this.namePart_;
        }

        @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
        public ByteString getNamePartBytes() {
            return ByteString.copyFromUtf8(this.namePart_);
        }

        @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
        public boolean hasIsExtension() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$UninterpretedOption.ILil
        public boolean hasNamePart() {
            return (this.bitField0_ & 1) != 0;
        }

        private NamePart() {
        }

        public static NamePart parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNamePart(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.namePart_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNamePartBytes(ByteString byteString) {
            this.namePart_ = byteString.toStringUtf8();
            this.bitField0_ |= 1;
        }

        public static NamePart parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static NamePart parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NamePart parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static NamePart parseFrom(InputStream inputStream) throws IOException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NamePart parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static NamePart parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static NamePart parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (NamePart) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addName(NamePart namePart) {
        namePart.getClass();
        ensureNameIsMutable();
        this.name_.add(namePart);
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$UninterpretedOption parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$UninterpretedOption();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0001\u0001\u0002Л\u0003ဈ\u0000\u0004ဃ\u0001\u0005ဂ\u0002\u0006က\u0003\u0007ည\u0004\bဈ\u0005", new Object[]{"bitField0_", "name_", NamePart.class, "identifierValue_", "positiveIntValue_", "negativeIntValue_", "doubleValue_", "stringValue_", "aggregateValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$UninterpretedOption.class) {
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
        DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption = new DescriptorProtos$UninterpretedOption();
        DEFAULT_INSTANCE = descriptorProtos$UninterpretedOption;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$UninterpretedOption.class, descriptorProtos$UninterpretedOption);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAggregateValue() {
        this.bitField0_ &= -33;
        this.aggregateValue_ = getDefaultInstance().getAggregateValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDoubleValue() {
        this.bitField0_ &= -9;
        this.doubleValue_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIdentifierValue() {
        this.bitField0_ &= -2;
        this.identifierValue_ = getDefaultInstance().getIdentifierValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNegativeIntValue() {
        this.bitField0_ &= -5;
        this.negativeIntValue_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPositiveIntValue() {
        this.bitField0_ &= -3;
        this.positiveIntValue_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValue() {
        this.bitField0_ &= -17;
        this.stringValue_ = getDefaultInstance().getStringValue();
    }

    private void ensureNameIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.name_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.name_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DescriptorProtos$UninterpretedOption getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$UninterpretedOption descriptorProtos$UninterpretedOption) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$UninterpretedOption);
    }

    public static DescriptorProtos$UninterpretedOption parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDoubleValue(double d) {
        this.bitField0_ |= 8;
        this.doubleValue_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNegativeIntValue(long j) {
        this.bitField0_ |= 4;
        this.negativeIntValue_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPositiveIntValue(long j) {
        this.bitField0_ |= 2;
        this.positiveIntValue_ = j;
    }

    @Override // com.google.protobuf.LIll
    public String getAggregateValue() {
        return this.aggregateValue_;
    }

    @Override // com.google.protobuf.LIll
    public ByteString getAggregateValueBytes() {
        return ByteString.copyFromUtf8(this.aggregateValue_);
    }

    @Override // com.google.protobuf.LIll
    public double getDoubleValue() {
        return this.doubleValue_;
    }

    @Override // com.google.protobuf.LIll
    public String getIdentifierValue() {
        return this.identifierValue_;
    }

    @Override // com.google.protobuf.LIll
    public ByteString getIdentifierValueBytes() {
        return ByteString.copyFromUtf8(this.identifierValue_);
    }

    @Override // com.google.protobuf.LIll
    public NamePart getName(int i) {
        return (NamePart) this.name_.get(i);
    }

    @Override // com.google.protobuf.LIll
    public int getNameCount() {
        return this.name_.size();
    }

    @Override // com.google.protobuf.LIll
    public List<NamePart> getNameList() {
        return this.name_;
    }

    public ILil getNameOrBuilder(int i) {
        return (ILil) this.name_.get(i);
    }

    public List<? extends ILil> getNameOrBuilderList() {
        return this.name_;
    }

    @Override // com.google.protobuf.LIll
    public long getNegativeIntValue() {
        return this.negativeIntValue_;
    }

    @Override // com.google.protobuf.LIll
    public long getPositiveIntValue() {
        return this.positiveIntValue_;
    }

    @Override // com.google.protobuf.LIll
    public ByteString getStringValue() {
        return this.stringValue_;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasAggregateValue() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasDoubleValue() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasIdentifierValue() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasNegativeIntValue() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasPositiveIntValue() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.LIll
    public boolean hasStringValue() {
        return (this.bitField0_ & 16) != 0;
    }

    private DescriptorProtos$UninterpretedOption() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllName(Iterable<? extends NamePart> iterable) {
        ensureNameIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeName(int i) {
        ensureNameIsMutable();
        this.name_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAggregateValue(String str) {
        str.getClass();
        this.bitField0_ |= 32;
        this.aggregateValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAggregateValueBytes(ByteString byteString) {
        this.aggregateValue_ = byteString.toStringUtf8();
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdentifierValue(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.identifierValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdentifierValueBytes(ByteString byteString) {
        this.identifierValue_ = byteString.toStringUtf8();
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(int i, NamePart namePart) {
        namePart.getClass();
        ensureNameIsMutable();
        this.name_.set(i, namePart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValue(ByteString byteString) {
        byteString.getClass();
        this.bitField0_ |= 16;
        this.stringValue_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addName(int i, NamePart namePart) {
        namePart.getClass();
        ensureNameIsMutable();
        this.name_.add(i, namePart);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$UninterpretedOption parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$UninterpretedOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
