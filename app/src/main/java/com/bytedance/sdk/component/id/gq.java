package com.bytedance.sdk.component.id;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.utils.CJb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gq extends ax {
    private long Czi = -1;
    private String LQ;
    private float Ofk;
    private final long ax;
    private View.OnTouchListener cHk;
    private final View.OnTouchListener gb;
    private final Context gq;
    private float id;
    private final cHk jK;
    private final int pFY;

    private boolean gb(long j) {
        long j2 = this.Czi;
        if (j2 == -1) {
            this.Czi = j;
            return false;
        }
        int i = this.pFY;
        if (i == 1) {
            if (j - j2 <= this.ax) {
                return true;
            }
            this.Czi = j;
            return false;
        }
        if (i == 2) {
            if (j - j2 <= this.ax) {
                this.Czi = j;
                return true;
            }
            this.Czi = j;
        }
        return false;
    }

    public gq(Context context, View.OnTouchListener onTouchListener, int i, long j, cHk chk) {
        this.gq = context;
        this.gb = onTouchListener;
        this.pFY = i;
        this.ax = j;
        this.jK = chk;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        gq gqVar;
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action != 0) {
            if (action != 1) {
                gqVar = this;
            } else {
                gqVar = this;
                if (gqVar.gb(x, y, this.Ofk, this.id, this.gq)) {
                    if (gb(SystemClock.elapsedRealtime())) {
                        motionEvent.setAction(3);
                        gb(1, x, y);
                    } else {
                        gb(0, x, y);
                    }
                }
            }
        } else {
            gqVar = this;
            gqVar.Ofk = x;
            gqVar.id = y;
        }
        View.OnTouchListener onTouchListener = gqVar.gb;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = gqVar.cHk;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void gb(int i, float f, float f2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i);
            jSONObject2.put("click_x", f);
            jSONObject2.put("click_y", f2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("lp_click_type", this.pFY);
            jSONObject3.put("lp_click_interval", this.ax);
            jSONObject2.put("pag_json_data", jSONObject3.toString());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable th) {
            CJb.gb("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (com.bytedance.sdk.component.id.gb.gb.gb().pFY() != null) {
            com.bytedance.sdk.component.id.gb.pFY pFY = com.bytedance.sdk.component.id.gb.gb.gb().pFY();
            cHk chk = this.jK;
            pFY.gb(chk != null ? chk.getMaterialMeta() : null, this.LQ, "click_interval_intercept", jSONObject);
        }
    }

    public void gb(String str) {
        this.LQ = str;
    }

    @Override // com.bytedance.sdk.component.id.ax
    public void gb(View.OnTouchListener onTouchListener) {
        this.cHk = onTouchListener;
    }
}
