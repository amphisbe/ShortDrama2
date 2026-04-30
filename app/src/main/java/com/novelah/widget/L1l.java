package com.novelah.widget;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.ContextCompat;

/* JADX INFO: renamed from: com.novelah.widget.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class L1l extends ClickableSpan {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Context f13237L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View.OnClickListener f13238LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13239ill = -16776961;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13240;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f13238LlIl;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ContextCompat.getColor(this.f13237L11, 2131099875));
        textPaint.setUnderlineText(this.f13240);
    }

    public L1l(View.OnClickListener onClickListener, Context context, boolean z) {
        this.f13238LlIl = onClickListener;
        this.f13237L11 = context;
        this.f13240 = z;
    }
}
