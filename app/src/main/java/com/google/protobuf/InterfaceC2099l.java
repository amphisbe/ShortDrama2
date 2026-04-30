package com.google.protobuf;

import com.google.protobuf.DescriptorProtos$FieldOptions;
import com.google.protobuf.GeneratedMessageLite;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface InterfaceC2099l extends GeneratedMessageLite.lLi1LL {
    DescriptorProtos$FieldOptions.CType getCtype();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL, com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    boolean getDeprecated();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ Object getExtension(LLL lll2);

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ Object getExtension(LLL lll2, int i);

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ int getExtensionCount(LLL lll2);

    DescriptorProtos$FieldOptions.JSType getJstype();

    boolean getLazy();

    boolean getPacked();

    DescriptorProtos$UninterpretedOption getUninterpretedOption(int i);

    int getUninterpretedOptionCount();

    List<DescriptorProtos$UninterpretedOption> getUninterpretedOptionList();

    boolean getWeak();

    boolean hasCtype();

    boolean hasDeprecated();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL
    /* synthetic */ boolean hasExtension(LLL lll2);

    boolean hasJstype();

    boolean hasLazy();

    boolean hasPacked();

    boolean hasWeak();

    @Override // com.google.protobuf.GeneratedMessageLite.lLi1LL, com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
