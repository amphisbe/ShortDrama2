package com.smartdigimkt.t3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.b8.f;
import com.smartdigimkt.n8.l;
import com.smartdigimkt.n8.p;
import com.smartdigimkt.sdk.api.AdError;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    private static final String j = com.smartdigimkt.n8.b.a("eyJkc3BfY2xpY2tfbWFjcm9fY29uZmlnIjp7IjQ5Ijp7Im1hcHBpbmdzIjpbeyJtYWNybyI6Il9fUkVfQ19ET1dOX1hfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiRkeCQifSx7Im1hY3JvIjoiX19SRV9DX0RPV05fWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJGR5JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWF9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV4JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV5JCJ9LHsibWFjcm8iOiJfX01fWF9BQ0NfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiR6bWEkIn0seyJtYWNybyI6Il9fTV9ZX0FDQ19fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHltYSQifSx7Im1hY3JvIjoiX19NX1pfQUNDX18iLCJhY3Rpb24iOiIzIiwidmFsdWUiOiIkem1hJCJ9XX19fQ==");
    private final String a;
    private volatile String b;
    private File c;
    private final Object d;
    private final String e;
    private final String f;
    private final String g;
    private Map<String, com.smartdigimkt.t3.b> h;
    boolean i;

    /* JADX INFO: renamed from: com.smartdigimkt.t3.a$a, reason: collision with other inner class name */
    public class RunnableC0885a implements Runnable {
        public RunnableC0885a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.b = aVar.c();
            a aVar2 = a.this;
            aVar2.a(aVar2.b);
        }
    }

    public class b implements com.smartdigimkt.w7.c {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            if (!TextUtils.isEmpty(string)) {
                String unused = a.this.a;
                a.this.b = string;
                a.this.c(string);
                p.b(this.b, "sdm_sdk", "tracker_mapping", this.a);
                a aVar = a.this;
                aVar.a(aVar.b);
            }
            a.this.i = false;
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public b(String str, Context context) {
            this.a = str;
            this.b = context;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            a aVar = a.this;
            aVar.i = false;
            String unused = aVar.a;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            a.this.i = false;
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;

        public c(String str) {
            this.X = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.this.d) {
                try {
                    if (!a.this.c.exists()) {
                        a.this.c.mkdirs();
                    }
                    File file = new File(a.this.c, "tracker_mapping.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    l.a(this.X.getBytes(), file);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static class d {
        private static final a a = new a(null);

        private d() {
        }
    }

    public /* synthetic */ a(RunnableC0885a runnableC0885a) {
        this();
    }

    public void b() {
    }

    private a() {
        this.a = getClass().getSimpleName();
        this.d = new Object();
        this.e = "tracker_mapping";
        this.f = "sdm_tracker_mapping/";
        this.g = "tracker_mapping.txt";
        this.i = false;
        try {
            this.c = new File(com.smartdigimkt.m6.b.p().k().getFilesDir().getAbsoluteFile().getAbsolutePath() + "/sdm_tracker_mapping/");
        } catch (Throwable unused) {
        }
        this.h = new HashMap();
        com.smartdigimkt.l7.b.a().g(new RunnableC0885a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.smartdigimkt.l7.b.a().g(new c(str));
    }

    public static a a() {
        return d.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        String strD;
        synchronized (this.d) {
            strD = j;
            try {
                File file = new File(this.c, "tracker_mapping.txt");
                if (file.exists() && file.canRead()) {
                    strD = l.d(file);
                }
            } catch (Throwable unused) {
            }
        }
        return strD;
    }

    public synchronized void a(Context context, String str) {
        if (this.i) {
            return;
        }
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strA = p.a(applicationContext, "sdm_sdk", "tracker_mapping", "");
        if (TextUtils.isEmpty(strA) || !TextUtils.equals(strA, str)) {
            this.i = true;
            try {
                new f(str).a(1, (com.smartdigimkt.w7.c) new b(str, applicationContext));
            } catch (Throwable unused) {
                this.i = false;
            }
        }
    }

    public com.smartdigimkt.t3.b b(String str) {
        Map<String, com.smartdigimkt.t3.b> map = this.h;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void a(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            Map<String, com.smartdigimkt.t3.b> map = this.h;
            if (map == null) {
                return;
            }
            map.clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("dsp_click_macro_config");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("mappings")) != null) {
                        com.smartdigimkt.t3.b bVar = new com.smartdigimkt.t3.b();
                        bVar.a(jSONArrayOptJSONArray);
                        this.h.put(next, bVar);
                    }
                }
            }
            Objects.toString(jSONObjectOptJSONObject);
        } catch (Throwable unused) {
        }
    }
}
