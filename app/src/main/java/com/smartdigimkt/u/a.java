package com.smartdigimkt.u;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class a {
    public static final String k = "a";
    private static volatile a l;
    private Context a;
    private String b;
    private String c;
    private JSONObject e;
    private boolean g;
    private WeakReference<Context> h;
    private WeakReference<Activity> i;
    private String j;
    private int d = 0;
    private boolean f = false;

    public void a(String str) {
        this.j = str;
    }

    public void b(Context context) {
        this.a = context;
    }

    public String c() {
        return this.j;
    }

    public static a f() {
        if (l == null) {
            synchronized (a.class) {
                try {
                    if (l == null) {
                        l = new a();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public String a() {
        return !TextUtils.isEmpty(this.b) ? this.b : "";
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public Context d() {
        return this.a;
    }

    public Context e() {
        WeakReference<Context> weakReference = this.h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String g() {
        try {
            Context context = this.a;
            if (context != null) {
                return context.getPackageName();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject h() {
        return this.e;
    }

    public int i() {
        return this.d;
    }

    public void j() {
        if (this.f) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            this.e = jSONObject;
            jSONObject.put("webgl", 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private a() {
    }

    public String b() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        return "";
    }

    public void a(Context context) {
        this.h = new WeakReference<>(context);
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(JSONObject jSONObject) {
        this.e = jSONObject;
    }
}
