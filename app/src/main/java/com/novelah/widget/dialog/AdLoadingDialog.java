package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import androidx.appcompat.app.AppCompatActivity;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.ext.ConvertExtKt;
import com.novelah.storyon.R$layout;
import com.ruite.ad.ADUtil;
import com.ruite.easyad.interstitial.DismissInterface;
import com.ruite.easyad.interstitial.VideoAdForShortWebUtil;
import com.ruite.easyad.interstitial.VideoAdForWebUtil;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 )2\u00020\u0001:\u0002)*B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020#H\u0014J\b\u0010$\u001a\u00020#H\u0014J\b\u0010%\u001a\u00020#H\u0014J\b\u0010&\u001a\u00020#H\u0014J\b\u0010'\u001a\u00020!H\u0016J\b\u0010(\u001a\u00020!H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/novelah/widget/dialog/AdLoadingDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroidx/appcompat/app/AppCompatActivity;", "isShortPlay", "", "adPosition", "", "isDay", "adDismiss", "Lcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;", "playletId", "", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;ZLjava/lang/String;ZLcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;J)V", "getContext", "()Landroidx/appcompat/app/AppCompatActivity;", "()Z", "getAdPosition", "()Ljava/lang/String;", "getAdDismiss", "()Lcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;", "setAdDismiss", "(Lcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "callback", "Lcom/ruite/easyad/interstitial/DismissInterface;", "countDownJob", "Lkotlinx/coroutines/Job;", "onCreate", "", "getMaxWidth", "", "getMaxHeight", "getPopupHeight", "getImplLayoutId", "dismiss", "onDestroy", "Companion", "AdDismiss", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdLoadingDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private AdDismiss adDismiss;

    @NotNull
    private final String adPosition;

    @NotNull
    private DismissInterface callback;

    @NotNull
    private final AppCompatActivity context;

    @Nullable
    private Job countDownJob;
    private final boolean isDay;
    private final boolean isShortPlay;
    private long playletId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;", "", "dismissAd", "", "isSuccess", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface AdDismiss {
        void dismissAd(boolean isSuccess);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/widget/dialog/AdLoadingDialog$Companion;", "", "<init>", "()V", "showDialong", "", "mContext", "Landroidx/appcompat/app/AppCompatActivity;", "isShortPlay", "", "adPosition", "", "isDay", "playletId", "", "dismissInterface", "Lcom/novelah/widget/dialog/AdLoadingDialog$AdDismiss;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void showDialong(@NotNull AppCompatActivity mContext, boolean isShortPlay, @NotNull String adPosition, boolean isDay, long playletId, @Nullable AdDismiss dismissInterface) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(adPosition, "adPosition");
            if (ADUtil.isShowAdViewByCode(adPosition)) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(mContext);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new AdLoadingDialog(mContext, isShortPlay, adPosition, isDay, dismissInterface, playletId)).show();
            } else if (dismissInterface != null) {
                dismissInterface.dismissAd(false);
            }
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_ad_loading_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLoadingDialog(@NotNull AppCompatActivity context, boolean z, @NotNull String adPosition, boolean z2, @Nullable AdDismiss adDismiss, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        this.context = context;
        this.isShortPlay = z;
        this.adPosition = adPosition;
        this.isDay = z2;
        this.adDismiss = adDismiss;
        this.playletId = j;
        this.callback = new DismissInterface() { // from class: com.novelah.widget.dialog.IL1Iii
            @Override // com.ruite.easyad.interstitial.DismissInterface
            public final void dismiss() {
                AdLoadingDialog.callback$lambda$0(this.f28988IL1Iii);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callback$lambda$0(AdLoadingDialog adLoadingDialog) {
        AdDismiss adDismiss = adLoadingDialog.adDismiss;
        if (adDismiss != null) {
            adDismiss.dismissAd(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(AdLoadingDialog adLoadingDialog, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (adLoadingDialog.isShortPlay) {
            if (VideoAdForShortWebUtil.getInstance().isJuanBingReady()) {
                VideoAdForShortWebUtil.getInstance().playJuanBingAd(adLoadingDialog.adPosition, adLoadingDialog.callback, Long.valueOf(adLoadingDialog.playletId));
                adLoadingDialog.dismiss();
                Job job = adLoadingDialog.countDownJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
        } else if (VideoAdForWebUtil.getInstance().isJuanBingReady()) {
            VideoAdForWebUtil.getInstance().playJuanBingAd(adLoadingDialog.adPosition, adLoadingDialog.callback);
            adLoadingDialog.dismiss();
            Job job2 = adLoadingDialog.countDownJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(AdLoadingDialog adLoadingDialog) {
        if (adLoadingDialog.isShortPlay) {
            if (VideoAdForShortWebUtil.getInstance().isJuanBingReady()) {
                VideoAdForShortWebUtil.getInstance().playJuanBingAd(adLoadingDialog.adPosition, adLoadingDialog.callback, Long.valueOf(adLoadingDialog.playletId));
            } else {
                AdDismiss adDismiss = adLoadingDialog.adDismiss;
                if (adDismiss != null) {
                    adDismiss.dismissAd(false);
                }
            }
        } else if (VideoAdForWebUtil.getInstance().isJuanBingReady()) {
            VideoAdForWebUtil.getInstance().playJuanBingAd(adLoadingDialog.adPosition, adLoadingDialog.callback);
        } else {
            AdDismiss adDismiss2 = adLoadingDialog.adDismiss;
            if (adDismiss2 != null) {
                adDismiss2.dismissAd(false);
            }
        }
        adLoadingDialog.dismiss();
        Job job = adLoadingDialog.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final AdDismiss getAdDismiss() {
        return this.adDismiss;
    }

    @NotNull
    public final String getAdPosition() {
        return this.adPosition;
    }

    @Override // android.view.View
    @NotNull
    public final AppCompatActivity getContext() {
        return this.context;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: isDay, reason: from getter */
    public final boolean getIsDay() {
        return this.isDay;
    }

    /* JADX INFO: renamed from: isShortPlay, reason: from getter */
    public final boolean getIsShortPlay() {
        return this.isShortPlay;
    }

    public final void setAdDismiss(@Nullable AdDismiss adDismiss) {
        this.adDismiss = adDismiss;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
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
            AdDismiss adDismiss = this.adDismiss;
            if (adDismiss != null) {
                adDismiss.dismissAd(false);
            }
            dismiss();
            return;
        }
        if (this.isShortPlay) {
            if (VideoAdForShortWebUtil.getInstance().isJuanBingReady()) {
                VideoAdForShortWebUtil.getInstance().playJuanBingAd(this.adPosition, this.callback, Long.valueOf(this.playletId));
                dismiss();
                Job job = this.countDownJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    return;
                }
                return;
            }
            VideoAdForShortWebUtil.getInstance().loadJuanBingAd(this.adPosition);
        } else {
            if (VideoAdForWebUtil.getInstance().isJuanBingReady()) {
                VideoAdForWebUtil.getInstance().playJuanBingAd(this.adPosition, this.callback);
                dismiss();
                Job job2 = this.countDownJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    return;
                }
                return;
            }
            VideoAdForWebUtil.getInstance().loadJuanBingAd(this.adPosition);
        }
        this.countDownJob = ConvertExtKt.countDown(this.context, 5, new Function1() { // from class: com.novelah.widget.dialog.ILil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdLoadingDialog.onCreate$lambda$1((CoroutineScope) obj);
            }
        }, new Function1() { // from class: com.novelah.widget.dialog.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdLoadingDialog.onCreate$lambda$2(this.f13443ill, (String) obj);
            }
        }, new Function0() { // from class: com.novelah.widget.dialog.I丨L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdLoadingDialog.onCreate$lambda$3(this.f13486ill);
            }
        });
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
