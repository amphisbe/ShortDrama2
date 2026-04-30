package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.firebase.messaging.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f27206IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.messaging.l丨Li1LL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final long f7572IL = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f27207I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f27208IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f27209ILil;

        public static String IL1Iii(String str, String str2, long j) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BidResponsed.KEY_TOKEN, str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j);
                return jSONObject.toString();
            } catch (JSONException e) {
                e.toString();
                return null;
            }
        }

        public IL1Iii(String str, String str2, long j) {
            this.f27208IL1Iii = str;
            this.f27209ILil = str2;
            this.f27207I1I = j;
        }

        public static IL1Iii I1I(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.startsWith("{")) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    return new IL1Iii(jSONObject.getString(BidResponsed.KEY_TOKEN), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
                } catch (JSONException e) {
                    e.toString();
                    return null;
                }
            }
            return new IL1Iii(str, null, 0L);
        }

        public boolean ILil(String str) {
            if (System.currentTimeMillis() <= this.f27207I1I + f7572IL && str.equals(this.f27209ILil)) {
                return false;
            }
            return true;
        }
    }

    public synchronized void I1I() {
        this.f27206IL1Iii.edit().clear().commit();
    }

    public synchronized boolean Ilil() {
        return this.f27206IL1Iii.getAll().isEmpty();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized IL1Iii m6823IL(String str, String str2) {
        return IL1Iii.I1I(this.f27206IL1Iii.getString(ILil(str, str2), null));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m6824lLi1LL(String str, String str2, String str3, String str4) {
        String strIL1Iii = IL1Iii.IL1Iii(str3, str4, System.currentTimeMillis());
        if (strIL1Iii == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f27206IL1Iii.edit();
        editorEdit.putString(ILil(str, str2), strIL1Iii);
        editorEdit.commit();
    }

    public final String ILil(String str, String str2) {
        return str + "|T|" + str2 + "|" + ProxyConfig.MATCH_ALL_SCHEMES;
    }

    public lLi1LL(Context context) {
        this.f27206IL1Iii = context.getSharedPreferences("com.google.android.gms.appid", 0);
        IL1Iii(context, "com.google.android.gms.appid-no-backup");
    }

    public final void IL1Iii(Context context, String str) {
        File file = new File(ContextCompat.getNoBackupFilesDir(context), str);
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !Ilil()) {
                    I1I();
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    e.getMessage();
                }
            }
        }
    }
}
