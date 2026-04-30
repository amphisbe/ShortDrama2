package com.google.api;

import com.google.protobuf.DescriptorProtos$FieldOptions;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class FieldBehaviorProto {
    public static final int FIELD_BEHAVIOR_FIELD_NUMBER = 1052;
    public static final GeneratedMessageLite.IiL fieldBehavior = GeneratedMessageLite.newRepeatedGeneratedExtension(DescriptorProtos$FieldOptions.getDefaultInstance(), null, FieldBehavior.internalGetValueMap(), FIELD_BEHAVIOR_FIELD_NUMBER, WireFormat.FieldType.ENUM, true, FieldBehavior.class);

    public static void registerAllExtensions(I1L11L i1l11l) {
        i1l11l.add(fieldBehavior);
    }

    private FieldBehaviorProto() {
    }
}
