package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$EnumOptions;
import com.google.protobuf.DescriptorProtos$EnumValueDescriptorProto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DescriptorProtos$EnumDescriptorProto extends GeneratedMessageLite implements iIi1 {
    private static final DescriptorProtos$EnumDescriptorProto DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile Li1l PARSER = null;
    public static final int RESERVED_NAME_FIELD_NUMBER = 5;
    public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private DescriptorProtos$EnumOptions options_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private l1Lll.InterfaceC2088il value_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il reservedRange_ = GeneratedMessageLite.emptyProtobufList();
    private l1Lll.InterfaceC2088il reservedName_ = GeneratedMessageLite.emptyProtobufList();

    public static final class EnumReservedRange extends GeneratedMessageLite implements ILil {
        private static final EnumReservedRange DEFAULT_INSTANCE;
        public static final int END_FIELD_NUMBER = 2;
        private static volatile Li1l PARSER = null;
        public static final int START_FIELD_NUMBER = 1;
        private int bitField0_;
        private int end_;
        private int start_;

        public static final class IL1Iii extends GeneratedMessageLite.ILil implements ILil {
            public /* synthetic */ IL1Iii(llL1ii lll1ii) {
                this();
            }

            private IL1Iii() {
                super(EnumReservedRange.DEFAULT_INSTANCE);
            }

            @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
            public int getEnd() {
                return ((EnumReservedRange) this.instance).getEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
            public int getStart() {
                return ((EnumReservedRange) this.instance).getStart();
            }

            @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
            public boolean hasEnd() {
                return ((EnumReservedRange) this.instance).hasEnd();
            }

            @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
            public boolean hasStart() {
                return ((EnumReservedRange) this.instance).hasStart();
            }

            public IL1Iii clearEnd() {
                copyOnWrite();
                ((EnumReservedRange) this.instance).clearEnd();
                return this;
            }

            public IL1Iii clearStart() {
                copyOnWrite();
                ((EnumReservedRange) this.instance).clearStart();
                return this;
            }

            public IL1Iii setEnd(int i) {
                copyOnWrite();
                ((EnumReservedRange) this.instance).setEnd(i);
                return this;
            }

            public IL1Iii setStart(int i) {
                copyOnWrite();
                ((EnumReservedRange) this.instance).setStart(i);
                return this;
            }
        }

        public static IL1Iii newBuilder() {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
        }

        public static EnumReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EnumReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Li1l i1i;
            llL1ii lll1ii = null;
            switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new EnumReservedRange();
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
                    synchronized (EnumReservedRange.class) {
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
            EnumReservedRange enumReservedRange = new EnumReservedRange();
            DEFAULT_INSTANCE = enumReservedRange;
            GeneratedMessageLite.registerDefaultInstance(EnumReservedRange.class, enumReservedRange);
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

        public static EnumReservedRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static IL1Iii newBuilder(EnumReservedRange enumReservedRange) {
            return (IL1Iii) DEFAULT_INSTANCE.createBuilder(enumReservedRange);
        }

        public static EnumReservedRange parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static EnumReservedRange parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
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

        @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
        public int getEnd() {
            return this.end_;
        }

        @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
        public int getStart() {
            return this.start_;
        }

        @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
        public boolean hasEnd() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.DescriptorProtos$EnumDescriptorProto.ILil
        public boolean hasStart() {
            return (this.bitField0_ & 1) != 0;
        }

        private EnumReservedRange() {
        }

        public static EnumReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static EnumReservedRange parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
        }

        public static EnumReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static EnumReservedRange parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
        }

        public static EnumReservedRange parseFrom(InputStream inputStream) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EnumReservedRange parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
        }

        public static EnumReservedRange parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
        }

        public static EnumReservedRange parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
            return (EnumReservedRange) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
        }
    }

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIi1 {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addReservedRange(EnumReservedRange enumReservedRange) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedRange(enumReservedRange);
            return this;
        }

        public IL1Iii addValue(DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addValue(descriptorProtos$EnumValueDescriptorProto);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setOptions(descriptorProtos$EnumOptions);
            return this;
        }

        public IL1Iii setReservedRange(int i, EnumReservedRange enumReservedRange) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setReservedRange(i, enumReservedRange);
            return this;
        }

        public IL1Iii setValue(int i, DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setValue(i, descriptorProtos$EnumValueDescriptorProto);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$EnumDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.iIi1
        public String getName() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.iIi1
        public ByteString getNameBytes() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.iIi1
        public DescriptorProtos$EnumOptions getOptions() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.iIi1
        public String getReservedName(int i) {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedName(i);
        }

        @Override // com.google.protobuf.iIi1
        public ByteString getReservedNameBytes(int i) {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedNameBytes(i);
        }

        @Override // com.google.protobuf.iIi1
        public int getReservedNameCount() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedNameCount();
        }

        @Override // com.google.protobuf.iIi1
        public List<String> getReservedNameList() {
            return Collections.unmodifiableList(((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedNameList());
        }

        @Override // com.google.protobuf.iIi1
        public EnumReservedRange getReservedRange(int i) {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedRange(i);
        }

        @Override // com.google.protobuf.iIi1
        public int getReservedRangeCount() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedRangeCount();
        }

        @Override // com.google.protobuf.iIi1
        public List<EnumReservedRange> getReservedRangeList() {
            return Collections.unmodifiableList(((DescriptorProtos$EnumDescriptorProto) this.instance).getReservedRangeList());
        }

        @Override // com.google.protobuf.iIi1
        public DescriptorProtos$EnumValueDescriptorProto getValue(int i) {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getValue(i);
        }

        @Override // com.google.protobuf.iIi1
        public int getValueCount() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).getValueCount();
        }

        @Override // com.google.protobuf.iIi1
        public List<DescriptorProtos$EnumValueDescriptorProto> getValueList() {
            return Collections.unmodifiableList(((DescriptorProtos$EnumDescriptorProto) this.instance).getValueList());
        }

        @Override // com.google.protobuf.iIi1
        public boolean hasName() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.iIi1
        public boolean hasOptions() {
            return ((DescriptorProtos$EnumDescriptorProto) this.instance).hasOptions();
        }

        public IL1Iii addAllReservedName(Iterable<String> iterable) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addAllReservedName(iterable);
            return this;
        }

        public IL1Iii addAllReservedRange(Iterable<? extends EnumReservedRange> iterable) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addAllReservedRange(iterable);
            return this;
        }

        public IL1Iii addAllValue(Iterable<? extends DescriptorProtos$EnumValueDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addAllValue(iterable);
            return this;
        }

        public IL1Iii addReservedName(String str) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedName(str);
            return this;
        }

        public IL1Iii addReservedNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedNameBytes(byteString);
            return this;
        }

        public IL1Iii addReservedRange(int i, EnumReservedRange enumReservedRange) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedRange(i, enumReservedRange);
            return this;
        }

        public IL1Iii addValue(int i, DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addValue(i, descriptorProtos$EnumValueDescriptorProto);
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii clearReservedName() {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).clearReservedName();
            return this;
        }

        public IL1Iii clearReservedRange() {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).clearReservedRange();
            return this;
        }

        public IL1Iii clearValue() {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).clearValue();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).mergeOptions(descriptorProtos$EnumOptions);
            return this;
        }

        public IL1Iii removeReservedRange(int i) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).removeReservedRange(i);
            return this;
        }

        public IL1Iii removeValue(int i) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).removeValue(i);
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$EnumOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setOptions((DescriptorProtos$EnumOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii setReservedName(int i, String str) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setReservedName(i, str);
            return this;
        }

        public IL1Iii setReservedRange(int i, EnumReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setReservedRange(i, (EnumReservedRange) iL1Iii.build());
            return this;
        }

        public IL1Iii setValue(int i, DescriptorProtos$EnumValueDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).setValue(i, (DescriptorProtos$EnumValueDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addReservedRange(EnumReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedRange((EnumReservedRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addValue(DescriptorProtos$EnumValueDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addValue((DescriptorProtos$EnumValueDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addReservedRange(int i, EnumReservedRange.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addReservedRange(i, (EnumReservedRange) iL1Iii.build());
            return this;
        }

        public IL1Iii addValue(int i, DescriptorProtos$EnumValueDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$EnumDescriptorProto) this.instance).addValue(i, (DescriptorProtos$EnumValueDescriptorProto) iL1Iii.build());
            return this;
        }
    }

    public interface ILil extends iIlL1 {
        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        int getEnd();

        int getStart();

        boolean hasEnd();

        boolean hasStart();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedRange(EnumReservedRange enumReservedRange) {
        enumReservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.add(enumReservedRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValue(DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
        descriptorProtos$EnumValueDescriptorProto.getClass();
        ensureValueIsMutable();
        this.value_.add(descriptorProtos$EnumValueDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -3;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$EnumDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$EnumDescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001\u0004\u001b\u0005\u001a", new Object[]{"bitField0_", "name_", "value_", DescriptorProtos$EnumValueDescriptorProto.class, "options_", "reservedRange_", EnumReservedRange.class, "reservedName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$EnumDescriptorProto.class) {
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
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto = new DescriptorProtos$EnumDescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$EnumDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$EnumDescriptorProto.class, descriptorProtos$EnumDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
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

    private void ensureValueIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.value_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.value_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DescriptorProtos$EnumDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$EnumDescriptorProto);
    }

    public static DescriptorProtos$EnumDescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.iIi1
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.iIi1
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.iIi1
    public DescriptorProtos$EnumOptions getOptions() {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = this.options_;
        return descriptorProtos$EnumOptions == null ? DescriptorProtos$EnumOptions.getDefaultInstance() : descriptorProtos$EnumOptions;
    }

    @Override // com.google.protobuf.iIi1
    public String getReservedName(int i) {
        return (String) this.reservedName_.get(i);
    }

    @Override // com.google.protobuf.iIi1
    public ByteString getReservedNameBytes(int i) {
        return ByteString.copyFromUtf8((String) this.reservedName_.get(i));
    }

    @Override // com.google.protobuf.iIi1
    public int getReservedNameCount() {
        return this.reservedName_.size();
    }

    @Override // com.google.protobuf.iIi1
    public List<String> getReservedNameList() {
        return this.reservedName_;
    }

    @Override // com.google.protobuf.iIi1
    public EnumReservedRange getReservedRange(int i) {
        return (EnumReservedRange) this.reservedRange_.get(i);
    }

    @Override // com.google.protobuf.iIi1
    public int getReservedRangeCount() {
        return this.reservedRange_.size();
    }

    @Override // com.google.protobuf.iIi1
    public List<EnumReservedRange> getReservedRangeList() {
        return this.reservedRange_;
    }

    public ILil getReservedRangeOrBuilder(int i) {
        return (ILil) this.reservedRange_.get(i);
    }

    public List<? extends ILil> getReservedRangeOrBuilderList() {
        return this.reservedRange_;
    }

    @Override // com.google.protobuf.iIi1
    public DescriptorProtos$EnumValueDescriptorProto getValue(int i) {
        return (DescriptorProtos$EnumValueDescriptorProto) this.value_.get(i);
    }

    @Override // com.google.protobuf.iIi1
    public int getValueCount() {
        return this.value_.size();
    }

    @Override // com.google.protobuf.iIi1
    public List<DescriptorProtos$EnumValueDescriptorProto> getValueList() {
        return this.value_;
    }

    public I11li1 getValueOrBuilder(int i) {
        return (I11li1) this.value_.get(i);
    }

    public List<? extends I11li1> getValueOrBuilderList() {
        return this.value_;
    }

    @Override // com.google.protobuf.iIi1
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.iIi1
    public boolean hasOptions() {
        return (this.bitField0_ & 2) != 0;
    }

    private DescriptorProtos$EnumDescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReservedName(Iterable<String> iterable) {
        ensureReservedNameIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.reservedName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReservedRange(Iterable<? extends EnumReservedRange> iterable) {
        ensureReservedRangeIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.reservedRange_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValue(Iterable<? extends DescriptorProtos$EnumValueDescriptorProto> iterable) {
        ensureValueIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.value_);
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
    public void clearReservedName() {
        this.reservedName_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReservedRange() {
        this.reservedRange_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
        descriptorProtos$EnumOptions.getClass();
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions2 = this.options_;
        if (descriptorProtos$EnumOptions2 != null && descriptorProtos$EnumOptions2 != DescriptorProtos$EnumOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$EnumOptions) ((DescriptorProtos$EnumOptions.IL1Iii) DescriptorProtos$EnumOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$EnumOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$EnumOptions;
        }
        this.bitField0_ |= 2;
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeReservedRange(int i) {
        ensureReservedRangeIsMutable();
        this.reservedRange_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValue(int i) {
        ensureValueIsMutable();
        this.value_.remove(i);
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
    public void setOptions(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
        descriptorProtos$EnumOptions.getClass();
        this.options_ = descriptorProtos$EnumOptions;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReservedName(int i, String str) {
        str.getClass();
        ensureReservedNameIsMutable();
        this.reservedName_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReservedRange(int i, EnumReservedRange enumReservedRange) {
        enumReservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.set(i, enumReservedRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(int i, DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
        descriptorProtos$EnumValueDescriptorProto.getClass();
        ensureValueIsMutable();
        this.value_.set(i, descriptorProtos$EnumValueDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReservedRange(int i, EnumReservedRange enumReservedRange) {
        enumReservedRange.getClass();
        ensureReservedRangeIsMutable();
        this.reservedRange_.add(i, enumReservedRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValue(int i, DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
        descriptorProtos$EnumValueDescriptorProto.getClass();
        ensureValueIsMutable();
        this.value_.add(i, descriptorProtos$EnumValueDescriptorProto);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
