package com.novelah.widget.discretescrollview.transform;

import android.view.View;
import com.novelah.widget.discretescrollview.transform.Pivot;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii implements I1iIi.IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Pivot f29054IL1Iii = Pivot.X.CENTER.create();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Pivot f29055ILil = Pivot.Y.CENTER.create();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f29053I1I = 0.8f;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float f13715IL = 0.2f;

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.transform.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0679IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IL1Iii f29056IL1Iii = new IL1Iii();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public float f29057ILil = 1.0f;

        public IL1Iii IL1Iii() {
            IL1Iii iL1Iii = this.f29056IL1Iii;
            iL1Iii.f13715IL = this.f29057ILil - iL1Iii.f29053I1I;
            return this.f29056IL1Iii;
        }

        public C0679IL1Iii ILil(float f) {
            this.f29056IL1Iii.f29053I1I = f;
            return this;
        }
    }

    @Override // I1iIi.IL1Iii
    public void IL1Iii(View view, float f) {
        this.f29054IL1Iii.IL1Iii(view);
        this.f29055ILil.IL1Iii(view);
        float fAbs = this.f29053I1I + (this.f13715IL * (1.0f - Math.abs(f)));
        view.setScaleX(fAbs);
        view.setScaleY(fAbs);
    }
}
