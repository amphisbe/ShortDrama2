package com.google.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.丨丨l丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface InterfaceC2102l1L extends iIlL1 {
    boolean containsFields(String str);

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    @Deprecated
    Map<String, Value> getFields();

    int getFieldsCount();

    Map<String, Value> getFieldsMap();

    Value getFieldsOrDefault(String str, Value value);

    Value getFieldsOrThrow(String str);

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
