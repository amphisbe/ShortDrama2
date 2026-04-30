package com.luck.picture.lib.adapter.holder;

import LIIiL.lIlii;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PreviewGalleryAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL f7887IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final lLi1LL f7888L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public I1I f7889LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f7890ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f7891;

    public interface I1I {
        void IL1Iii(int i, LocalMedia localMedia, View view);
    }

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewHolder f7893ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMedia f7894;

        public IL1Iii(ViewHolder viewHolder, LocalMedia localMedia) {
            this.f7893ill = viewHolder;
            this.f7894 = localMedia;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PreviewGalleryAdapter.this.f7889LlIl != null) {
                PreviewGalleryAdapter.this.f7889LlIl.IL1Iii(this.f7893ill.getAbsoluteAdapterPosition(), this.f7894, view);
            }
        }
    }

    public class ILil implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewHolder f7895ill;

        public ILil(ViewHolder viewHolder) {
            this.f7895ill = viewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (PreviewGalleryAdapter.this.f7887IIiI == null) {
                return true;
            }
            PreviewGalleryAdapter.this.f7887IIiI.IL1Iii(this.f7895ill, this.f7895ill.getAbsoluteAdapterPosition(), view);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii(RecyclerView.ViewHolder viewHolder, int i, View view);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public ImageView f27596I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ImageView f27597ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public View f27598Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ImageView f7897IL;

        public ViewHolder(View view) {
            super(view);
            this.f27597ILil = (ImageView) view.findViewById(R$id.ivImage);
            this.f27596I1I = (ImageView) view.findViewById(R$id.ivPlay);
            this.f7897IL = (ImageView) view.findViewById(R$id.ivEditor);
            this.f27598Ilil = view.findViewById(R$id.viewBorder);
            I1LI11.lLi1LL lli1llI1I = PreviewGalleryAdapter.this.f7888L11.f665iI1L1Ll.I1I();
            if (lIlii.I1I(lli1llI1I.m112lIiI())) {
                this.f7897IL.setImageResource(lli1llI1I.m112lIiI());
            }
            if (lIlii.I1I(lli1llI1I.LlLI1())) {
                this.f27598Ilil.setBackgroundResource(lli1llI1I.LlLI1());
            }
            int iM115llL1ii = lli1llI1I.m115llL1ii();
            if (lIlii.ILil(iM115llL1ii)) {
                view.setLayoutParams(new RelativeLayout.LayoutParams(iM115llL1ii, iM115llL1ii));
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m7156iILLL1() {
        for (int i = 0; i < this.f7890ill.size(); i++) {
            if (((LocalMedia) this.f7890ill.get(i)).m7250iILLl()) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m7157lLi1LL(LocalMedia localMedia) {
        for (int i = 0; i < this.f7890ill.size(); i++) {
            LocalMedia localMedia2 = (LocalMedia) this.f7890ill.get(i);
            if (TextUtils.equals(localMedia2.m7240lIII(), localMedia.m7240lIII()) || localMedia2.iIlLiL() == localMedia.iIlLiL()) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        LocalMedia localMedia = (LocalMedia) this.f7890ill.get(i);
        ColorFilter colorFilterM1930iILLL1 = lIlii.m1930iILLL1(viewHolder.itemView.getContext(), localMedia.m7222LlIl() ? R$color.ps_color_half_white : R$color.ps_color_transparent);
        if (localMedia.m7250iILLl() && localMedia.m7222LlIl()) {
            viewHolder.f27598Ilil.setVisibility(0);
        } else {
            viewHolder.f27598Ilil.setVisibility(localMedia.m7250iILLl() ? 0 : 8);
        }
        localMedia.m7240lIII();
        if (!localMedia.m7219L11() || TextUtils.isEmpty(localMedia.m7216ILl())) {
            viewHolder.f7897IL.setVisibility(8);
        } else {
            localMedia.m7216ILl();
            viewHolder.f7897IL.setVisibility(0);
        }
        viewHolder.f27597ILil.setColorFilter(colorFilterM1930iILLL1);
        this.f7888L11.getClass();
        viewHolder.f27596I1I.setVisibility(p026I1L.I1I.m1091L11I(localMedia.m7252lL()) ? 0 : 8);
        viewHolder.itemView.setOnClickListener(new IL1Iii(viewHolder, localMedia));
        viewHolder.itemView.setOnLongClickListener(new ILil(viewHolder));
    }

    public void clear() {
        this.f7890ill.clear();
    }

    public List getData() {
        return this.f7890ill;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f7890ill.size();
    }

    public void setItemClickListener(I1I i1i) {
        this.f7889LlIl = i1i;
    }

    public void setItemLongClickListener(IL il2) {
        this.f7887IIiI = il2;
    }

    public PreviewGalleryAdapter(lLi1LL lli1ll, boolean z) {
        this.f7888L11 = lli1ll;
        this.f7891 = z;
        this.f7890ill = new ArrayList(lli1ll.m1105IiL());
        for (int i = 0; i < this.f7890ill.size(); i++) {
            LocalMedia localMedia = (LocalMedia) this.f7890ill.get(i);
            localMedia.Liil1L1l(false);
            localMedia.m7223LlLiLL(false);
        }
    }

    public void ILL(LocalMedia localMedia) {
        int iM7157lLi1LL = m7157lLi1LL(localMedia);
        if (iM7157lLi1LL != -1) {
            if (this.f7891) {
                ((LocalMedia) this.f7890ill.get(iM7157lLi1LL)).Liil1L1l(true);
                notifyItemChanged(iM7157lLi1LL);
            } else {
                this.f7890ill.remove(iM7157lLi1LL);
                notifyItemRemoved(iM7157lLi1LL);
            }
        }
    }

    public void Ilil(LocalMedia localMedia) {
        int iM7156iILLL1 = m7156iILLL1();
        if (iM7156iILLL1 != -1) {
            ((LocalMedia) this.f7890ill.get(iM7156iILLL1)).m7223LlLiLL(false);
            notifyItemChanged(iM7156iILLL1);
        }
        if (this.f7891 && this.f7890ill.contains(localMedia)) {
            int iM7157lLi1LL = m7157lLi1LL(localMedia);
            LocalMedia localMedia2 = (LocalMedia) this.f7890ill.get(iM7157lLi1LL);
            localMedia2.Liil1L1l(false);
            localMedia2.m7223LlLiLL(true);
            notifyItemChanged(iM7157lLi1LL);
            return;
        }
        localMedia.m7223LlLiLL(true);
        this.f7890ill.add(localMedia);
        notifyItemChanged(this.f7890ill.size() - 1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m7154IiL(LocalMedia localMedia) {
        int iM7156iILLL1 = m7156iILLL1();
        if (iM7156iILLL1 != -1) {
            ((LocalMedia) this.f7890ill.get(iM7156iILLL1)).m7223LlLiLL(false);
            notifyItemChanged(iM7156iILLL1);
        }
        int iM7157lLi1LL = m7157lLi1LL(localMedia);
        if (iM7157lLi1LL != -1) {
            ((LocalMedia) this.f7890ill.get(iM7157lLi1LL)).m7223LlLiLL(true);
            notifyItemChanged(iM7157lLi1LL);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iIL1Iii = p026I1L.ILil.IL1Iii(viewGroup.getContext(), 9, this.f7888L11);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iIL1Iii == 0) {
            iIL1Iii = R$layout.ps_preview_gallery_item;
        }
        return new ViewHolder(layoutInflaterFrom.inflate(iIL1Iii, viewGroup, false));
    }
}
