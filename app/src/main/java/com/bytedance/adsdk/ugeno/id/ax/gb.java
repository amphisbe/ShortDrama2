package com.bytedance.adsdk.ugeno.id.ax;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.id.gq.ax;
import com.smartdigimkt.v0.k;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class gb extends ax {
    private int xz;

    public abstract String Is(String str);

    @Override // com.bytedance.adsdk.ugeno.id.gq.ax
    public String ax() {
        return k.d;
    }

    @Override // com.bytedance.adsdk.ugeno.id.gq.ax, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        ((ax) this).gb = Db(((ax) this).gb);
        super.pFY();
        ((com.bytedance.adsdk.ugeno.id.gq.gb) this.jK).setColorFilter(this.xz);
        ((com.bytedance.adsdk.ugeno.id.gq.gb) this.jK).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public gb(Context context) {
        super(context);
        this.xz = ViewCompat.MEASURED_STATE_MASK;
    }

    private String Db(String str) {
        String strIs = Is(str);
        if (TextUtils.isEmpty(strIs)) {
            return "";
        }
        return "local://".concat(String.valueOf(strIs));
    }

    @Override // com.bytedance.adsdk.ugeno.id.gq.ax, com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        str.getClass();
        if (!str.equals("textColor")) {
            return;
        }
        this.xz = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
    }
}
