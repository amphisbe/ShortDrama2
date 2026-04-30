package com.google.api;

import com.google.protobuf.DescriptorProtos$MethodOptions;
import com.google.protobuf.DescriptorProtos$ServiceOptions;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.I1L11L;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ClientProto {
    public static final int DEFAULT_HOST_FIELD_NUMBER = 1049;
    public static final int METHOD_SIGNATURE_FIELD_NUMBER = 1051;
    public static final int OAUTH_SCOPES_FIELD_NUMBER = 1050;
    public static final GeneratedMessageLite.IiL defaultHost;
    public static final GeneratedMessageLite.IiL methodSignature;
    public static final GeneratedMessageLite.IiL oauthScopes;

    public static void registerAllExtensions(I1L11L i1l11l) {
        i1l11l.add(methodSignature);
        i1l11l.add(defaultHost);
        i1l11l.add(oauthScopes);
    }

    static {
        DescriptorProtos$MethodOptions defaultInstance = DescriptorProtos$MethodOptions.getDefaultInstance();
        WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
        methodSignature = GeneratedMessageLite.newRepeatedGeneratedExtension(defaultInstance, null, null, METHOD_SIGNATURE_FIELD_NUMBER, fieldType, false, String.class);
        defaultHost = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos$ServiceOptions.getDefaultInstance(), "", null, null, DEFAULT_HOST_FIELD_NUMBER, fieldType, String.class);
        oauthScopes = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos$ServiceOptions.getDefaultInstance(), "", null, null, OAUTH_SCOPES_FIELD_NUMBER, fieldType, String.class);
    }

    private ClientProto() {
    }
}
