package com.shuyu.gsyvideoplayer.render.view;

import android.graphics.Bitmap;
import android.view.View;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import java.io.File;
import p200II.iILLL1;
import p200II.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface IL1Iii {
    void I1I();

    void IL1Iii(lLi1LL lli1ll, boolean z);

    Bitmap ILil();

    /* JADX INFO: renamed from: I丨L */
    void mo9005IL(File file, boolean z, iILLL1 iilll1);

    View getRenderView();

    void setGLEffectFilter(GSYVideoGLView.I1I i1i);

    void setGLMVPMatrix(float[] fArr);

    void setGLRenderer(IiLIl1I.IL1Iii iL1Iii);

    void setRenderMode(int i);
}
