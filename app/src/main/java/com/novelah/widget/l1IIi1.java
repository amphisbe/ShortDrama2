package com.novelah.widget;

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: com.novelah.widget.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l1IIi1 extends ClickableSpan {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Activity f13760L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View.OnClickListener f13761LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13762ill = -16776961;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13763;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f13761LlIl;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f13760L11.getResources().getColor(2131099873));
        textPaint.setUnderlineText(this.f13763);
    }

    public l1IIi1(View.OnClickListener onClickListener, Activity activity, boolean z) {
        this.f13761LlIl = onClickListener;
        this.f13760L11 = activity;
        this.f13763 = z;
    }
}
