package com.smartdigimkt.o6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.smartdigimkt.i7.d;
import com.smartdigimkt.n8.b;
import com.smartdigimkt.w6.f;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class a {
    private static final String g = "code";
    private static final String h = "packageName";
    private static volatile String i = null;
    public static final String j = "Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9PUEVORUQ=";
    public static final String k = "Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9DTE9TRUQ=";
    public static final String l = "Y29tLnhpYW9taS5tYXJrZXQuRElSRUNUX01BSUxfU1RBVFVT";
    public static final String m = "Y29udGVudDovL2NvbS54aWFvbWkubWFya2V0LnByb3ZpZGVyLkRpcmVjdE1haWxQcm92aWRlcg==";
    private static volatile a n;
    BroadcastReceiver b;
    private volatile Boolean d;
    private f e;
    private Context f;
    private CopyOnWriteArrayList<f> a = new CopyOnWriteArrayList<>();
    private final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.smartdigimkt.o6.a$a, reason: collision with other inner class name */
    public class C0829a extends BroadcastReceiver {
        public C0829a() {
        }

        private f a(String str) {
            if (a.this.e != null && TextUtils.equals(a.this.e.X(), str)) {
                return a.this.e;
            }
            if (a.this.a == null || a.this.a.size() <= 0) {
                return null;
            }
            for (f fVar : a.this.a) {
                if (fVar != null && TextUtils.equals(fVar.X(), str)) {
                    return fVar;
                }
            }
            return null;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            f fVarA;
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && !action.equals(b.a("Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9PUEVORUQ=")) && !action.equals(b.a("Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9DTE9TRUQ=")) && action.equals(b.a("Y29tLnhpYW9taS5tYXJrZXQuRElSRUNUX01BSUxfU1RBVFVT")) && (extras = intent.getExtras()) != null) {
                int i = extras.getInt("code", -1);
                String string = extras.getString("packageName", "");
                if (i != -1 && !TextUtils.isEmpty(string) && (fVarA = a(string)) != null) {
                    if (i == 4) {
                        a.this.b(fVarA);
                    }
                    d.a(fVarA.d0(), fVarA.L(), "", i, "", 0L, 0L, fVarA);
                }
            }
        }
    }

    public static a b() {
        if (n == null) {
            synchronized (a.class) {
                try {
                    if (n == null) {
                        n = new a();
                    }
                } finally {
                }
            }
        }
        return n;
    }

    private void f() {
        if (this.d == null || !this.d.booleanValue() || this.f == null) {
            return;
        }
        try {
            this.b = new C0829a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(b.a("Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9PUEVORUQ="));
            intentFilter.addAction(b.a("Y29tLnhpYW9taS5tYXJrZXQuRE1fUEFHRV9DTE9TRUQ="));
            intentFilter.addAction(b.a("Y29tLnhpYW9taS5tYXJrZXQuRElSRUNUX01BSUxfU1RBVFVT"));
            this.f.registerReceiver(this.b, intentFilter);
        } catch (Throwable unused) {
        }
    }

    public void a(f fVar) {
        if (this.d == null || fVar == null || !this.d.booleanValue()) {
            return;
        }
        this.e = fVar;
        this.a.add(fVar);
    }

    public f c() {
        return this.e;
    }

    public int d() {
        if (this.d != null) {
            return this.d.booleanValue() ? 1 : 0;
        }
        return -1;
    }

    public String e() {
        try {
            return i == null ? "" : String.format("[%s]", i);
        } catch (Throwable unused) {
            return "";
        }
    }

    private a() {
    }

    public void a(Context context) {
        BroadcastReceiver broadcastReceiver = this.b;
        if (broadcastReceiver == null || context == null) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
            this.e = null;
            this.a.clear();
            this.a = null;
            this.b = null;
            this.f = null;
        } catch (Throwable unused) {
            this.e = null;
            this.a.clear();
            this.a = null;
            this.b = null;
            this.f = null;
        }
    }

    public void b(f fVar) {
        if (this.d == null || fVar == null || !this.d.booleanValue()) {
            return;
        }
        this.e = null;
        try {
            this.a.remove(fVar);
        } catch (Exception unused) {
        }
    }

    public void b(Context context) {
        this.f = context;
        if (this.c.compareAndSet(false, true)) {
            try {
                this.d = a();
                f();
            } catch (Throwable unused) {
            }
        }
    }

    private Boolean a() {
        Cursor cursorQuery;
        Context contextK = com.smartdigimkt.m6.b.p().k();
        Boolean boolValueOf = null;
        if (contextK != null && contextK.getContentResolver() != null) {
            try {
                cursorQuery = contextK.getContentResolver().query(Uri.parse(b.a("Y29udGVudDovL2NvbS54aWFvbWkubWFya2V0LnByb3ZpZGVyLkRpcmVjdE1haWxQcm92aWRlcg==")), null, null, null, null);
            } catch (Throwable unused) {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("support"));
                        if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase(AbstractJsonLexerKt.NULL) && (string.equalsIgnoreCase(TJAdUnitConstants.String.FALSE) || string.equalsIgnoreCase("true"))) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        i = cursorQuery.getString(cursorQuery.getColumnIndex("detailStyle"));
                    } catch (Exception unused3) {
                    }
                }
                try {
                    cursorQuery.close();
                } catch (Throwable unused4) {
                }
            }
        }
        return boolValueOf;
    }
}
