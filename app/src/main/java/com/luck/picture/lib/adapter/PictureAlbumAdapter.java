package com.luck.picture.lib.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.ArrayList;
import java.util.List;
import p026I1L.I1I;
import p026I1L.ILil;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PictureAlbumAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public LliLiLl.IL1Iii f7824L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f7825ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final lLi1LL f7826;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f7828ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ LocalMediaFolder f7829;

        public IL1Iii(int i, LocalMediaFolder localMediaFolder) {
            this.f7828ill = i;
            this.f7829 = localMediaFolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PictureAlbumAdapter.this.f7824L11 == null) {
                return;
            }
            PictureAlbumAdapter.this.f7824L11.IL1Iii(this.f7828ill, this.f7829);
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public TextView f27579I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ImageView f27580ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public TextView f7830IL;

        public ViewHolder(View view) {
            super(view);
            this.f27580ILil = (ImageView) view.findViewById(R$id.first_image);
            this.f27579I1I = (TextView) view.findViewById(R$id.tv_folder_name);
            this.f7830IL = (TextView) view.findViewById(R$id.tv_select_tag);
            I1LI11.IL1Iii IL1Iii2 = PictureAlbumAdapter.this.f7826.f665iI1L1Ll.IL1Iii();
            int iIL1Iii = IL1Iii2.IL1Iii();
            if (iIL1Iii != 0) {
                view.setBackgroundResource(iIL1Iii);
            }
            int iILil = IL1Iii2.ILil();
            if (iILil != 0) {
                this.f7830IL.setBackgroundResource(iILil);
            }
            int iI1I = IL1Iii2.I1I();
            if (iI1I != 0) {
                this.f27579I1I.setTextColor(iI1I);
            }
            int iM66IL = IL1Iii2.m66IL();
            if (iM66IL > 0) {
                this.f27579I1I.setTextSize(iM66IL);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        LocalMediaFolder localMediaFolder = (LocalMediaFolder) this.f7825ill.get(i);
        String strM7259L11I = localMediaFolder.m7259L11I();
        int iM7264il = localMediaFolder.m7264il();
        localMediaFolder.m7260iILLL1();
        viewHolder.f7830IL.setVisibility(localMediaFolder.m7258Ll1() ? 0 : 4);
        LocalMediaFolder localMediaFolder2 = this.f7826.f21861IIi1II;
        viewHolder.itemView.setSelected(localMediaFolder2 != null && localMediaFolder.IL1Iii() == localMediaFolder2.IL1Iii());
        if (I1I.m1088IL(localMediaFolder.m7257IiL())) {
            viewHolder.f27580ILil.setImageResource(R$drawable.ps_audio_placeholder);
        } else {
            this.f7826.getClass();
        }
        viewHolder.f27579I1I.setText(viewHolder.itemView.getContext().getString(R$string.ps_camera_roll_num, strM7259L11I, Integer.valueOf(iM7264il)));
        viewHolder.itemView.setOnClickListener(new IL1Iii(i, localMediaFolder));
    }

    public List Ilil() {
        List list = this.f7825ill;
        return list != null ? list : new ArrayList();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m7104IL(List list) {
        this.f7825ill = new ArrayList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f7825ill.size();
    }

    public void setOnIBridgeAlbumWidget(LliLiLl.IL1Iii iL1Iii) {
        this.f7824L11 = iL1Iii;
    }

    public PictureAlbumAdapter(lLi1LL lli1ll) {
        this.f7826 = lli1ll;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iIL1Iii = ILil.IL1Iii(viewGroup.getContext(), 6, this.f7826);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (iIL1Iii == 0) {
            iIL1Iii = R$layout.ps_album_folder_item;
        }
        return new ViewHolder(layoutInflaterFrom.inflate(iIL1Iii, viewGroup, false));
    }
}
