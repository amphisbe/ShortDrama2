package com.luck.picture.lib.adapter.holder;

import LIIiL.iIlLiL;
import LIIiL.lIlii;
import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.entity.LocalMedia;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BaseRecyclerMediaHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public TextView f27585I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public ColorFilter f27586ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ImageView f27587ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Context f27588Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public View f7846IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f7847IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public PictureImageGridAdapter.ILil f7848Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ColorFilter f7849L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f7850iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public lLi1LL f7851lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ColorFilter f7852il;

    public class I1I implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f7853ill;

        public I1I(int i) {
            this.f7853ill = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (BaseRecyclerMediaHolder.this.f7848Ll1 == null) {
                return false;
            }
            BaseRecyclerMediaHolder.this.f7848Ll1.mo7038IL(view, this.f7853ill);
            return false;
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseRecyclerMediaHolder.this.f7846IL.performClick();
        }
    }

    public class ILil implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7857ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f7858;

        public ILil(LocalMedia localMedia, int i) {
            this.f7857ill = localMedia;
            this.f7858 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iIL1Iii;
            if (this.f7857ill.m7226iI1iI() || BaseRecyclerMediaHolder.this.f7848Ll1 == null || (iIL1Iii = BaseRecyclerMediaHolder.this.f7848Ll1.IL1Iii(BaseRecyclerMediaHolder.this.f27585I1I, this.f7858, this.f7857ill)) == -1) {
                return;
            }
            if (iIL1Iii == 0) {
                lLi1LL lli1ll = BaseRecyclerMediaHolder.this.f7851lLi1LL;
                if (lli1ll.f6901iIl) {
                    lli1ll.getClass();
                    LIIiL.ILil.ILil(BaseRecyclerMediaHolder.this.f27587ILil);
                }
            } else if (iIL1Iii == 1) {
                lLi1LL lli1ll2 = BaseRecyclerMediaHolder.this.f7851lLi1LL;
                if (lli1ll2.f6901iIl) {
                    lli1ll2.getClass();
                }
            }
            BaseRecyclerMediaHolder baseRecyclerMediaHolder = BaseRecyclerMediaHolder.this;
            baseRecyclerMediaHolder.m7133il(baseRecyclerMediaHolder.m7132iILLL1(this.f7857ill));
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7860ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f7861;

        public IL(LocalMedia localMedia, int i) {
            this.f7860ill = localMedia;
            this.f7861 = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        
            if (r4.f697il != 1) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onClick(android.view.View r4) {
            /*
                r3 = this;
                com.luck.picture.lib.entity.LocalMedia r4 = r3.f7860ill
                boolean r4 = r4.m7226iI1iI()
                if (r4 != 0) goto L78
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                com.luck.picture.lib.adapter.PictureImageGridAdapter$ILil r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.IL1Iii(r4)
                if (r4 != 0) goto L11
                goto L78
            L11:
                com.luck.picture.lib.entity.LocalMedia r4 = r3.f7860ill
                java.lang.String r4 = r4.m7252lL()
                boolean r4 = p026I1L.I1I.m1089IiL(r4)
                if (r4 == 0) goto L25
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                I丨1L.l丨Li1LL r4 = r4.f7851lLi1LL
                boolean r4 = r4.f679l1IIi1
                if (r4 != 0) goto L67
            L25:
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                I丨1L.l丨Li1LL r4 = r4.f7851lLi1LL
                boolean r4 = r4.f21859I1I
                if (r4 != 0) goto L67
                com.luck.picture.lib.entity.LocalMedia r4 = r3.f7860ill
                java.lang.String r4 = r4.m7252lL()
                boolean r4 = p026I1L.I1I.m1091L11I(r4)
                r0 = 1
                if (r4 == 0) goto L46
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                I丨1L.l丨Li1LL r4 = r4.f7851lLi1LL
                boolean r1 = r4.f662L1l
                if (r1 != 0) goto L67
                int r4 = r4.f697il
                if (r4 == r0) goto L67
            L46:
                com.luck.picture.lib.entity.LocalMedia r4 = r3.f7860ill
                java.lang.String r4 = r4.m7252lL()
                boolean r4 = p026I1L.I1I.m1088IL(r4)
                if (r4 == 0) goto L5f
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                I丨1L.l丨Li1LL r4 = r4.f7851lLi1LL
                boolean r1 = r4.f696iILLl
                if (r1 != 0) goto L67
                int r4 = r4.f697il
                if (r4 != r0) goto L5f
                goto L67
            L5f:
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                android.view.View r4 = r4.f7846IL
                r4.performClick()
                return
            L67:
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                com.luck.picture.lib.adapter.PictureImageGridAdapter$ILil r4 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.IL1Iii(r4)
                com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder r0 = com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.this
                android.widget.TextView r0 = r0.f27585I1I
                int r1 = r3.f7861
                com.luck.picture.lib.entity.LocalMedia r2 = r3.f7860ill
                r4.I1I(r0, r1, r2)
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.IL.onClick(android.view.View):void");
        }
    }

    public BaseRecyclerMediaHolder(View view) {
        super(view);
    }

    public BaseRecyclerMediaHolder(View view, lLi1LL lli1ll) {
        int i;
        super(view);
        this.f7851lLi1LL = lli1ll;
        Context context = view.getContext();
        this.f27588Ilil = context;
        this.f7849L11I = lIlii.m1930iILLL1(context, R$color.ps_color_20);
        this.f7852il = lIlii.m1930iILLL1(this.f27588Ilil, R$color.ps_color_80);
        this.f27586ILL = lIlii.m1930iILLL1(this.f27588Ilil, R$color.ps_color_half_white);
        I1LI11.lLi1LL lli1llI1I = this.f7851lLi1LL.f665iI1L1Ll.I1I();
        this.f7850iILLL1 = lli1llI1I.m100LIl();
        this.f27587ILil = (ImageView) view.findViewById(R$id.ivPicture);
        this.f27585I1I = (TextView) view.findViewById(R$id.tvCheck);
        this.f7846IL = view.findViewById(R$id.btnCheck);
        boolean z = true;
        if (lli1ll.f697il == 1 && lli1ll.f21859I1I) {
            this.f27585I1I.setVisibility(8);
            this.f7846IL.setVisibility(8);
        } else {
            this.f27585I1I.setVisibility(0);
            this.f7846IL.setVisibility(0);
        }
        if (lli1ll.f21859I1I || ((i = lli1ll.f697il) != 1 && i != 2)) {
            z = false;
        }
        this.f7847IiL = z;
        int iI11li1 = lli1llI1I.I11li1();
        if (lIlii.ILil(iI11li1)) {
            this.f27585I1I.setTextSize(iI11li1);
        }
        int iIIlLiL = lli1llI1I.iIlLiL();
        if (lIlii.I1I(iIIlLiL)) {
            this.f27585I1I.setTextColor(iIIlLiL);
        }
        int iM104L1l = lli1llI1I.m104L1l();
        if (lIlii.I1I(iM104L1l)) {
            this.f27585I1I.setBackgroundResource(iM104L1l);
        }
        int[] iArrIIi1 = lli1llI1I.iIi1();
        if (lIlii.IL1Iii(iArrIIi1)) {
            if (this.f27585I1I.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.f27585I1I.getLayoutParams()).removeRule(21);
                for (int i2 : iArrIIi1) {
                    ((RelativeLayout.LayoutParams) this.f27585I1I.getLayoutParams()).addRule(i2);
                }
            }
            if (this.f7846IL.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) this.f7846IL.getLayoutParams()).removeRule(21);
                for (int i3 : iArrIIi1) {
                    ((RelativeLayout.LayoutParams) this.f7846IL.getLayoutParams()).addRule(i3);
                }
            }
            int iM114lIlii = lli1llI1I.m114lIlii();
            if (lIlii.ILil(iM114lIlii)) {
                ViewGroup.LayoutParams layoutParams = this.f7846IL.getLayoutParams();
                layoutParams.width = iM114lIlii;
                layoutParams.height = iM114lIlii;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (p026I1L.I1I.m1089IiL(r5.m7252lL()) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (p026I1L.I1I.m1091L11I(r5.m7252lL()) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ilil(com.luck.picture.lib.entity.LocalMedia r5) {
        /*
            r4 = this;
            I丨1L.l丨Li1LL r0 = r4.f7851lLi1LL
            int r0 = r0.m1107iILLL1()
            if (r0 <= 0) goto L83
            I丨1L.l丨Li1LL r0 = r4.f7851lLi1LL
            java.util.ArrayList r0 = r0.m1105IiL()
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L83
            I丨1L.l丨Li1LL r0 = r4.f7851lLi1LL
            boolean r1 = r0.f659LlIl
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 1
            if (r1 == 0) goto L34
            int r1 = r0.f697il
            if (r1 != r3) goto L29
            int r0 = r0.m1107iILLL1()
            if (r0 != r2) goto L83
            goto L78
        L29:
            int r0 = r0.m1107iILLL1()
            I丨1L.l丨Li1LL r1 = r4.f7851lLi1LL
            int r1 = r1.f21864ILL
            if (r0 != r1) goto L83
            goto L78
        L34:
            java.lang.String r0 = r0.m1108lLi1LL()
            boolean r0 = p026I1L.I1I.m1091L11I(r0)
            if (r0 == 0) goto L5f
            I丨1L.l丨Li1LL r0 = r4.f7851lLi1LL
            int r1 = r0.f697il
            if (r1 != r3) goto L45
            goto L4e
        L45:
            int r1 = r0.f681lIiI
            if (r1 <= 0) goto L4b
        L49:
            r2 = r1
            goto L4e
        L4b:
            int r1 = r0.f21864ILL
            goto L49
        L4e:
            int r0 = r0.m1107iILLL1()
            if (r0 == r2) goto L78
            java.lang.String r0 = r5.m7252lL()
            boolean r0 = p026I1L.I1I.m1089IiL(r0)
            if (r0 == 0) goto L83
            goto L78
        L5f:
            I丨1L.l丨Li1LL r0 = r4.f7851lLi1LL
            int r1 = r0.f697il
            if (r1 != r3) goto L66
            goto L68
        L66:
            int r2 = r0.f21864ILL
        L68:
            int r0 = r0.m1107iILLL1()
            if (r0 == r2) goto L78
            java.lang.String r0 = r5.m7252lL()
            boolean r0 = p026I1L.I1I.m1091L11I(r0)
            if (r0 == 0) goto L83
        L78:
            android.widget.ImageView r0 = r4.f27587ILil
            android.graphics.ColorFilter r1 = r4.f27586ILL
            r0.setColorFilter(r1)
            r5.m7228iI1LI(r3)
            return
        L83:
            r0 = 0
            r5.m7228iI1LI(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder.Ilil(com.luck.picture.lib.entity.LocalMedia):void");
    }

    /* JADX INFO: renamed from: I丨iL */
    public void mo7120IiL(String str) {
        this.f7851lLi1LL.getClass();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m7131L11I(LocalMedia localMedia) {
        this.f27585I1I.setText("");
        for (int i = 0; i < this.f7851lLi1LL.m1107iILLL1(); i++) {
            LocalMedia localMedia2 = (LocalMedia) this.f7851lLi1LL.m1105IiL().get(i);
            if (TextUtils.equals(localMedia2.m7240lIII(), localMedia.m7240lIII()) || localMedia2.iIlLiL() == localMedia.iIlLiL()) {
                localMedia.m7236iILiiLl(localMedia2.I11L());
                localMedia2.LIlLi(localMedia.LL1IL());
                this.f27585I1I.setText(iIlLiL.m1923iILLL1(Integer.valueOf(localMedia.I11L())));
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m7132iILLL1(LocalMedia localMedia) {
        LocalMedia localMediaM7225L11I;
        boolean zContains = this.f7851lLi1LL.m1105IiL().contains(localMedia);
        if (zContains && (localMediaM7225L11I = localMedia.m7225L11I()) != null && localMediaM7225L11I.m7219L11()) {
            localMedia.m7238lIIiIlL(localMediaM7225L11I.m7216ILl());
            localMedia.ill1LI1l(!TextUtils.isEmpty(localMediaM7225L11I.m7216ILl()));
            localMedia.LI11(localMediaM7225L11I.m7219L11());
        }
        return zContains;
    }

    public void setOnItemClickListener(PictureImageGridAdapter.ILil iLil) {
        this.f7848Ll1 = iLil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m7133il(boolean z) {
        if (this.f27585I1I.isSelected() != z) {
            this.f27585I1I.setSelected(z);
        }
        if (this.f7851lLi1LL.f21859I1I) {
            this.f27587ILil.setColorFilter(this.f7849L11I);
        } else {
            this.f27587ILil.setColorFilter(z ? this.f7852il : this.f7849L11I);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static BaseRecyclerMediaHolder m7130lLi1LL(ViewGroup viewGroup, int i, int i2, lLi1LL lli1ll) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false);
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return new ImageViewHolder(viewInflate, lli1ll);
                }
                return new AudioViewHolder(viewInflate, lli1ll);
            }
            return new VideoViewHolder(viewInflate, lli1ll);
        }
        return new CameraViewHolder(viewInflate);
    }

    /* JADX INFO: renamed from: I丨L */
    public void mo7119IL(LocalMedia localMedia, int i) {
        localMedia.f27638i1 = getAbsoluteAdapterPosition();
        m7133il(m7132iILLL1(localMedia));
        if (this.f7850iILLL1) {
            m7131L11I(localMedia);
        }
        if (this.f7847IiL && this.f7851lLi1LL.f21856I1) {
            Ilil(localMedia);
        }
        String strM7240lIII = localMedia.m7240lIII();
        if (localMedia.m7219L11()) {
            strM7240lIII = localMedia.m7216ILl();
        }
        mo7120IiL(strM7240lIII);
        this.f27585I1I.setOnClickListener(new IL1Iii());
        this.f7846IL.setOnClickListener(new ILil(localMedia, i));
        this.itemView.setOnLongClickListener(new I1I(i));
        this.itemView.setOnClickListener(new IL(localMedia, i));
    }
}
