package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.iIlL1;
import com.google.protobuf.iil1;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface ConfigChangeOrBuilder extends iIlL1 {
    Advice getAdvices(int i);

    int getAdvicesCount();

    List<Advice> getAdvicesList();

    ChangeType getChangeType();

    int getChangeTypeValue();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    String getElement();

    ByteString getElementBytes();

    String getNewValue();

    ByteString getNewValueBytes();

    String getOldValue();

    ByteString getOldValueBytes();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
