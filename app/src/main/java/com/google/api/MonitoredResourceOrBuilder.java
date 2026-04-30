package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface MonitoredResourceOrBuilder extends iIlL1 {
    boolean containsLabels(String str);

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    @Deprecated
    Map<String, String> getLabels();

    int getLabelsCount();

    Map<String, String> getLabelsMap();

    String getLabelsOrDefault(String str, String str2);

    String getLabelsOrThrow(String str);

    String getType();

    ByteString getTypeBytes();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
