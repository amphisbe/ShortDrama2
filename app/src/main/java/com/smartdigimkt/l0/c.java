package com.smartdigimkt.l0;

import com.smartdigimkt.h0.l;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class c extends e<JSONArray> {
    private static final String n = "c";

    @Override // com.smartdigimkt.h0.j
    public l<JSONArray> a(com.smartdigimkt.n0.c cVar) {
        try {
            return l.a(new JSONArray(new String(cVar.b, com.smartdigimkt.o0.d.a(cVar.d))), cVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        } catch (JSONException e2) {
            e2.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        }
    }

    public c(int i, String str, String str2, com.smartdigimkt.h0.e<JSONArray> eVar) {
        super(i, str, str2, eVar);
    }
}
