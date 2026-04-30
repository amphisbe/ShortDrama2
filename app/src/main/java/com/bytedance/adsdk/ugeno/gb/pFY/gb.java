package com.bytedance.adsdk.ugeno.gb.pFY;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.gb.jK;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class gb {
    protected com.bytedance.adsdk.ugeno.pFY.ax Czi;
    protected Map<Float, String> ax;
    protected Context gb;
    protected jK gq;
    protected String pFY;
    protected List<PropertyValuesHolder> cHk = new ArrayList();
    protected List<Keyframe> jK = new ArrayList();

    public abstract TypeEvaluator cHk();

    public abstract void gb(float f, String str);

    public boolean gb() {
        Map<Float, String> map = this.ax;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.ax.containsKey(Float.valueOf(0.0f));
    }

    public abstract void pFY();

    public void ax() {
        Map<Float, String> map = this.ax;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.ax;
        if (map2 instanceof TreeMap) {
            Float f = (Float) ((TreeMap) map2).lastKey();
            if (f.floatValue() != 100.0f) {
                gb(100.0f, this.ax.get(f));
            }
        }
    }

    public void gq() {
        Map<Float, String> map = this.ax;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!gb()) {
            pFY();
        }
        for (Map.Entry<Float, String> entry : this.ax.entrySet()) {
            if (entry != null) {
                gb(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        ax();
    }

    public List<PropertyValuesHolder> jK() {
        String strPFY = this.gq.pFY();
        gq();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strPFY, (Keyframe[]) this.jK.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorCHk = cHk();
        if (typeEvaluatorCHk != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorCHk);
        }
        this.cHk.add(propertyValuesHolderOfKeyframe);
        return this.cHk;
    }

    public gb(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, Map<Float, String> map) {
        this.gb = context;
        this.pFY = str;
        this.ax = map;
        this.gq = jK.gb(this.pFY);
        this.Czi = axVar;
    }
}
