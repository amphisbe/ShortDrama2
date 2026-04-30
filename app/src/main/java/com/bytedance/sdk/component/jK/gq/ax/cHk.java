package com.bytedance.sdk.component.jK.gq.ax;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.jK.CJb;
import com.bytedance.sdk.component.jK.Db;
import com.bytedance.sdk.component.jK.ZMn;
import com.bytedance.sdk.component.jK.eo;
import com.bytedance.sdk.component.jK.fw;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class cHk {
    private ExecutorService Czi;
    private ExecutorService Ofk;
    private volatile ZMn ax;
    private com.bytedance.sdk.component.jK.gq cHk;
    private volatile fw gq;
    private Context id;
    private final Db pFY;
    private Map<String, List<ax>> gb = new ConcurrentHashMap();
    private Map<String, com.bytedance.sdk.component.jK.ax> jK = new ConcurrentHashMap();

    private com.bytedance.sdk.component.jK.ax gq(com.bytedance.sdk.component.jK.pFY pfy) {
        com.bytedance.sdk.component.jK.ax axVarCzi = this.pFY.Czi();
        return axVarCzi != null ? axVarCzi : new com.bytedance.sdk.component.jK.gq.ax.gb.gb.pFY(pfy.Ofk(), pfy.gb());
    }

    public Collection<com.bytedance.sdk.component.jK.ax> ax() {
        return this.jK.values();
    }

    public Context gb() {
        return this.id;
    }

    public fw pFY() {
        return this.gq;
    }

    private ExecutorService Is() {
        ExecutorService executorServicePFY = this.pFY.pFY();
        return executorServicePFY != null ? executorServicePFY : com.bytedance.sdk.component.jK.gq.gb.pFY.gb();
    }

    private com.bytedance.sdk.component.jK.gq LQ() {
        com.bytedance.sdk.component.jK.gq gqVarGq = this.pFY.gq();
        return gqVarGq == null ? new com.bytedance.sdk.component.jK.pFY.gb() : gqVarGq;
    }

    public boolean Czi() {
        Db db = this.pFY;
        if (db != null) {
            return db.LQ();
        }
        return false;
    }

    public ExecutorService Ofk() {
        ExecutorService executorServicePFY;
        CJb cJbAx = this.pFY.ax();
        if (cJbAx != null && (executorServicePFY = cJbAx.pFY()) != null) {
            return executorServicePFY;
        }
        if (this.Ofk == null) {
            this.Ofk = com.bytedance.sdk.component.jK.gq.gb.pFY.gb();
        }
        return this.Ofk;
    }

    public com.bytedance.sdk.component.jK.ax ax(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.gq.ax.gb.pFY.LQ();
        }
        String string = pfy.Ofk().toString();
        com.bytedance.sdk.component.jK.ax axVar = this.jK.get(string);
        if (axVar != null) {
            return axVar;
        }
        com.bytedance.sdk.component.jK.ax axVarGq = gq(pfy);
        this.jK.put(string, axVarGq);
        return axVarGq;
    }

    public eo cHk() {
        Db db = this.pFY;
        if (db != null) {
            return db.id();
        }
        return null;
    }

    public ZMn gb(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.gq.ax.gb.pFY.LQ();
        }
        if (this.ax == null) {
            synchronized (com.bytedance.sdk.component.jK.gq.ax.gb.pFY.ax.class) {
                try {
                    if (this.ax == null) {
                        this.ax = new com.bytedance.sdk.component.jK.gq.ax.gb.pFY.ax(new com.bytedance.sdk.component.jK.gq.ax.gb.pFY.gb(pfy.pFY(), pfy.ax()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.ax;
    }

    public Map<String, List<ax>> id() {
        return this.gb;
    }

    public ExecutorService jK() {
        ExecutorService executorServiceGb;
        CJb cJbAx = this.pFY.ax();
        if (cJbAx != null && (executorServiceGb = cJbAx.gb()) != null) {
            return executorServiceGb;
        }
        if (this.Czi == null) {
            this.Czi = Is();
        }
        return this.Czi;
    }

    public fw pFY(com.bytedance.sdk.component.jK.pFY pfy) {
        if (pfy == null) {
            pfy = com.bytedance.sdk.component.jK.gq.ax.gb.pFY.LQ();
        }
        if (this.gq == null) {
            synchronized (com.bytedance.sdk.component.jK.gq.ax.gb.pFY.pFY.class) {
                try {
                    if (this.gq == null) {
                        this.gq = new com.bytedance.sdk.component.jK.gq.ax.gb.pFY.pFY(pfy.pFY(), pfy.gq());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.gq;
    }

    public cHk(Context context, Db db) {
        this.pFY = (Db) Czi.gb(db);
        this.id = context;
        com.bytedance.sdk.component.jK.gq.ax.gb.pFY.gb(context, db.Ofk());
    }

    public com.bytedance.sdk.component.jK.gq gq() {
        if (this.cHk == null) {
            this.cHk = LQ();
        }
        return this.cHk;
    }

    public com.bytedance.sdk.component.jK.ax gb(String str) {
        return ax(com.bytedance.sdk.component.jK.gq.ax.gb.pFY.gb(new File(str)));
    }

    public com.bytedance.sdk.component.jK.gq.ax.pFY.pFY gb(ax axVar) {
        ImageView.ScaleType scaleTypeGq = axVar.gq();
        if (scaleTypeGq == null) {
            scaleTypeGq = com.bytedance.sdk.component.jK.gq.ax.pFY.pFY.gb;
        }
        ImageView.ScaleType scaleType = scaleTypeGq;
        Bitmap.Config configIs = axVar.Is();
        if (configIs == null) {
            configIs = com.bytedance.sdk.component.jK.gq.ax.pFY.pFY.pFY;
        }
        return new com.bytedance.sdk.component.jK.gq.ax.pFY.pFY(axVar.pFY(), axVar.ax(), scaleType, configIs, axVar.cHk(), axVar.Czi());
    }
}
