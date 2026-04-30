package com.google.protobuf;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.iI丨1LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface iI1LI extends IL1iLI {
    void add(ByteString byteString);

    void add(byte[] bArr);

    boolean addAllByteArray(Collection<byte[]> collection);

    boolean addAllByteString(Collection<? extends ByteString> collection);

    List<byte[]> asByteArrayList();

    @Override // com.google.protobuf.IL1iLI
    /* synthetic */ List asByteStringList();

    byte[] getByteArray(int i);

    ByteString getByteString(int i);

    Object getRaw(int i);

    List<?> getUnderlyingElements();

    iI1LI getUnmodifiableView();

    void mergeFrom(iI1LI ii1li);

    void set(int i, ByteString byteString);

    void set(int i, byte[] bArr);
}
