package com.novelah.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class GuideTaskView extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f13183IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public RelativeLayout f13184L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Context f13185LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ImageView f13186ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13187;

    public GuideTaskView(Context context) {
        super(context);
        this.f13185LlIl = context;
        IL1Iii(context);
    }

    public void setLeftListener(View.OnClickListener onClickListener) {
        this.f13186ill.setOnClickListener(onClickListener);
    }

    public void setRootViewListener(View.OnClickListener onClickListener) {
        this.f13184L11.setOnClickListener(onClickListener);
    }

    public final void IL1Iii(Context context) {
        LayoutInflater.from(context).inflate(R$layout.guide_task_view_layout, (ViewGroup) this, true);
        this.f13186ill = (ImageView) findViewById(R$id.iv_close_guide);
        this.f13187 = (TextView) findViewById(R$id.tv_task_title);
        this.f13183IIiI = (TextView) findViewById(R$id.tv_task_gold);
        this.f13184L11 = (RelativeLayout) findViewById(R$id.ll_guide_task);
    }

    public void setGold(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13183IIiI.setText(str);
        }
    }

    public void setTitle(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13187.setText(str);
        }
    }

    public GuideTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13185LlIl = context;
        IL1Iii(context);
    }

    public GuideTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13185LlIl = context;
        IL1Iii(context);
    }
}
