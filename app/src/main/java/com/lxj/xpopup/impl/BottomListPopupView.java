package com.lxj.xpopup.impl;

import android.content.res.Resources;
import android.graphics.Color;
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
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BottomListPopupView extends BottomPopupView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int[] f8178I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f8179IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f8180ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f8181L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public CharSequence f27707LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f8182LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String[] f8183iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView f8184ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f8185lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8186;

    public class I1I extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f27708IL1Iii;

        public I1I(EasyAdapter easyAdapter) {
            this.f27708IL1Iii = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
            BottomListPopupView.Ilil(BottomListPopupView.this);
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.f8180ILLIi != -1) {
                bottomListPopupView.f8180ILLIi = i;
                this.f27708IL1Iii.notifyDataSetChanged();
            }
            if (BottomListPopupView.this.popupInfo.f27682I1I.booleanValue()) {
                BottomListPopupView.this.dismiss();
            }
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomListPopupView.this.dismiss();
        }
    }

    public class ILil extends EasyAdapter {
        public ILil(List list, int i) {
            super(list, i);
        }

        @Override // com.lxj.easyadapter.EasyAdapter
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void bind(ViewHolder viewHolder, String str, int i) {
            int i2 = R$id.tv_text;
            viewHolder.setText(i2, str);
            ImageView imageView = (ImageView) viewHolder.getViewOrNull(R$id.iv_image);
            int[] iArr = BottomListPopupView.this.f8178I1L11L;
            if (iArr == null || iArr.length <= i) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setBackgroundResource(BottomListPopupView.this.f8178I1L11L[i]);
            }
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.f8185lliiI1 == 0) {
                if (bottomListPopupView.popupInfo.f27693llI) {
                    ((TextView) viewHolder.getView(i2)).setTextColor(BottomListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.getView(i2)).setTextColor(BottomListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
            }
            if (BottomListPopupView.this.f8180ILLIi == -1) {
                int i3 = R$id.check_view;
                if (viewHolder.getViewOrNull(i3) != null) {
                    viewHolder.getView(i3).setVisibility(8);
                }
                ((TextView) viewHolder.getView(i2)).setGravity(17);
                return;
            }
            int i4 = R$id.check_view;
            if (viewHolder.getViewOrNull(i4) != null) {
                viewHolder.getView(i4).setVisibility(i != BottomListPopupView.this.f8180ILLIi ? 8 : 0);
                ((CheckView) viewHolder.getView(i4)).setColor(LlIILI.IL1Iii.I1I());
            }
            TextView textView = (TextView) viewHolder.getView(i2);
            BottomListPopupView bottomListPopupView2 = BottomListPopupView.this;
            textView.setTextColor(i == bottomListPopupView2.f8180ILLIi ? LlIILI.IL1Iii.I1I() : bottomListPopupView2.getResources().getColor(R$color._xpopup_title_color));
            ((TextView) viewHolder.getView(i2)).setGravity(lLi1LL.m7386lL(BottomListPopupView.this.getContext()) ? GravityCompat.END : 8388611);
        }
    }

    public void applyTheme() {
        if (this.f8179IIiI == 0) {
            if (this.popupInfo.f27693llI) {
                applyDarkTheme();
            } else {
                applyLightTheme();
            }
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f8179IIiI;
        return i == 0 ? R$layout._xpopup_bottom_impl_list : i;
    }

    public static /* synthetic */ p131iI1II.I1I Ilil(BottomListPopupView bottomListPopupView) {
        bottomListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        ((VerticalRecyclerView) this.f8184ill).setupDivider(Boolean.TRUE);
        TextView textView = this.f8186;
        Resources resources = getResources();
        int i = R$color._xpopup_white_color;
        textView.setTextColor(resources.getColor(i));
        TextView textView2 = this.f8181L11;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(i));
        }
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        View view = this.f8182LlIl;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor("#1B1B1B"));
        }
        View popupImplView = getPopupImplView();
        int color = getResources().getColor(R$color._xpopup_dark_color);
        float f = this.popupInfo.f8117ILl;
        popupImplView.setBackground(lLi1LL.m7377L11I(color, f, f, 0.0f, 0.0f));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void applyLightTheme() {
        super.applyLightTheme();
        ((VerticalRecyclerView) this.f8184ill).setupDivider(Boolean.FALSE);
        TextView textView = this.f8186;
        Resources resources = getResources();
        int i = R$color._xpopup_dark_color;
        textView.setTextColor(resources.getColor(i));
        TextView textView2 = this.f8181L11;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(i));
        }
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        View view = this.f8182LlIl;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_white_color));
        }
        View popupImplView = getPopupImplView();
        int color = getResources().getColor(R$color._xpopup_light_color);
        float f = this.popupInfo.f8117ILl;
        popupImplView.setBackground(lLi1LL.m7377L11I(color, f, f, 0.0f, 0.0f));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f8184ill = recyclerView;
        if (this.f8179IIiI != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        this.f8186 = (TextView) findViewById(R$id.tv_title);
        this.f8181L11 = (TextView) findViewById(R$id.tv_cancel);
        this.f8182LlIl = findViewById(R$id.vv_divider);
        TextView textView = this.f8181L11;
        if (textView != null) {
            textView.setOnClickListener(new IL1Iii());
        }
        if (this.f8186 != null) {
            if (TextUtils.isEmpty(this.f27707LLL)) {
                this.f8186.setVisibility(8);
                int i = R$id.xpopup_divider;
                if (findViewById(i) != null) {
                    findViewById(i).setVisibility(8);
                }
            } else {
                this.f8186.setText(this.f27707LLL);
            }
        }
        List listAsList = Arrays.asList(this.f8183iI1iI);
        int i2 = this.f8185lliiI1;
        if (i2 == 0) {
            i2 = R$layout._xpopup_adapter_text_match;
        }
        ILil iLil = new ILil(listAsList, i2);
        iLil.setOnItemClickListener(new I1I(iLil));
        this.f8184ill.setAdapter(iLil);
        applyTheme();
    }
}
