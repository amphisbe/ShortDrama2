package com.smartdigimkt.l0;

import com.smartdigimkt.h0.l;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d extends e<JSONObject> {
    private static final String n = "d";

    public d(int i, String str, String str2, com.smartdigimkt.h0.e<JSONObject> eVar) {
        super(i, str, str2, eVar);
    }

    public d(int i, String str, String str2, com.smartdigimkt.h0.e<JSONObject> eVar, boolean z) {
        super(i, str, str2, eVar, z);
    }

    @Override // com.smartdigimkt.h0.j
    public l<JSONObject> a(com.smartdigimkt.n0.c cVar) {
        try {
            return cVar.a == 204 ? l.a(new JSONObject(), cVar) : l.a(new JSONObject(new String(cVar.b, com.smartdigimkt.o0.d.a(cVar.d))), cVar);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        } catch (JSONException e2) {
            e2.getMessage();
            return l.a(new com.smartdigimkt.i0.a(8, cVar));
        }
    }
}
