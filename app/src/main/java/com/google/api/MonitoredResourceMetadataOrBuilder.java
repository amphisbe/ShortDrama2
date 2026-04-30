package com.google.api;

import com.google.protobuf.Struct;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface MonitoredResourceMetadataOrBuilder extends iIlL1 {
    boolean containsUserLabels(String str);

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    Struct getSystemLabels();

    @Deprecated
    Map<String, String> getUserLabels();

    int getUserLabelsCount();

    Map<String, String> getUserLabelsMap();

    String getUserLabelsOrDefault(String str, String str2);

    String getUserLabelsOrThrow(String str);

    boolean hasSystemLabels();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
