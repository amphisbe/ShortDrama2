package com.smartdigimkt.c3;

import android.text.TextUtils;
import com.smartdigimkt.v0.s;
import com.smartdigimkt.v0.z;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class j {
    private static final String b = "HTMLResourceManager";
    public static final int c = 259200000;
    private String a;

    public class a extends com.smartdigimkt.s0.a {
        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        public a() {
        }

        @Override // com.smartdigimkt.s0.a
        public void f() {
            com.smartdigimkt.v0.p.a(j.this.a);
        }
    }

    public /* synthetic */ j(a aVar) {
        this();
    }

    public static j b() {
        return b.a;
    }

    public void c() {
        this.a = com.smartdigimkt.e0.d.b(com.smartdigimkt.e0.a.ANYTHINK_700_HTML);
    }

    public static class b {
        public static j a = new j(null);

        private b() {
        }
    }

    private j() {
        c();
    }

    public void a() {
        try {
            if (TextUtils.isEmpty(this.a)) {
                return;
            }
            h.a().a(new a());
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }

    public String b(String str) {
        try {
            String str2 = this.a + "/" + s.a(z.b(str)) + ".html";
            if (!new File(str2).exists()) {
                return null;
            }
            return "file:////" + str2;
        } catch (Throwable th) {
            if (!com.smartdigimkt.b.b.a) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return this.a + "/" + s.a(z.b(str)) + ".html";
    }

    public boolean a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("/");
            sb.append(s.a(z.b(str)));
            sb.append(".html");
            return new File(sb.toString()).exists();
        } catch (Exception e) {
            if (!com.smartdigimkt.b.b.a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    public String a(String str) {
        try {
            File file = new File(this.a + "/" + s.a(z.b(str)) + ".html");
            if (file.length() > 0) {
                return com.smartdigimkt.v0.p.e(file);
            }
            return null;
        } catch (Throwable th) {
            if (!com.smartdigimkt.b.b.a) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
