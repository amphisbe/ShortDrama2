package com.luck.picture.lib.adapter.holder;

import LIIiL.L11I;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.entity.LocalMedia;
import p262lILiL.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class PreviewVideoHolder extends BasePreviewHolder {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public View f27600ILL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f7901Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ImageView f7902L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final LliLiLl.IL f7903lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ProgressBar f7904il;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewVideoHolder previewVideoHolder = PreviewVideoHolder.this;
            if (previewVideoHolder.f7845lLi1LL.f692IillIi) {
                previewVideoHolder.m7161lIlii();
            } else {
                previewVideoHolder.I11L();
            }
        }
    }

    public class IL1Iii implements ILL {
        public IL1Iii() {
        }

        @Override // p262lILiL.ILL
        public void IL1Iii(View view, float f, float f2) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewVideoHolder.this.f7843IiL;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii();
            }
        }
    }

    public class ILil implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7906ill;

        public ILil(LocalMedia localMedia) {
            this.f7906ill = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            BasePreviewHolder.IL1Iii iL1Iii = PreviewVideoHolder.this.f7843IiL;
            if (iL1Iii == null) {
                return false;
            }
            iL1Iii.ILil(this.f7906ill);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewVideoHolder$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {
        public IL() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewVideoHolder previewVideoHolder = PreviewVideoHolder.this;
            if (previewVideoHolder.f7845lLi1LL.f692IillIi) {
                previewVideoHolder.m7161lIlii();
                return;
            }
            BasePreviewHolder.IL1Iii iL1Iii = previewVideoHolder.f7843IiL;
            if (iL1Iii != null) {
                iL1Iii.IL1Iii();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewVideoHolder$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements LliLiLl.IL {
        public lLi1LL() {
        }

        @Override // LliLiLl.IL
        public void I1I() {
            PreviewVideoHolder.this.I11li1();
        }

        @Override // LliLiLl.IL
        public void IL1Iii() {
            PreviewVideoHolder.this.m7160lL();
        }

        @Override // LliLiLl.IL
        public void ILil() {
            PreviewVideoHolder.this.I11li1();
        }
    }

    public final void I11li1() {
        this.f7901Ll1 = false;
        this.f7902L11I.setVisibility(0);
        this.f7904il.setVisibility(8);
        this.f7844iILLL1.setVisibility(0);
        this.f27600ILL.setVisibility(8);
        BasePreviewHolder.IL1Iii iL1Iii = this.f7843IiL;
        if (iL1Iii != null) {
            iL1Iii.I1I(null);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void ILil(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m7160lL() {
        this.f7904il.setVisibility(8);
        this.f7902L11I.setVisibility(8);
        this.f7844iILLL1.setVisibility(8);
        this.f27600ILL.setVisibility(0);
    }

    public void I11L() {
        p026I1L.lLi1LL lli1ll = this.f7845lLi1LL;
        if (lli1ll.f21890lLIL1) {
            L11I.IL1Iii(this.itemView.getContext(), this.f27584Ilil.m7229iILLL1());
            return;
        }
        if (this.f27600ILL == null) {
            throw new NullPointerException("VideoPlayer cannot be empty,Please implement " + p136iiIiiL.lLi1LL.class);
        }
        if (lli1ll.f658Li1IL1 != null) {
            this.f7904il.setVisibility(0);
            this.f7902L11I.setVisibility(8);
            this.f7843IiL.I1I(this.f27584Ilil.m7241lIlii());
            this.f7901Ll1 = true;
            this.f7845lLi1LL.f658Li1IL1.ILil(this.f27600ILL, this.f27584Ilil);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void ILL() {
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        if (lli1ll != null) {
            lli1ll.removePlayListener(this.f7903lIiI);
            this.f7845lLi1LL.f658Li1IL1.IL1Iii(this.f27600ILL);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public boolean Ilil() {
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        return lli1ll != null && lli1ll.mo11071IL(this.f27600ILL);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: I丨iL */
    public void mo7123IiL(LocalMedia localMedia) {
        this.f7844iILLL1.setOnLongClickListener(new ILil(localMedia));
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo7125L11I() {
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        if (lli1ll != null) {
            lli1ll.I1I(this.f27600ILL);
            this.f7845lLi1LL.f658Li1IL1.addPlayListener(this.f7903lIiI);
        }
    }

    public void iIi1() {
        this.f7902L11I.setVisibility(0);
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        if (lli1ll != null) {
            lli1ll.mo11072IiL(this.f27600ILL);
        }
    }

    public final void iIlLiL() {
        this.f7902L11I.setVisibility(8);
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        if (lli1ll != null) {
            lli1ll.mo11076lLi1LL(this.f27600ILL);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo7126iILLL1() {
        this.f7844iILLL1.setOnViewTapListener(new IL1Iii());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m7161lIlii() {
        if (!this.f7901Ll1) {
            I11L();
        } else if (Ilil()) {
            iIi1();
        } else {
            iIlLiL();
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo7128lLi1LL(LocalMedia localMedia, int i, int i2) {
        this.f7845lLi1LL.getClass();
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: 丨il */
    public void mo7129il() {
        p136iiIiiL.lLi1LL lli1ll = this.f7845lLi1LL.f658Li1IL1;
        if (lli1ll != null) {
            lli1ll.mo11074iILLL1(this.f27600ILL);
            this.f7845lLi1LL.f658Li1IL1.removePlayListener(this.f7903lIiI);
        }
        I11li1();
    }

    public PreviewVideoHolder(View view) {
        int i;
        super(view);
        this.f7901Ll1 = false;
        this.f7903lIiI = new lLi1LL();
        this.f7902L11I = (ImageView) view.findViewById(R$id.iv_play_video);
        this.f7904il = (ProgressBar) view.findViewById(R$id.progress);
        ImageView imageView = this.f7902L11I;
        if (this.f7845lLi1LL.f657LIll) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        p026I1L.lLi1LL lli1ll = this.f7845lLi1LL;
        if (lli1ll.f658Li1IL1 == null) {
            lli1ll.f658Li1IL1 = new p136iiIiiL.I1I();
        }
        View viewIlil = this.f7845lLi1LL.f658Li1IL1.Ilil(view.getContext());
        this.f27600ILL = viewIlil;
        if (viewIlil != null) {
            if (viewIlil.getLayoutParams() == null) {
                this.f27600ILL.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.indexOfChild(this.f27600ILL) != -1) {
                viewGroup.removeView(this.f27600ILL);
            }
            viewGroup.addView(this.f27600ILL, 0);
            this.f27600ILL.setVisibility(8);
            return;
        }
        throw new NullPointerException("onCreateVideoPlayer cannot be empty,Please implement " + p136iiIiiL.lLi1LL.class);
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    public void IL1Iii(LocalMedia localMedia, int i) {
        super.IL1Iii(localMedia, i);
        mo7121ILl(localMedia);
        this.f7902L11I.setOnClickListener(new I1I());
        this.itemView.setOnClickListener(new IL());
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo7121ILl(LocalMedia localMedia) {
        super.mo7121ILl(localMedia);
        if (!this.f7845lLi1LL.f657LIll && this.f27583ILil < this.f27582I1I) {
            ViewGroup.LayoutParams layoutParams = this.f27600ILL.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = this.f27583ILil;
                layoutParams2.height = this.f7842IL;
                layoutParams2.gravity = 17;
                return;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.width = this.f27583ILil;
                layoutParams3.height = this.f7842IL;
                layoutParams3.addRule(13);
                return;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams4.width = this.f27583ILil;
                layoutParams4.height = this.f7842IL;
                layoutParams4.gravity = 17;
                return;
            }
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams5).width = this.f27583ILil;
                ((ViewGroup.MarginLayoutParams) layoutParams5).height = this.f7842IL;
                layoutParams5.topToTop = 0;
                layoutParams5.bottomToBottom = 0;
            }
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BasePreviewHolder
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo7124Ll1() {
        if (Ilil()) {
            iIi1();
        } else {
            iIlLiL();
        }
    }
}
