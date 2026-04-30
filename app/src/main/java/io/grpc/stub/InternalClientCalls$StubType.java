package io.grpc.stub;

import p122ilL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public enum InternalClientCalls$StubType {
    BLOCKING(IL1Iii.BLOCKING),
    ASYNC(IL1Iii.ASYNC),
    FUTURE(IL1Iii.FUTURE);

    private final IL1Iii internalType;

    InternalClientCalls$StubType(IL1Iii iL1Iii) {
        this.internalType = iL1Iii;
    }

    public static InternalClientCalls$StubType of(IL1Iii iL1Iii) {
        for (InternalClientCalls$StubType internalClientCalls$StubType : values()) {
            if (internalClientCalls$StubType.internalType == iL1Iii) {
                return internalClientCalls$StubType;
            }
        }
        throw new AssertionError("Unknown StubType: " + iL1Iii.name());
    }
}
