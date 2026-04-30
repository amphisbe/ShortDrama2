package com.google.api;

import com.google.protobuf.DescriptorProtos$MethodOptions;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class AnnotationsProto {
    public static final int HTTP_FIELD_NUMBER = 72295728;
    public static final GeneratedMessageLite.IiL http = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos$MethodOptions.getDefaultInstance(), HttpRule.getDefaultInstance(), HttpRule.getDefaultInstance(), null, HTTP_FIELD_NUMBER, WireFormat.FieldType.MESSAGE, HttpRule.class);

    public static void registerAllExtensions(I1L11L i1l11l) {
        i1l11l.add(http);
    }

    private AnnotationsProto() {
    }
}
