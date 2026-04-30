package com.bytedance.sdk.component.cHk.gb.gb.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ax {
    private static int ax = 20;
    private boolean Ofk;
    private final Context gb;
    private boolean jK;
    protected final List<com.bytedance.sdk.component.cHk.gb.gq.gb> pFY = new ArrayList();
    private final List<com.bytedance.sdk.component.cHk.gb.gq.gb> gq = new ArrayList();
    private boolean cHk = false;
    private volatile boolean Czi = false;
    private final Runnable id = new Runnable() { // from class: com.bytedance.sdk.component.cHk.gb.gb.gb.gb.ax.1
        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (ax.this) {
                try {
                    ax.this.Czi = false;
                    if (ax.this.pFY.isEmpty()) {
                        ax.this.cHk = false;
                        return;
                    }
                    if (ax.this.jK) {
                        Iterator<com.bytedance.sdk.component.cHk.gb.gq.gb> it = ax.this.pFY.iterator();
                        while (it.hasNext()) {
                            ax.this.gq.add(it.next());
                        }
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(ax.this.pFY);
                    }
                    ax.this.pFY.clear();
                    ax.this.cHk = false;
                    if (arrayList != null) {
                        ax.this.gq(arrayList);
                        return;
                    }
                    ax axVar = ax.this;
                    axVar.gq(axVar.gq);
                    ax.this.gq.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public synchronized void ax(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    Iterator<com.bytedance.sdk.component.cHk.gb.gq.gb> it = this.pFY.iterator();
                    while (it.hasNext()) {
                        com.bytedance.sdk.component.cHk.gb.gq.gb next = it.next();
                        if (next != null) {
                            String strAx = next.ax();
                            if (!TextUtils.isEmpty(strAx) && list.contains(strAx)) {
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    pFY();
                    th.getMessage();
                }
            }
        }
    }

    public long cHk() {
        return 10000L;
    }

    public abstract String pFY();

    public Context jK() {
        return this.gb;
    }

    public ax(Context context) {
        this.Ofk = true;
        this.gb = context;
        try {
            com.bytedance.sdk.component.cHk.gb.jK jKVarYM = Ofk.Czi().YM();
            if (jKVarYM != null) {
                this.Ofk = jKVarYM.YM();
                this.jK = jKVarYM.ZMn();
                ax = jKVarYM.fw();
            }
            CJb.gb("DBInsertMemRepo", "enableOpt:" + this.Ofk + ",BATCH_SIZE:" + ax, Boolean.valueOf(this.jK));
        } catch (Throwable unused) {
        }
    }

    private void gb() {
        if (!this.cHk) {
            com.bytedance.sdk.component.cHk.gb.Czi.gb.gb().postDelayed(this.id, this.jK ? cHk() : com.bytedance.sdk.component.cHk.gb.Czi.gb.pFY());
            this.cHk = true;
        }
        if (this.Ofk && this.pFY.size() >= ax && !this.Czi) {
            com.bytedance.sdk.component.cHk.gb.Czi.gb.gb().removeCallbacks(this.id);
            com.bytedance.sdk.component.cHk.gb.Czi.gb.gb().post(this.id);
            this.cHk = true;
            this.Czi = true;
        }
    }

    public void gq(List<com.bytedance.sdk.component.cHk.gb.gq.gb> list) {
        com.bytedance.sdk.component.cHk.gb.gb.gb.ax.gb(jK(), pFY(), list);
    }

    public synchronized void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar) {
        if (gbVar.Czi() != null && !TextUtils.isEmpty(gbVar.ax())) {
            this.pFY.add(gbVar);
            gb();
        }
    }
}
