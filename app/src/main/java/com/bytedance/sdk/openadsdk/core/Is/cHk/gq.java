package com.bytedance.sdk.openadsdk.core.Is.cHk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.fw;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq {
    private final Context Czi;
    private boolean Db;
    private JSONObject Is;
    private com.bytedance.sdk.openadsdk.core.widget.jK LQ;
    private final bwT Ofk;
    private final JSONObject Rct;
    private JSONArray YM;
    private com.bytedance.adsdk.ugeno.pFY.ax ax;
    private com.bytedance.adsdk.ugeno.pFY.ax gq;
    private final String id;
    private com.bytedance.adsdk.ugeno.pFY.ax jK;
    private boolean kf;
    private boolean pn;
    private int gb = -1;
    private int pFY = -1;
    private final String cHk = "UGenSwiperEvent";

    public JSONObject gq() {
        return this.Is;
    }

    public gq(Context context, bwT bwt, String str, JSONObject jSONObject) {
        this.Czi = context;
        this.Ofk = bwt;
        this.id = str;
        this.Rct = jSONObject;
    }

    public void ax() {
        int i;
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.jK;
        if (!(axVar instanceof com.bytedance.adsdk.ugeno.ax) || (i = this.gb) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ax) axVar).gb(i + 1);
    }

    public void pFY() {
        int i;
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.jK;
        if (!(axVar instanceof com.bytedance.adsdk.ugeno.ax) || (i = this.gb) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ax) axVar).gb(i - 1);
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
        com.bytedance.adsdk.ugeno.pFY.ax<T> axVarGq = axVar.gq("swiperLayout");
        this.jK = axVarGq;
        if (axVarGq instanceof com.bytedance.adsdk.ugeno.ax) {
            this.YM = this.Rct.optJSONArray("dpa_data");
            this.ax = axVar.gq("swiperLeftArrow");
            this.gq = axVar.gq("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.ax) this.jK).gb(new com.bytedance.adsdk.ugeno.cHk.ax() { // from class: com.bytedance.sdk.openadsdk.core.Is.cHk.gq.1
                @Override // com.bytedance.adsdk.ugeno.cHk.ax
                public void gb(boolean z, int i) {
                }

                @Override // com.bytedance.adsdk.ugeno.cHk.ax
                public void gb(boolean z, int i, float f, int i2) {
                }

                @Override // com.bytedance.adsdk.ugeno.cHk.ax
                public void gb(boolean z, int i, int i2, boolean z2, boolean z3) {
                    gq.this.pFY = i;
                    gq.this.gb = i2;
                    gq.this.Db = z;
                    gq.this.pn = z2;
                    gq.this.kf = z3;
                    gq.this.gb(z, z2, z3);
                    gq.this.gb(i);
                }
            });
        }
    }

    public void gb() {
        gb(this.Db, this.pn, this.kf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z, boolean z2, boolean z3) {
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.ax;
        if (axVar == null || this.gq == null) {
            return;
        }
        View viewIs = axVar.Is();
        View viewIs2 = this.gq.Is();
        JSONArray jSONArray = this.YM;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewIs.setVisibility(8);
            viewIs2.setVisibility(8);
            return;
        }
        if (z) {
            return;
        }
        if (z2) {
            if (viewIs instanceof TextView) {
                gb((TextView) viewIs, 90);
            }
            if (viewIs2 instanceof TextView) {
                gb((TextView) viewIs2, 255);
                return;
            }
            return;
        }
        if (z3) {
            if (viewIs instanceof TextView) {
                gb((TextView) viewIs, 255);
            }
            if (viewIs2 instanceof TextView) {
                gb((TextView) viewIs2, 90);
                return;
            }
            return;
        }
        if (viewIs instanceof TextView) {
            gb((TextView) viewIs, 255);
        }
        if (viewIs2 instanceof TextView) {
            gb((TextView) viewIs2, 255);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.Ofk, this.id, "carousel_show", jSONObject);
    }

    private void gb(TextView textView, int i) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void gb(com.bytedance.sdk.openadsdk.core.widget.jK jKVar) {
        this.LQ = jKVar;
    }

    public boolean gb(Db db) {
        JSONObject jSONObjectOptJSONObject;
        this.Is = null;
        int i = this.pFY;
        if (i != -1 && i != 0) {
            try {
                JSONObject jSONObjectAx = db.ax();
                if (jSONObjectAx != null && (jSONObjectOptJSONObject = jSONObjectAx.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.YM != null) {
                            String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectOptJSONObject.optString("url"), this.YM.optJSONObject(this.pFY));
                            String strGb2 = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectOptJSONObject.optString("fallback_url"), this.YM.optJSONObject(this.pFY));
                            jSONObjectOptJSONObject.put("url", strGb);
                            jSONObjectOptJSONObject.put("fallback_url", strGb2);
                            gb(jSONObjectOptJSONObject, this.YM.optJSONObject(this.pFY));
                        }
                        gb(jSONObjectOptJSONObject, db.gb().Is());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                CJb.ax("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    private void gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.Is = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.Is.putOpt(next, com.bytedance.adsdk.ugeno.ax.pFY.gb((String) this.Is.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.Is);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean gb(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            return r0
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.fw.gb(r6)
            if (r4 != 0) goto L26
            return r0
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.fw.gb(r5)
            if (r4 != 0) goto L26
            return r0
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Is.cHk.gq.gb(int, java.lang.String, java.lang.String):boolean");
    }

    private void gb(JSONObject jSONObject, View view) {
        if (gb(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            fw.gb(gb(view), this.Czi instanceof Activity, jSONObject, this.Ofk, this.id, iwK.gb(this.id), null, this.LQ);
        }
    }

    private Context gb(View view) {
        Activity activityGb = view != null ? com.bytedance.sdk.component.utils.pFY.gb(view) : null;
        return activityGb == null ? this.Czi : activityGb;
    }
}
