package p169ll1111i;

import I11IIL1.I1I;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.render.view.GSYSurfaceView;
import com.shuyu.gsyvideoplayer.render.view.GSYTextureView;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import p050LL111l.IL;
import p050LL111l.lLi1LL;
import p200II.iILLL1;
import p200II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public com.shuyu.gsyvideoplayer.render.view.IL1Iii f31483IL1Iii;

    public int I1I() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.getRenderView().getHeight();
        }
        return 0;
    }

    public void ILL(File file, boolean z, iILLL1 iilll1) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.mo9005IL(file, z, iilll1);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13445ILl(IiLIl1I.IL1Iii iL1Iii) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii2 = this.f31483IL1Iii;
        if (iL1Iii2 != null) {
            iL1Iii2.setGLRenderer(iL1Iii);
        }
    }

    public View Ilil() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.getRenderView();
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ViewGroup.LayoutParams m13446IL() {
        return this.f31483IL1Iii.getRenderView().getLayoutParams();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Bitmap m13447IiL() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.ILil();
        }
        return null;
    }

    public void Lil(ViewGroup.LayoutParams layoutParams) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.getRenderView().setLayoutParams(layoutParams);
        }
    }

    public void LlLI1(float[] fArr) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.setGLMVPMatrix(fArr);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m13448Ll1(GSYVideoGLView.I1I i1i) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.setGLEffectFilter(i1i);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m13449L11I() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.I1I();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13450iILLL1() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.getRenderView().getWidth();
        }
        return 0;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m13451lIiI(int i) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.setRenderMode(i);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m13452lIlii(lLi1LL lli1ll, boolean z) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(lli1ll, z);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m13453llL1ii(float f) {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.getRenderView().setRotation(f);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m13454il() {
        com.shuyu.gsyvideoplayer.render.view.IL1Iii iL1Iii = this.f31483IL1Iii;
        if (iL1Iii != null) {
            iL1Iii.getRenderView().requestLayout();
        }
    }

    public static void IL1Iii(ViewGroup viewGroup, View view) {
        int iM13444lLi1LL = m13444lLi1LL();
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM13444lLi1LL, iM13444lLi1LL);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM13444lLi1LL, iM13444lLi1LL);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m13444lLi1LL() {
        if (IL.I1I() != 0) {
            return -2;
        }
        return -1;
    }

    public void ILil(Context context, ViewGroup viewGroup, int i, I1I i1i, lLi1LL.IL1Iii iL1Iii, GSYVideoGLView.I1I i1i2, float[] fArr, IiLIl1I.IL1Iii iL1Iii2, int i2) {
        if (IL.IL1Iii() == 1) {
            this.f31483IL1Iii = GSYSurfaceView.Ilil(context, viewGroup, i, i1i, iL1Iii);
        } else if (IL.IL1Iii() == 2) {
            this.f31483IL1Iii = GSYVideoGLView.Ilil(context, viewGroup, i, i1i, iL1Iii, i1i2, fArr, iL1Iii2, i2);
        } else {
            this.f31483IL1Iii = GSYTextureView.Ilil(context, viewGroup, i, i1i, iL1Iii);
        }
    }
}
