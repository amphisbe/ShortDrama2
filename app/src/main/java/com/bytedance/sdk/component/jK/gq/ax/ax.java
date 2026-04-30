package com.bytedance.sdk.component.jK.gq.ax;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.LQ;
import com.bytedance.sdk.component.jK.Ofk;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.component.jK.eo;
import com.bytedance.sdk.component.jK.id;
import com.bytedance.sdk.component.jK.pn;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ax implements id {
    private boolean BPf;
    private com.bytedance.sdk.component.jK.Czi CJb;
    private Bitmap.Config Czi;
    private volatile boolean Db;
    private cHk ED;
    private int Is;
    private Ofk LQ;
    private byte[] OR;
    private int Ofk;
    private WeakReference<ImageView> Rct;
    private int Wm;
    private BPf YM;
    private int ZMn;
    private String ax;
    private com.bytedance.sdk.component.jK.pFY bwT;
    private ImageView.ScaleType cHk;
    private int eo;
    private final Handler fw;
    Future<?> gb;
    private String gq;
    private int id;
    private pn ixo;
    private YM jK;
    private boolean kf;
    private ExecutorService lK;
    private int lw;
    private String pFY;
    private boolean pn;
    private boolean rpe;

    public class gb implements YM {
        private YM pFY;

        public gb(YM ym) {
            this.pFY = ym;
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(final Is is) {
            Bitmap bitmapGb;
            final ImageView imageView = (ImageView) ax.this.Rct.get();
            if (imageView != null && ax.this.Is != 3 && gb(imageView)) {
                Object objPFY = is.pFY();
                if (objPFY instanceof Bitmap) {
                    final Bitmap bitmap = (Bitmap) is.pFY();
                    ax.this.fw.post(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.ax.gb.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap(bitmap);
                        }
                    });
                } else if (objPFY instanceof Drawable) {
                    final Drawable drawable = (Drawable) is.pFY();
                    ax.this.fw.post(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.ax.gb.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(drawable)) {
                                ILil.IL1Iii(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            }
            try {
                if (ax.this.LQ != null && (is.pFY() instanceof Bitmap) && (bitmapGb = ax.this.LQ.gb((Bitmap) is.pFY())) != null) {
                    is.gb(bitmapGb);
                }
            } catch (Throwable unused) {
            }
            if (ax.this.ZMn == 5) {
                ax.this.fw.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.ax.gb.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gb.this.pFY != null) {
                            gb.this.pFY.gb(is);
                        }
                    }
                });
                return;
            }
            YM ym = this.pFY;
            if (ym != null) {
                ym.gb(is);
            }
        }

        private boolean gb(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(ax.this.ax)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(final int i, final String str, final Throwable th) {
            if (ax.this.ZMn == 5) {
                ax.this.fw.post(new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.ax.gb.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gb.this.pFY != null) {
                            gb.this.pFY.gb(i, str, th);
                        }
                    }
                });
                return;
            }
            YM ym = this.pFY;
            if (ym != null) {
                ym.gb(i, str, th);
            }
        }
    }

    public static class pFY implements LQ {
        private int BPf;
        private ExecutorService CJb;
        private int Czi;
        private boolean Db;
        private pn ED;
        private BPf Is;
        private int Ofk;
        private boolean Rct;
        private cHk YM;
        private Ofk ZMn;
        private String ax;
        private Bitmap.Config cHk;
        private boolean eo;
        private int fw;
        private YM gb;
        private String gq;
        private ImageView.ScaleType jK;
        private com.bytedance.sdk.component.jK.pFY kf;
        private ImageView pFY;
        private String pn;
        private int id = 1;
        private int LQ = 5;

        public LQ ax(String str) {
            this.gq = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(String str) {
            this.ax = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gq(int i) {
            this.fw = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ jK(int i) {
            this.BPf = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ pFY(int i) {
            this.Ofk = i;
            return this;
        }

        public pFY(cHk chk) {
            this.YM = chk;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ ax(int i) {
            this.id = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(ImageView.ScaleType scaleType) {
            this.jK = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ pFY(String str) {
            this.pn = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(Bitmap.Config config) {
            this.cHk = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(int i) {
            this.Czi = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(BPf bPf) {
            this.Is = bPf;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(boolean z) {
            this.Db = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public id gb(YM ym, int i) {
            this.LQ = i;
            return gb(ym);
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public id gb(YM ym) {
            this.gb = ym;
            return new ax(this).eo();
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public id gb(ImageView imageView) {
            this.pFY = imageView;
            return new ax(this).eo();
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(Ofk ofk) {
            this.ZMn = ofk;
            return this;
        }
    }

    private ax(pFY pfy) {
        this.fw = new Handler(Looper.getMainLooper());
        this.BPf = true;
        this.OR = null;
        this.pFY = pfy.gq;
        this.jK = new gb(pfy.gb);
        this.Rct = new WeakReference<>(pfy.pFY);
        this.cHk = pfy.jK;
        this.Czi = pfy.cHk;
        this.Ofk = pfy.Czi;
        this.id = pfy.Ofk;
        this.Is = pfy.id;
        this.ZMn = pfy.LQ;
        this.YM = pfy.Is;
        this.bwT = gb(pfy);
        if (!TextUtils.isEmpty(pfy.ax)) {
            pFY(pfy.ax);
            gb(pfy.ax);
        }
        this.pn = pfy.Rct;
        this.kf = pfy.Db;
        this.ED = pfy.YM;
        this.LQ = pfy.ZMn;
        this.lw = pfy.BPf;
        this.Wm = pfy.fw;
        this.lK = pfy.CJb;
        this.rpe = pfy.eo;
        this.ixo = pfy.ED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public id eo() {
        try {
            if (this.ED == null) {
                YM ym = this.jK;
                if (ym != null) {
                    ym.gb(1005, "not init !", null);
                    return this;
                }
            } else {
                String strGb = gb();
                if (TextUtils.isEmpty(strGb)) {
                    this.jK.gb(2000, "url is empty", null);
                    return this;
                }
                eo eoVarCHk = this.ED.cHk();
                if (!strGb.startsWith(d.v) && !strGb.startsWith(d.u) && eoVarCHk != null) {
                    eoVarCHk.gb(1006, "url is not validate ".concat(strGb));
                }
                ExecutorService executorServiceJK = this.lK == null ? this.ED.jK() : null;
                Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.jK.gq.ax.ax.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ax axVar = ax.this;
                        com.bytedance.sdk.component.jK.gq.ax.gb gbVar = new com.bytedance.sdk.component.jK.gq.ax.gb(axVar, axVar.YM);
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new com.bytedance.sdk.component.jK.gq.pFY.pFY());
                            arrayList.add(new com.bytedance.sdk.component.jK.gq.pFY.jK());
                            arrayList.add(new com.bytedance.sdk.component.jK.gq.pFY.gb());
                            arrayList.add(new com.bytedance.sdk.component.jK.gq.pFY.ax());
                            arrayList.add(new com.bytedance.sdk.component.jK.gq.pFY.gq());
                            for (int i = 0; i < arrayList.size(); i++) {
                                if (ax.this.Db) {
                                    gbVar.gb(1003, "canceled", null);
                                    return;
                                }
                                com.bytedance.sdk.component.jK.gq.pFY.cHk chk = (com.bytedance.sdk.component.jK.gq.pFY.cHk) arrayList.get(i);
                                if (ax.this.YM != null && chk != null && !"data_intercept".equals(chk.gb())) {
                                    ax.this.YM.gb(chk.gb(), ax.this);
                                }
                                ax axVar2 = ax.this;
                                boolean zGb = chk.gb(axVar2, axVar2.YM, gbVar);
                                if (ax.this.YM != null && !"data_intercept".equals(chk.gb())) {
                                    ax.this.YM.pFY(chk.gb(), ax.this);
                                }
                                if (!zGb) {
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            gbVar.gb(2000, th.getMessage(), th);
                        }
                    }
                };
                if (this.rpe) {
                    runnable.run();
                    return this;
                }
                ExecutorService executorService = this.lK;
                if (executorService != null) {
                    this.gb = executorService.submit(runnable);
                    return this;
                }
                if (executorServiceJK != null) {
                    this.gb = executorServiceJK.submit(runnable);
                    return this;
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return this;
    }

    private com.bytedance.sdk.component.jK.pFY gb(pFY pfy) {
        return pfy.kf != null ? pfy.kf : !TextUtils.isEmpty(pfy.pn) ? com.bytedance.sdk.component.jK.gq.ax.gb.pFY.gb(new File(pfy.pn)) : com.bytedance.sdk.component.jK.gq.ax.gb.pFY.LQ();
    }

    public pn BPf() {
        return this.ixo;
    }

    public String CJb() {
        return LQ() + Rct();
    }

    public int Czi() {
        return this.lw;
    }

    public boolean Db() {
        return this.BPf;
    }

    public Bitmap.Config Is() {
        return this.Czi;
    }

    public String LQ() {
        return this.ax;
    }

    public YM Ofk() {
        return this.jK;
    }

    public int Rct() {
        return this.Is;
    }

    public int YM() {
        return this.eo;
    }

    public cHk ZMn() {
        return this.ED;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public int ax() {
        return this.id;
    }

    public int cHk() {
        return this.Wm;
    }

    public com.bytedance.sdk.component.jK.pFY fw() {
        return this.bwT;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public ImageView.ScaleType gq() {
        return this.cHk;
    }

    public String id() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public Bitmap.Config jK() {
        return this.Czi;
    }

    public com.bytedance.sdk.component.jK.Czi kf() {
        return this.CJb;
    }

    public void pFY(String str) {
        WeakReference<ImageView> weakReference = this.Rct;
        if (weakReference != null && weakReference.get() != null) {
            this.Rct.get().setTag(1094453505, str);
        }
        this.ax = str;
    }

    public byte[] pn() {
        return this.OR;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public int pFY() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public String gb() {
        return this.pFY;
    }

    public void gb(String str) {
        this.gq = str;
    }

    public void gb(boolean z) {
        this.BPf = z;
    }

    public void gb(byte[] bArr) {
        this.OR = bArr;
    }

    public void gb(int i) {
        this.eo = i;
    }
}
