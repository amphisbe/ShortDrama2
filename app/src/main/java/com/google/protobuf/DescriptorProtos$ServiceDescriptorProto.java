package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$MethodDescriptorProto;
import com.google.protobuf.DescriptorProtos$ServiceOptions;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1Lll;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DescriptorProtos$ServiceDescriptorProto extends GeneratedMessageLite implements L1l {
    private static final DescriptorProtos$ServiceDescriptorProto DEFAULT_INSTANCE;
    public static final int METHOD_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile Li1l PARSER;
    private int bitField0_;
    private DescriptorProtos$ServiceOptions options_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private l1Lll.InterfaceC2088il method_ = GeneratedMessageLite.emptyProtobufList();

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements L1l {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii addMethod(DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).addMethod(descriptorProtos$MethodDescriptorProto);
            return this;
        }

        public IL1Iii setMethod(int i, DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setMethod(i, descriptorProtos$MethodDescriptorProto);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setOptions(descriptorProtos$ServiceOptions);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$ServiceDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.L1l
        public DescriptorProtos$MethodDescriptorProto getMethod(int i) {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).getMethod(i);
        }

        @Override // com.google.protobuf.L1l
        public int getMethodCount() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).getMethodCount();
        }

        @Override // com.google.protobuf.L1l
        public List<DescriptorProtos$MethodDescriptorProto> getMethodList() {
            return Collections.unmodifiableList(((DescriptorProtos$ServiceDescriptorProto) this.instance).getMethodList());
        }

        @Override // com.google.protobuf.L1l
        public String getName() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.L1l
        public ByteString getNameBytes() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.L1l
        public DescriptorProtos$ServiceOptions getOptions() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.L1l
        public boolean hasName() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.L1l
        public boolean hasOptions() {
            return ((DescriptorProtos$ServiceDescriptorProto) this.instance).hasOptions();
        }

        public IL1Iii addAllMethod(Iterable<? extends DescriptorProtos$MethodDescriptorProto> iterable) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).addAllMethod(iterable);
            return this;
        }

        public IL1Iii addMethod(int i, DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).addMethod(i, descriptorProtos$MethodDescriptorProto);
            return this;
        }

        public IL1Iii clearMethod() {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).clearMethod();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).mergeOptions(descriptorProtos$ServiceOptions);
            return this;
        }

        public IL1Iii removeMethod(int i) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).removeMethod(i);
            return this;
        }

        public IL1Iii setMethod(int i, DescriptorProtos$MethodDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setMethod(i, (DescriptorProtos$MethodDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$ServiceOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).setOptions((DescriptorProtos$ServiceOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii addMethod(DescriptorProtos$MethodDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).addMethod((DescriptorProtos$MethodDescriptorProto) iL1Iii.build());
            return this;
        }

        public IL1Iii addMethod(int i, DescriptorProtos$MethodDescriptorProto.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$ServiceDescriptorProto) this.instance).addMethod(i, (DescriptorProtos$MethodDescriptorProto) iL1Iii.build());
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethod(DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
        descriptorProtos$MethodDescriptorProto.getClass();
        ensureMethodIsMutable();
        this.method_.add(descriptorProtos$MethodDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -3;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$ServiceDescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ဈ\u0000\u0002Л\u0003ᐉ\u0001", new Object[]{"bitField0_", "name_", "method_", DescriptorProtos$MethodDescriptorProto.class, "options_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$ServiceDescriptorProto.class) {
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
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto = new DescriptorProtos$ServiceDescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$ServiceDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$ServiceDescriptorProto.class, descriptorProtos$ServiceDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    private void ensureMethodIsMutable() {
        l1Lll.InterfaceC2088il interfaceC2088il = this.method_;
        if (interfaceC2088il.isModifiable()) {
            return;
        }
        this.method_ = GeneratedMessageLite.mutableCopy(interfaceC2088il);
    }

    public static DescriptorProtos$ServiceDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$ServiceDescriptorProto);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.L1l
    public DescriptorProtos$MethodDescriptorProto getMethod(int i) {
        return (DescriptorProtos$MethodDescriptorProto) this.method_.get(i);
    }

    @Override // com.google.protobuf.L1l
    public int getMethodCount() {
        return this.method_.size();
    }

    @Override // com.google.protobuf.L1l
    public List<DescriptorProtos$MethodDescriptorProto> getMethodList() {
        return this.method_;
    }

    public InterfaceC2100LLlI1 getMethodOrBuilder(int i) {
        return (InterfaceC2100LLlI1) this.method_.get(i);
    }

    public List<? extends InterfaceC2100LLlI1> getMethodOrBuilderList() {
        return this.method_;
    }

    @Override // com.google.protobuf.L1l
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.L1l
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.L1l
    public DescriptorProtos$ServiceOptions getOptions() {
        DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions = this.options_;
        return descriptorProtos$ServiceOptions == null ? DescriptorProtos$ServiceOptions.getDefaultInstance() : descriptorProtos$ServiceOptions;
    }

    @Override // com.google.protobuf.L1l
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.L1l
    public boolean hasOptions() {
        return (this.bitField0_ & 2) != 0;
    }

    private DescriptorProtos$ServiceDescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMethod(Iterable<? extends DescriptorProtos$MethodDescriptorProto> iterable) {
        ensureMethodIsMutable();
        com.google.protobuf.IL1Iii.addAll((Iterable) iterable, (List) this.method_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethod() {
        this.method_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions) {
        descriptorProtos$ServiceOptions.getClass();
        DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions2 = this.options_;
        if (descriptorProtos$ServiceOptions2 != null && descriptorProtos$ServiceOptions2 != DescriptorProtos$ServiceOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$ServiceOptions) ((DescriptorProtos$ServiceOptions.IL1Iii) DescriptorProtos$ServiceOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$ServiceOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$ServiceOptions;
        }
        this.bitField0_ |= 2;
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMethod(int i) {
        ensureMethodIsMutable();
        this.method_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethod(int i, DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
        descriptorProtos$MethodDescriptorProto.getClass();
        ensureMethodIsMutable();
        this.method_.set(i, descriptorProtos$MethodDescriptorProto);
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
    public void setOptions(DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions) {
        descriptorProtos$ServiceOptions.getClass();
        this.options_ = descriptorProtos$ServiceOptions;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethod(int i, DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
        descriptorProtos$MethodDescriptorProto.getClass();
        ensureMethodIsMutable();
        this.method_.add(i, descriptorProtos$MethodDescriptorProto);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
