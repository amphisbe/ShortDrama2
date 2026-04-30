package com.novelah.widget;

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llI extends ClickableSpan {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f13768IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Activity f13769L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View.OnClickListener f13770LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13771ill = -16776961;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13772;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f13770LlIl;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f13769L11.getResources().getColor(this.f13768IIiI));
        textPaint.setUnderlineText(this.f13772);
    }

    public llI(View.OnClickListener onClickListener, Activity activity, boolean z, int i) {
        this.f13770LlIl = onClickListener;
        this.f13769L11 = activity;
        this.f13772 = z;
        this.f13768IIiI = i;
    }
}
