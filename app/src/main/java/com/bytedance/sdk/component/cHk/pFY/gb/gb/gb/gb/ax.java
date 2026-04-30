package com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ax {
    private final Context gb;
    protected final List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> pFY = new ArrayList();
    private boolean ax = false;
    private final Runnable gq = new Runnable() { // from class: com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.gb.ax.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (ax.this) {
                try {
                    if (ax.this.pFY.isEmpty()) {
                        ax.this.ax = false;
                        return;
                    }
                    ArrayList arrayList = new ArrayList(ax.this.pFY);
                    ax.this.pFY.clear();
                    ax.this.ax = false;
                    ax.this.gq(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public abstract String pFY();

    private void gb() {
        if (this.ax) {
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.Czi.gb.gb().postDelayed(this.gq, com.bytedance.sdk.component.cHk.pFY.gb.Czi.gb.pFY());
        this.ax = true;
    }

    public void ax(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = this.pFY.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.cHk.pFY.gb.gq.gb next = it.next();
                if (next != null) {
                    String strAx = next.ax();
                    if (!TextUtils.isEmpty(strAx) && list.contains(strAx)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("DBInsertMemRepo", pFY() + "deleteMemList: " + th.getMessage());
        }
    }

    public Context jK() {
        return this.gb;
    }

    public ax(Context context) {
        this.gb = context;
    }

    public void gq(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.ax.gb(jK(), pFY(), list);
    }

    public synchronized void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar.Czi() != null && !TextUtils.isEmpty(gbVar.ax())) {
            this.pFY.add(gbVar);
            gb();
        }
    }
}
