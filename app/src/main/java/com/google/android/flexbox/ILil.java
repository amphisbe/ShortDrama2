package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ILil {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f26400ILL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f26402Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f6357IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f26403Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f26404LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f6358Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f6359L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f6360iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f6361lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f6362lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f6363llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f6364lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f6365il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f26399IL1Iii = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f26401ILil = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f26398I1I = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f6356IL = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public List f6355ILl = new ArrayList();

    public int I1I() {
        return this.f6357IiL - this.f6359L11I;
    }

    public int IL1Iii() {
        return this.f6360iILLL1;
    }

    public int ILil() {
        return this.f6357IiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5643IL(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f26399IL1Iii = Math.min(this.f26399IL1Iii, (view.getLeft() - flexItem.mo5520IIiI()) - i);
        this.f26401ILil = Math.min(this.f26401ILil, (view.getTop() - flexItem.mo5523IL()) - i2);
        this.f26398I1I = Math.max(this.f26398I1I, view.getRight() + flexItem.mo5527lliiI1() + i3);
        this.f6356IL = Math.max(this.f6356IL, view.getBottom() + flexItem.Lil() + i4);
    }
}
