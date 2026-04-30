package com.smartdigimkt.g8;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class d {
    private final Context a;
    private final String b;
    private final int c;
    private final int d;

    public static class b {
        private Context a;
        private String b;
        private int c;
        private int d;

        public b a(Context context) {
            this.a = context;
            return this;
        }

        public b b(int i) {
            this.d = i;
            return this;
        }

        private void b() {
            if (TextUtils.isEmpty(this.b) || !this.b.equalsIgnoreCase("exc_log")) {
                return;
            }
            this.c = 0;
        }

        public b a(String str) {
            this.b = str;
            return this;
        }

        public b a(int i) {
            this.c = i;
            return this;
        }

        public d a() {
            b();
            return new d(this.a, this.b, this.c, this.d);
        }
    }

    private d(Context context, String str, int i, int i2) {
        this.a = context;
        this.b = str;
        this.c = i;
        this.d = i2;
    }

    public Context a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }
}
