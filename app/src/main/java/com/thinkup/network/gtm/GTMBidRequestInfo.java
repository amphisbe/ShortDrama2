package com.thinkup.network.gtm;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.thinkup.core.api.TUBidRequestInfo;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GTMBidRequestInfo extends TUBidRequestInfo {
    JSONObject m = new JSONObject();
    String o;

    public void fillBannerData(Map<String, Object> map) {
        try {
            String string = map.get("size").toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split("x");
            if (strArrSplit.length == 2) {
                this.m.put("ad_width", Integer.parseInt(strArrSplit[0]));
                this.m.put("ad_height", Integer.parseInt(strArrSplit[1]));
            }
        } catch (Throwable unused) {
        }
    }

    public void fillNativeExpressData(Map<String, Object> map, Map<String, Object> map2) {
        int i;
        try {
            if (TextUtils.equals(map.containsKey("unit_type") ? map.get("unit_type").toString() : "", "1")) {
                int i2 = 0;
                try {
                    i = Integer.parseInt(map2.get("key_width").toString());
                } catch (Throwable th) {
                    th = th;
                    i = 0;
                }
                try {
                    i2 = Integer.parseInt(map2.get("key_height").toString());
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                }
                if (i <= 0 || i2 <= 0) {
                    return;
                }
                this.m.put("ad_width", i);
                this.m.put("ad_height", i2);
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.o);
    }

    @Override // com.thinkup.core.api.TUBidRequestInfo
    public JSONObject toRequestJSONObject() {
        return this.m;
    }

    public GTMBidRequestInfo(Context context, Map<String, Object> map, String str) {
        try {
            String string = map.get("appid").toString();
            String string2 = map.get("unitid").toString();
            this.o = BidManager.getBuyerUid(context);
            this.m.put("app_id", string);
            this.m.put("unit_id", string2);
            this.m.put("buyeruid", this.o);
            this.m.put("display_manager_ver", str);
        } catch (Throwable unused) {
        }
    }
}
