package com.luck.picture.lib.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p026I1L.I1I;
import p026I1L.ILil;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PicturePreviewAdapter extends RecyclerView.Adapter<BasePreviewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinkedHashMap f7837L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final lLi1LL f7838LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f7839ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public BasePreviewHolder.IL1Iii f7840;

    public PicturePreviewAdapter() {
        this(iILLL1.I1I().m1103IL());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public BasePreviewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            int iIL1Iii = ILil.IL1Iii(viewGroup.getContext(), 8, this.f7838LlIl);
            if (iIL1Iii == 0) {
                iIL1Iii = R$layout.ps_preview_video;
            }
            return BasePreviewHolder.I1I(viewGroup, i, iIL1Iii);
        }
        if (i == 3) {
            int iIL1Iii2 = ILil.IL1Iii(viewGroup.getContext(), 10, this.f7838LlIl);
            if (iIL1Iii2 == 0) {
                iIL1Iii2 = R$layout.ps_preview_audio;
            }
            return BasePreviewHolder.I1I(viewGroup, i, iIL1Iii2);
        }
        int iIL1Iii3 = ILil.IL1Iii(viewGroup.getContext(), 7, this.f7838LlIl);
        if (iIL1Iii3 == 0) {
            iIL1Iii3 = R$layout.ps_preview_image;
        }
        return BasePreviewHolder.I1I(viewGroup, i, iIL1Iii3);
    }

    public PicturePreviewAdapter(lLi1LL lli1ll) {
        this.f7837L11 = new LinkedHashMap();
        this.f7838LlIl = lli1ll;
    }

    public LocalMedia I1I(int i) {
        if (i > this.f7839ill.size()) {
            return null;
        }
        return (LocalMedia) this.f7839ill.get(i);
    }

    public BasePreviewHolder ILil(int i) {
        return (BasePreviewHolder) this.f7837L11.get(Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BasePreviewHolder basePreviewHolder, int i) {
        basePreviewHolder.setOnPreviewEventListener(this.f7840);
        LocalMedia localMediaI1I = I1I(i);
        this.f7837L11.put(Integer.valueOf(i), basePreviewHolder);
        basePreviewHolder.IL1Iii(localMediaI1I, i);
    }

    public void destroy() {
        Iterator it = this.f7837L11.keySet().iterator();
        while (it.hasNext()) {
            BasePreviewHolder basePreviewHolder = (BasePreviewHolder) this.f7837L11.get((Integer) it.next());
            if (basePreviewHolder != null) {
                basePreviewHolder.ILL();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.f7839ill;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (I1I.m1091L11I(((LocalMedia) this.f7839ill.get(i)).m7252lL())) {
            return 2;
        }
        return I1I.m1088IL(((LocalMedia) this.f7839ill.get(i)).m7252lL()) ? 3 : 1;
    }

    public void setData(List list) {
        this.f7839ill = list;
    }

    public void setOnPreviewEventListener(BasePreviewHolder.IL1Iii iL1Iii) {
        this.f7840 = iL1Iii;
    }

    public void ILL(int i) {
        BasePreviewHolder basePreviewHolderILil = ILil(i);
        if (basePreviewHolderILil instanceof PreviewVideoHolder) {
            ((PreviewVideoHolder) basePreviewHolderILil).I11L();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m7113IL(int i) {
        BasePreviewHolder basePreviewHolderILil = ILil(i);
        if (basePreviewHolderILil != null && basePreviewHolderILil.Ilil()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(BasePreviewHolder basePreviewHolder) {
        super.onViewDetachedFromWindow(basePreviewHolder);
        basePreviewHolder.mo7129il();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m7115L11I(int i) {
        BasePreviewHolder basePreviewHolderILil = ILil(i);
        if (basePreviewHolderILil != null) {
            LocalMedia localMediaI1I = I1I(i);
            if (localMediaI1I.getWidth() == 0 && localMediaI1I.getHeight() == 0) {
                basePreviewHolderILil.f7844iILLL1.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else {
                basePreviewHolderILil.f7844iILLL1.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(BasePreviewHolder basePreviewHolder) {
        super.onViewAttachedToWindow(basePreviewHolder);
        basePreviewHolder.mo7125L11I();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m7118il(int i) {
        BasePreviewHolder basePreviewHolderILil = ILil(i);
        if (basePreviewHolderILil instanceof PreviewVideoHolder) {
            PreviewVideoHolder previewVideoHolder = (PreviewVideoHolder) basePreviewHolderILil;
            if (!previewVideoHolder.Ilil()) {
                previewVideoHolder.f7902L11I.setVisibility(0);
            }
        }
    }
}
