package com.ruite.ad.offerWall;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeCatalogListener;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class AdjoeOfferWallUtil {
    public static String sdkHash = "7dd44e28ac8a7ecdf7c2496b746d31cd";
    private Activity activity;
    private IOfferWallCallBack callBack;
    private boolean isNowshow;

    public class IL1Iii implements PlaytimeInitialisationListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ boolean f29193IL1Iii;

        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        @Override // io.adjoe.sdk.PlaytimeInitialisationListener
        public void onInitialisationFinished() {
            try {
                if (this.f29193IL1Iii || AdjoeOfferWallUtil.this.isNowshow) {
                    if (AdjoeOfferWallUtil.this.activity != null && !AdjoeOfferWallUtil.this.activity.isFinishing() && !AdjoeOfferWallUtil.this.activity.isDestroyed()) {
                        Playtime.sendUserEvent(AdjoeOfferWallUtil.this.activity, 14, null, null);
                        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(AdjoeOfferWallUtil.this.activity, Playtime.getCatalogIntent(AdjoeOfferWallUtil.this.activity));
                    }
                    AdjoeOfferWallUtil.this.isNowshow = false;
                    if (AdjoeOfferWallUtil.this.callBack != null) {
                        AdjoeOfferWallUtil.this.callBack.onStateChange(1);
                    }
                }
            } catch (Exception unused) {
                AdjoeOfferWallUtil.this.isNowshow = false;
                if (AdjoeOfferWallUtil.this.callBack != null) {
                    AdjoeOfferWallUtil.this.callBack.onStateChange(0);
                }
            }
        }

        public IL1Iii(boolean z) {
            this.f29193IL1Iii = z;
        }

        @Override // io.adjoe.sdk.PlaytimeInitialisationListener
        public void onInitialisationError(Exception exc) {
            AdjoeOfferWallUtil.this.isNowshow = false;
            if (AdjoeOfferWallUtil.this.callBack != null) {
                AdjoeOfferWallUtil.this.callBack.onStateChange(0);
            }
        }
    }

    public class ILil implements PlaytimeCatalogListener {
        @Override // io.adjoe.sdk.PlaytimeCatalogListener
        public void onCatalogOpened(String str) {
        }

        public ILil() {
        }

        @Override // io.adjoe.sdk.PlaytimeCatalogListener
        public void onCatalogClosed(String str) {
            if (AdjoeOfferWallUtil.this.callBack != null) {
                AdjoeOfferWallUtil.this.callBack.onStateChange(1);
            }
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public void initOfferwall(boolean z, String str) {
        if (z) {
            this.isNowshow = z;
        }
        Playtime.init(this.activity.getApplicationContext(), sdkHash, new PlaytimeOptions().setUserId(str).setParams(new PlaytimeParams.Builder().setUaChannel("adjoe_offerwall").build()), new IL1Iii(z));
        Playtime.removeCatalogListener();
        Playtime.setCatalogListener(new ILil());
    }

    public AdjoeOfferWallUtil(Activity activity, String str, IOfferWallCallBack iOfferWallCallBack) {
        this.activity = activity;
        if (!TextUtils.isEmpty(str)) {
            sdkHash = str;
        }
        this.callBack = iOfferWallCallBack;
    }

    public void destory() {
        Playtime.removeCatalogListener();
        this.activity = null;
        this.callBack = null;
    }

    public void startOfferwall(String str) {
        if (Playtime.isInitialized()) {
            Activity activity = this.activity;
            if (activity != null && !activity.isFinishing() && !this.activity.isDestroyed()) {
                try {
                    Playtime.sendUserEvent(this.activity, 14, null, null);
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.activity, Playtime.getCatalogIntent(this.activity));
                    IOfferWallCallBack iOfferWallCallBack = this.callBack;
                    if (iOfferWallCallBack != null) {
                        iOfferWallCallBack.onStateChange(1);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    IOfferWallCallBack iOfferWallCallBack2 = this.callBack;
                    if (iOfferWallCallBack2 != null) {
                        iOfferWallCallBack2.onStateChange(0);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        initOfferwall(true, str);
    }
}
