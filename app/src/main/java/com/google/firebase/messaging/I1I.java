package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Bundle f27198IL1Iii;

    public static boolean I11li1(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    public static boolean iIi1(String str) {
        return str.startsWith("google.c.a.") || str.equals(TypedValues.TransitionType.S_FROM);
    }

    public static boolean iIlLiL(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(m6790lL("gcm.n.e")));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static String m6790lL(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static String m67911(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public final String I11L(String str) {
        if (!this.f27198IL1Iii.containsKey(str) && str.startsWith("gcm.n.")) {
            String strM6790lL = m6790lL(str);
            if (this.f27198IL1Iii.containsKey(strM6790lL)) {
                return strM6790lL;
            }
        }
        return str;
    }

    public String ILL() {
        return LlLI1("gcm.n.android_channel_id");
    }

    public int[] Ilil() {
        JSONArray jSONArrayI1I = I1I("gcm.n.light_settings");
        if (jSONArrayI1I == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayI1I.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = m6789IL(jSONArrayI1I.optString(0));
            iArr[1] = jSONArrayI1I.optInt(1);
            iArr[2] = jSONArrayI1I.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            jSONArrayI1I.toString();
            e.getMessage();
            return null;
        } catch (JSONException unused) {
            jSONArrayI1I.toString();
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m6793IiL(String str) {
        return LlLI1(str + "_loc_key");
    }

    public String Lil() {
        String strLlLI1 = LlLI1("gcm.n.sound2");
        return TextUtils.isEmpty(strLlLI1) ? LlLI1("gcm.n.sound") : strLlLI1;
    }

    public String LlLI1(String str) {
        return this.f27198IL1Iii.getString(I11L(str));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Integer m6794Ll1() {
        Integer numILil = ILil("gcm.n.notification_count");
        if (numILil != null && numILil.intValue() >= 0) {
            return numILil;
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Object[] m6796iILLL1(String str) {
        JSONArray jSONArrayI1I = I1I(str + "_loc_args");
        if (jSONArrayI1I == null) {
            return null;
        }
        int length = jSONArrayI1I.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayI1I.optString(i);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Integer m6797lIiI() {
        Integer numILil = ILil("gcm.n.notification_priority");
        if (numILil != null && numILil.intValue() >= -2 && numILil.intValue() <= 2) {
            return numILil;
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Integer m6798lIlii() {
        Integer numILil = ILil("gcm.n.visibility");
        if (numILil != null && numILil.intValue() >= -1 && numILil.intValue() <= 1) {
            return numILil;
        }
        return null;
    }

    public Bundle llliI() {
        Bundle bundle = new Bundle(this.f27198IL1Iii);
        for (String str : this.f27198IL1Iii.keySet()) {
            if (!iIi1(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public long[] m6799llL1ii() {
        JSONArray jSONArrayI1I = I1I("gcm.n.vibrate_timings");
        if (jSONArrayI1I == null) {
            return null;
        }
        try {
            if (jSONArrayI1I.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayI1I.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArrayI1I.optLong(i);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            jSONArrayI1I.toString();
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Uri m6800lLi1LL() {
        String strLlLI1 = LlLI1("gcm.n.link_android");
        if (TextUtils.isEmpty(strLlLI1)) {
            strLlLI1 = LlLI1("gcm.n.link");
        }
        if (TextUtils.isEmpty(strLlLI1)) {
            return null;
        }
        return Uri.parse(strLlLI1);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Bundle m6802l() {
        Bundle bundle = new Bundle(this.f27198IL1Iii);
        for (String str : this.f27198IL1Iii.keySet()) {
            if (I11li1(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public I1I(Bundle bundle) {
        if (bundle != null) {
            this.f27198IL1Iii = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m6789IL(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    public JSONArray I1I(String str) {
        String strLlLI1 = LlLI1(str);
        if (!TextUtils.isEmpty(strLlLI1)) {
            try {
                return new JSONArray(strLlLI1);
            } catch (JSONException unused) {
                m67911(str);
                return null;
            }
        }
        return null;
    }

    public boolean IL1Iii(String str) {
        String strLlLI1 = LlLI1(str);
        if (!"1".equals(strLlLI1) && !Boolean.parseBoolean(strLlLI1)) {
            return false;
        }
        return true;
    }

    public Integer ILil(String str) {
        String strLlLI1 = LlLI1(str);
        if (!TextUtils.isEmpty(strLlLI1)) {
            try {
                return Integer.valueOf(Integer.parseInt(strLlLI1));
            } catch (NumberFormatException unused) {
                m67911(str);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m6792ILl(Resources resources, String str, String str2) {
        String strLlLI1 = LlLI1(str2);
        if (!TextUtils.isEmpty(strLlLI1)) {
            return strLlLI1;
        }
        return m6795L11I(resources, str, str2);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m6795L11I(Resources resources, String str, String str2) {
        String strM6793IiL = m6793IiL(str2);
        if (TextUtils.isEmpty(strM6793IiL)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM6793IiL, "string", str);
        if (identifier == 0) {
            m67911(str2 + "_loc_key");
            return null;
        }
        Object[] objArrM6796iILLL1 = m6796iILLL1(str2);
        if (objArrM6796iILLL1 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM6796iILLL1);
        } catch (MissingFormatArgumentException unused) {
            m67911(str2);
            Arrays.toString(objArrM6796iILLL1);
            return null;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Long m6801il(String str) {
        String strLlLI1 = LlLI1(str);
        if (!TextUtils.isEmpty(strLlLI1)) {
            try {
                return Long.valueOf(Long.parseLong(strLlLI1));
            } catch (NumberFormatException unused) {
                m67911(str);
                return null;
            }
        }
        return null;
    }
}
