package com.google.protobuf;

import com.google.protobuf.IL1Iii;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil implements Li1l {
    private static final I1L11L EMPTY_REGISTRY = I1L11L.getEmptyRegistry();

    @Override // com.google.protobuf.Li1l
    public abstract /* synthetic */ Object parsePartialFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException;

    private iil1 checkMessageInitialized(iil1 iil1Var) throws InvalidProtocolBufferException {
        if (iil1Var == null || iil1Var.isInitialized()) {
            return iil1Var;
        }
        throw newUninitializedMessageException(iil1Var).asInvalidProtocolBufferException().setUnfinishedMessage(iil1Var);
    }

    private UninitializedMessageException newUninitializedMessageException(iil1 iil1Var) {
        return iil1Var instanceof IL1Iii ? ((IL1Iii) iil1Var).newUninitializedMessageException() : new UninitializedMessageException(iil1Var);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialDelimitedFrom(inputStream, i1l11l));
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return parsePartialFrom((InputStream) new IL1Iii.AbstractC0476IL1Iii.C0477IL1Iii(inputStream, AbstractC2082ILl.readRawVarint32(i, inputStream)), i1l11l);
        } catch (IOException e) {
            throw new InvalidProtocolBufferException(e);
        }
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialDelimitedFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException {
        return (iil1) parsePartialFrom(abstractC2082ILl, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        AbstractC2082ILl abstractC2082ILlNewCodedInput = byteString.newCodedInput();
        iil1 iil1Var = (iil1) parsePartialFrom(abstractC2082ILlNewCodedInput, i1l11l);
        try {
            abstractC2082ILlNewCodedInput.checkLastTagWas(0);
            return iil1Var;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(iil1Var);
        }
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return checkMessageInitialized((iil1) parsePartialFrom(abstractC2082ILl, i1l11l));
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException {
        return parseFrom(abstractC2082ILl, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(byteString, i1l11l));
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parsePartialFrom(byteString, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return parseFrom(byteString, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
        AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(bArr, i, i2);
        iil1 iil1Var = (iil1) parsePartialFrom(abstractC2082ILlNewInstance, i1l11l);
        try {
            abstractC2082ILlNewInstance.checkLastTagWas(0);
            return iil1Var;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(iil1Var);
        }
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException {
        AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(byteBuffer);
        iil1 iil1Var = (iil1) parsePartialFrom(abstractC2082ILlNewInstance, i1l11l);
        try {
            abstractC2082ILlNewInstance.checkLastTagWas(0);
            return checkMessageInitialized(iil1Var);
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(iil1Var);
        }
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, i1l11l);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return parseFrom(byteBuffer, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parsePartialFrom(bArr, 0, bArr.length, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(bArr, i, i2, i1l11l));
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        AbstractC2082ILl abstractC2082ILlNewInstance = AbstractC2082ILl.newInstance(inputStream);
        iil1 iil1Var = (iil1) parsePartialFrom(abstractC2082ILlNewInstance, i1l11l);
        try {
            abstractC2082ILlNewInstance.checkLastTagWas(0);
            return iil1Var;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(iil1Var);
        }
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        return parseFrom(bArr, i, i2, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return parseFrom(bArr, 0, bArr.length, i1l11l);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return parseFrom(bArr, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException {
        return checkMessageInitialized(parsePartialFrom(inputStream, i1l11l));
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parsePartialFrom(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.Li1l
    public iil1 parseFrom(InputStream inputStream) throws InvalidProtocolBufferException {
        return parseFrom(inputStream, EMPTY_REGISTRY);
    }
}
