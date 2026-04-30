package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface Li1l {
    Object parseDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException;

    Object parseDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(ByteString byteString) throws InvalidProtocolBufferException;

    Object parseFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException;

    Object parseFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(InputStream inputStream) throws InvalidProtocolBufferException;

    Object parseFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException;

    Object parseFrom(ByteBuffer byteBuffer, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(byte[] bArr) throws InvalidProtocolBufferException;

    Object parseFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

    Object parseFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parseFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialDelimitedFrom(InputStream inputStream) throws InvalidProtocolBufferException;

    Object parsePartialDelimitedFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialFrom(ByteString byteString) throws InvalidProtocolBufferException;

    Object parsePartialFrom(ByteString byteString, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialFrom(AbstractC2082ILl abstractC2082ILl) throws InvalidProtocolBufferException;

    Object parsePartialFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialFrom(InputStream inputStream) throws InvalidProtocolBufferException;

    Object parsePartialFrom(InputStream inputStream, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialFrom(byte[] bArr) throws InvalidProtocolBufferException;

    Object parsePartialFrom(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException;

    Object parsePartialFrom(byte[] bArr, int i, int i2, I1L11L i1l11l) throws InvalidProtocolBufferException;

    Object parsePartialFrom(byte[] bArr, I1L11L i1l11l) throws InvalidProtocolBufferException;
}
