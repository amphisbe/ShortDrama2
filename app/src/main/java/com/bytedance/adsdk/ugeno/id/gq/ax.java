package com.bytedance.adsdk.ugeno.id.gq;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.Czi.gq;
import com.bytedance.adsdk.ugeno.core.Is;
import com.bytedance.adsdk.ugeno.core.cHk;
import com.bytedance.adsdk.ugeno.gb;
import com.bytedance.adsdk.ugeno.jK;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax extends com.bytedance.adsdk.ugeno.pFY.ax<gb> {
    private float Bt;
    protected ImageView.ScaleType Irz;
    protected String eE;
    protected String gb;
    private float hZZ;
    protected boolean xw;
    private int xz;

    private ImageView.ScaleType Is(String str) {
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
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private void LQ() {
        if (this.hZZ > 0.0f) {
            jK.gb().pFY().gb(this.id, this.gb, new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.1
                @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
                public void gb(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV != null) {
                            cHk unused = ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV != null) {
                        cHk unused2 = ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV;
                    }
                    final Bitmap bitmapGb = Ofk.gb(((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).pFY, bitmap, (int) ax.this.hZZ);
                    if (bitmapGb != null) {
                        Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((gb) ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).jK).setImageBitmap(bitmapGb);
                            }
                        });
                    }
                    ax axVar = ax.this;
                    if (axVar.xw || axVar.Bt > 0.0f) {
                        Bitmap bitmapGb2 = Ofk.gb(((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).pFY, bitmap, ax.this.Bt > 0.0f ? (int) ax.this.Bt : 10);
                        if (bitmapGb2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).pFY.getResources(), bitmapGb2);
                            Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((gb) ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).jK).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.gb gbVarPFY = jK.gb().pFY();
        Is is = this.id;
        String str = this.gb;
        T t = this.jK;
        gbVarPFY.gb(is, str, (ImageView) t, ((gb) t).getWidth(), ((gb) this.jK).getHeight(), new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.2
            @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
            public void gb(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV != null) {
                        cHk unused = ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV;
                    }
                } else if (((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV != null) {
                    cHk unused2 = ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).UZV;
                }
            }
        });
        if (this.xw || this.Bt > 0.0f) {
            jK.gb().pFY().gb(this.id, this.gb, new gb.InterfaceC0198gb() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.3
                @Override // com.bytedance.adsdk.ugeno.gb.InterfaceC0198gb
                public void gb(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapGb = Ofk.gb(((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).pFY, bitmap, ax.this.Bt > 0.0f ? (int) ax.this.Bt : 10);
                    Ofk.gb(new Runnable() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapGb != null) {
                                ((gb) ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).jK).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).pFY.getResources(), bitmapGb));
                            }
                        }
                    });
                }
            });
        }
    }

    private void id() {
        if (TextUtils.isEmpty(this.gb)) {
            return;
        }
        ((gb) this.jK).setImageDrawable(null);
        if (!this.gb.startsWith("local://")) {
            if (!this.gb.startsWith("@")) {
                LQ();
                return;
            } else {
                ((gb) this.jK).setImageResource(Integer.parseInt(this.gb.substring(1)));
                return;
            }
        }
        try {
            String strReplace = this.gb.replace("local://", "");
            if (TextUtils.equals(ax(), "raw")) {
                ((gb) this.jK).setImageResource(gq.gb(this.pFY, strReplace));
            } else {
                ((gb) this.jK).setImageResource(gq.pFY(this.pFY, strReplace));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax, com.bytedance.adsdk.ugeno.gq
    public void Czi() {
        super.Czi();
        ((gb) this.jK).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.id.gq.ax.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((gb) ((com.bytedance.adsdk.ugeno.pFY.ax) ax.this).jK).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !p005IIiI.IL1Iii.IL1Iii(drawable)) {
                    return;
                }
                ILil.IL1Iii(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax, com.bytedance.adsdk.ugeno.gq
    public void Ofk() {
        super.Ofk();
        Drawable drawable = ((gb) this.jK).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !p005IIiI.IL1Iii.IL1Iii(drawable)) {
            return;
        }
        ILil.IL1Iii(drawable).stop();
    }

    public void Rct(String str) {
        this.gb = str;
    }

    public String ax() {
        return this.eE;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public gb gb() {
        gb gbVar = new gb(this.pFY);
        gbVar.gb(this);
        return gbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        id();
        ((gb) this.jK).setScaleType(this.Irz);
        ((gb) this.jK).setBorderColor(this.tR);
        ((gb) this.jK).setCornerRadius(this.QLD);
        ((gb) this.jK).setBorderWidth(this.VsY);
        int i = this.xz;
        if (i != -1) {
            ((gb) this.jK).setColorFilter(i);
        }
    }

    public ax(Context context) {
        super(context);
        this.Irz = ImageView.ScaleType.FIT_XY;
        this.xz = -1;
        this.hZZ = -1.0f;
        this.Bt = -1.0f;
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
            case "scaleType":
                this.Irz = Is(str2);
                break;
            case "imageBlur":
                this.hZZ = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.xw = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, false);
                break;
            case "src":
                this.gb = str2;
                break;
            case "tintColor":
                this.xz = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case "imageBgBlur":
                this.Bt = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, -1.0f);
                break;
        }
    }
}
