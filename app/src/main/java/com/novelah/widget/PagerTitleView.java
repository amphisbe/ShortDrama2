package com.novelah.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PagerTitleView extends AppCompatTextView implements p253lIL.ILil {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13264L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f13265LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13266ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13267;

    public PagerTitleView(Context context) {
        super(context, null);
        Ilil(context);
    }

    @Override // p253lIL.IL
    public void IL1Iii(int i, int i2, float f, boolean z) {
    }

    @Override // p253lIL.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo8439IL(int i, int i2, float f, boolean z) {
    }

    @Override // p253lIL.IL
    public void I1I(int i, int i2) {
        setTextColor(this.f13266ill);
        setTextSize(this.f13264L11);
    }

    @Override // p253lIL.IL
    public void ILil(int i, int i2) {
        setTextColor(this.f13267);
        setTextSize(this.f13265LlIl);
    }

    public final void Ilil(Context context) {
        setGravity(17);
        int iIL1Iii = p068Lli1l.ILil.IL1Iii(context, 10.0d);
        setPadding(iIL1Iii, 0, iIL1Iii, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // p253lIL.ILil
    public int getContentLeft() {
        Rect rect = new Rect();
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // p253lIL.ILil
    public int getContentRight() {
        Rect rect = new Rect();
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getNormalColor() {
        return this.f13267;
    }

    public int getNormalSize() {
        return this.f13265LlIl;
    }

    public int getSelectedColor() {
        return this.f13266ill;
    }

    public int getSelectedsize() {
        return this.f13264L11;
    }

    public void setNormalColor(int i) {
        this.f13267 = i;
    }

    public void setNormalSize(int i) {
        this.f13265LlIl = i;
    }

    public void setSelectedColor(int i) {
        this.f13266ill = i;
    }

    public void setSelectedsize(int i) {
        this.f13264L11 = i;
    }

    @Override // p253lIL.ILil
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p253lIL.ILil
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }
}
