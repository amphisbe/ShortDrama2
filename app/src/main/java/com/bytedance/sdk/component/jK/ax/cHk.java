package com.bytedance.sdk.component.jK.ax;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.jK.CJb;
import com.bytedance.sdk.component.jK.Db;
import com.bytedance.sdk.component.jK.Rct;
import com.bytedance.sdk.component.jK.ZMn;
import com.bytedance.sdk.component.jK.eo;
import com.bytedance.sdk.component.jK.fw;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class cHk {
    private Rct Czi;
    private ExecutorService Ofk;
    private com.bytedance.sdk.component.jK.gq cHk;
    private final Db pFY;
    private Map<String, List<ax>> gb = new ConcurrentHashMap();
    private Map<String, ZMn> ax = new HashMap();
    private Map<String, fw> gq = new HashMap();
    private Map<String, com.bytedance.sdk.component.jK.ax> jK = new HashMap();

    private com.bytedance.sdk.component.jK.ax cHk(com.bytedance.sdk.component.jK.pFY pfy) {
        com.bytedance.sdk.component.jK.ax axVarCzi = this.pFY.Czi();
        return axVarCzi != null ? axVarCzi : new com.bytedance.sdk.component.jK.ax.gb.gb.pFY(pfy.Ofk(), pfy.gb(), Czi());
    }

    private ZMn gq(com.bytedance.sdk.component.jK.pFY pfy) {
        ZMn zMnJK = this.pFY.jK();
        return zMnJK != null ? com.bytedance.sdk.component.jK.ax.gb.pFY.gb.gb(zMnJK) : com.bytedance.sdk.component.jK.ax.gb.pFY.gb.gb(pfy.pFY());
    }

    private fw jK(com.bytedance.sdk.component.jK.pFY pfy) {
        fw fwVarCHk = this.pFY.cHk();
        return fwVarCHk != null ? fwVarCHk : com.bytedance.sdk.component.jK.ax.gb.pFY.jK.gb(pfy.pFY());
    }

    public Collection<com.bytedance.sdk.component.jK.ax> ax() {
        return this.jK.values();
    }

    public Collection<ZMn> gb() {
        return this.ax.values();
    }

    public Collection<fw> pFY() {
        return this.gq.values();
    }

    private ExecutorService Is() {
        ExecutorService executorServicePFY = this.pFY.pFY();
        return executorServicePFY != null ? executorServicePFY : com.bytedance.sdk.component.jK.gb.ax.gb();
    }

    private Rct LQ() {
        Rct rctGb = this.pFY.gb();
        return rctGb != null ? rctGb : com.bytedance.sdk.component.jK.gb.pFY.gb();
    }

    private com.bytedance.sdk.component.jK.gq id() {
        com.bytedance.sdk.component.jK.gq gqVarGq = this.pFY.gq();
        return gqVarGq == null ? new com.bytedance.sdk.component.jK.pFY.gb() : gqVarGq;
    }

    public ExecutorService Czi() {
        ExecutorService executorServiceGb;
        CJb cJbAx = this.pFY.ax();
        if (cJbAx != null && (executorServiceGb = cJbAx.gb()) != null) {
            return executorServiceGb;
        }
        if (this.Ofk == null) {
            this.Ofk = Is();
        }
        return this.Ofk;
    }

    public Map<String, List<ax>> Ofk() {
        return this.gb;
    }

    public com.bytedance.sdk.component.jK.ax ax(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.ax.gb.gb.LQ();
        }
        String string = pfy.Ofk().toString();
        com.bytedance.sdk.component.jK.ax axVar = this.jK.get(string);
        if (axVar != null) {
            return axVar;
        }
        com.bytedance.sdk.component.jK.ax axVarCHk = cHk(pfy);
        this.jK.put(string, axVarCHk);
        return axVarCHk;
    }

    public ZMn gb(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.ax.gb.gb.LQ();
        }
        String string = pfy.Ofk().toString();
        ZMn zMn = this.ax.get(string);
        if (zMn != null) {
            return zMn;
        }
        ZMn zMnGq = gq(pfy);
        this.ax.put(string, zMnGq);
        return zMnGq;
    }

    public fw pFY(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.ax.gb.gb.LQ();
        }
        String string = pfy.Ofk().toString();
        fw fwVar = this.gq.get(string);
        if (fwVar != null) {
            return fwVar;
        }
        fw fwVarJK = jK(pfy);
        this.gq.put(string, fwVarJK);
        return fwVarJK;
    }

    public cHk(Context context, Db db) {
        this.pFY = (Db) Czi.gb(db);
        com.bytedance.sdk.component.jK.ax.gb.gb.gb(context, db.Ofk());
    }

    public Rct cHk() {
        if (this.Czi == null) {
            this.Czi = LQ();
        }
        return this.Czi;
    }

    public eo jK() {
        Db db = this.pFY;
        if (db != null) {
            return db.id();
        }
        return null;
    }

    public com.bytedance.sdk.component.jK.gq gq() {
        if (this.cHk == null) {
            this.cHk = id();
        }
        return this.cHk;
    }

    public com.bytedance.sdk.component.jK.ax gb(String str) {
        return ax(com.bytedance.sdk.component.jK.ax.gb.gb.gb(new File(str)));
    }

    public com.bytedance.sdk.component.jK.ax.pFY.gb gb(ax axVar) {
        ImageView.ScaleType scaleTypeGq = axVar.gq();
        if (scaleTypeGq == null) {
            scaleTypeGq = com.bytedance.sdk.component.jK.ax.pFY.gb.gb;
        }
        ImageView.ScaleType scaleType = scaleTypeGq;
        Bitmap.Config configIs = axVar.Is();
        if (configIs == null) {
            configIs = com.bytedance.sdk.component.jK.ax.pFY.gb.pFY;
        }
        return new com.bytedance.sdk.component.jK.ax.pFY.gb(axVar.pFY(), axVar.ax(), scaleType, configIs, axVar.cHk(), axVar.Czi());
    }
}
