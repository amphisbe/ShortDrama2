package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$MethodOptions;
import com.google.protobuf.GeneratedMessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DescriptorProtos$MethodDescriptorProto extends GeneratedMessageLite implements InterfaceC2100LLlI1 {
    public static final int CLIENT_STREAMING_FIELD_NUMBER = 5;
    private static final DescriptorProtos$MethodDescriptorProto DEFAULT_INSTANCE;
    public static final int INPUT_TYPE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    public static final int OUTPUT_TYPE_FIELD_NUMBER = 3;
    private static volatile Li1l PARSER = null;
    public static final int SERVER_STREAMING_FIELD_NUMBER = 6;
    private int bitField0_;
    private boolean clientStreaming_;
    private DescriptorProtos$MethodOptions options_;
    private boolean serverStreaming_;
    private byte memoizedIsInitialized = 2;
    private String name_ = "";
    private String inputType_ = "";
    private String outputType_ = "";

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements InterfaceC2100LLlI1 {
        public /* synthetic */ IL1Iii(llL1ii lll1ii) {
            this();
        }

        public IL1Iii setOptions(DescriptorProtos$MethodOptions descriptorProtos$MethodOptions) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setOptions(descriptorProtos$MethodOptions);
            return this;
        }

        private IL1Iii() {
            super(DescriptorProtos$MethodDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean getClientStreaming() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getClientStreaming();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public String getInputType() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getInputType();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public ByteString getInputTypeBytes() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getInputTypeBytes();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public String getName() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getName();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public ByteString getNameBytes() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getNameBytes();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public DescriptorProtos$MethodOptions getOptions() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getOptions();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public String getOutputType() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getOutputType();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public ByteString getOutputTypeBytes() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getOutputTypeBytes();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean getServerStreaming() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).getServerStreaming();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasClientStreaming() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasClientStreaming();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasInputType() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasInputType();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasName() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasName();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasOptions() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasOptions();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasOutputType() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasOutputType();
        }

        @Override // com.google.protobuf.InterfaceC2100LLlI1
        public boolean hasServerStreaming() {
            return ((DescriptorProtos$MethodDescriptorProto) this.instance).hasServerStreaming();
        }

        public IL1Iii clearClientStreaming() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearClientStreaming();
            return this;
        }

        public IL1Iii clearInputType() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearInputType();
            return this;
        }

        public IL1Iii clearName() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearName();
            return this;
        }

        public IL1Iii clearOptions() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearOptions();
            return this;
        }

        public IL1Iii clearOutputType() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearOutputType();
            return this;
        }

        public IL1Iii clearServerStreaming() {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).clearServerStreaming();
            return this;
        }

        public IL1Iii mergeOptions(DescriptorProtos$MethodOptions descriptorProtos$MethodOptions) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).mergeOptions(descriptorProtos$MethodOptions);
            return this;
        }

        public IL1Iii setClientStreaming(boolean z) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setClientStreaming(z);
            return this;
        }

        public IL1Iii setInputType(String str) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setInputType(str);
            return this;
        }

        public IL1Iii setInputTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setInputTypeBytes(byteString);
            return this;
        }

        public IL1Iii setName(String str) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setName(str);
            return this;
        }

        public IL1Iii setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setNameBytes(byteString);
            return this;
        }

        public IL1Iii setOptions(DescriptorProtos$MethodOptions.IL1Iii iL1Iii) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setOptions((DescriptorProtos$MethodOptions) iL1Iii.build());
            return this;
        }

        public IL1Iii setOutputType(String str) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setOutputType(str);
            return this;
        }

        public IL1Iii setOutputTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setOutputTypeBytes(byteString);
            return this;
        }

        public IL1Iii setServerStreaming(boolean z) {
            copyOnWrite();
            ((DescriptorProtos$MethodDescriptorProto) this.instance).setServerStreaming(z);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = null;
        this.bitField0_ &= -9;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DescriptorProtos$MethodDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        llL1ii lll1ii = null;
        switch (llL1ii.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DescriptorProtos$MethodDescriptorProto();
            case 2:
                return new IL1Iii(lll1ii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ᐉ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "name_", "inputType_", "outputType_", "options_", "clientStreaming_", "serverStreaming_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DescriptorProtos$MethodDescriptorProto.class) {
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
        DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto = new DescriptorProtos$MethodDescriptorProto();
        DEFAULT_INSTANCE = descriptorProtos$MethodDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(DescriptorProtos$MethodDescriptorProto.class, descriptorProtos$MethodDescriptorProto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClientStreaming() {
        this.bitField0_ &= -17;
        this.clientStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInputType() {
        this.bitField0_ &= -3;
        this.inputType_ = getDefaultInstance().getInputType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOutputType() {
        this.bitField0_ &= -5;
        this.outputType_ = getDefaultInstance().getOutputType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServerStreaming() {
        this.bitField0_ &= -33;
        this.serverStreaming_ = false;
    }

    public static DescriptorProtos$MethodDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DescriptorProtos$MethodDescriptorProto descriptorProtos$MethodDescriptorProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(descriptorProtos$MethodDescriptorProto);
    }

    public static DescriptorProtos$MethodDescriptorProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClientStreaming(boolean z) {
        this.bitField0_ |= 16;
        this.clientStreaming_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServerStreaming(boolean z) {
        this.bitField0_ |= 32;
        this.serverStreaming_ = z;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean getClientStreaming() {
        return this.clientStreaming_;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public String getInputType() {
        return this.inputType_;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public ByteString getInputTypeBytes() {
        return ByteString.copyFromUtf8(this.inputType_);
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public String getName() {
        return this.name_;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public DescriptorProtos$MethodOptions getOptions() {
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptions = this.options_;
        return descriptorProtos$MethodOptions == null ? DescriptorProtos$MethodOptions.getDefaultInstance() : descriptorProtos$MethodOptions;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public String getOutputType() {
        return this.outputType_;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public ByteString getOutputTypeBytes() {
        return ByteString.copyFromUtf8(this.outputType_);
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean getServerStreaming() {
        return this.serverStreaming_;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasClientStreaming() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasInputType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasOptions() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasOutputType() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.InterfaceC2100LLlI1
    public boolean hasServerStreaming() {
        return (this.bitField0_ & 32) != 0;
    }

    private DescriptorProtos$MethodDescriptorProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOptions(DescriptorProtos$MethodOptions descriptorProtos$MethodOptions) {
        descriptorProtos$MethodOptions.getClass();
        DescriptorProtos$MethodOptions descriptorProtos$MethodOptions2 = this.options_;
        if (descriptorProtos$MethodOptions2 != null && descriptorProtos$MethodOptions2 != DescriptorProtos$MethodOptions.getDefaultInstance()) {
            this.options_ = (DescriptorProtos$MethodOptions) ((DescriptorProtos$MethodOptions.IL1Iii) DescriptorProtos$MethodOptions.newBuilder(this.options_).mergeFrom((GeneratedMessageLite) descriptorProtos$MethodOptions)).buildPartial();
        } else {
            this.options_ = descriptorProtos$MethodOptions;
        }
        this.bitField0_ |= 8;
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInputType(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.inputType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInputTypeBytes(ByteString byteString) {
        this.inputType_ = byteString.toStringUtf8();
        this.bitField0_ |= 2;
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
    public void setOptions(DescriptorProtos$MethodOptions descriptorProtos$MethodOptions) {
        descriptorProtos$MethodOptions.getClass();
        this.options_ = descriptorProtos$MethodOptions;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputType(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.outputType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputTypeBytes(ByteString byteString) {
        this.outputType_ = byteString.toStringUtf8();
        this.bitField0_ |= 4;
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DescriptorProtos$MethodDescriptorProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DescriptorProtos$MethodDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
