package com.luck.picture.lib.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import p026I1L.I1I;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class PictureImageGridAdapter extends RecyclerView.Adapter<BaseRecyclerMediaHolder> {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f7831IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final lLi1LL f7832L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Context f7833LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f7834ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ArrayList f7835 = new ArrayList();

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PictureImageGridAdapter.this.f7831IIiI != null) {
                PictureImageGridAdapter.this.f7831IIiI.ILil();
            }
        }
    }

    public interface ILil {
        void I1I(View view, int i, LocalMedia localMedia);

        int IL1Iii(View view, int i, LocalMedia localMedia);

        void ILil();

        /* JADX INFO: renamed from: I丨L */
        void mo7038IL(View view, int i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m7107IL(int i) {
        if (i == 1) {
            return R$layout.ps_item_grid_camera;
        }
        if (i == 3) {
            int iIL1Iii = p026I1L.ILil.IL1Iii(this.f7833LlIl, 4, this.f7832L11);
            return iIL1Iii != 0 ? iIL1Iii : R$layout.ps_item_grid_video;
        }
        if (i != 4) {
            int iIL1Iii2 = p026I1L.ILil.IL1Iii(this.f7833LlIl, 3, this.f7832L11);
            return iIL1Iii2 != 0 ? iIL1Iii2 : R$layout.ps_item_grid_image;
        }
        int iIL1Iii3 = p026I1L.ILil.IL1Iii(this.f7833LlIl, 5, this.f7832L11);
        return iIL1Iii3 != 0 ? iIL1Iii3 : R$layout.ps_item_grid_audio;
    }

    public ArrayList I1I() {
        return this.f7835;
    }

    public void ILL(boolean z) {
        this.f7834ill = z;
    }

    public boolean Ilil() {
        return this.f7835.size() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f7834ill ? this.f7835.size() + 1 : this.f7835.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        boolean z = this.f7834ill;
        if (z && i == 0) {
            return 1;
        }
        if (z) {
            i--;
        }
        String strM7252lL = ((LocalMedia) this.f7835.get(i)).m7252lL();
        if (I1I.m1091L11I(strM7252lL)) {
            return 3;
        }
        return I1I.m1088IL(strM7252lL) ? 4 : 2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m7111lLi1LL() {
        return this.f7834ill;
    }

    public void setOnItemClickListener(ILil iLil) {
        this.f7831IIiI = iLil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m7112il(ArrayList arrayList) {
        if (arrayList != null) {
            this.f7835 = arrayList;
            notifyDataSetChanged();
        }
    }

    public PictureImageGridAdapter(Context context, lLi1LL lli1ll) {
        this.f7832L11 = lli1ll;
        this.f7833LlIl = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(BaseRecyclerMediaHolder baseRecyclerMediaHolder, int i) {
        if (getItemViewType(i) == 1) {
            baseRecyclerMediaHolder.itemView.setOnClickListener(new IL1Iii());
            return;
        }
        if (this.f7834ill) {
            i--;
        }
        baseRecyclerMediaHolder.mo7119IL((LocalMedia) this.f7835.get(i), i);
        baseRecyclerMediaHolder.setOnItemClickListener(this.f7831IIiI);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public BaseRecyclerMediaHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return BaseRecyclerMediaHolder.m7130lLi1LL(viewGroup, i, m7107IL(i), this.f7832L11);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7110iILLL1(int i) {
        notifyItemChanged(i);
    }
}
