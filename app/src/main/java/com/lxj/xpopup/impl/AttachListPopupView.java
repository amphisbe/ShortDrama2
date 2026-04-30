package com.lxj.xpopup.impl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;
import p131iI1II.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AttachListPopupView extends AttachPopupView {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String[] f8174LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27702i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int[] f27703iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f27704iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f8175ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public RecyclerView f8176li11;

    public class IL1Iii extends EasyAdapter {
        public IL1Iii(List list, int i) {
            super(list, i);
        }

        @Override // com.lxj.easyadapter.EasyAdapter
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void bind(ViewHolder viewHolder, String str, int i) {
            int i2 = R$id.tv_text;
            viewHolder.setText(i2, str);
            ImageView imageView = (ImageView) viewHolder.getViewOrNull(R$id.iv_image);
            int[] iArr = AttachListPopupView.this.f27703iI;
            if (iArr == null || iArr.length <= i) {
                lLi1LL.m7375L111(imageView, false);
            } else if (imageView != null) {
                lLi1LL.m7375L111(imageView, true);
                imageView.setBackgroundResource(AttachListPopupView.this.f27703iI[i]);
            }
            AttachListPopupView attachListPopupView = AttachListPopupView.this;
            if (attachListPopupView.f27702i1 == 0) {
                if (attachListPopupView.popupInfo.f27693llI) {
                    ((TextView) viewHolder.getView(i2)).setTextColor(AttachListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.getView(i2)).setTextColor(AttachListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
                ((LinearLayout) viewHolder.getView(R$id._ll_temp)).setGravity(AttachListPopupView.this.f8175ili11);
            }
        }
    }

    public class ILil extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f27705IL1Iii;

        public ILil(EasyAdapter easyAdapter) {
            this.f27705IL1Iii = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
            AttachListPopupView.m7334L11I(AttachListPopupView.this);
            if (AttachListPopupView.this.popupInfo.f27682I1I.booleanValue()) {
                AttachListPopupView.this.dismiss();
            }
        }
    }

    public void applyTheme() {
        if (this.f27704iIilII1 == 0) {
            if (this.popupInfo.f27693llI) {
                applyDarkTheme();
            } else {
                applyLightTheme();
            }
            this.f8056L11.setBackground(lLi1LL.m7374IiL(getResources().getColor(this.popupInfo.f27693llI ? R$color._xpopup_dark_color : R$color._xpopup_light_color), this.popupInfo.f8117ILl));
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f27704iIilII1;
        return i == 0 ? R$layout._xpopup_attach_impl_list : i;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ I1I m7334L11I(AttachListPopupView attachListPopupView) {
        attachListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        ((VerticalRecyclerView) this.f8176li11).setupDivider(Boolean.TRUE);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyLightTheme() {
        super.applyLightTheme();
        ((VerticalRecyclerView) this.f8176li11).setupDivider(Boolean.FALSE);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f8176li11 = recyclerView;
        if (this.f27704iIilII1 != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        List listAsList = Arrays.asList(this.f8174LIl);
        int i = this.f27702i1;
        if (i == 0) {
            i = R$layout._xpopup_adapter_text;
        }
        IL1Iii iL1Iii = new IL1Iii(listAsList, i);
        iL1Iii.setOnItemClickListener(new ILil(iL1Iii));
        this.f8176li11.setAdapter(iL1Iii);
        applyTheme();
    }
}
