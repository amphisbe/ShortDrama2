package com.novelah.util;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LL1IL extends CountDownTimer {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f28877IL1Iii;

    public interface IL1Iii {
        void everySecond(long j);

        void finish();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        this.f28877IL1Iii.everySecond(j);
    }

    public LL1IL(long j, long j2, IL1Iii iL1Iii) {
        super(j, j2);
        this.f28877IL1Iii = iL1Iii;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        cancel();
        this.f28877IL1Iii.finish();
    }
}
