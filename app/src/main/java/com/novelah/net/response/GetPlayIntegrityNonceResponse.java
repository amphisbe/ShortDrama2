package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class GetPlayIntegrityNonceResponse implements Serializable {
    public String nonce;

    public static GetPlayIntegrityNonceResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetPlayIntegrityNonceResponse) new I1I().m6853Ll1(str, GetPlayIntegrityNonceResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
