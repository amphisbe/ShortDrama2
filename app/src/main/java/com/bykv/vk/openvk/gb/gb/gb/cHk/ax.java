package com.bykv.vk.openvk.gb.gb.gb.cHk;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.gb.gb.gb.cHk.pFY;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends jK implements SurfaceHolder.Callback, pFY {
    private static final ArrayList<cHk> ax = new ArrayList<>();
    private WeakReference<gb> gb;
    private pFY.gb gq;
    private cHk pFY;

    private void gb() {
        cHk chk = new cHk(this);
        this.pFY = chk;
        ax.add(chk);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public View getView() {
        return this;
    }

    public void setWindowVisibilityChangedListener(pFY.gb gbVar) {
        this.gq = gbVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        WeakReference<gb> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().gb(surfaceHolder, i, i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<gb> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().gb(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<gb> weakReference = this.gb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.gb.get().pFY(surfaceHolder);
    }

    public ax(Context context) {
        super(context);
        gb();
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public void gb(gb gbVar) {
        this.gb = new WeakReference<>(gbVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<cHk> it = ax.iterator();
        while (it.hasNext()) {
            cHk next = it.next();
            if (next != null && next.gb() == null) {
                holder.removeCallback(next);
                it.remove();
            }
        }
        holder.addCallback(this.pFY);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public void gb(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }
}
