package com.luck.picture.lib.adapter.holder;

import LIIiL.I1I;
import LIIiL.ILL;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class BasePreviewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f27582I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27583ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public LocalMedia f27584Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f7842IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL1Iii f7843IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public PhotoView f7844iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lLi1LL f7845lLi1LL;

    public interface IL1Iii {
        void I1I(String str);

        void IL1Iii();

        void ILil(LocalMedia localMedia);
    }

    public void ILL() {
    }

    public abstract void ILil(View view);

    public boolean Ilil() {
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract void mo7123IiL(LocalMedia localMedia);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void mo7124Ll1() {
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo7125L11I() {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo7126iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract void mo7128lLi1LL(LocalMedia localMedia, int i, int i2);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void mo7129il() {
    }

    public void IL1Iii(LocalMedia localMedia, int i) {
        this.f27584Ilil = localMedia;
        int[] iArrM7122IL = m7122IL(localMedia);
        int[] iArrILil = I1I.ILil(iArrM7122IL[0], iArrM7122IL[1]);
        mo7128lLi1LL(localMedia, iArrILil[0], iArrILil[1]);
        mo7121ILl(localMedia);
        m7127lIiI(localMedia);
        mo7126iILLL1();
        mo7123IiL(localMedia);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo7121ILl(LocalMedia localMedia) {
        if (this.f7845lLi1LL.f657LIll || this.f27583ILil >= this.f27582I1I || localMedia.getWidth() <= 0 || localMedia.getHeight() <= 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f7844iILLL1.getLayoutParams();
        layoutParams.width = this.f27583ILil;
        layoutParams.height = this.f7842IL;
        layoutParams.gravity = 17;
    }

    public void setOnPreviewEventListener(IL1Iii iL1Iii) {
        this.f7843IiL = iL1Iii;
    }

    public BasePreviewHolder(View view) {
        super(view);
        this.f7845lLi1LL = iILLL1.I1I().m1103IL();
        this.f27583ILil = LIIiL.lLi1LL.Ilil(view.getContext());
        this.f27582I1I = LIIiL.lLi1LL.m1935iILLL1(view.getContext());
        this.f7842IL = LIIiL.lLi1LL.m1932IL(view.getContext());
        this.f7844iILLL1 = (PhotoView) view.findViewById(R$id.preview_image);
        ILil(view);
    }

    public static BasePreviewHolder I1I(ViewGroup viewGroup, int i, int i2) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        if (i == 2) {
            return new PreviewVideoHolder(viewInflate);
        }
        if (i == 3) {
            return new PreviewAudioHolder(viewInflate);
        }
        return new PreviewImageHolder(viewInflate);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int[] m7122IL(LocalMedia localMedia) {
        if (localMedia.m7234ill() && localMedia.m7224Ll1() > 0 && localMedia.ILL() > 0) {
            return new int[]{localMedia.m7224Ll1(), localMedia.ILL()};
        }
        return new int[]{localMedia.getWidth(), localMedia.getHeight()};
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m7127lIiI(LocalMedia localMedia) {
        if (ILL.m1893ILl(localMedia.getWidth(), localMedia.getHeight())) {
            this.f7844iILLL1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            this.f7844iILLL1.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }
}
