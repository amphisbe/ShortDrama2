package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.protobuf.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface iil1 extends iIlL1 {

    /* JADX INFO: renamed from: com.google.protobuf.iil1丨$IL1Iii */
    public interface IL1Iii extends iIlL1, Cloneable {
        iil1 build();

        iil1 buildPartial();

        IL1Iii clear();

        /* JADX INFO: renamed from: clone */
        IL1Iii mo6973clone();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ iil1 getDefaultInstanceForType();

        @Override // com.google.protobuf.iIlL1
        /* synthetic */ boolean isInitialized();

        boolean mergeDelimitedFrom(InputStream inputStream) throws IOException;

        boolean mergeDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws IOException;

        IL1Iii mergeFrom(ByteString byteString) throws InvalidProtocolBufferException;

        IL1Iii mergeFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException;

        IL1Iii mergeFrom(AbstractC2082ILl abstractC2082ILl) throws IOException;

        IL1Iii mergeFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException;

        IL1Iii mergeFrom(iil1 iil1Var);

        IL1Iii mergeFrom(InputStream inputStream) throws IOException;

        IL1Iii mergeFrom(InputStream inputStream, I1L11L i1l11l) throws IOException;

        IL1Iii mergeFrom(byte[] bArr) throws InvalidProtocolBufferException;

        IL1Iii mergeFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

        IL1Iii mergeFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException;

        IL1Iii mergeFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException;
    }

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    Li1l getParserForType();

    int getSerializedSize();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();

    IL1Iii newBuilderForType();

    IL1Iii toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream outputStream) throws IOException;

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;

    void writeTo(OutputStream outputStream) throws IOException;
}
