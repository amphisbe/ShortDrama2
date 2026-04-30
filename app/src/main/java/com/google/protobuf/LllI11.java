package com.google.protobuf;

import com.google.protobuf.IiL;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.Lll丨I11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface LllI11 {
    boolean equals(Object obj, Object obj2);

    int getSerializedSize(Object obj);

    int hashCode(Object obj);

    boolean isInitialized(Object obj);

    void makeImmutable(Object obj);

    void mergeFrom(Object obj, lI11lLL li11lll, I1L11L i1l11l) throws IOException;

    void mergeFrom(Object obj, Object obj2);

    void mergeFrom(Object obj, byte[] bArr, int i, int i2, IiL.ILil iLil) throws IOException;

    Object newInstance();

    void writeTo(Object obj, Writer writer) throws IOException;
}
