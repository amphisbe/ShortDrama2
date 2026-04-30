package com.bytedance.sdk.openadsdk.core.Rct.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends ax implements Comparable<gb> {
    public long gb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Rct.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0265gb {
        private ax.EnumC0264ax ax = ax.EnumC0264ax.TRACKING_URL;
        private final String gb;
        private final long pFY;

        public gb gb() {
            return new gb(this.pFY, this.gb, this.ax, Boolean.FALSE);
        }

        public C0265gb(String str, long j) {
            this.gb = str;
            this.pFY = j;
        }
    }

    public long gb() {
        return this.gb;
    }

    public static int gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Integer.parseInt(strArrSplit[0]) * 3600000) + (Integer.parseInt(strArrSplit[1]) * 60000) + (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public JSONObject pFY() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", ax());
        jSONObject.put("trackingMilliseconds", this.gb);
        return jSONObject;
    }

    public gb(long j, String str, ax.EnumC0264ax enumC0264ax, Boolean bool) {
        super(str, enumC0264ax, bool);
        this.gb = j;
    }

    public String toString() {
        return super.toString();
    }

    public boolean gb(long j) {
        return this.gb <= j && !jK();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(gb gbVar) {
        if (gbVar == null) {
            return 1;
        }
        long j = this.gb;
        long j2 = gbVar.gb;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }
}
