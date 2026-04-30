package com.bytedance.adsdk.pFY.pFY;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.pFY.ax;
import com.bytedance.adsdk.pFY.ax.Czi;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private final AssetManager gq;
    private ax jK;
    private final Czi<String> gb = new Czi<>();
    private final Map<Czi<String>, Typeface> pFY = new HashMap();
    private final Map<String, Typeface> ax = new HashMap();
    private String cHk = ".ttf";

    public void gb(ax axVar) {
        this.jK = axVar;
    }

    public void gb(String str) {
        this.cHk = str;
    }

    public gb(Drawable.Callback callback, ax axVar) {
        this.jK = axVar;
        if (!(callback instanceof View)) {
            this.gq = null;
        } else {
            this.gq = ((View) callback).getContext().getAssets();
        }
    }

    private Typeface pFY(com.bytedance.adsdk.pFY.ax.ax axVar) {
        Typeface typefaceCreateFromAsset;
        String strGb = axVar.gb();
        Typeface typeface = this.ax.get(strGb);
        if (typeface != null) {
            return typeface;
        }
        String strAx = axVar.ax();
        String strPFY = axVar.pFY();
        ax axVar2 = this.jK;
        if (axVar2 != null) {
            typefaceCreateFromAsset = axVar2.gb(strGb, strAx, strPFY);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.jK.gb(strGb);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        ax axVar3 = this.jK;
        if (axVar3 != null && typefaceCreateFromAsset == null) {
            String strPFY2 = axVar3.pFY(strGb, strAx, strPFY);
            if (strPFY2 == null) {
                strPFY2 = this.jK.pFY(strGb);
            }
            if (strPFY2 != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.gq, strPFY2);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (axVar.gq() != null) {
            return axVar.gq();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.gq, "fonts/" + strGb + this.cHk);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.ax.put(strGb, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public Typeface gb(com.bytedance.adsdk.pFY.ax.ax axVar) {
        this.gb.gb(axVar.gb(), axVar.ax());
        Typeface typeface = this.pFY.get(this.gb);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceGb = gb(pFY(axVar), axVar.ax());
        this.pFY.put(this.gb, typefaceGb);
        return typefaceGb;
    }

    private Typeface gb(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
