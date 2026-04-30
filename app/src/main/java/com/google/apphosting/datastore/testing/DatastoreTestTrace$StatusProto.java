package com.google.apphosting.datastore.testing;

import com.google.protobuf.AbstractC2082ILl;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Li1l;
import com.google.protobuf.iIlL1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DatastoreTestTrace$StatusProto extends GeneratedMessageLite implements iIlL1 {
    public static final int CANONICAL_CODE_FIELD_NUMBER = 6;
    public static final int CODE_FIELD_NUMBER = 1;
    private static final DatastoreTestTrace$StatusProto DEFAULT_INSTANCE;
    public static final int MESSAGE_FIELD_NUMBER = 3;
    private static volatile Li1l PARSER = null;
    public static final int SPACE_FIELD_NUMBER = 2;
    private int canonicalCode_;
    private int code_;
    private String space_ = "";
    private String message_ = "";

    public static final class IL1Iii extends GeneratedMessageLite.ILil implements iIlL1 {
        public /* synthetic */ IL1Iii(LLii1I.IL1Iii iL1Iii) {
            this();
        }

        public IL1Iii() {
            super(DatastoreTestTrace$StatusProto.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCanonicalCode() {
        this.canonicalCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    public static IL1Iii newBuilder() {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder();
    }

    public static DatastoreTestTrace$StatusProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Li1l i1i;
        LLii1I.IL1Iii iL1Iii = null;
        switch (LLii1I.IL1Iii.f22723IL1Iii[methodToInvoke.ordinal()]) {
            case 1:
                return new DatastoreTestTrace$StatusProto();
            case 2:
                return new IL1Iii(iL1Iii);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0006\u0004\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0006\u0004", new Object[]{"code_", "space_", "message_", "canonicalCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Li1l li1l = PARSER;
                if (li1l != null) {
                    return li1l;
                }
                synchronized (DatastoreTestTrace$StatusProto.class) {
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
        DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto = new DatastoreTestTrace$StatusProto();
        DEFAULT_INSTANCE = datastoreTestTrace$StatusProto;
        GeneratedMessageLite.registerDefaultInstance(DatastoreTestTrace$StatusProto.class, datastoreTestTrace$StatusProto);
    }

    public static DatastoreTestTrace$StatusProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IL1Iii newBuilder(DatastoreTestTrace$StatusProto datastoreTestTrace$StatusProto) {
        return (IL1Iii) DEFAULT_INSTANCE.createBuilder(datastoreTestTrace$StatusProto);
    }

    public static DatastoreTestTrace$StatusProto parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, i1l11l);
    }

    public static Li1l parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanonicalCode(int i) {
        this.canonicalCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    public int getCanonicalCode() {
        return this.canonicalCode_;
    }

    public int getCode() {
        return this.code_;
    }

    public String getMessage() {
        return this.message_;
    }

    public ByteString getMessageBytes() {
        return ByteString.copyFromUtf8(this.message_);
    }

    public String getSpace() {
        return this.space_;
    }

    public ByteString getSpaceBytes() {
        return ByteString.copyFromUtf8(this.space_);
    }

    private DatastoreTestTrace$StatusProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpace() {
        this.space_ = getDefaultInstance().getSpace();
    }

    public static DatastoreTestTrace$StatusProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessage(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageBytes(ByteString byteString) {
        com.google.protobuf.IL1Iii.checkByteStringIsUtf8(byteString);
        this.message_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpace(String str) {
        str.getClass();
        this.space_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpaceBytes(ByteString byteString) {
        com.google.protobuf.IL1Iii.checkByteStringIsUtf8(byteString);
        this.space_ = byteString.toStringUtf8();
    }

    public static DatastoreTestTrace$StatusProto parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, i1l11l);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, i1l11l);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(InputStream inputStream) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(InputStream inputStream, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, i1l11l);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(AbstractC2082ILl abstractC2082ILl) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl);
    }

    public static DatastoreTestTrace$StatusProto parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        return (DatastoreTestTrace$StatusProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, abstractC2082ILl, i1l11l);
    }
}
