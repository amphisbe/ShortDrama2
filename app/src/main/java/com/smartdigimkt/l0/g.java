package com.smartdigimkt.l0;

import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.l;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class g extends j<String> {
    private static final String m = "g";
    private String l;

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

    @Override // com.smartdigimkt.h0.j
    public l<String> a(com.smartdigimkt.n0.c cVar) {
        try {
            return l.a(new String(cVar.b, com.smartdigimkt.o0.d.a(cVar.d)), cVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        }
    }

    public g(int i, String str, String str2, com.smartdigimkt.h0.e<String> eVar) {
        super(i, str, eVar);
        this.l = str2;
    }
}
