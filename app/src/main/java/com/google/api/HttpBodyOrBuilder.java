package com.google.api;

import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface HttpBodyOrBuilder extends iIlL1 {
    String getContentType();

    ByteString getContentTypeBytes();

    ByteString getData();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    Any getExtensions(int i);

    int getExtensionsCount();

    List<Any> getExtensionsList();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
