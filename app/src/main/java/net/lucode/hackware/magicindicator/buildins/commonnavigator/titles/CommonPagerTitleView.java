package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class CommonPagerTitleView extends FrameLayout implements p253lIL.ILil {

    public interface IL1Iii {
    }

    public interface ILil {
    }

    @Override // p253lIL.IL
    public void I1I(int i, int i2) {
    }

    @Override // p253lIL.IL
    public void IL1Iii(int i, int i2, float f, boolean z) {
    }

    @Override // p253lIL.IL
    public void ILil(int i, int i2) {
    }

    @Override // p253lIL.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo8439IL(int i, int i2, float f, boolean z) {
    }

    public IL1Iii getContentPositionDataProvider() {
        return null;
    }

    public ILil getOnPagerTitleChangeListener() {
        return null;
    }

    public void setContentPositionDataProvider(IL1Iii iL1Iii) {
    }

    public void setContentView(View view) {
        Ilil(view, null);
    }

    public void setOnPagerTitleChangeListener(ILil iLil) {
    }

    public void setContentView(int i) {
        Ilil(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null), null);
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    public void Ilil(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }

    @Override // p253lIL.ILil
    public int getContentBottom() {
        return getBottom();
    }

    @Override // p253lIL.ILil
    public int getContentLeft() {
        return getLeft();
    }

    @Override // p253lIL.ILil
    public int getContentRight() {
        return getRight();
    }

    @Override // p253lIL.ILil
    public int getContentTop() {
        return getTop();
    }
}
