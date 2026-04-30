package com.yalantis.ucrop;

import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p128i1Ii11l.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class UCropGalleryAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ILil f14333L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f14334ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14335;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewHolder f14336ill;

        public IL1Iii(ViewHolder viewHolder) {
            this.f14336ill = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UCropGalleryAdapter.this.f14333L11 != null) {
                UCropGalleryAdapter.this.f14333L11.IL1Iii(this.f14336ill.getAbsoluteAdapterPosition(), view);
            }
        }
    }

    public interface ILil {
        void IL1Iii(int i, View view);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public View f29385I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ImageView f29386ILil;

        public ViewHolder(View view) {
            super(view);
            this.f29386ILil = (ImageView) view.findViewById(R$id.iv_photo);
            this.f29385I1I = view.findViewById(R$id.view_current_select);
        }
    }

    public int I1I() {
        return this.f14335;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        ColorFilter colorFilterCreateBlendModeColorFilterCompat;
        String str = (String) this.f14334ill.get(i);
        I1I i1i = p128i1Ii11l.ILil.f30708IL1Iii;
        if (i1i != null) {
            i1i.ILil(viewHolder.itemView.getContext(), str, viewHolder.f29386ILil);
        }
        if (this.f14335 == i) {
            viewHolder.f29385I1I.setVisibility(0);
            colorFilterCreateBlendModeColorFilterCompat = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(viewHolder.itemView.getContext(), R$color.ucrop_color_80), BlendModeCompat.SRC_ATOP);
        } else {
            colorFilterCreateBlendModeColorFilterCompat = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(viewHolder.itemView.getContext(), R$color.ucrop_color_20), BlendModeCompat.SRC_ATOP);
            viewHolder.f29385I1I.setVisibility(8);
        }
        viewHolder.f29386ILil.setColorFilter(colorFilterCreateBlendModeColorFilterCompat);
        viewHolder.itemView.setOnClickListener(new IL1Iii(viewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.f14334ill;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m9239lLi1LL(int i) {
        this.f14335 = i;
    }

    public void setOnItemClickListener(ILil iLil) {
        this.f14333L11 = iLil;
    }

    public UCropGalleryAdapter(List list) {
        this.f14334ill = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ucrop_gallery_adapter_item, viewGroup, false));
    }
}
