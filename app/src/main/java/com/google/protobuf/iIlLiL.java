package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface iIlLiL extends GeneratedMessageLite.lLi1LL {
    boolean getAllowAlias();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL, com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    boolean getDeprecated();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ Object getExtension(LLL lll2);

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ Object getExtension(LLL lll2, int i);

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ int getExtensionCount(LLL lll2);

    DescriptorProtos$UninterpretedOption getUninterpretedOption(int i);

    int getUninterpretedOptionCount();

    List<DescriptorProtos$UninterpretedOption> getUninterpretedOptionList();

    boolean hasAllowAlias();

    boolean hasDeprecated();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ boolean hasExtension(LLL lll2);

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL, com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
