package com.google.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface IIiI extends iIlL1 {
    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    String getEdition();

    ByteString getEditionBytes();

    EnumValue getEnumvalue(int i);

    int getEnumvalueCount();

    List<EnumValue> getEnumvalueList();

    String getName();

    ByteString getNameBytes();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    SourceContext getSourceContext();

    Syntax getSyntax();

    int getSyntaxValue();

    boolean hasSourceContext();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
