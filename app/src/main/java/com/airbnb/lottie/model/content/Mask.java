package com.airbnb.lottie.model.content;

import p152lIiI.L11I;
import p152lIiI.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Mask {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final L11I f24619I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MaskMode f24620IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lIiI f24621ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f3641IL;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public L11I I1I() {
        return this.f24619I1I;
    }

    public MaskMode IL1Iii() {
        return this.f24620IL1Iii;
    }

    public lIiI ILil() {
        return this.f24621ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m3689IL() {
        return this.f3641IL;
    }

    public Mask(MaskMode maskMode, lIiI liii, L11I l11i, boolean z) {
        this.f24620IL1Iii = maskMode;
        this.f24621ILil = liii;
        this.f24619I1I = l11i;
        this.f3641IL = z;
    }
}
