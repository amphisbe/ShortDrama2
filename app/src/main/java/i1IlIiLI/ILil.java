package i1IlIiLI;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ViewGroup.MarginLayoutParams f29840IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final View f29841ILil;

    public void I1I(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f29840IL1Iii;
        marginLayoutParams.topMargin = i;
        this.f29841ILil.setLayoutParams(marginLayoutParams);
    }

    public void IL1Iii(float f) {
        this.f29840IL1Iii.height = Math.round(f);
        this.f29841ILil.setLayoutParams(this.f29840IL1Iii);
    }

    public void ILil(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f29840IL1Iii;
        marginLayoutParams.leftMargin = i;
        this.f29841ILil.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m9986IL(float f) {
        this.f29840IL1Iii.width = Math.round(f);
        this.f29841ILil.setLayoutParams(this.f29840IL1Iii);
    }

    public ILil(View view) {
        this.f29841ILil = view;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f29840IL1Iii = marginLayoutParams;
        if (marginLayoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) marginLayoutParams).gravity = 8388611;
        }
    }
}
