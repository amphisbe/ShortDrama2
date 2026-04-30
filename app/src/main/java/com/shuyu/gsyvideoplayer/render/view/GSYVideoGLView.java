package com.shuyu.gsyvideoplayer.render.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import p050LL111l.lLi1LL;
import p200II.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GSYVideoGLView extends GLSurfaceView implements I11IIL1.IL1Iii, com.shuyu.gsyvideoplayer.render.view.IL1Iii, lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f14094I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public lLi1LL f14095IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public I1I f14096L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public I11IIL1.I1I f29263LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLi1LL.IL1Iii f14097LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float[] f14098iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IiLIl1I.IL1Iii f14099ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public I11IIL1.IL1Iii f14100lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Context f14101;

    public interface I1I {
        String IL1Iii(GLSurfaceView gLSurfaceView);
    }

    public class IL1Iii implements p200II.lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ File f29264IL1Iii;

        public IL1Iii(iILLL1 iilll1, File file) {
            this.f29264IL1Iii = file;
        }

        @Override // p200II.lLi1LL
        public void IL1Iii(Bitmap bitmap) {
            bitmap.getClass();
            p050LL111l.I1I.IL1Iii(bitmap, this.f29264IL1Iii);
            throw null;
        }
    }

    public class ILil implements I11IIL1.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f29266I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f29267IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f29268ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ lLi1LL.IL1Iii f29269Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ I11IIL1.I1I f14102IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ int f14103lLi1LL;

        public ILil(Context context, ViewGroup viewGroup, int i, I11IIL1.I1I i1i, lLi1LL.IL1Iii iL1Iii, int i2) {
            this.f29267IL1Iii = context;
            this.f29268ILil = viewGroup;
            this.f29266I1I = i;
            this.f14102IL = i1i;
            this.f29269Ilil = iL1Iii;
            this.f14103lLi1LL = i2;
        }

        @Override // I11IIL1.ILil
        public void IL1Iii(IiLIl1I.IL1Iii iL1Iii, String str, int i, boolean z) {
            if (z) {
                GSYVideoGLView.Ilil(this.f29267IL1Iii, this.f29268ILil, this.f29266I1I, this.f14102IL, this.f29269Ilil, iL1Iii.mo378IL(), iL1Iii.Ilil(), iL1Iii, this.f14103lLi1LL);
            }
        }
    }

    public GSYVideoGLView(Context context) {
        super(context);
        this.f14096L11 = new p1931L1il.IL1Iii();
        this.f14094I1L11L = 0;
        m9010lLi1LL(context);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public View getRenderView() {
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private void m9010lLi1LL(Context context) {
        this.f14101 = context;
        setEGLContextClientVersion(2);
        this.f14099ill = new IiLIl1I.ILil();
        this.f14095IIiI = new lLi1LL(this, this);
        this.f14099ill.m384lIlii(this);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void IL1Iii(p200II.lLi1LL lli1ll, boolean z) {
        if (lli1ll != null) {
            m9012L11I(lli1ll, z);
            m9014il();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public Bitmap ILil() {
        p050LL111l.ILil.m2120IL(getClass().getSimpleName() + " not support initCover now");
        return null;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public void mo9005IL(File file, boolean z, iILLL1 iilll1) {
        m9012L11I(new IL1Iii(iilll1, file), z);
        m9014il();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m9011IiL() {
        lLi1LL.IL1Iii iL1Iii = this.f14097LlIl;
        if (iL1Iii == null || this.f14094I1L11L != 1) {
            return;
        }
        try {
            int currentVideoWidth = iL1Iii.getCurrentVideoWidth();
            int currentVideoHeight = this.f14097LlIl.getCurrentVideoHeight();
            IiLIl1I.IL1Iii iL1Iii2 = this.f14099ill;
            if (iL1Iii2 != null) {
                iL1Iii2.m380Ll1(this.f14095IIiI.I1I());
                this.f14099ill.ILL(this.f14095IIiI.ILil());
                this.f14099ill.m387il(currentVideoWidth);
                this.f14099ill.m381L11I(currentVideoHeight);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m9012L11I(p200II.lLi1LL lli1ll, boolean z) {
        this.f14099ill.LlLI1(lli1ll, z);
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoHeight() {
        lLi1LL.IL1Iii iL1Iii = this.f14097LlIl;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getCurrentVideoWidth() {
        lLi1LL.IL1Iii iL1Iii = this.f14097LlIl;
        if (iL1Iii != null) {
            return iL1Iii.getCurrentVideoWidth();
        }
        return 0;
    }

    public I1I getEffect() {
        return this.f14096L11;
    }

    public I11IIL1.I1I getIGSYSurfaceListener() {
        return this.f29263LLL;
    }

    public float[] getMVPMatrix() {
        return this.f14098iI1iI;
    }

    public int getMode() {
        return this.f14094I1L11L;
    }

    public IiLIl1I.IL1Iii getRenderer() {
        return this.f14099ill;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarDen() {
        lLi1LL.IL1Iii iL1Iii = this.f14097LlIl;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarDen();
        }
        return 0;
    }

    @Override // p050LL111l.lLi1LL.IL1Iii
    public int getVideoSarNum() {
        lLi1LL.IL1Iii iL1Iii = this.f14097LlIl;
        if (iL1Iii != null) {
            return iL1Iii.getVideoSarNum();
        }
        return 0;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m9013iILLL1() {
        setRenderer(this.f14099ill);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f14094I1L11L != 1) {
            this.f14095IIiI.m2130IL(i, i2, (int) getRotation());
            setMeasuredDimension(this.f14095IIiI.I1I(), this.f14095IIiI.ILil());
        } else {
            super.onMeasure(i, i2);
            this.f14095IIiI.m2130IL(i, i2, (int) getRotation());
            m9011IiL();
        }
    }

    @Override // I11IIL1.IL1Iii
    public void onSurfaceAvailable(Surface surface) {
        I11IIL1.I1I i1i = this.f29263LLL;
        if (i1i != null) {
            i1i.onSurfaceAvailable(surface);
        }
    }

    public void setCustomRenderer(IiLIl1I.IL1Iii iL1Iii) {
        this.f14099ill = iL1Iii;
        iL1Iii.m384lIlii(this);
        m9011IiL();
    }

    public void setEffect(I1I i1i) {
        if (i1i != null) {
            this.f14096L11 = i1i;
            this.f14099ill.mo383lIiI(i1i);
        }
    }

    public void setGSYVideoGLRenderErrorListener(I11IIL1.ILil iLil) {
        this.f14099ill.Lil(iLil);
    }

    public void setMVPMatrix(float[] fArr) {
        if (fArr != null) {
            this.f14098iI1iI = fArr;
            this.f14099ill.m385llL1ii(fArr);
        }
    }

    public void setMode(int i) {
        this.f14094I1L11L = i;
    }

    public void setOnGSYSurfaceListener(I11IIL1.IL1Iii iL1Iii) {
        this.f14100lliiI1 = iL1Iii;
        this.f14099ill.m377ILl(iL1Iii);
    }

    public void setRenderTransform(Matrix matrix) {
        p050LL111l.ILil.m2120IL(getClass().getSimpleName() + " not support setRenderTransform now");
    }

    public void setVideoParamsListener(lLi1LL.IL1Iii iL1Iii) {
        this.f14097LlIl = iL1Iii;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m9014il() {
        this.f14099ill.iIi1();
    }

    public static GSYVideoGLView Ilil(Context context, ViewGroup viewGroup, int i, I11IIL1.I1I i1i, lLi1LL.IL1Iii iL1Iii, I1I i1i2, float[] fArr, IiLIl1I.IL1Iii iL1Iii2, int i2) {
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
        }
        GSYVideoGLView gSYVideoGLView = new GSYVideoGLView(context);
        if (iL1Iii2 != null) {
            gSYVideoGLView.setCustomRenderer(iL1Iii2);
        }
        gSYVideoGLView.setEffect(i1i2);
        gSYVideoGLView.setVideoParamsListener(iL1Iii);
        gSYVideoGLView.setRenderMode(i2);
        gSYVideoGLView.setIGSYSurfaceListener(i1i);
        gSYVideoGLView.setRotation(i);
        gSYVideoGLView.m9013iILLL1();
        gSYVideoGLView.setGSYVideoGLRenderErrorListener(new ILil(context, viewGroup, i, i1i, iL1Iii, i2));
        if (fArr != null && fArr.length == 16) {
            gSYVideoGLView.setMVPMatrix(fArr);
        } else if (i != 0) {
            android.opengl.Matrix.rotateM(gSYVideoGLView.getRenderer().Ilil(), 0, -i, 0.0f, 0.0f, 1.0f);
        }
        p169ll1111i.IL1Iii.IL1Iii(viewGroup, gSYVideoGLView);
        return gSYVideoGLView;
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void I1I() {
        requestLayout();
        onResume();
    }

    public int getSizeH() {
        return getHeight();
    }

    public int getSizeW() {
        return getWidth();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        IiLIl1I.IL1Iii iL1Iii = this.f14099ill;
        if (iL1Iii != null) {
            iL1Iii.m386lLi1LL();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLEffectFilter(I1I i1i) {
        setEffect(i1i);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLMVPMatrix(float[] fArr) {
        setMVPMatrix(fArr);
    }

    @Override // com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setGLRenderer(IiLIl1I.IL1Iii iL1Iii) {
        setCustomRenderer(iL1Iii);
    }

    public void setIGSYSurfaceListener(I11IIL1.I1I i1i) {
        setOnGSYSurfaceListener(this);
        this.f29263LLL = i1i;
    }

    @Override // android.opengl.GLSurfaceView, com.shuyu.gsyvideoplayer.render.view.IL1Iii
    public void setRenderMode(int i) {
        setMode(i);
    }

    public GSYVideoGLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14096L11 = new p1931L1il.IL1Iii();
        this.f14094I1L11L = 0;
        m9010lLi1LL(context);
    }
}
