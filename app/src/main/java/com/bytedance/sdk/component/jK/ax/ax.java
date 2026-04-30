package com.bytedance.sdk.component.jK.ax;

import android.graphics.Bitmap;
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
import com.smartdigimkt.x.g;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax implements id {
    private final Handler BPf;
    private boolean CJb;
    private Bitmap.Config Czi;
    private volatile boolean Db;
    private int ED;
    private int Is;
    private Ofk LQ;
    private ExecutorService OR;
    private int Ofk;
    private WeakReference<ImageView> Rct;
    private com.bytedance.sdk.component.jK.ax.gb Wm;
    private BPf YM;
    private int ZMn;
    private String ax;
    private cHk bwT;
    private ImageView.ScaleType cHk;
    private com.bytedance.sdk.component.jK.Czi eo;
    private Queue<com.bytedance.sdk.component.jK.jK.id> fw;
    Future<?> gb;
    private String gq;
    private int id;
    private boolean ixo;
    private YM jK;
    private boolean kf;
    private int lK;
    private com.bytedance.sdk.component.jK.pFY lw;
    private pn oD;
    private String pFY;
    private boolean pn;
    private boolean pst;
    private int rpe;

    public class gb implements YM {
        private YM pFY;

        public gb(YM ym) {
            this.pFY = ym;
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(final Is is) {
            Bitmap bitmapGb;
            final ImageView imageView = (ImageView) ax.this.Rct.get();
            if (imageView != null && ax.this.Is != 3 && gb(imageView) && (is.pFY() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) is.pFY();
                ax.this.BPf.post(new Runnable() { // from class: com.bytedance.sdk.component.jK.ax.ax.gb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (ax.this.LQ != null && (is.pFY() instanceof Bitmap) && (bitmapGb = ax.this.LQ.gb((Bitmap) is.pFY())) != null) {
                    is.gb(bitmapGb);
                }
            } catch (Throwable unused) {
            }
            if (ax.this.ZMn == 5) {
                ax.this.BPf.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.jK.ax.ax.gb.2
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
                ax.this.BPf.post(new Runnable() { // from class: com.bytedance.sdk.component.jK.ax.ax.gb.3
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
        private boolean CJb;
        private int Czi;
        private boolean Db;
        private boolean ED;
        private BPf Is;
        private int Ofk;
        private boolean Rct;
        private cHk YM;
        private Ofk ZMn;
        private String ax;
        private pn bwT;
        private Bitmap.Config cHk;
        private ExecutorService eo;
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
            return new ax(this).bwT();
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public id gb(ImageView imageView) {
            this.pFY = imageView;
            return new ax(this).bwT();
        }

        @Override // com.bytedance.sdk.component.jK.LQ
        public LQ gb(Ofk ofk) {
            this.ZMn = ofk;
            return this;
        }
    }

    private ax(pFY pfy) {
        this.fw = new LinkedBlockingQueue();
        this.BPf = new Handler(Looper.getMainLooper());
        this.CJb = true;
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
        this.lw = gb(pfy);
        if (!TextUtils.isEmpty(pfy.ax)) {
            pFY(pfy.ax);
            gb(pfy.ax);
        }
        this.pn = pfy.Rct;
        this.kf = pfy.Db;
        this.bwT = pfy.YM;
        this.LQ = pfy.ZMn;
        this.rpe = pfy.BPf;
        this.lK = pfy.fw;
        this.OR = pfy.eo;
        this.ixo = pfy.CJb;
        this.pst = pfy.ED;
        this.oD = pfy.bwT;
        this.fw.add(new com.bytedance.sdk.component.jK.jK.ax());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public id bwT() {
        try {
            if (this.bwT == null) {
                YM ym = this.jK;
                if (ym != null) {
                    ym.gb(1005, "not init !", null);
                    return this;
                }
            } else {
                String strGb = gb();
                if (TextUtils.isEmpty(strGb)) {
                    YM ym2 = this.jK;
                    if (ym2 != null) {
                        ym2.gb(2000, "url is empty", null);
                        return this;
                    }
                } else {
                    eo eoVarJK = this.bwT.jK();
                    if (!strGb.startsWith(d.v) && !strGb.startsWith(d.u) && eoVarJK != null) {
                        eoVarJK.gb(1006, "url is not validate ".concat(strGb));
                    }
                    ExecutorService executorServiceCzi = this.OR == null ? this.bwT.Czi() : null;
                    Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.jK.ax.ax.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.jK.jK.id idVar;
                            while (!ax.this.Db && (idVar = (com.bytedance.sdk.component.jK.jK.id) ax.this.fw.poll()) != null) {
                                try {
                                    if (ax.this.YM != null) {
                                        ax.this.YM.gb(idVar.gb(), ax.this);
                                    }
                                    idVar.gb(ax.this);
                                    if (ax.this.YM != null) {
                                        ax.this.YM.pFY(idVar.gb(), ax.this);
                                    }
                                } catch (Throwable th) {
                                    ax.this.gb(2000, th.getMessage(), th);
                                    if (ax.this.YM != null) {
                                        ax.this.YM.pFY(g.A, ax.this);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (ax.this.Db) {
                                ax.this.gb(1003, "canceled", null);
                            }
                        }
                    };
                    if (this.pst) {
                        runnable.run();
                        return this;
                    }
                    ExecutorService executorService = this.OR;
                    if (executorService != null) {
                        this.gb = executorService.submit(runnable);
                        return this;
                    }
                    if (executorServiceCzi != null) {
                        this.gb = executorServiceCzi.submit(runnable);
                        return this;
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return this;
    }

    public com.bytedance.sdk.component.jK.pFY BPf() {
        return this.lw;
    }

    public boolean CJb() {
        return this.ixo;
    }

    public int Czi() {
        return this.rpe;
    }

    public boolean Db() {
        return this.pn;
    }

    public String ED() {
        return LQ() + Rct();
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

    public com.bytedance.sdk.component.jK.Czi YM() {
        return this.eo;
    }

    public int ZMn() {
        return this.ED;
    }

    @Override // com.bytedance.sdk.component.jK.id
    public int ax() {
        return this.id;
    }

    public int cHk() {
        return this.lK;
    }

    public pn eo() {
        return this.oD;
    }

    public cHk fw() {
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

    public boolean kf() {
        return this.CJb;
    }

    public void pFY(String str) {
        WeakReference<ImageView> weakReference = this.Rct;
        if (weakReference != null && weakReference.get() != null) {
            this.Rct.get().setTag(1094453505, str);
        }
        this.ax = str;
    }

    public boolean pn() {
        return this.kf;
    }

    private com.bytedance.sdk.component.jK.pFY gb(pFY pfy) {
        if (pfy.kf != null) {
            return pfy.kf;
        }
        if (!TextUtils.isEmpty(pfy.pn)) {
            return com.bytedance.sdk.component.jK.ax.gb.gb.gb(new File(pfy.pn));
        }
        return com.bytedance.sdk.component.jK.ax.gb.gb.LQ();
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
        this.CJb = z;
    }

    public void gb(com.bytedance.sdk.component.jK.Czi czi) {
        this.eo = czi;
    }

    public void gb(int i) {
        this.ED = i;
    }

    public void gb(com.bytedance.sdk.component.jK.ax.gb gbVar) {
        this.Wm = gbVar;
    }

    public boolean gb(com.bytedance.sdk.component.jK.jK.id idVar) {
        if (this.Db) {
            return false;
        }
        return this.fw.add(idVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i, String str, Throwable th) {
        new com.bytedance.sdk.component.jK.jK.Ofk(i, str, th).gb(this);
        this.fw.clear();
    }
}
