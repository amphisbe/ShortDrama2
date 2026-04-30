package com.lxj.xpopup.impl;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;
import p131iI1II.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class CenterListPopupView extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int[] f8189IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public CharSequence f8190L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String[] f8191LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView f8192ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f8193lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8194;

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
            int[] iArr = CenterListPopupView.this.f8189IIiI;
            if (iArr == null || iArr.length <= i) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setBackgroundResource(CenterListPopupView.this.f8189IIiI[i]);
            }
            if (((CenterPopupView) CenterListPopupView.this).bindItemLayoutId == 0) {
                if (CenterListPopupView.this.popupInfo.f27693llI) {
                    ((TextView) viewHolder.getView(i2)).setTextColor(CenterListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.getView(i2)).setTextColor(CenterListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
            }
            if (CenterListPopupView.this.f8193lliiI1 == -1) {
                int i3 = R$id.check_view;
                if (viewHolder.getViewOrNull(i3) != null) {
                    viewHolder.getView(i3).setVisibility(8);
                }
                ((TextView) viewHolder.getView(i2)).setGravity(17);
                return;
            }
            int i4 = R$id.check_view;
            if (viewHolder.getViewOrNull(i4) != null) {
                viewHolder.getView(i4).setVisibility(i != CenterListPopupView.this.f8193lliiI1 ? 8 : 0);
                ((CheckView) viewHolder.getView(i4)).setColor(LlIILI.IL1Iii.I1I());
            }
            TextView textView = (TextView) viewHolder.getView(i2);
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            textView.setTextColor(i == centerListPopupView.f8193lliiI1 ? LlIILI.IL1Iii.I1I() : centerListPopupView.getResources().getColor(R$color._xpopup_title_color));
            ((TextView) viewHolder.getView(i2)).setGravity(lLi1LL.m7386lL(CenterListPopupView.this.getContext()) ? GravityCompat.END : 8388611);
        }
    }

    public class ILil extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f27710IL1Iii;

        public ILil(EasyAdapter easyAdapter) {
            this.f27710IL1Iii = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
            CenterListPopupView.m7337lLi1LL(CenterListPopupView.this);
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            if (centerListPopupView.f8193lliiI1 != -1) {
                centerListPopupView.f8193lliiI1 = i;
                this.f27710IL1Iii.notifyDataSetChanged();
            }
            if (CenterListPopupView.this.popupInfo.f27682I1I.booleanValue()) {
                CenterListPopupView.this.dismiss();
            }
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i == 0 ? R$layout._xpopup_center_impl_list : i;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        com.lxj.xpopup.core.ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        int i = iLil.f8139il;
        return i == 0 ? super.getMaxWidth() : i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ I1I m7337lLi1LL(CenterListPopupView centerListPopupView) {
        centerListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        ((VerticalRecyclerView) this.f8192ill).setupDivider(Boolean.TRUE);
        this.f8194.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyLightTheme() {
        super.applyLightTheme();
        ((VerticalRecyclerView) this.f8192ill).setupDivider(Boolean.FALSE);
        this.f8194.setTextColor(getResources().getColor(R$color._xpopup_dark_color));
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f8192ill = recyclerView;
        if (this.bindLayoutId != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        TextView textView = (TextView) findViewById(R$id.tv_title);
        this.f8194 = textView;
        if (textView != null) {
            if (TextUtils.isEmpty(this.f8190L11)) {
                this.f8194.setVisibility(8);
                int i = R$id.xpopup_divider;
                if (findViewById(i) != null) {
                    findViewById(i).setVisibility(8);
                }
            } else {
                this.f8194.setText(this.f8190L11);
            }
        }
        List listAsList = Arrays.asList(this.f8191LlIl);
        int i2 = this.bindItemLayoutId;
        if (i2 == 0) {
            i2 = R$layout._xpopup_adapter_text_match;
        }
        IL1Iii iL1Iii = new IL1Iii(listAsList, i2);
        iL1Iii.setOnItemClickListener(new ILil(iL1Iii));
        this.f8192ill.setAdapter(iL1Iii);
        applyTheme();
    }
}
