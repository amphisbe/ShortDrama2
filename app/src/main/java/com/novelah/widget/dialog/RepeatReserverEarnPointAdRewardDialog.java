package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.content.Context;
import android.view.View;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import com.novelah.widget.dialog.BaseRewardPointDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.smartdigimkt.q0.b;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013¨\u0006\""}, d2 = {"Lcom/novelah/widget/dialog/RepeatReserverEarnPointAdRewardDialog;", "Lcom/novelah/widget/dialog/BaseRewardPointDialog;", "mContext", "Landroid/content/Context;", "showDouble", "", "showOK", "actionId", "", "rewardGold", "", "mulRewardGold", "mulRemainNum", b.b0, "<init>", "(Landroid/content/Context;ZZLjava/lang/String;IIILjava/lang/String;)V", "getActionId", "()Ljava/lang/String;", "setActionId", "(Ljava/lang/String;)V", "getRewardGold", "()I", "setRewardGold", "(I)V", "getMulRewardGold", "setMulRewardGold", "getMulRemainNum", "setMulRemainNum", "getPosition", "setPosition", "initView", "", "initListener", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RepeatReserverEarnPointAdRewardDialog extends BaseRewardPointDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String actionId;
    private int mulRemainNum;
    private int mulRewardGold;

    @NotNull
    private String position;
    private int rewardGold;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/novelah/widget/dialog/RepeatReserverEarnPointAdRewardDialog$Companion;", "", "<init>", "()V", "showRepeatReserverEarnPointAdRewardDialog", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "showOK", "", "actionId", "", "rewardGold", "", "mulRewardGold", "mulRemainNum", b.b0, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void showRepeatReserverEarnPointAdRewardDialog(@NotNull Context context, boolean showOK, @Nullable String actionId, int rewardGold, int mulRewardGold, int mulRemainNum, @NotNull String position) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(position, "position");
            if (!showOK) {
                ILLIi.I1I(context, context.getString(R$string.key8_fd, String.valueOf(rewardGold)));
            }
            if (mulRemainNum > 0) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.m2537IL(bool).Ilil(bool).m2543lIlii(context.getResources().getDimensionPixelSize(R$dimen.dp_300)).ILil(new RepeatReserverEarnPointAdRewardDialog(context, false, showOK, actionId, rewardGold, mulRewardGold, mulRemainNum, position, 2, null)).show();
            }
        }
    }

    public /* synthetic */ RepeatReserverEarnPointAdRewardDialog(Context context, boolean z, boolean z2, String str, int i, int i2, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? true : z, (i4 & 4) != 0 ? false : z2, str, i, i2, i3, str2);
    }

    @Override // com.novelah.widget.dialog.BaseRewardPointDialog
    public void initView() {
        super.initView();
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_NATIVE)) {
            loadBanner(GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_NATIVE);
        } else {
            loadMrecAd(GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_MREC);
        }
        getBinding().f28418L1iI1.setVisibility(8);
        if (getShowOK()) {
            if (this.mulRemainNum <= 0) {
                getBinding().f10654iiIIi11.setText(String.valueOf(this.rewardGold));
                getBinding().f10644I1L11L.setVisibility(8);
                getBinding().f10657lliiI1.setVisibility(0);
                getBinding().f28417I1.setVisibility(8);
                getBinding().f10657lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lI1I1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RepeatReserverEarnPointAdRewardDialog.initView$lambda$1(this.f13632ill, view);
                    }
                });
                return;
            }
            getBinding().f10654iiIIi11.setText(String.valueOf(this.rewardGold));
            getBinding().f28421iI.setText(getContext().getString(R$string.Watch_videos_XXX_coins, String.valueOf(this.mulRewardGold)));
            getBinding().f10644I1L11L.setVisibility(0);
            getBinding().f10657lliiI1.setVisibility(8);
            getBinding().f28417I1.setVisibility(8);
            getBinding().f10644I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LIlLi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RepeatReserverEarnPointAdRewardDialog.initView$lambda$0(this.f13497ill, view);
                }
            });
            return;
        }
        if (this.mulRemainNum <= 0) {
            getBinding().f10658li11.setVisibility(0);
            getBinding().f10659i11i.setVisibility(4);
            getBinding().f10651LlLiLL.setVisibility(8);
            getBinding().f10654iiIIi11.setText(String.valueOf(this.rewardGold));
            getBinding().f10644I1L11L.setVisibility(8);
            getBinding().f10657lliiI1.setVisibility(0);
            getBinding().f28417I1.setVisibility(8);
            getBinding().f10657lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨IillIi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RepeatReserverEarnPointAdRewardDialog.initView$lambda$3(this.f13670ill, view);
                }
            });
            return;
        }
        getBinding().f10658li11.setVisibility(8);
        getBinding().f28422iIilII1.setVisibility(8);
        getBinding().f10659i11i.setVisibility(0);
        getBinding().f10659i11i.setText(getContext().getString(R$string.key5_fd));
        getBinding().f10651LlLiLL.setVisibility(0);
        getBinding().f10651LlLiLL.setText(getContext().getString(R$string.key6_fd));
        getBinding().f10654iiIIi11.setText(String.valueOf(this.mulRewardGold));
        getBinding().f28421iI.setText(getContext().getString(R$string.key7_fd));
        getBinding().f10644I1L11L.setVisibility(0);
        getBinding().f10657lliiI1.setVisibility(8);
        getBinding().f28417I1.setVisibility(8);
        getBinding().f10644I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.li
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatReserverEarnPointAdRewardDialog.initView$lambda$2(this.f13640ill, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatReserverEarnPointAdRewardDialog(@NotNull final Context mContext, boolean z, boolean z2, @Nullable String str, int i, int i2, int i3, @NotNull String position) {
        super(mContext, z, z2, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(position, "position");
        this.actionId = str;
        this.rewardGold = i;
        this.mulRewardGold = i2;
        this.mulRemainNum = i3;
        this.position = position;
        final WeakReference weakReference = new WeakReference(this);
        setCallBack(new BaseRewardPointDialog.RewardCallBack() { // from class: com.novelah.widget.dialog.RepeatReserverEarnPointAdRewardDialog.1
            @Override // com.novelah.widget.dialog.BaseRewardPointDialog.RewardCallBack
            public void deal() {
            }

            @Override // com.novelah.widget.dialog.BaseRewardPointDialog.RewardCallBack
            public void playSuccess() {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1(weakReference, this, mContext, null), 3, null);
            }
        });
    }

    @Nullable
    public final String getActionId() {
        return this.actionId;
    }

    public final int getMulRemainNum() {
        return this.mulRemainNum;
    }

    public final int getMulRewardGold() {
        return this.mulRewardGold;
    }

    @NotNull
    public final String getPosition() {
        return this.position;
    }

    public final int getRewardGold() {
        return this.rewardGold;
    }

    public final void setActionId(@Nullable String str) {
        this.actionId = str;
    }

    public final void setMulRemainNum(int i) {
        this.mulRemainNum = i;
    }

    public final void setMulRewardGold(int i) {
        this.mulRewardGold = i;
    }

    public final void setPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.position = str;
    }

    public final void setRewardGold(int i) {
        this.rewardGold = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$4(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$5(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.playRewardAd(repeatReserverEarnPointAdRewardDialog.position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.playRewardAd(repeatReserverEarnPointAdRewardDialog.position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, View view) {
        if (repeatReserverEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatReserverEarnPointAdRewardDialog.dismiss();
    }

    @Override // com.novelah.widget.dialog.BaseRewardPointDialog
    public void initListener() {
        super.initListener();
        getBinding().f10651LlLiLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨1丨iIl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatReserverEarnPointAdRewardDialog.initListener$lambda$4(this.f13666ill, view);
            }
        });
        getBinding().f10648L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LII
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatReserverEarnPointAdRewardDialog.initListener$lambda$5(this.f13494ill, view);
            }
        });
    }
}
