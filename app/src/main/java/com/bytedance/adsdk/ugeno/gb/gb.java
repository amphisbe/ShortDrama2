package com.bytedance.adsdk.ugeno.gb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.gb.ax;
import com.bytedance.adsdk.ugeno.gb.gb.gb;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb extends AnimatorListenerAdapter {
    private com.bytedance.adsdk.ugeno.gb.gb.gb Czi;
    private String Ofk;
    private ValueAnimator ax;
    private int cHk = 1;
    private com.bytedance.adsdk.ugeno.pFY.ax gb;
    private Context gq;
    private pFY id;
    private int jK;
    private ax pFY;

    public void gb() {
        ValueAnimator valueAnimator = this.ax;
        if (valueAnimator == null || this.cHk == 0 || this.jK == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    public ValueAnimator gq() {
        String key;
        com.bytedance.adsdk.ugeno.gb.pFY.gb axVar;
        ax axVar2 = this.pFY;
        if (axVar2 == null || this.gb == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapPFY = axVar2.pFY();
        ArrayList arrayList = new ArrayList();
        if (mapPFY != null && !mapPFY.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapPFY.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String strAx = jK.gb(key).ax();
                    strAx.getClass();
                    switch (strAx) {
                        case "int":
                            axVar = new com.bytedance.adsdk.ugeno.gb.pFY.ax(this.gq, this.gb, key, entry.getValue());
                            break;
                        case "float":
                            axVar = new com.bytedance.adsdk.ugeno.gb.pFY.pFY(this.gq, this.gb, key, entry.getValue());
                            break;
                        case "point":
                            axVar = new com.bytedance.adsdk.ugeno.gb.pFY.gq(this.gq, this.gb, key, entry.getValue());
                            break;
                        default:
                            axVar = null;
                            break;
                    }
                    if (axVar != null) {
                        arrayList.addAll(axVar.jK());
                    }
                }
            }
        }
        JSONObject jSONObjectGb = this.pFY.gb();
        if (jSONObjectGb != null) {
            com.bytedance.adsdk.ugeno.gb.gb.gb gbVarGb = gb.C0199gb.gb(this.gb, jSONObjectGb);
            this.Czi = gbVarGb;
            if (gbVarGb != null) {
                arrayList.addAll(gbVarGb.ax());
            }
        }
        final View viewIs = this.gb.Is();
        if (viewIs == null) {
            return null;
        }
        final ax.gb gbVarCzi = this.pFY.Czi();
        if (gbVarCzi != null) {
            viewIs.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.gb.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewIs.getWidth();
                    int height = viewIs.getHeight();
                    viewIs.setPivotX(gq.gb(gbVarCzi.gb, width));
                    viewIs.setPivotY(gq.gb(gbVarCzi.pFY, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewIs, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.jK = gq.gb(this.pFY.gq());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.pFY.ax());
        int i = this.jK;
        if (i != Integer.MIN_VALUE) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i);
        }
        this.cHk = this.pFY.LQ();
        this.Ofk = this.pFY.id();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.pFY.cHk());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(gq.gb(this.pFY.jK()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(gq.pFY(this.pFY.Ofk()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.ax = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    public void pFY() {
        ValueAnimator valueAnimator = this.ax;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public void ax() {
        ValueAnimator valueAnimator = this.ax;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public String jK() {
        return this.Ofk;
    }

    public gb(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, ax axVar2) {
        this.gb = axVar;
        this.pFY = axVar2;
        this.gq = context;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        pFY pfy = this.id;
        if (pfy != null) {
            pfy.pFY();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        pFY pfy = this.id;
        if (pfy != null) {
            pfy.gb();
        }
    }

    public void pFY(Canvas canvas) {
        com.bytedance.adsdk.ugeno.gb.gb.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.pFY(canvas);
        }
    }

    public void gb(pFY pfy) {
        this.id = pfy;
    }

    public void gb(Canvas canvas) {
        com.bytedance.adsdk.ugeno.gb.gb.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.gb(canvas);
        }
    }

    public void gb(int i, int i2) {
        com.bytedance.adsdk.ugeno.gb.gb.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.gb(i, i2);
        }
    }
}
