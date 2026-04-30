package com.novelah.page.read.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.App;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.RecommendedListBottomReq;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.RecommendedListBottomResp;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.VerticalBookPageAdapter;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BookOverRecommend extends LinearLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public VerticalBookPageAdapter.BookOverRecommendListener f9554I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RelativeLayout f9555IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f9556ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public BookOverRecommendAdapter f9557L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28099LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f9558LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Context f9559iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LinearLayout f9560ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9561lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public RecyclerView f9562;

    public BookOverRecommend(Context context) {
        super(context);
        this.f9558LlIl = new ArrayList();
        this.f9556ILLIi = "";
        this.f9559iI1iI = context;
        Ilil();
    }

    public void ILL() {
        LinearLayout linearLayout = this.f9560ill;
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        linearLayout.setBackgroundResource(readSettingUtil.bgDrawableId());
        this.f9555IIiI.setBackgroundResource(readSettingUtil.endChangeDrawableId());
        this.f9561lliiI1.setTextColor(readSettingUtil.endChangeTextColorId());
        this.f9561lliiI1.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f9559iI1iI.getResources().getDrawable(readSettingUtil.endChangeIconId()), (Drawable) null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final /* synthetic */ void m8058IiL(RecommendedListBottomResp recommendedListBottomResp) {
        VerticalBookPageAdapter.BookOverRecommendListener bookOverRecommendListener;
        VerticalBookPageAdapter.BookOverRecommendListener bookOverRecommendListener2;
        if (recommendedListBottomResp == null) {
            if (!this.f9558LlIl.isEmpty() || (bookOverRecommendListener2 = this.f9554I1L11L) == null) {
                return;
            }
            bookOverRecommendListener2.noData();
            return;
        }
        if (recommendedListBottomResp.novelList.isEmpty() && this.f9558LlIl.isEmpty() && (bookOverRecommendListener = this.f9554I1L11L) != null) {
            bookOverRecommendListener.noData();
        }
        if (recommendedListBottomResp.novelList.isEmpty()) {
            return;
        }
        m8057IL(recommendedListBottomResp.novelList);
        this.f9558LlIl.clear();
        this.f9558LlIl.addAll(recommendedListBottomResp.novelList);
        this.f9557L11.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8059L11I(RecommendedListBottomResp recommendedListBottomResp) {
        if (recommendedListBottomResp == null || recommendedListBottomResp.novelList.isEmpty()) {
            return;
        }
        m8057IL(recommendedListBottomResp.novelList);
        this.f9558LlIl.clear();
        this.f9558LlIl.addAll(recommendedListBottomResp.novelList);
        this.f9557L11.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8061lLi1LL(String str) {
        this.f28099LLL = str;
        this.f9557L11.ReadBookNovelID = str;
        JavaToKotlinNet.INSTANCE.recommendedListBottom(new RecommendedListBottomReq(str, ""), new J2KCallBackWithT() { // from class: com.novelah.page.read.view.I丨iL
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f28106IL1Iii.m8058IiL((RecommendedListBottomResp) obj);
            }
        });
    }

    public void setBookOverRecommendListener(VerticalBookPageAdapter.BookOverRecommendListener bookOverRecommendListener) {
        this.f9554I1L11L = bookOverRecommendListener;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8062il() {
        JavaToKotlinNet.INSTANCE.recommendedListBottom(new RecommendedListBottomReq(this.f28099LLL, this.f9556ILLIi), new J2KCallBackWithT() { // from class: com.novelah.page.read.view.L丨1丨1丨I
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f28108IL1Iii.m8059L11I((RecommendedListBottomResp) obj);
            }
        });
    }

    public final void Ilil() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_book_over_recommend, this);
        this.f9562 = (RecyclerView) viewInflate.findViewById(R$id.recyclerView);
        this.f9555IIiI = (RelativeLayout) viewInflate.findViewById(R$id.rl_change);
        this.f9561lliiI1 = (TextView) viewInflate.findViewById(R$id.tv_change_text);
        this.f9560ill = (LinearLayout) viewInflate.findViewById(R$id.ll_recommend);
        this.f9562.setLayoutManager(new LinearLayoutManager(getContext()));
        BookOverRecommendAdapter bookOverRecommendAdapter = new BookOverRecommendAdapter(this.f9558LlIl);
        this.f9557L11 = bookOverRecommendAdapter;
        this.f9562.setAdapter(bookOverRecommendAdapter);
        this.f9555IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.view.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9624ill.m8060iILLL1(view);
            }
        });
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8057IL(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f9556ILLIi += "," + ((NovelBean) it.next()).getNovelId();
        }
        if (this.f9556ILLIi.startsWith(",") && this.f9556ILLIi.length() > 1) {
            this.f9556ILLIi = this.f9556ILLIi.substring(1);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final /* synthetic */ void m8060iILLL1(View view) {
        m8062il();
        App.fireBaseInstance.IL1Iii("ReadEnd_recomm_click", new Bundle());
    }

    public BookOverRecommend(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9558LlIl = new ArrayList();
        this.f9556ILLIi = "";
        this.f9559iI1iI = context;
        Ilil();
    }

    public BookOverRecommend(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9558LlIl = new ArrayList();
        this.f9556ILLIi = "";
        this.f9559iI1iI = context;
        Ilil();
    }
}
