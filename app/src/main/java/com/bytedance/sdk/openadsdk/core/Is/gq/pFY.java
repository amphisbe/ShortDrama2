package com.bytedance.sdk.openadsdk.core.Is.gq;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.pFY.ax;
import com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi;
import com.bytedance.sdk.openadsdk.BPf.gb.gb.gq;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.Is.gb.pFY;
import com.bytedance.sdk.openadsdk.core.Is.gq.gb;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.smartdigimkt.q0.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY implements YM, gb.InterfaceC0255gb {
    protected static int gb = 8;
    private long BPf;
    private boolean CJb = true;
    private String Czi;
    private View Db;
    private com.bytedance.sdk.openadsdk.core.Is.Czi.gb Is;
    private final com.bytedance.sdk.openadsdk.core.Is.Czi.pFY LQ;
    private String Ofk;
    private String Rct;
    private float YM;
    private float ZMn;
    private final Activity ax;
    private String cHk;
    private long fw;
    private final bwT gq;
    private JSONObject id;
    private final com.bytedance.sdk.openadsdk.core.Is.Ofk.gb jK;
    private float kf;
    private gb pFY;
    private float pn;

    private void pFY() {
        int iKq = this.gq.Kq();
        if (iKq != 2 && iKq != 3) {
            if (iKq == 4) {
                Czi.gb(this.ax, this.Rct).ax(this.gq);
                return;
            } else {
                if (iKq != 5) {
                    return;
                }
                iwK.pFY(this.ax, this.gq.Qyb());
                return;
            }
        }
        if (iKq == 3) {
            String strZC = this.gq.zC();
            if (!TextUtils.isEmpty(strZC) && strZC.contains("play.google.com/store")) {
                if (gq.gb(this.ax, strZC, strZC.substring(strZC.indexOf("?id=") + 4), this.Rct, this.gq)) {
                    return;
                }
            }
        }
        Activity activity = this.ax;
        bwT bwt = this.gq;
        int iGb = iwK.gb(this.Rct);
        String str = this.Rct;
        UF.gb(activity, bwt, iGb, null, null, str, Czi.gb(this.ax, str), true, 0);
    }

    public pFY(Activity activity, bwT bwt, com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVar, String str, com.bytedance.sdk.openadsdk.core.Is.Czi.pFY pfy) {
        this.ax = activity;
        this.Rct = str;
        this.gq = bwt;
        this.LQ = pfy;
        this.jK = gbVar;
    }

    public void gb() {
        if (this.gq == null) {
            this.LQ.gb(1, "material is null", "net");
            return;
        }
        if (this.jK == null) {
            this.LQ.gb(1, "material ugen template is null", "net");
            return;
        }
        this.pFY = new gb(this.ax);
        this.Ofk = this.jK.ax();
        this.cHk = this.jK.gb();
        this.Czi = this.jK.pFY();
        this.id = this.gq.pp();
        this.LQ.gb("endcard");
        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb("endcard", this.Ofk, this.cHk, this.Czi, "", new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.gq.pFY.1
            @Override // com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb
            public void gb(JSONObject jSONObject, String str) {
                pFY pfy = pFY.this;
                pfy.gb(jSONObject, pfy.id);
                pFY.this.LQ.pFY(str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb
            public void gb(int i, String str, String str2) {
                pFY.this.LQ.gb(i, str, str2);
            }
        });
    }

    public void gb(View view) {
        this.Db = view;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Is.Czi.gb gbVar) {
        this.Is = gbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(JSONObject jSONObject, JSONObject jSONObject2) {
        this.pFY.gb((gb.InterfaceC0255gb) this);
        this.pFY.gb((YM) this);
        this.LQ.gb();
        this.pFY.gb(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.Is.Czi.gq() { // from class: com.bytedance.sdk.openadsdk.core.Is.gq.pFY.2
            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gq
            public void gb(int i, String str) {
                if (pFY.this.LQ != null) {
                    pFY.this.LQ.gb(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gq
            public void gb(ax<View> axVar) {
                if (pFY.this.LQ != null) {
                    pFY.this.LQ.gb(axVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.Is.gq.gb.InterfaceC0255gb
    public void gb(Db db) {
        String strOptString = db.ax().optString("type");
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                if (this.ax != null && !TextUtils.isEmpty(ZMn.gq().oD())) {
                    TTWebsiteActivity.gb(this.ax, this.gq, this.Rct);
                    break;
                }
                break;
            case "close":
                com.bytedance.sdk.openadsdk.core.Is.Czi.gb gbVar = this.Is;
                if (gbVar != null) {
                    gbVar.pFY();
                    break;
                }
                break;
            case "creative":
                if (this.ax != null && this.gq != null) {
                    pFY();
                    ComponentCallbacks2 componentCallbacks2 = this.ax;
                    if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.Db.gq.pFY) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gq.pFY) componentCallbacks2).cHk();
                    }
                    gb(db, this.gq);
                    break;
                }
                break;
        }
    }

    private void gb(Db db, bwT bwt) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.pn);
            jSONObject.put("down_y", this.kf);
            jSONObject.put("down_time", this.fw);
            jSONObject.put("up_x", this.YM);
            jSONObject.put("up_y", this.ZMn);
            jSONObject.put("up_time", this.BPf);
            View viewIs = db.gb().Is();
            int i = 1;
            if (viewIs != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewIs.getWidth();
                float height = viewIs.getHeight();
                viewIs.getLocationOnScreen(iArr);
                float f = iArr[0];
                float f2 = iArr[1];
                jSONObject2.put("width", width);
                jSONObject2.put("height", height);
                jSONObject2.put("left", f);
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, f2);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.Db;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.Db.getWidth());
                jSONObject.put("button_height", this.Db.getHeight());
            }
            View viewFindViewById = this.ax.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put("width", viewFindViewById.getWidth());
                jSONObject.put("height", viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", db.gb().vA());
            jSONObject.put("brick_id", db.gb().nU());
            jSONObject.put(b.c0, this.cHk);
            jSONObject.put("click_scence", 2);
            if (!this.CJb) {
                i = 2;
            }
            jSONObject.put("user_behavior_type", i);
            com.bytedance.sdk.openadsdk.core.Is.Czi.gb gbVar = this.Is;
            if (gbVar != null) {
                jSONObject.put("endcard_type", gbVar.gb());
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.Rct, "click", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.YM
    public void gb(ax axVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.fw = System.currentTimeMillis();
            this.pn = motionEvent.getRawX();
            this.kf = motionEvent.getRawY();
            this.CJb = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.pn) >= gb || Math.abs(motionEvent.getRawY() - this.kf) >= gb) {
                this.CJb = false;
                return;
            }
            return;
        }
        this.YM = motionEvent.getRawX();
        this.ZMn = motionEvent.getRawY();
        if (Math.abs(this.YM - this.pn) >= gb || Math.abs(this.ZMn - this.kf) >= gb) {
            this.CJb = false;
        }
        this.BPf = System.currentTimeMillis();
    }
}
