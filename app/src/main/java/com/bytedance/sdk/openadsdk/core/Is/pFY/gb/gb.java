package com.bytedance.sdk.openadsdk.core.Is.pFY.gb;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.pFY.LQ;
import com.bytedance.adsdk.pFY.gq;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.adsdk.ugeno.jK;
import com.bytedance.adsdk.ugeno.pFY.ax;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends ax<pFY> {
    private boolean BbD;
    private boolean Bt;
    private float HSF;
    private float Id;
    protected HashMap<String, Bitmap> Irz;
    private boolean Kq;
    protected ImageView.ScaleType eE;
    protected String gb;
    private boolean hZZ;
    private int rQe;
    protected ImageView.ScaleType xw;
    private String xz;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb$1, reason: invalid class name */
    public class AnonymousClass1 implements gq {
        @Override // com.bytedance.adsdk.pFY.gq
        public Bitmap gb(final LQ lq) {
            final String strGb;
            if (lq == null) {
                return null;
            }
            String strLQ = lq.LQ();
            String strId = lq.id();
            if (!TextUtils.isEmpty(strLQ) && TextUtils.isEmpty(strId)) {
                strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(strLQ, ((ax) gb.this).gq);
            } else if (!TextUtils.isEmpty(strId) && TextUtils.isEmpty(strLQ)) {
                strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(strId, ((ax) gb.this).gq);
            } else if (TextUtils.isEmpty(strId) || TextUtils.isEmpty(strLQ)) {
                strGb = null;
            } else {
                strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(strLQ, ((ax) gb.this).gq) + com.bytedance.adsdk.ugeno.ax.pFY.gb(strId, ((ax) gb.this).gq);
            }
            if (TextUtils.isEmpty(strGb)) {
                return null;
            }
            Bitmap bitmap = gb.this.Irz.get(strGb);
            if (bitmap != null) {
                return bitmap;
            }
            jK.gb().pFY().gb(((ax) gb.this).id, strGb, new gb.InterfaceC0198gb() { // from class: com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb.1.1
                @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
                public void gb(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lq.gb(), lq.pFY(), false);
                        gb.this.Irz.put(strGb, bitmapCreateScaledBitmap);
                        Ofk.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.pFY.gb.gb.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((pFY) ((ax) gb.this).jK).gb(lq.Ofk(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return gb.this.Irz.get(strGb);
        }

        public AnonymousClass1() {
        }
    }

    private ImageView.ScaleType Db(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private ImageView.ScaleType Rct(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public pFY gb() {
        pFY pfy = new pFY(this.pFY);
        pfy.gb(this);
        return pfy;
    }

    public void gq() {
        T t = this.jK;
        if (t != 0) {
            ((pFY) t).gb();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        ((pFY) this.jK).setProgress(this.Id);
        if (this.HSF <= 0.0f) {
            this.HSF = 1.0f;
        }
        ((pFY) this.jK).setSpeed(this.HSF);
        if (this.gb.startsWith(ImagesContract.LOCAL)) {
            ((pFY) this.jK).setAnimation(Is(this.gb));
            ((pFY) this.jK).setImageAssetsFolder(this.xz);
        } else {
            ((pFY) this.jK).setAnimationFromUrl(this.gb);
        }
        ((pFY) this.jK).setImageAssetDelegate(new AnonymousClass1());
        if (oD()) {
            ((pFY) this.jK).setScaleType(this.eE);
        } else {
            ((pFY) this.jK).setScaleType(this.xw);
        }
        if (oD()) {
            ((pFY) this.jK).setRepeatCount(this.rQe);
        } else {
            ((pFY) this.jK).gb(this.Bt);
        }
        if (!oD()) {
            T t = this.jK;
            if (t != 0) {
                ((pFY) t).gb();
                return;
            }
            return;
        }
        T t2 = this.jK;
        if (t2 == 0 || !this.BbD) {
            return;
        }
        ((pFY) t2).gb();
    }

    public gb(Context context) {
        super(context);
        this.xz = "images";
        this.BbD = true;
        this.HSF = 1.0f;
        this.xw = ImageView.ScaleType.FIT_CENTER;
        this.eE = ImageView.ScaleType.FIT_XY;
        this.Irz = new HashMap<>();
    }

    private String Is(String str) {
        if (TextUtils.isEmpty(str) || !str.contains(ImagesContract.LOCAL)) {
            return "";
        }
        if (str.contains("shake_phone")) {
            return "lottie_json/shake_phone.json";
        }
        if (!str.contains("swipe_right")) {
            return "";
        }
        return "lottie_json/swipe_right.json";
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
                this.eE = Db(str2);
                break;
            case "scaleType":
                this.xw = Rct(str2);
                break;
            case "progress":
                this.Id = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "imagePath":
                this.xz = str2;
                break;
            case "autoReverse":
                this.hZZ = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case "src":
                this.gb = com.bytedance.sdk.openadsdk.core.Is.ax.gb(str2);
                break;
            case "loop":
                if (oD()) {
                    this.rQe = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0);
                    break;
                } else {
                    this.Bt = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                    break;
                }
                break;
            case "speed":
                this.HSF = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                break;
            case "autoPlay":
                this.Kq = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case "autoplay":
                this.BbD = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, true);
                break;
        }
    }

    public void gb(AnimatorListenerAdapter animatorListenerAdapter) {
        ((pFY) this.jK).gb(animatorListenerAdapter);
    }
}
