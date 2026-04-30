package com.smartdigimkt.q3;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.smartdigimkt.n8.r;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private static final String a = "a";
    private static final String b = r.a("dggRsoxvIodjv");
    private static final String c = r.a("ghhsOlqn");
    private static final String d = r.a("snjQdph");
    private static final String e = r.a("frqwhqw=22frp1klkrqru1lg1urxwhu1urxwhufrqwhqwsurylghu2ghhsolqnVwduwBurxwhDxwkrulw|@frp1klkrqru1ppv1dgv1uhprwh");

    public static Intent a(Context context, Intent intent) {
        try {
            Method method = intent.getClass().getMethod(a(), Integer.class);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(intent, Integer.valueOf(b()));
            intent.addFlags(268435456);
            return intent;
        } catch (Throwable unused) {
            return a(intent, "chooser");
        }
    }

    private static int b() {
        return 131072;
    }

    private static String a() {
        return b;
    }

    public static Intent a(Intent intent, String str) {
        try {
            intent.setFlags(805339136);
            return Intent.createChooser(intent, str);
        } catch (Exception unused) {
            return intent;
        }
    }

    public static boolean a(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(c, str);
            jSONObject.put(d, str2);
            return a(context, jSONObject.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(Context context, String str) {
        Cursor cursorQuery;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                return false;
            }
            try {
                cursorQuery = contentResolver.query(Uri.parse(e), null, str, null, null, null);
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
            if (cursorQuery == null) {
                if (cursorQuery == null) {
                    return false;
                }
                cursorQuery.close();
                return false;
            }
            try {
                Bundle extras = cursorQuery.getExtras();
                if (extras == null) {
                    cursorQuery.close();
                    return false;
                }
                if (extras.getInt("code") == 0) {
                    cursorQuery.close();
                    return true;
                }
                extras.getString("msg");
                cursorQuery.close();
                return false;
            } finally {
            }
            th.getMessage();
            return false;
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }
}
