package com.zhy.view.flowlayout;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.Checkable;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TagView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final int[] f14471 = {R.attr.state_checked};

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f14472ill;

    public View getTagView() {
        return getChildAt(0);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f14472ill;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f14471);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f14472ill != z) {
            this.f14472ill = z;
            refreshDrawableState();
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f14472ill);
    }

    public TagView(Context context) {
        super(context);
    }
}
