package com.bytedance.adsdk.ugeno.gb.pFY;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.gb.jK;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY extends gb {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.gb.pFY.pFY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[jK.values().length];
            gb = iArr;
            try {
                iArr[jK.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[jK.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[jK.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[jK.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[jK.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[jK.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                gb[jK.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                gb[jK.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                gb[jK.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public TypeEvaluator cHk() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void gb(float f, String str) {
        this.jK.add(Keyframe.ofFloat(f, (this.pFY.startsWith(jK.TRANSLATE.gb()) || this.gq == jK.BORDER_RADIUS) ? Ofk.gb(this.gb, com.bytedance.adsdk.ugeno.Czi.ax.gb(str, 0.0f)) : com.bytedance.adsdk.ugeno.Czi.ax.gb(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.gb.pFY.gb
    public void pFY() {
        float fKf;
        switch (AnonymousClass1.gb[this.gq.ordinal()]) {
            case 1:
                fKf = this.Czi.kf();
                break;
            case 2:
                fKf = this.Czi.YM();
                break;
            case 3:
                fKf = this.Czi.ZMn();
                break;
            case 4:
                fKf = this.Czi.fw();
                break;
            case 5:
                fKf = this.Czi.BPf();
                if (this.Czi.Is() != null) {
                    this.Czi.Is().setCameraDistance(10000.0f);
                }
                break;
            case 6:
                fKf = this.Czi.CJb();
                if (this.Czi.Is() != null) {
                    this.Czi.Is().setCameraDistance(10000.0f);
                }
                break;
            case 7:
                fKf = this.Czi.eo();
                break;
            case 8:
                fKf = this.Czi.ED();
                break;
            case 9:
                fKf = this.Czi.bwT();
                break;
            default:
                fKf = 0.0f;
                break;
        }
        this.jK.add(Keyframe.ofFloat(0.0f, fKf));
    }

    public pFY(Context context, com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, TreeMap<Float, String> treeMap) {
        super(context, axVar, str, treeMap);
    }
}
