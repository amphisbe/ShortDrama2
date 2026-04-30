package com.smartdigimkt.l0;

import com.smartdigimkt.h0.j;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class e<T> extends j<T> {
    private static final String m = "e";
    private final String l;

    public e(int i, String str, String str2, com.smartdigimkt.h0.e<T> eVar) {
        super(i, str, eVar);
        this.l = str2;
    }

    @Override // com.smartdigimkt.h0.j
    public byte[] g() {
        try {
            String str = this.l;
            if (str == null) {
                return null;
            }
            return str.getBytes(com.smartdigimkt.b0.a.R1);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public e(int i, String str, String str2, com.smartdigimkt.h0.e<T> eVar, boolean z) {
        super(i, str, eVar, z);
        this.l = str2;
    }
}
