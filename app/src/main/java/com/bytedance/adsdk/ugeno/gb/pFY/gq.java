package com.bytedance.adsdk.ugeno.gb.pFY;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.gb.jK;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq extends gb {
    private List<Keyframe> Ofk;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.gb.pFY.gq$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[jK.values().length];
            gb = iArr;
            try {
                iArr[jK.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[jK.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public TypeEvaluator cHk() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public List<PropertyValuesHolder> jK() {
        String strPFY = this.gq.pFY();
        gq();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strPFY + "X", (Keyframe[]) this.jK.toArray(new Keyframe[0]));
        this.cHk.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strPFY + "Y", (Keyframe[]) this.Ofk.toArray(new Keyframe[0]));
        this.cHk.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorCHk = cHk();
        if (typeEvaluatorCHk != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorCHk);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorCHk);
        }
        return this.cHk;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void pFY() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i = AnonymousClass1.gb[this.gq.ordinal()];
        if (i == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.Czi.kf());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.Czi.YM());
        } else if (i != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.Czi.ZMn());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.Czi.fw());
        }
        if (keyframeOfFloat != null) {
            this.jK.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.Ofk.add(keyframeOfFloat2);
        }
    }

    public gq(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, Map<Float, String> map) {
        super(context, axVar, str, map);
        this.Ofk = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void gb(float f, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() == 2) {
                    float fOptDouble = (float) jSONArray.optDouble(0);
                    float fOptDouble2 = (float) jSONArray.optDouble(1);
                    if (this.gq == jK.TRANSLATE) {
                        fOptDouble = Ofk.gb(this.gb, fOptDouble);
                        fOptDouble2 = Ofk.gb(this.gb, fOptDouble2);
                    }
                    this.jK.add(Keyframe.ofFloat(f, fOptDouble));
                    this.Ofk.add(Keyframe.ofFloat(f, fOptDouble2));
                }
            } catch (JSONException unused) {
            }
        }
    }
}
