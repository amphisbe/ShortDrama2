package com.novelah.page.h5;

import I11li1.C1153il;
import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.android.billingclient.api.ProductDetails;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.common.GoogleApiAvailability;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.key.LiveDataConst;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.GetLackCardNameListReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.LuckyAdRewardAmountReq;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Data;
import com.novelah.net.response.GetLackCardNameListResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.net.response.LuckyAdRewardAmountResp;
import com.novelah.net.response.OperateType;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.me.UserInfoActivity;
import com.novelah.page.pay.PayUtil;
import com.novelah.page.pay.entity.SkuDetail;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.entity.QueryCardClassInfoReq;
import com.novelah.storyon.R$raw;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3167ill;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LIll;
import com.novelah.util.LoginUtil;
import com.novelah.util.firebaseutils.CheckFBFailManager;
import com.novelah.util.firebaseutils.CheckFBManager;
import com.novelah.util.firebaseutils.SendCodeUtil;
import com.novelah.util.iI1iI;
import com.novelah.widget.dialog.BaseRewardDialog;
import com.novelah.widget.dialog.InviteAndAskCardDialog;
import com.novelah.widget.dialog.li1Ii1i;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.offerWall.AdjoeOfferWallUtil;
import com.ruite.ad.offerWall.FyberOfferWallUtil;
import com.ruite.ad.offerWall.IOfferWallCallBack;
import com.ruite.ad.offerWall.OfferWallUtil;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.reward.RewardInterface;
import com.ruite.ad.utils.SPUtils;
import com.ruite.easyad.interstitial.DismissInterface;
import com.ruite.easyad.interstitial.VideoAdForWebUtil;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class iILLl implements p120ilILI.IL1Iii {
    public Activity activity;
    private AdjoeOfferWallUtil adjoeOfferWallUtil;
    private FyberOfferWallUtil fyberOfferWallUtil;
    private String isCallBack = "0";
    private String javascriptStr = "";
    private RewardInterface rewardInterface;
    private OfferWallUtil tapjoyOfferWallUtil;
    public WebView view_login_fragment_phone;

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I11li1 */
    public class I11li1 implements Runnable {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I11li1$IL1Iii */
        public class IL1Iii implements VideoAdForWebUtil.JuanBingReadyListener {

            /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I11li1$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class RunnableC0635IL1Iii implements Runnable {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ boolean f8774ill;

                public RunnableC0635IL1Iii(boolean z) {
                    this.f8774ill = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().getName();
                    if (this.f8774ill) {
                        iILLl.this.view_login_fragment_phone.loadUrl("javascript:isVideoAdReadyForWeb(1)");
                    } else {
                        iILLl.this.view_login_fragment_phone.loadUrl("javascript:isVideoAdReadyForWeb(0)");
                    }
                }
            }

            public IL1Iii() {
            }

            @Override // com.ruite.easyad.interstitial.VideoAdForWebUtil.JuanBingReadyListener
            public void JuanBingReady(boolean z) {
                Activity activity;
                iILLl iilll = iILLl.this;
                if (iilll.view_login_fragment_phone == null || (activity = iilll.activity) == null || activity.isDestroyed()) {
                    return;
                }
                iILLl.this.activity.runOnUiThread(new RunnableC0635IL1Iii(z));
            }
        }

        public I11li1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoAdForWebUtil.getInstance().isJuanBingReady(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I1I */
    public class I1I implements RewardInterface {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I1I$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLl iilll = iILLl.this;
                iilll.view_login_fragment_phone.loadUrl(iilll.javascriptStr);
            }
        }

        public I1I() {
        }

        @Override // com.ruite.ad.reward.RewardInterface
        public void onReward(boolean z, String str, String str2, String str3, String str4, String str5) {
            Activity activity;
            WebView webView;
            if (!z || (activity = iILLl.this.activity) == null || activity.isFinishing() || !iILLl.this.isCallBack.equals("1") || iILLl.this.javascriptStr == null || TextUtils.isEmpty(iILLl.this.javascriptStr) || (webView = iILLl.this.view_login_fragment_phone) == null) {
                return;
            }
            webView.post(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8777ill;

        public IL1Iii(int i) {
            this.f8777ill = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8777ill + ")");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$ILL */
    public class ILL implements Runnable {
        public ILL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:isCodeSendForWeb(3)");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$ILil */
    public class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8780ill;

        public ILil(int i) {
            this.f8780ill = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8780ill + ")");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C2751ILl implements J2KCallBackWithT {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$IL丨丨l$IL1Iii */
        public class IL1Iii implements C1153il.iIi1 {
            @Override // I11li1.C1153il.iIi1
            public void onSkuDetailsError(String str) {
            }

            public IL1Iii() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void ILil(String str) {
                iILLl.this.view_login_fragment_phone.loadUrl("javascript:sendSkuDetailData(" + str + ")");
            }

            @Override // I11li1.C1153il.iIi1
            public void onSkuDetailsResponse(List list) {
                Activity activity;
                List<ProductDetails> listM16442iILLL1 = p254lL.ILil.Ilil().m16442iILLL1();
                if (!AbstractC3165ILl.IL1Iii(listM16442iILLL1)) {
                    ArrayList arrayList = new ArrayList();
                    for (ProductDetails productDetails : listM16442iILLL1) {
                        SkuDetail skuDetail = new SkuDetail();
                        skuDetail.productId = productDetails.getProductId();
                        skuDetail.price = PayUtil.INSTANCE.getFormattedPrice(productDetails);
                        arrayList.add(skuDetail);
                    }
                    final String strI11li1 = new com.google.gson.I1I().I11li1(arrayList);
                    iILLl iilll = iILLl.this;
                    if (iilll.view_login_fragment_phone != null && (activity = iilll.activity) != null && !activity.isDestroyed()) {
                        iILLl.this.activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.LI丨丨l丨l
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f8741ill.ILil(strI11li1);
                            }
                        });
                    }
                }
            }
        }

        public C2751ILl() {
        }

        @Override // com.novelah.net.J2KCallBackWithT
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void backT(BuyPointResponse buyPointResponse) {
            if (buyPointResponse == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (BuyPointResponse.BuyPoint buyPoint : buyPointResponse.cardList) {
                if (!TextUtils.isEmpty(buyPoint.paymentPlatformProductCode)) {
                    arrayList.add(buyPoint.paymentPlatformProductCode);
                }
            }
            p254lL.ILil.Ilil().ILL(arrayList, new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I丨L, reason: invalid class name */
    public class IL implements Runnable {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I丨L$IL1Iii */
        public class IL1Iii implements RewardAdUtil.RewardAdReadyListener {

            /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I丨L$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class RunnableC0636IL1Iii implements Runnable {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ boolean f8783ill;

                public RunnableC0636IL1Iii(boolean z) {
                    this.f8783ill = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().getName();
                    if (this.f8783ill) {
                        iILLl.this.view_login_fragment_phone.loadUrl("javascript:isRewardAdReadyForWeb(1)");
                    } else {
                        iILLl.this.view_login_fragment_phone.loadUrl("javascript:isRewardAdReadyForWeb(0)");
                    }
                }
            }

            public IL1Iii() {
            }

            @Override // com.ruite.ad.reward.RewardAdUtil.RewardAdReadyListener
            public void isRewardAdReady(boolean z) {
                WebView webView = iILLl.this.view_login_fragment_phone;
                if (webView != null) {
                    webView.post(new RunnableC0636IL1Iii(z));
                }
            }
        }

        public IL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardAdUtil.getInstance().isRewardAdReady(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I丨iL, reason: invalid class name */
    public class IiL implements IOfferWallCallBack {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$I丨iL$IL1Iii */
        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f8785ill;

            public IL1Iii(int i) {
                this.f8785ill = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8785ill + ")");
            }
        }

        public IiL() {
        }

        @Override // com.ruite.ad.offerWall.IOfferWallCallBack
        public void onStateChange(int i) {
            iILLl.this.view_login_fragment_phone.post(new IL1Iii(i));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$Lil */
    public class Lil extends iiLIL.IL1Iii<HashMap<String, Object>> {
        public Lil() {
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$LlLI1 */
    public class LlLI1 implements BaseRewardDialog.RewardCallBack {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f27859I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27860IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f27861ILil;

        public LlLI1(String str, String str2, int i) {
            this.f27860IL1Iii = str;
            this.f27861ILil = str2;
            this.f27859I1I = i;
        }

        public final /* synthetic */ void ILil(LuckyAdRewardAmountResp luckyAdRewardAmountResp) {
            Activity activity;
            Activity activity2 = iILLl.this.activity;
            if (activity2 != null && !activity2.isDestroyed()) {
                Activity activity3 = iILLl.this.activity;
                if (activity3 instanceof BaseActivity) {
                    ((BaseActivity) activity3).dismissLoading();
                }
            }
            if (luckyAdRewardAmountResp == null || TextUtils.isEmpty(luckyAdRewardAmountResp.getGold()) || (activity = iILLl.this.activity) == null || activity.isDestroyed()) {
                return;
            }
            BaseRewardDialog.INSTANCE.showBaseRewardDialog(iILLl.this.activity, false, true, false, null, BaseRewardDialog.rewardDouble, luckyAdRewardAmountResp.getGold(), "", null);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void deal(java.lang.String r3) {
            /*
                r2 = this;
                int r0 = r3.hashCode()
                r1 = 1
                switch(r0) {
                    case -1901031934: goto L27;
                    case 3482197: goto L1d;
                    case 198685639: goto L13;
                    case 1521083514: goto L9;
                    default: goto L8;
                }
            L8:
                goto L31
            L9:
                java.lang.String r0 = "lotteryDouble"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L31
                r3 = 3
                goto L32
            L13:
                java.lang.String r0 = "lotteryPoint"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L31
                r3 = 2
                goto L32
            L1d:
                java.lang.String r0 = "quiz"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L31
                r3 = r1
                goto L32
            L27:
                java.lang.String r0 = "inviteBox"
                boolean r3 = r3.equals(r0)
                if (r3 == 0) goto L31
                r3 = 0
                goto L32
            L31:
                r3 = -1
            L32:
                if (r3 == 0) goto L3d
                if (r3 == r1) goto L37
                return
            L37:
                com.novelah.page.h5.丨iI丨丨LLl r3 = com.novelah.page.h5.iILLl.this
                r3.closeRootVC()
                return
            L3d:
                com.novelah.page.h5.丨iI丨丨LLl r3 = com.novelah.page.h5.iILLl.this
                android.webkit.WebView r3 = r3.view_login_fragment_phone
                java.lang.String r0 = "javascript:getOk()"
                r3.loadUrl(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.h5.iILLl.LlLI1.deal(java.lang.String):void");
        }

        @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
        public void play(String str) {
            str.getClass();
            switch (str) {
                case "lotteryCard":
                case "quiz":
                case "lotteryDouble":
                    iILLl.this.view_login_fragment_phone.loadUrl("javascript:receiveDoubleCard()");
                    break;
                case "lotteryPoint":
                    if (!TextUtils.isEmpty(this.f27860IL1Iii)) {
                        Activity activity = iILLl.this.activity;
                        if (activity != null && !activity.isDestroyed()) {
                            Activity activity2 = iILLl.this.activity;
                            if (activity2 instanceof BaseActivity) {
                                ((BaseActivity) activity2).showLoading();
                            }
                        }
                        JavaToKotlinNet.INSTANCE.luckyAdRewardAmount(new LuckyAdRewardAmountReq(this.f27861ILil, this.f27859I1I, this.f27860IL1Iii), new J2KCallBackWithT() { // from class: com.novelah.page.h5.il丨l丨
                            @Override // com.novelah.net.J2KCallBackWithT
                            public final void backT(Object obj) {
                                this.f27846IL1Iii.ILil((LuckyAdRewardAmountResp) obj);
                            }
                        });
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$Ll丨1, reason: invalid class name */
    public class Ll1 implements C1153il.iIi1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27862IL1Iii;

        public Ll1(String str) {
            this.f27862IL1Iii = str;
        }

        public final /* synthetic */ void ILil() {
            Activity activity = iILLl.this.activity;
            ILLIi.Ilil(activity, activity.getString(R$string.sub_fail));
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsError(String str) {
            WebView webView = iILLl.this.view_login_fragment_phone;
            if (webView != null) {
                webView.post(new Runnable() { // from class: com.novelah.page.h5.L丨1l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8752ill.ILil();
                    }
                });
            }
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsResponse(List list) {
            H5Activity.INSTANCE.setFrom("1");
            HomeActivity.Companion companion = HomeActivity.INSTANCE;
            companion.setCardClassId(this.f27862IL1Iii.split(",")[1] + "");
            p254lL.ILil.Ilil().Lil(iILLl.this.activity, this.f27862IL1Iii.split(",")[0]);
            companion.sendEvent(this.f27862IL1Iii.split(",")[0], "", "");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements IOfferWallCallBack {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$L丨1丨1丨I$IL1Iii */
        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f8788ill;

            public IL1Iii(int i) {
                this.f8788ill = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8788ill + ")");
            }
        }

        public L11I() {
        }

        @Override // com.ruite.ad.offerWall.IOfferWallCallBack
        public void onStateChange(int i) {
            Activity activity = iILLl.this.activity;
            if (activity == null || activity.isDestroyed()) {
                return;
            }
            iILLl.this.view_login_fragment_phone.post(new IL1Iii(i));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$iIi1 */
    public class iIi1 implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ iI1iI f8791ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f8792;

        public iIi1(iI1iI ii1ii, String str) {
            this.f8791ill = ii1ii;
            this.f8792 = str;
        }

        public final /* synthetic */ void ILil(String str, GetLackCardNameListResp getLackCardNameListResp) {
            Activity activity;
            if (getLackCardNameListResp == null || getLackCardNameListResp.getLackCardNameList() == null || (activity = iILLl.this.activity) == null || activity.isFinishing() || iILLl.this.activity.isDestroyed()) {
                return;
            }
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(iILLl.this.activity);
            Boolean bool = Boolean.TRUE;
            c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(new InviteAndAskCardDialog(iILLl.this.activity, InviteAndAskCardDialog.SHOW_TYPE.Invite, getLackCardNameListResp.getLackCardNameList().isEmpty(), str)).show();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!LoginUtil.INSTANCE.isLogin(iILLl.this.activity) || AbstractC3169il.I1I(this.f8791ill.f13096iILLL1.getId())) {
                return;
            }
            GetLackCardNameListReq getLackCardNameListReq = new GetLackCardNameListReq(this.f8792);
            JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
            final String str = this.f8792;
            javaToKotlinNet.getLackCardNameList(getLackCardNameListReq, new J2KCallBackWithT() { // from class: com.novelah.page.h5.丨丨丨丨
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f27869IL1Iii.ILil(str, (GetLackCardNameListResp) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$iIlLiL */
    public class iIlLiL implements DismissInterface {
        public iIlLiL() {
        }

        @Override // com.ruite.easyad.interstitial.DismissInterface
        public void dismiss() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:interstitialAdFinish()");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements IOfferWallCallBack {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$iI丨LLL1$IL1Iii */
        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f8793ill;

            public IL1Iii(int i) {
                this.f8793ill = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8793ill + ")");
            }
        }

        public iILLL1() {
        }

        @Override // com.ruite.ad.offerWall.IOfferWallCallBack
        public void onStateChange(int i) {
            iILLl.this.view_login_fragment_phone.post(new IL1Iii(i));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$lIi丨I, reason: invalid class name */
    public class lIiI implements C1153il.iIi1 {
        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsError(String str) {
        }

        public lIiI() {
        }

        public final /* synthetic */ void ILil(String str) {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:sendPrice(" + str + ")");
        }

        @Override // I11li1.C1153il.iIi1
        public void onSkuDetailsResponse(List list) {
            Activity activity;
            if (!AbstractC3165ILl.IL1Iii(list)) {
                final String strI11li1 = new com.google.gson.I1I().I11li1(PayUtil.INSTANCE.getFormattedPrice((ProductDetails) list.get(0)));
                iILLl iilll = iILLl.this;
                if (iilll.view_login_fragment_phone != null && (activity = iilll.activity) != null && !activity.isDestroyed()) {
                    iILLl.this.activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.I丨Ii
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f8736ill.ILil(strI11li1);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$lI丨lii, reason: invalid class name */
    public class lIlii implements View.OnClickListener {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public lIlii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("records_rewards"));
            if (LoginUtil.INSTANCE.isLogin(iILLl.this.activity)) {
                Activity activity = iILLl.this.activity;
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, com.novelah.util.llliI.I1I(activity));
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements View.OnClickListener {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public llL1ii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LoginUtil.INSTANCE.isLogin(iILLl.this.activity)) {
                Activity activity = iILLl.this.activity;
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Book_City));
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {
        public lLi1LL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:isRewardAdReadyForWeb(0)");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2752il implements IOfferWallCallBack {

        /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$丨il$IL1Iii */
        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f8798ill;

            public IL1Iii(int i) {
                this.f8798ill = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                iILLl.this.view_login_fragment_phone.loadUrl("javascript:onOfferWallStateChange(" + this.f8798ill + ")");
            }
        }

        public C2752il() {
        }

        @Override // com.ruite.ad.offerWall.IOfferWallCallBack
        public void onStateChange(int i) {
            Activity activity = iILLl.this.activity;
            if (activity == null || activity.isDestroyed()) {
                return;
            }
            iILLl.this.view_login_fragment_phone.post(new IL1Iii(i));
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.h5.丨iI丨丨LLl$丨lL, reason: invalid class name */
    public class lL implements Runnable {
        public lL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            iILLl.this.view_login_fragment_phone.loadUrl("javascript:isVideoAdReadyForWeb(0)");
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @JavascriptInterface
    public void callService() {
    }

    @JavascriptInterface
    public abstract void changSwipeRefreshLayoutState(String str);

    @JavascriptInterface
    public abstract void changeTitle(String str);

    public void doJuanBing(int i, String str) {
        if (i == 1) {
            m7626lIlii(str);
        } else if (i == 2) {
            iIi1(str);
        } else {
            if (i != 3) {
                return;
            }
            m7624l1IIi1(str);
        }
    }

    @JavascriptInterface
    public void initIronSourceOfferwall(String str) {
    }

    @JavascriptInterface
    public void initJuanBing(String str) {
        generateRandomArray(3, str);
    }

    @JavascriptInterface
    public abstract void jumpRightBtn(String str, String str2, String str3);

    @JavascriptInterface
    public void openIronSourceOfferwall(String str) {
    }

    @JavascriptInterface
    public abstract void showCloseBtn(String str);

    @JavascriptInterface
    public void showJuanBing(String str) {
        generateRandomArray(6, str);
    }

    @JavascriptInterface
    public abstract void showLeftBtn(String str);

    public final /* synthetic */ void I11L(String str, GetLackCardNameListResp getLackCardNameListResp) {
        Activity activity;
        if (getLackCardNameListResp == null || getLackCardNameListResp.getLackCardNameList() == null || (activity = this.activity) == null || activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(this.activity);
        Boolean bool = Boolean.TRUE;
        c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(bool).ILil(new InviteAndAskCardDialog(this.activity, InviteAndAskCardDialog.SHOW_TYPE.Invite, getLackCardNameListResp.getLackCardNameList().isEmpty(), str)).show();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final /* synthetic */ void m7622L111(int i) {
        Activity activity = this.activity;
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        this.view_login_fragment_phone.post(new IL1Iii(i));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final /* synthetic */ void m7623LlLLL(String str, View view) {
        if (LoginUtil.INSTANCE.isLogin(this.activity)) {
            H5Activity.INSTANCE.open(this.activity, str);
            if (str.contains("inviteFriend")) {
                App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("invite_myfriends"));
            } else if (str.contains("domainList")) {
                App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("channel_recording"));
            } else if (str.contains("ranking")) {
                App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("rewards_ranking"));
            }
        }
    }

    @JavascriptInterface
    public void cancelDot() {
        p2691lIii.IL1Iii.IL1Iii(LiveDataConst.INVITE_FRIEND_NUMBER.name()).I1I("");
    }

    public void clickLeftBtn() {
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.loadUrl("javascript:clickLeftBtn()");
        }
    }

    @JavascriptInterface
    public void close() {
        Activity activity = this.activity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.activity.finish();
    }

    @JavascriptInterface
    public void closeRootVC() {
        Activity activity = this.activity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.activity.finish();
    }

    @JavascriptInterface
    public void copyCode(String str) {
        ((ClipboardManager) this.activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        ILLIi.ILil(this.activity, R$string.copy_success);
    }

    public void destroy() {
        AdjoeOfferWallUtil adjoeOfferWallUtil = this.adjoeOfferWallUtil;
        if (adjoeOfferWallUtil != null) {
            adjoeOfferWallUtil.destory();
        }
        FyberOfferWallUtil fyberOfferWallUtil = this.fyberOfferWallUtil;
        if (fyberOfferWallUtil != null) {
            fyberOfferWallUtil.destory();
        }
        OfferWallUtil offerWallUtil = this.tapjoyOfferWallUtil;
        if (offerWallUtil != null) {
            offerWallUtil.destory();
        }
    }

    @JavascriptInterface
    public void doBuy(final String str) {
        Activity activity = this.activity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.丨丨丨1丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f8811ill.I11li1(str);
            }
        });
    }

    public void generateRandomArray(int i, String str) {
        doJuanBing(i / 3, str);
    }

    @JavascriptInterface
    public void getCard(final String str) {
        JavaToKotlinNet.INSTANCE.getLackCardNameList(new GetLackCardNameListReq(str), new J2KCallBackWithT() { // from class: com.novelah.page.h5.llI
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f27850IL1Iii.I11L(str, (GetLackCardNameListResp) obj);
            }
        });
    }

    public void goJumpRightBtn(String str, String str2, final String str3, iI1iI ii1ii) {
        ii1ii.f13096iILLL1.setVisibility(0);
        ii1ii.f13096iILLL1.setTextColor(ContextCompat.getColor(this.activity, 2131100289));
        ii1ii.f13096iILLL1.setText(str2);
        if (str.equals("1")) {
            ii1ii.f13096iILLL1.setOnClickListener(new llL1ii());
            return;
        }
        if (str.equals("2")) {
            ii1ii.f13096iILLL1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.l1IIi1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8767ill.m7628l(view);
                }
            });
            return;
        }
        if (str.equals("3")) {
            ii1ii.f13096iILLL1.setOnClickListener(new lIlii());
            return;
        }
        if (str.equals("4")) {
            ii1ii.f13096iILLL1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8729ill.m76311(view);
                }
            });
            return;
        }
        if (str.equals("5")) {
            ii1ii.f13096iILLL1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.h5.丨lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8802ill.m7623LlLLL(str3, view);
                }
            });
        } else if ("6".equals(str)) {
            ii1ii.f13096iILLL1.setTextColor(ContextCompat.getColor(this.activity, 2131099722));
            ii1ii.f13096iILLL1.setOnClickListener(new iIi1(ii1ii, str3));
        }
    }

    @JavascriptInterface
    public void goldVoice() {
        com.novelah.util.lLi1LL.IL1Iii(this.activity, R$raw.transferdropgold).I1I();
    }

    public final void iIi1(final String str) {
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.novelah.page.h5.丨丨
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8805ill.m7627lL(str);
                }
            });
        }
    }

    public final /* synthetic */ void iIlLiL() {
        Activity activity = this.activity;
        ILLIi.Ilil(activity, activity.getString(R$string.sub_fail));
    }

    @JavascriptInterface
    public void initRewardAd(final String str) {
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.novelah.page.h5.LL1IL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8743ill.LL1IL(str);
                }
            });
        }
    }

    @JavascriptInterface
    public void isJuanBingReady(String str) {
        generateRandomArray(9, str);
    }

    @JavascriptInterface
    public void jumpByPopup(String str, String str2, String str3) {
        com.novelah.util.llliI.m8553L11I(this.activity, str, str2, str3);
    }

    @JavascriptInterface
    public void jumpWay(String str, String str2) {
        try {
            com.novelah.util.llliI.m8555lLi1LL(this.activity, str, str2);
        } catch (Exception unused) {
            if ("1".equals(str)) {
                AppUtils.INSTANCE.startBrowser(str2, this.activity);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final /* synthetic */ void m7625lIII(int i) {
        Activity activity = this.activity;
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        this.view_login_fragment_phone.post(new ILil(i));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m7626lIlii(final String str) {
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.novelah.page.h5.llliI
                @Override // java.lang.Runnable
                public final void run() {
                    iILLl.m7617iILLL1(str);
                }
            });
        }
    }

    public final /* synthetic */ void llI(String str, String str2, String str3, String str4, int i) {
        BaseRewardDialog.INSTANCE.showBaseRewardDialog(this.activity, false, true, false, null, str, str2, str3, new LlLI1(str4, str2, i));
    }

    public final /* synthetic */ void llliI(String str) {
        this.view_login_fragment_phone.loadUrl("javascript:sendSkuDetailData(" + str + ")");
    }

    @JavascriptInterface
    public void loginAgain() {
        LoginUtil.INSTANCE.isLogin(this.activity);
        this.activity.finish();
    }

    @JavascriptInterface
    public void loginApp() {
        LoginUtil.INSTANCE.isLogin(this.activity);
    }

    @JavascriptInterface
    public void loginOut() {
        LoginUtil.INSTANCE.logout(this.activity);
        Activity activity = this.activity;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Book_City));
    }

    @JavascriptInterface
    public void loginOutJumpToMe() {
        LoginUtil.INSTANCE.logout(this.activity);
        Activity activity = this.activity;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Me));
    }

    @Override // p120ilILI.IL1Iii
    public void onBackData(int i, Object obj) {
        switch (i) {
            case MainConstant.ACTION_CHECK /* 34968 */:
                Data data = (Data) obj;
                CheckFBFailManager.INSTANCE.getInstance().getCheckFBFail(this.activity, "2.0", data.getVid(), data.getFailmsg());
                if (!TextUtils.equals(data.getType(), "1")) {
                    this.view_login_fragment_phone.loadUrl("javascript:isCodeVerifyForWeb(0)");
                } else {
                    this.view_login_fragment_phone.loadUrl("javascript:isCodeVerifyForWeb('" + data.getVid() + "')");
                }
                break;
            case MainConstant.ACTION_SEND /* 34969 */:
                Data data2 = (Data) obj;
                CheckFBManager.INSTANCE.getInstance().getCheckFB(this.activity, data2.getMobile(), data2.getInfversion(), data2.getSmsContent(), data2.getSmsType(), data2.getSmsStatus(), data2.getReturnCode());
                if (!TextUtils.equals(data2.getType(), "1")) {
                    this.view_login_fragment_phone.loadUrl("javascript:isCodeSendForWeb(0)");
                } else {
                    this.view_login_fragment_phone.loadUrl("javascript:isCodeSendForWeb(1)");
                }
                break;
        }
    }

    @JavascriptInterface
    public void openBookByCorrection(final String str, String str2, final String str3, final String str4) {
        JavaToKotlinNet.INSTANCE.getNovelDetailInfo(new GetNovelDetailInfoReq("", str2), new J2KCallBackWithT() { // from class: com.novelah.page.h5.lI丨II
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f27848IL1Iii.m7630LLlI1(str3, str, str4, (GetNovelDetailInfoResp) obj);
            }
        });
    }

    @JavascriptInterface
    public void openBrowser(String str) {
        try {
            Intent uri = str.startsWith("intent") ? Intent.parseUri(str, 1) : new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (uri != null) {
                AppUtils appUtils = AppUtils.INSTANCE;
                if (appUtils.isHuawei()) {
                    uri.setPackage(appUtils.getDefaultBrowser(this.activity));
                }
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setFlags(268435456);
            }
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.activity, uri);
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void openOtherApp(String str, String str2) {
        try {
            Intent launchIntentForPackage = this.activity.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                AppUtils.INSTANCE.startBrowserGooglePlay(str2, this.activity);
                return;
            }
            launchIntentForPackage.putExtra("downloadUrl", str2);
            launchIntentForPackage.setFlags(268435456);
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.activity, launchIntentForPackage);
        } catch (Exception unused) {
            AppUtils.INSTANCE.startBrowserGooglePlay(str2, this.activity);
        }
    }

    @JavascriptInterface
    public void openWebview(String str) {
        Activity activity = this.activity;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, str, MainConstant.Dont_Add_Param, true, false));
    }

    @JavascriptInterface
    public void refreshWindow() {
        this.view_login_fragment_phone.reload();
    }

    @JavascriptInterface
    public void saveImageUrl(String str) {
        if (ContextCompat.checkSelfPermission(this.activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            if (arrayList.size() > 0) {
                ActivityCompat.requestPermissions(this.activity, (String[]) arrayList.toArray(new String[arrayList.size()]), 3);
                return;
            }
            return;
        }
        int width = this.view_login_fragment_phone.getWidth();
        int height = this.view_login_fragment_phone.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        this.view_login_fragment_phone.layout(0, 0, width, height);
        this.view_login_fragment_phone.draw(canvas);
        float f = width / (this.activity.getResources().getDisplayMetrics().densityDpi / 160.0f);
        float f2 = (f >= 750.0f ? 1.0f : f / 750.0f) * 100.0f;
        int iIL1Iii = iIL.I1I.IL1Iii(this.activity, 5.83f * f2);
        int iIL1Iii2 = iIL.I1I.IL1Iii(this.activity, f2 * 8.39f);
        float width2 = (bitmapCreateBitmap.getWidth() - iIL1Iii) / 2;
        float height2 = (bitmapCreateBitmap.getHeight() - iIL1Iii2) / 2;
        Matrix matrix = new Matrix();
        matrix.postScale(0.5f, 0.5f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, (int) width2, (int) height2, iIL1Iii, iIL1Iii2, matrix, true);
        if (bitmapCreateBitmap2 == null) {
            ILLIi.ILil(this.activity, R$string.saved_fail);
            return;
        }
        com.novelah.page.h5.iIi1.IL1Iii(bitmapCreateBitmap2, bitmapCreateBitmap2.toString() + com.novelah.util.llL1ii.IL1Iii() + ".JPEG", this.activity);
    }

    @JavascriptInterface
    public void shareChannel(String str, String str2, String str3, String str4) {
        List<GetShareInfoResponse> list;
        if (!str.equals(TtmlNode.COMBINE_ALL)) {
            LIll.m8528lLi1LL(str4, str, this.activity, false);
            return;
        }
        String string = SPUtils.getString(MainConstant.GetArticleShareInfo, "");
        if (string.isEmpty() || (list = GetShareInfoResponse.getclazz2(string)) == null || list.size() <= 0) {
            return;
        }
        new li1Ii1i().ILil(this.activity, list, str4, SPUtils.getString(MainConstant.RELAY_SUCCESS_REWARD_GOLD_STR, ""));
    }

    @JavascriptInterface
    public void shareContent(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        AbstractC3167ill.IL1Iii(this.activity, str, str2);
    }

    @JavascriptInterface
    public void showRewardAd(final String str, final String str2, final String str3) {
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.novelah.page.h5.丨丨LLlI1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8809ill.m7629(str, str2, str3);
                }
            });
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cb A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0014, B:8:0x003c, B:11:0x0044, B:12:0x004a, B:81:0x01c4, B:84:0x01cb, B:86:0x01cf, B:43:0x009e, B:46:0x00ae, B:47:0x00b8, B:51:0x00cb, B:55:0x00de, B:60:0x00f5, B:62:0x0118, B:58:0x00e5, B:54:0x00d4, B:50:0x00c1, B:63:0x012a, B:67:0x013d, B:71:0x0155, B:70:0x014b, B:66:0x0133, B:72:0x0180, B:76:0x0190, B:80:0x01a0, B:79:0x0198, B:75:0x0188, B:14:0x004e, B:19:0x005b, B:22:0x0065, B:25:0x006f, B:28:0x0079, B:7:0x0034), top: B:90:0x0014 }] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void showRewardDialog(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.h5.iILLl.showRewardDialog(java.lang.String):void");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final /* synthetic */ void m7628l(View view) {
        if (LoginUtil.INSTANCE.isLogin(this.activity)) {
            Activity activity = this.activity;
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Invite));
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final /* synthetic */ void m7630LLlI1(String str, String str2, String str3, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        if (getNovelDetailInfoResp == null) {
            return;
        }
        List<ChapterBean> chapterList = getNovelDetailInfoResp.getChapterList();
        com.novelah.util.IiL.ILil().I1I("chapterBeans", chapterList);
        try {
            ReadActivity.INSTANCE.open(this.activity, chapterList, getNovelDetailInfoResp.getNovelInfo(), Long.valueOf(Long.parseLong(str)), true, "2".equals(str2), str3);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final /* synthetic */ void m76311(View view) {
        if (LoginUtil.INSTANCE.isLogin(this.activity)) {
            Activity activity = this.activity;
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Me));
        }
    }

    public iILLl(Activity activity, WebView webView) {
        this.activity = activity;
        this.view_login_fragment_phone = webView;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m7617iILLL1(String str) {
        if (!ADUtil.isShowAdViewByCode(str)) {
            return;
        }
        VideoAdForWebUtil.getInstance().loadJuanBingAd(str);
    }

    public final /* synthetic */ void I11li1(String str) {
        if (!TextUtils.isEmpty(str) && !AbstractC3169il.ILil()) {
            if (p254lL.ILil.Ilil().ILil()) {
                p254lL.ILil.Ilil().m16441L11I(str.split(",")[0], new Ll1(str));
                return;
            }
            WebView webView = this.view_login_fragment_phone;
            if (webView != null) {
                webView.post(new Runnable() { // from class: com.novelah.page.h5.丨l丨
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8804ill.iIlLiL();
                    }
                });
            }
        }
    }

    public final /* synthetic */ void LL1IL(String str) {
        if (ADUtil.isShowAdViewByCode(str)) {
            this.rewardInterface = new I1I();
            if (!ADUtil.isShowAdViewByCode(str)) {
                return;
            }
            RewardAdUtil.getInstance().loadRewardAd();
        }
    }

    @JavascriptInterface
    public void getAnalyticsWeb(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            App.fireBaseInstance.IL1Iii(str, App.INSTANCE.getAnalyticsBundle(str2));
        }
    }

    @JavascriptInterface
    public void getSkuDetail() {
        Activity activity;
        List<ProductDetails> listM16442iILLL1 = p254lL.ILil.Ilil().m16442iILLL1();
        if (!AbstractC3165ILl.IL1Iii(listM16442iILLL1)) {
            ArrayList arrayList = new ArrayList();
            for (ProductDetails productDetails : listM16442iILLL1) {
                SkuDetail skuDetail = new SkuDetail();
                skuDetail.productId = productDetails.getProductId();
                skuDetail.price = PayUtil.INSTANCE.getFormattedPrice(productDetails);
                arrayList.add(skuDetail);
            }
            final String strI11li1 = new com.google.gson.I1I().I11li1(arrayList);
            if (this.view_login_fragment_phone != null && (activity = this.activity) != null && !activity.isDestroyed()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.novelah.page.h5.L丨lLLL
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8754ill.llliI(strI11li1);
                    }
                });
                return;
            }
            return;
        }
        JavaToKotlinNet.INSTANCE.queryCardClassInfo(new QueryCardClassInfoReq(), new C2751ILl());
    }

    @JavascriptInterface
    public void initAdjoeOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        if (this.adjoeOfferWallUtil != null) {
            return;
        }
        AdjoeOfferWallUtil adjoeOfferWallUtil = new AdjoeOfferWallUtil(this.activity, str, new IOfferWallCallBack() { // from class: com.novelah.page.h5.I11L
            @Override // com.ruite.ad.offerWall.IOfferWallCallBack
            public final void onStateChange(int i) {
                this.f27844IL1Iii.m7625lIII(i);
            }
        });
        this.adjoeOfferWallUtil = adjoeOfferWallUtil;
        adjoeOfferWallUtil.initOfferwall(false, com.example.mvvm.utils.Lil.m4426IL());
    }

    @JavascriptInterface
    public void initFyberOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        if (this.fyberOfferWallUtil != null) {
            return;
        }
        FyberOfferWallUtil fyberOfferWallUtil = new FyberOfferWallUtil(this.activity, str, new L11I());
        this.fyberOfferWallUtil = fyberOfferWallUtil;
        fyberOfferWallUtil.initOfferwall(false);
    }

    @JavascriptInterface
    public void initTapjoyOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        if (this.tapjoyOfferWallUtil != null) {
            return;
        }
        OfferWallUtil offerWallUtil = new OfferWallUtil(this.activity, str, new iILLL1());
        this.tapjoyOfferWallUtil = offerWallUtil;
        offerWallUtil.initTapjoyOfferwall(false);
    }

    @JavascriptInterface
    public void isRewardAdReady(String str) {
        if (ADUtil.isShowAdViewByCode(str)) {
            WebView webView = this.view_login_fragment_phone;
            if (webView != null) {
                webView.post(new IL());
                return;
            }
            return;
        }
        WebView webView2 = this.view_login_fragment_phone;
        if (webView2 != null) {
            webView2.post(new lLi1LL());
        }
    }

    @JavascriptInterface
    public void jumpView(String str) {
        str.getClass();
        switch (str) {
            case "1":
                Activity activity = this.activity;
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Book_City));
                break;
            case "2":
                if (LoginUtil.INSTANCE.isLogin(this.activity)) {
                    H5Activity.INSTANCE.open(this.activity, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI), MainConstant.APP_H5_SHOURUMINGXI);
                    break;
                }
                break;
            case "3":
                Activity activity2 = this.activity;
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity2, HomeActivity.INSTANCE.getIntent(activity2, HomeActivity.Tab_Me));
                break;
            case "4":
                H5Activity.INSTANCE.open(this.activity, AbstractC0675.ILil(MainConstant.APP_H5_GETSHAREMONEY), "invite_friend_menu");
                break;
            case "5":
                H5Activity.INSTANCE.open(this.activity, "https://storymorph.pointsculture.com/copyright.html?");
                break;
            case "6":
                H5Activity.INSTANCE.open(this.activity, "https://storymorph.pointsculture.com/privacy.html?");
                break;
            case "8":
                if (LoginUtil.INSTANCE.isLogin(this.activity)) {
                    H5Activity.INSTANCE.open(this.activity, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI) + "chooseType=1&", MainConstant.APP_H5_SHOURUMINGXI);
                    break;
                }
                break;
            case "9":
                if (LoginUtil.INSTANCE.isLogin(this.activity)) {
                    UserInfoActivity.INSTANCE.open(this.activity);
                    break;
                }
                break;
            case "11":
                if (LoginUtil.INSTANCE.isLogin(this.activity)) {
                    com.novelah.util.llliI.m8552IiL(this.activity);
                    break;
                }
                break;
            case "30":
                Activity activity3 = this.activity;
                if (activity3 != null && !activity3.isFinishing() && !this.activity.isDestroyed()) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Move_To_Tab_0).I1I("");
                    Activity activity4 = this.activity;
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity4, HomeActivity.INSTANCE.getIntent(activity4, HomeActivity.Tab_Flow));
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m7624l1IIi1(String str) {
        Activity activity;
        Activity activity2;
        if (ADUtil.isShowAdViewByCode(str)) {
            if (this.view_login_fragment_phone != null && (activity2 = this.activity) != null && !activity2.isDestroyed()) {
                this.activity.runOnUiThread(new I11li1());
                return;
            }
            return;
        }
        if (this.view_login_fragment_phone != null && (activity = this.activity) != null && !activity.isDestroyed()) {
            this.activity.runOnUiThread(new lL());
        }
    }

    @JavascriptInterface
    public void openAdjoeOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        AdjoeOfferWallUtil adjoeOfferWallUtil = this.adjoeOfferWallUtil;
        if (adjoeOfferWallUtil != null) {
            adjoeOfferWallUtil.startOfferwall(com.example.mvvm.utils.Lil.m4426IL());
            return;
        }
        AdjoeOfferWallUtil adjoeOfferWallUtil2 = new AdjoeOfferWallUtil(this.activity, str, new IOfferWallCallBack() { // from class: com.novelah.page.h5.L11丨丨丨1
            @Override // com.ruite.ad.offerWall.IOfferWallCallBack
            public final void onStateChange(int i) {
                this.f27845IL1Iii.m7622L111(i);
            }
        });
        this.adjoeOfferWallUtil = adjoeOfferWallUtil2;
        adjoeOfferWallUtil2.initOfferwall(true, com.example.mvvm.utils.Lil.m4426IL());
    }

    @JavascriptInterface
    public void openFyberOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        FyberOfferWallUtil fyberOfferWallUtil = this.fyberOfferWallUtil;
        if (fyberOfferWallUtil != null) {
            fyberOfferWallUtil.startOfferwall();
            return;
        }
        FyberOfferWallUtil fyberOfferWallUtil2 = new FyberOfferWallUtil(this.activity, str, new C2752il());
        this.fyberOfferWallUtil = fyberOfferWallUtil2;
        fyberOfferWallUtil2.initOfferwall(true);
    }

    @JavascriptInterface
    public void openTapjoyOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        OfferWallUtil offerWallUtil = this.tapjoyOfferWallUtil;
        if (offerWallUtil != null) {
            offerWallUtil.startTapjoyOfferwall();
            return;
        }
        OfferWallUtil offerWallUtil2 = new OfferWallUtil(this.activity, str, new IiL());
        this.tapjoyOfferWallUtil = offerWallUtil2;
        offerWallUtil2.initTapjoyOfferwall(true);
    }

    @JavascriptInterface
    public void openToroOfferwall(String str) {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
    }

    @JavascriptInterface
    public void queryPrice(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        p254lL.ILil.Ilil().m16441L11I(str, new lIiI());
    }

    @JavascriptInterface
    public void sendPhoneCode(String str, String str2, String str3) {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.activity) == 0) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                SendCodeUtil sendCodeUtil = SendCodeUtil.INSTANCE;
                sendCodeUtil.setCallBack(this);
                if (TextUtils.equals(str2, OperateType.SEND.getValue())) {
                    sendCodeUtil.sendCode(this.activity, str, str3);
                    return;
                } else {
                    sendCodeUtil.verifyCode(this.activity, str);
                    return;
                }
            }
            return;
        }
        WebView webView = this.view_login_fragment_phone;
        if (webView != null) {
            webView.post(new ILL());
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final /* synthetic */ void m7627lL(String str) {
        if (!ADUtil.isShowAdViewByCode(str)) {
            return;
        }
        VideoAdForWebUtil.getInstance().playJuanBingAd(str, new iIlLiL());
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final /* synthetic */ void m7629(String str, String str2, String str3) {
        if (!ADUtil.isShowAdViewByCode(str)) {
            return;
        }
        this.isCallBack = str2;
        this.javascriptStr = str3;
        RewardAdUtil.getInstance().playRewardAd(str, this.rewardInterface);
    }
}
