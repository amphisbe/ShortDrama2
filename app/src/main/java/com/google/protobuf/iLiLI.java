package com.google.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.iLiLI丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface iLiLI extends iIlL1 {
    @Override // com.google.protobuf.iIlL1
    /* synthetic */ iil1 getDefaultInstanceForType();

    String getName();

    ByteString getNameBytes();

    Option getOptions(int i);

    int getOptionsCount();

    List<Option> getOptionsList();

    boolean getRequestStreaming();

    String getRequestTypeUrl();

    ByteString getRequestTypeUrlBytes();

    boolean getResponseStreaming();

    String getResponseTypeUrl();

    ByteString getResponseTypeUrlBytes();

    Syntax getSyntax();

    int getSyntaxValue();

    @Override // com.google.protobuf.iIlL1
    /* synthetic */ boolean isInitialized();
}
