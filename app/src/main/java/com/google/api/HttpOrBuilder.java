package com.google.api;

import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface HttpOrBuilder extends iIlL1 {
    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    boolean getFullyDecodeReservedExpansion();

    HttpRule getRules(int i);

    int getRulesCount();

    List<HttpRule> getRulesList();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
