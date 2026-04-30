package com.google.protobuf;

import com.google.protobuf.Field;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.LI丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface LIl extends iIlL1 {
    Field.Cardinality getCardinality();

    int getCardinalityValue();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    String getDefaultValue();

    ByteString getDefaultValueBytes();

    String getJsonName();

    ByteString getJsonNameBytes();

    Field.Kind getKind();

    int getKindValue();

    String getName();

    ByteString getNameBytes();

    int getNumber();

    int getOneofIndex();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    boolean getPacked();

    String getTypeUrl();

    ByteString getTypeUrlBytes();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
