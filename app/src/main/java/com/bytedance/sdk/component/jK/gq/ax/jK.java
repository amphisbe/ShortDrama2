package com.bytedance.sdk.component.jK.gq.ax;

import android.content.Context;
import com.bytedance.sdk.component.jK.CJb;
import com.bytedance.sdk.component.jK.Db;
import com.bytedance.sdk.component.jK.Rct;
import com.bytedance.sdk.component.jK.ZMn;
import com.bytedance.sdk.component.jK.eo;
import com.bytedance.sdk.component.jK.fw;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK implements Db {
    private com.bytedance.sdk.component.jK.pFY Czi;
    private boolean LQ;
    private CJb Ofk;
    private com.bytedance.sdk.component.jK.gq ax;
    private com.bytedance.sdk.component.jK.ax cHk;
    private Rct gb;
    private ZMn gq;
    private eo id;
    private fw jK;
    private ExecutorService pFY;

    public static class gb {
        private com.bytedance.sdk.component.jK.pFY Czi;
        private boolean LQ;
        private CJb Ofk;
        private com.bytedance.sdk.component.jK.gq ax;
        private com.bytedance.sdk.component.jK.ax cHk;
        private Rct gb;
        private ZMn gq;
        private eo id;
        private fw jK;
        private ExecutorService pFY;

        public gb gb(com.bytedance.sdk.component.jK.pFY pfy) {
            this.Czi = pfy;
            return this;
        }

        public gb gb(eo eoVar) {
            this.id = eoVar;
            return this;
        }

        public gb gb(CJb cJb) {
            this.Ofk = cJb;
            return this;
        }

        public gb gb(com.bytedance.sdk.component.jK.gq gqVar) {
            this.ax = gqVar;
            return this;
        }

        public gb gb(boolean z) {
            this.LQ = z;
            return this;
        }

        public jK gb() {
            return new jK(this);
        }
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public Rct gb() {
        return this.gb;
    }

    private jK(gb gbVar) {
        this.gb = gbVar.gb;
        this.pFY = gbVar.pFY;
        this.ax = gbVar.ax;
        this.gq = gbVar.gq;
        this.jK = gbVar.jK;
        this.cHk = gbVar.cHk;
        this.Czi = gbVar.Czi;
        this.Ofk = gbVar.Ofk;
        this.id = gbVar.id;
        this.LQ = gbVar.LQ;
    }

    public static jK gb(Context context) {
        return new gb().gb();
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public com.bytedance.sdk.component.jK.ax Czi() {
        return this.cHk;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public boolean LQ() {
        return this.LQ;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public com.bytedance.sdk.component.jK.pFY Ofk() {
        return this.Czi;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public CJb ax() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public fw cHk() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public com.bytedance.sdk.component.jK.gq gq() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public eo id() {
        return this.id;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public ZMn jK() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.jK.Db
    public ExecutorService pFY() {
        return this.pFY;
    }
}
