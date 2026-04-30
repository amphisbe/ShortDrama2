package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.view.Surface;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public interface IL1Iii {
    void I11L(int i);

    long I1I();

    void IL1Iii(float f, boolean z);

    int ILL();

    void ILil(float f, boolean z);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    void mo9022ILl(p200II.IL1Iii iL1Iii);

    void Ilil(String str);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    boolean mo9023IL();

    void LlLI1(Surface surface);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    void mo9024Ll1(int i);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    boolean mo9025L11I(Context context, File file, String str);

    int getBufferedPercentage();

    long getCurrentPosition();

    int getCurrentVideoHeight();

    int getCurrentVideoWidth();

    long getDuration();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    void iIi1(int i);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    void mo9026iILLL1(String str, Map<String, String> map, boolean z, float f, boolean z2, File file, String str2);

    boolean isPlaying();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    void mo9027lIiI(p200II.IL1Iii iL1Iii);

    p200II.IL1Iii llliI();

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    void mo9028llL1ii(Context context, File file, String str);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    int mo9029lLi1LL();

    void pause();

    void seekTo(long j);

    void start();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    p200II.IL1Iii mo9030il();

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    void mo9031lL(Surface surface);

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    void mo9032l();

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    boolean mo90331();
}
