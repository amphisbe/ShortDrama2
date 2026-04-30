package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface AuthenticationRuleOrBuilder extends iIlL1 {
    boolean getAllowWithoutCredential();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    OAuthRequirements getOauth();

    AuthRequirement getRequirements(int i);

    int getRequirementsCount();

    List<AuthRequirement> getRequirementsList();

    String getSelector();

    ByteString getSelectorBytes();

    boolean hasOauth();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
