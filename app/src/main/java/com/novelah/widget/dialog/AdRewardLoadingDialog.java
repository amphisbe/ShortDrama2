package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.content.Context;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.ext.ConvertExtKt;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import com.ruite.ad.ADUtil;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.reward.RewardInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0002$%B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001eH\u0014J\b\u0010 \u001a\u00020\u001eH\u0014J\b\u0010!\u001a\u00020\u001eH\u0014J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/novelah/widget/dialog/AdRewardLoadingDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "mContext", "Landroid/content/Context;", "adPosition", "", "isDay", "", "adDismiss", "Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "<init>", "(Landroid/content/Context;Ljava/lang/String;ZLcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;)V", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "getAdPosition", "()Ljava/lang/String;", "()Z", "getAdDismiss", "()Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "setAdDismiss", "(Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;)V", "callback", "Lcom/ruite/ad/reward/RewardInterface;", "countDownJob", "Lkotlinx/coroutines/Job;", "onCreate", "", "getMaxWidth", "", "getMaxHeight", "getPopupHeight", "getImplLayoutId", "dismiss", "onDestroy", "Companion", "RewardAdDismiss", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdRewardLoadingDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RewardAdDismiss adDismiss;
    private final String adPosition;
    private RewardInterface callback;
    private Job countDownJob;
    private final boolean isDay;
    private Context mContext;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/widget/dialog/AdRewardLoadingDialog$Companion;", "", "<init>", "()V", "showDialong", "", "mContext", "Landroid/content/Context;", "adPosition", "", "isDay", "", "dismissInterface", "Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void showDialong(Context mContext, String adPosition, boolean isDay, RewardAdDismiss dismissInterface) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(adPosition, "adPosition");
            if (ADUtil.isShowAdViewByCode(adPosition)) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(mContext);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new AdRewardLoadingDialog(mContext, adPosition, isDay, dismissInterface)).show();
            } else if (dismissInterface != null) {
                dismissInterface.dismissAd(false);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "", "dismissAd", "", "isSuccess", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RewardAdDismiss {
        void dismissAd(boolean isSuccess);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_ad_loading_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRewardLoadingDialog(Context mContext, String adPosition, boolean z, RewardAdDismiss rewardAdDismiss) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        this.mContext = mContext;
        this.adPosition = adPosition;
        this.isDay = z;
        this.adDismiss = rewardAdDismiss;
        this.callback = new RewardInterface() { // from class: com.novelah.widget.dialog.L丨1丨1丨I
            @Override // com.ruite.ad.reward.RewardInterface
            public final void onReward(boolean z2, String str, String str2, String str3, String str4, String str5) {
                AdRewardLoadingDialog.callback$lambda$0(this.f29013IL1Iii, z2, str, str2, str3, str4, str5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callback$lambda$0(AdRewardLoadingDialog adRewardLoadingDialog, boolean z, String str, String str2, String str3, String str4, String str5) {
        RewardAdDismiss rewardAdDismiss = adRewardLoadingDialog.adDismiss;
        if (rewardAdDismiss != null) {
            rewardAdDismiss.dismissAd(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(AdRewardLoadingDialog adRewardLoadingDialog, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (RewardAdUtil.getInstance().isRewardAdReady()) {
            RewardAdUtil.getInstance().playRewardAd(adRewardLoadingDialog.adPosition, adRewardLoadingDialog.callback);
            adRewardLoadingDialog.dismiss();
            Job job = adRewardLoadingDialog.countDownJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public final RewardAdDismiss getAdDismiss() {
        return this.adDismiss;
    }

    public final String getAdPosition() {
        return this.adPosition;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    /* JADX INFO: renamed from: isDay, reason: from getter */
    public final boolean getIsDay() {
        return this.isDay;
    }

    public final void setAdDismiss(RewardAdDismiss rewardAdDismiss) {
        this.adDismiss = rewardAdDismiss;
    }

    public final void setMContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(AdRewardLoadingDialog adRewardLoadingDialog) {
        if (RewardAdUtil.getInstance().isRewardAdReady()) {
            RewardAdUtil.getInstance().playRewardAd(adRewardLoadingDialog.adPosition, adRewardLoadingDialog.callback);
        } else {
            ILLIi.ILil(adRewardLoadingDialog.mContext, R$string.no_ad_res);
            RewardAdDismiss rewardAdDismiss = adRewardLoadingDialog.adDismiss;
            if (rewardAdDismiss != null) {
                rewardAdDismiss.dismissAd(false);
            }
        }
        adRewardLoadingDialog.dismiss();
        Job job = adRewardLoadingDialog.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        Job job = this.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return lLi1LL.m7383llL1ii(getContext());
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return lLi1LL.m7382lIlii(getContext());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupHeight() {
        return lLi1LL.m7383llL1ii(getContext());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        if (!ADUtil.isShowAdViewByCode(this.adPosition)) {
            RewardAdDismiss rewardAdDismiss = this.adDismiss;
            if (rewardAdDismiss != null) {
                rewardAdDismiss.dismissAd(false);
            }
            dismiss();
            return;
        }
        if (RewardAdUtil.getInstance().isRewardAdReady()) {
            RewardAdUtil.getInstance().playRewardAd(this.adPosition, this.callback);
            dismiss();
            Job job = this.countDownJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        RewardAdUtil.getInstance().loadRewardAd();
        this.countDownJob = ConvertExtKt.countDownAll$default(5, null, new Function0() { // from class: com.novelah.widget.dialog.l丨Li1LL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.novelah.widget.dialog.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdRewardLoadingDialog.onCreate$lambda$2(this.f13622ill, (String) obj);
            }
        }, new Function0() { // from class: com.novelah.widget.dialog.I丨iL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdRewardLoadingDialog.onCreate$lambda$3(this.f13487ill);
            }
        }, 2, null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        Job job = this.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
