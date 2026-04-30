package com.smartdigimkt.c6;

import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.sdk.api.AdError;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    private static final String k = "c";
    public static final int l = 5;
    private com.smartdigimkt.v6.a a;
    private final com.smartdigimkt.c6.a b;
    private final b c;
    private com.smartdigimkt.e6.b d;
    private com.smartdigimkt.e6.b e;
    private int f;
    private List<String> g;
    private JSONArray h;
    private boolean i;
    private final com.smartdigimkt.w7.c j;

    public class a implements com.smartdigimkt.w7.c {
        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            if (obj == null || !(obj instanceof String)) {
                c.this.b("onLoadFinish but empty result");
            } else {
                c.this.c(obj.toString());
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public a() {
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            c.this.b(str + "," + adError.toString());
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            c.this.b("onLoadCanceled");
        }
    }

    public interface b {
        void a(int i, String str);

        void a(com.smartdigimkt.e6.a[] aVarArr, JSONArray jSONArray);
    }

    public c(com.smartdigimkt.v6.a aVar, b bVar) {
        this(aVar, false, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (!e.b(str)) {
            this.c.a(-3, "VAST schema validation error.");
            return;
        }
        try {
            this.h.put(str);
        } catch (Throwable unused) {
        }
        this.f++;
        try {
            com.smartdigimkt.e6.b bVar = new com.smartdigimkt.e6.b(str);
            if (this.d == null) {
                this.d = bVar;
            } else {
                this.e.a(bVar);
            }
            this.e = bVar;
            String strH = bVar.h();
            if (TextUtils.isEmpty(strH)) {
                this.c.a(new com.smartdigimkt.e6.a[]{this.d, this.e}, this.h);
                return;
            }
            if (this.f >= 5) {
                this.c.a(-2, "Wrapper limit reached, as defined by the video player. Too many Wrapper responses have been received with no InLine response.");
                this.f = 0;
            } else {
                this.g.add(strH);
                if (this.i) {
                    return;
                }
                this.b.a(strH, this.j);
            }
        } catch (com.smartdigimkt.c6.b e) {
            Log.getStackTraceString(e);
            this.c.a(-3, "AdResponseParserVast creation failed: " + e.getMessage());
        }
    }

    public c(com.smartdigimkt.v6.a aVar, boolean z, b bVar) {
        this.j = new a();
        this.a = aVar;
        this.i = z;
        this.c = bVar;
        this.b = new com.smartdigimkt.c6.a(aVar);
        this.g = new ArrayList();
        this.h = new JSONArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        this.c.a(-1, "Invalid ad response: " + str);
    }

    public void a() {
        com.smartdigimkt.c6.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    public List<String> b() {
        return this.g;
    }

    public void a(String str) {
        c(str);
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONArray.length();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    c(jSONArray.getString(i));
                } catch (Throwable unused) {
                    this.c.a(-3, "VAST extractByLocalData error with error.");
                    return;
                }
            }
            return;
        }
        this.c.a(-3, "VAST extractByLocalData error with empty data.");
    }
}
