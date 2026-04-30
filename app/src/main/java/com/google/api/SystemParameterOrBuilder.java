package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface SystemParameterOrBuilder extends iIlL1 {
    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    String getHttpHeader();

    ByteString getHttpHeaderBytes();

    String getName();

    ByteString getNameBytes();

    String getUrlQueryParameter();

    ByteString getUrlQueryParameterBytes();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
