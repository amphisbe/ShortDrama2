package com.novelah.util;

import android.os.CountDownTimer;

/* JADX INFO: renamed from: com.novelah.util.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lliiI1 extends CountDownTimer {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f28902IL1Iii;

    /* JADX INFO: renamed from: com.novelah.util.l丨liiI1$IL1Iii */
    public interface IL1Iii {
        void everySecond(long j, lliiI1 lliii1);

        void finish();
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.f28902IL1Iii.finish();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        this.f28902IL1Iii.everySecond(j, this);
    }

    public lliiI1(long j, long j2, IL1Iii iL1Iii) {
        super(j, j2);
        this.f28902IL1Iii = iL1Iii;
    }
}
