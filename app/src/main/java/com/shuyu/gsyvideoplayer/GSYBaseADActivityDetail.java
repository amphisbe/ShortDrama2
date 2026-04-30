package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import lii1.IL1Iii;
import p050LL111l.C1261il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public C1261il f14081LlIl;

    public abstract GSYADVideoPlayer Lil();

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract boolean m9000llL1ii();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p200II.L11I
    public void onComplete(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m8999lIlii() {
        if (this.f14081LlIl.m2143llL1ii() != 1) {
            this.f14081LlIl.I11li1();
        }
        Lil().startWindowFullscreen(this, m9002Ll1(), m9003lIiI());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C1261il c1261il = this.f14081LlIl;
        if (c1261il != null) {
            c1261il.LlLI1();
        }
        if (IL1Iii.m13166lliiI1(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        GSYBaseADActivityDetail<T, R> gSYBaseADActivityDetail;
        Configuration configuration2;
        boolean z = this.f14083ill;
        if (!this.f14084 && Lil().getVisibility() == 0 && LlLI1()) {
            this.f14083ill = false;
            gSYBaseADActivityDetail = this;
            configuration2 = configuration;
            Lil().getCurrentPlayer().onConfigurationChanged(gSYBaseADActivityDetail, configuration2, this.f14081LlIl, m9002Ll1(), m9003lIiI());
        } else {
            gSYBaseADActivityDetail = this;
            configuration2 = configuration;
        }
        super.onConfigurationChanged(configuration2);
        gSYBaseADActivityDetail.f14083ill = z;
    }

    public boolean LlLI1() {
        if (Lil().getCurrentPlayer().getCurrentState() >= 0 && Lil().getCurrentPlayer().getCurrentState() != 0 && Lil().getCurrentPlayer().getCurrentState() != 6) {
            return true;
        }
        return false;
    }

    public void iIi1() {
        Lil().setVisibility(0);
        Lil().startPlayLogic();
        if (ILL().getCurrentPlayer().isIfCurrentIsFullscreen()) {
            m8999lIlii();
            Lil().setSaveBeforeFullSystemUiVisibility(ILL().getSaveBeforeFullSystemUiVisibility());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IL1Iii.m13164ILLIi();
        C1261il c1261il = this.f14081LlIl;
        if (c1261il != null) {
            c1261il.iIlLiL();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p200II.L11I
    public void onEnterFullscreen(String str, Object... objArr) {
        super.onEnterFullscreen(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        IL1Iii.m13165iI1iI();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p200II.L11I
    public void onPrepared(String str, Object... objArr) {
        super.onPrepared(str, objArr);
        if (m9000llL1ii()) {
            iIi1();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        IL1Iii.m13163I1L11L();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, p200II.L11I
    public void onStartPrepared(String str, Object... objArr) {
        super.onStartPrepared(str, objArr);
    }
}
