package com.novelah.net.request;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FbFailRequest {
    private String reason;
    private String verificationID;
    private String Method = "saveFirebaseCheckException";
    private String Infversion = "2.0";

    public String toString() {
        return "reason{Infversion='" + this.Infversion + "', verificationID='" + this.verificationID + "', reason='" + this.reason + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public FbFailRequest(String str, String str2) {
        this.verificationID = str;
        this.reason = str2;
    }
}
