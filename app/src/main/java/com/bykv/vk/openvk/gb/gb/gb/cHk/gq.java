package com.bykv.vk.openvk.gb.gb.gb.cHk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.bykv.vk.openvk.gb.gb.gb.cHk.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends TextureView implements TextureView.SurfaceTextureListener, pFY {
    private gb gb;
    private pFY.gb pFY;

    public gq(Context context) {
        this(context, null);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public void gb(gb gbVar) {
        this.gb = gbVar;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    public gq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        gb gbVar = this.gb;
        if (gbVar != null) {
            gbVar.gb(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.gb(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        gb gbVar = this.gb;
        if (gbVar != null) {
            gbVar.pFY(surfaceTexture);
        }
    }

    public void setWindowVisibilityChangedListener(pFY.gb gbVar) {
        this.pFY = gbVar;
    }

    @Override // com.bykv.vk.openvk.gb.gb.gb.cHk.pFY
    public void gb(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i2;
        layoutParams.width = i;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }
}
