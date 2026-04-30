package io.adjoe.protection;

import android.content.Context;
import com.facebook.GraphRequest;
import iLiIi.C1;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LL1IL {
    public static JSONObject ILil(String str, HashMap map) {
        return m10740IL(str, map, null);
    }

    public static C3399lIII IL1Iii(Context context, llI lli2, C1 c1) {
        boolean z = context.getSharedPreferences("adjoe-protection", 0).getBoolean("tos-accepted", false);
        C3399lIII c3399lIIIIL1Iii = new C3399lIII().IL1Iii("user_uuid", lli2.Ilil()).IL1Iii("advertising_id_hashed", lli2.ILil()).IL1Iii("external_user_id", lli2.m10761IL()).IL1Iii("client_user_id", lli2.I1I());
        if (c1 != null) {
            c3399lIIIIL1Iii.IL1Iii("library_version", c1.I1I());
            c3399lIIIIL1Iii.IL1Iii("external_version", c1.ILil());
            c3399lIIIIL1Iii.IL1Iii("client_app_version", c1.IL1Iii());
        }
        if (z) {
            c3399lIIIIL1Iii.IL1Iii("advertising_id", lli2.IL1Iii());
        }
        return c3399lIIIIL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static JSONObject m10740IL(String str, HashMap map, Throwable th) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", str);
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : map.keySet()) {
            jSONObject2.put(str2, map.get(str2));
        }
        if (th != null) {
            jSONObject2.put("exception_message", th.getMessage());
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            try {
                th.printStackTrace(printWriter);
                printWriter.flush();
                string = stringWriter.toString();
            } catch (Exception unused) {
                string = "stacktrace error";
            } catch (Throwable th2) {
                printWriter.close();
                throw th2;
            }
            printWriter.close();
            jSONObject.put("stacktrace", string);
        }
        jSONObject.put(GraphRequest.FIELDS_PARAM, jSONObject2);
        return jSONObject;
    }

    public static JSONObject I1I(String str, HashMap map, Throwable th) {
        return m10740IL(str, map, th);
    }
}
