package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import lii1.I1I;
import p050LL111l.C1261il;
import p200II.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements L11I {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public C1261il f14082L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f14083ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f14084;

    public abstract GSYBaseVideoPlayer ILL();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m9001ILl() {
        return false;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m9002Ll1() {
        return true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m9003lIiI() {
        return true;
    }

    @Override // p200II.L11I
    public void onAutoComplete(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickBlank(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickBlankFullscreen(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickResume(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickResumeFullscreen(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickSeekbar(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickSeekbarFullscreen(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickStartError(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickStartIcon(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickStartThumb(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickStop(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onClickStopFullscreen(String str, Object... objArr) {
    }

    public void onComplete(String str, Object... objArr) {
    }

    public void onEnterFullscreen(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onEnterSmallWidget(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onPlayError(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onQuitSmallWidget(String str, Object... objArr) {
    }

    public void onStartPrepared(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onTouchScreenSeekLight(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onTouchScreenSeekPosition(String str, Object... objArr) {
    }

    @Override // p200II.L11I
    public void onTouchScreenSeekVolume(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract boolean m9004il();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C1261il c1261il = this.f14082L11;
        if (c1261il != null) {
            c1261il.LlLI1();
        }
        if (I1I.m13162lliiI1(this)) {
            return;
        }
        super.onBackPressed();
    }

    public void onPrepared(String str, Object... objArr) {
        C1261il c1261il = this.f14082L11;
        if (c1261il == null) {
            throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
        }
        c1261il.m2144lL(m9004il() && !m9001ILl());
        this.f14083ill = true;
    }

    @Override // p200II.L11I
    public void onQuitFullscreen(String str, Object... objArr) {
        C1261il c1261il = this.f14082L11;
        if (c1261il != null) {
            c1261il.LlLI1();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f14083ill && !this.f14084) {
            ILL().onConfigurationChanged(this, configuration, this.f14082L11, m9002Ll1(), m9003lIiI());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f14083ill) {
            ILL().getCurrentPlayer().release();
        }
        C1261il c1261il = this.f14082L11;
        if (c1261il != null) {
            c1261il.iIlLiL();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ILL().getCurrentPlayer().onVideoPause();
        C1261il c1261il = this.f14082L11;
        if (c1261il != null) {
            c1261il.I11L(true);
        }
        this.f14084 = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ILL().getCurrentPlayer().onVideoResume();
        C1261il c1261il = this.f14082L11;
        if (c1261il != null) {
            c1261il.I11L(false);
        }
        this.f14084 = false;
    }
}
