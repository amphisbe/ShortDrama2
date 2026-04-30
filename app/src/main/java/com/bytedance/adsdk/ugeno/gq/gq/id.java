package com.bytedance.adsdk.ugeno.gq.gq;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class id extends ax {
    private boolean Db;
    private float Is;
    private float Rct;
    private com.bytedance.adsdk.ugeno.core.pFY.gb pn;

    @Override // com.bytedance.adsdk.ugeno.gq.gq.ax
    public boolean gb(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.pFY;
        if (axVar != null && axVar.xQf() && this.pn == null) {
            this.pn = new com.bytedance.adsdk.ugeno.core.pFY.gb();
        }
        return gb(this.pFY, (MotionEvent) objArr[0]);
    }

    public id(Context context) {
        super(context);
    }

    public boolean gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.core.pFY.gb gbVar = this.pn;
        if (gbVar != null) {
            if (gbVar.gb(motionEvent)) {
                return false;
            }
            this.pn.gb(axVar, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getRawX();
            this.Rct = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.Is) >= 15.0f || Math.abs(rawY - this.Rct) >= 15.0f) {
                    this.Db = true;
                }
            } else if (action == 3) {
                this.Db = false;
            }
        } else {
            if (this.Db) {
                this.Db = false;
                this.Is = 0.0f;
                this.Rct = 0.0f;
                com.bytedance.adsdk.ugeno.core.pFY.gb gbVar2 = this.pn;
                if (gbVar2 != null) {
                    gbVar2.gb(axVar);
                }
                return false;
            }
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.Is) < 15.0f && Math.abs(rawY2 - this.Rct) < 15.0f) {
                com.bytedance.adsdk.ugeno.gq.Is is = this.gb;
                if (is != null) {
                    is.gb(axVar, this.cHk, this.ax.pFY());
                    this.Is = 0.0f;
                    this.Rct = 0.0f;
                    return true;
                }
            } else {
                this.Db = false;
                com.bytedance.adsdk.ugeno.core.pFY.gb gbVar3 = this.pn;
                if (gbVar3 != null) {
                    gbVar3.gb(axVar);
                }
            }
        }
        return true;
    }
}
