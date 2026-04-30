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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0001'B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010$\u001a\u00020%H\u0014J\b\u0010&\u001a\u00020%H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/novelah/widget/dialog/RepeatEarnPointAdRewardDialog;", "Lcom/novelah/widget/dialog/BaseRewardPointDialog;", "mContext", "Landroid/content/Context;", "showDouble", "", "showOK", "taskId", "", "rewardId", "rewardGold", "mulRewardGold", "mulRemainNum", "type", b.b0, "", "<init>", "(Landroid/content/Context;ZZIIIIIILjava/lang/String;)V", "getTaskId", "()I", "setTaskId", "(I)V", "getRewardId", "setRewardId", "getRewardGold", "setRewardGold", "getMulRewardGold", "setMulRewardGold", "getMulRemainNum", "setMulRemainNum", "getType", "setType", "getPosition", "()Ljava/lang/String;", "setPosition", "(Ljava/lang/String;)V", "initView", "", "initListener", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RepeatEarnPointAdRewardDialog extends BaseRewardPointDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int mulRemainNum;
    private int mulRewardGold;

    @NotNull
    private String position;
    private int rewardGold;
    private int rewardId;
    private int taskId;
    private int type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/widget/dialog/RepeatEarnPointAdRewardDialog$Companion;", "", "<init>", "()V", "showEarnPointAdRewardDialog", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "taskId", "", "rewardId", "rewardGold", "mulRewardGold", "mulRemainNum", "type", b.b0, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void showEarnPointAdRewardDialog(@NotNull Context context, int taskId, int rewardId, int rewardGold, int mulRewardGold, int mulRemainNum, int type, @NotNull String position) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(position, "position");
            ILLIi.I1I(context, context.getString(R$string.key8_fd, String.valueOf(rewardGold)));
            if (mulRemainNum > 0) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
                Boolean bool = Boolean.FALSE;
                c0067IL1Iii.m2537IL(bool).Ilil(bool).m2543lIlii(context.getResources().getDimensionPixelSize(R$dimen.dp_300)).ILil(new RepeatEarnPointAdRewardDialog(context, false, false, taskId, rewardId, rewardGold, mulRewardGold, mulRemainNum, type, position, 6, null)).show();
            }
        }
    }

    public /* synthetic */ RepeatEarnPointAdRewardDialog(Context context, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? true : z, (i7 & 4) != 0 ? false : z2, i, i2, i3, i4, i5, i6, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatEarnPointAdRewardDialog(@NotNull final Context mContext, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, @NotNull String position) {
        super(mContext, z, z2, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(position, "position");
        this.taskId = i;
        this.rewardId = i2;
        this.rewardGold = i3;
        this.mulRewardGold = i4;
        this.mulRemainNum = i5;
        this.type = i6;
        this.position = position;
        final WeakReference weakReference = new WeakReference(this);
        setCallBack(new BaseRewardPointDialog.RewardCallBack() { // from class: com.novelah.widget.dialog.RepeatEarnPointAdRewardDialog.1
            @Override // com.novelah.widget.dialog.BaseRewardPointDialog.RewardCallBack
            public void deal() {
            }

            @Override // com.novelah.widget.dialog.BaseRewardPointDialog.RewardCallBack
            public void playSuccess() {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new RepeatEarnPointAdRewardDialog$1$playSuccess$1(weakReference, this, mContext, null), 3, null);
            }
        });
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

    public final int getRewardId() {
        return this.rewardId;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final int getType() {
        return this.type;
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

    public final void setRewardId(int i) {
        this.rewardId = i;
    }

    public final void setTaskId(int i) {
        this.taskId = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog, View view) {
        if (repeatEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatEarnPointAdRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$3(RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog, View view) {
        if (repeatEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatEarnPointAdRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog, View view) {
        if (repeatEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatEarnPointAdRewardDialog.playRewardAd(repeatEarnPointAdRewardDialog.position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(RepeatEarnPointAdRewardDialog repeatEarnPointAdRewardDialog, View view) {
        if (repeatEarnPointAdRewardDialog.getIsCountDown()) {
            return;
        }
        repeatEarnPointAdRewardDialog.dismiss();
    }

    @Override // com.novelah.widget.dialog.BaseRewardPointDialog
    public void initListener() {
        super.initListener();
        getBinding().f10651LlLiLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.ILI1Ll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatEarnPointAdRewardDialog.initListener$lambda$2(this.f13453ill, view);
            }
        });
        getBinding().f10648L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatEarnPointAdRewardDialog.initListener$lambda$3(this.f13643ill, view);
            }
        });
    }

    @Override // com.novelah.widget.dialog.BaseRewardPointDialog
    public void initView() {
        super.initView();
        if (this.type == 0) {
            if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_POPUP_BELOW_NATIVE)) {
                loadBanner(GoogleADConstant.NOVEL_POPUP_BELOW_NATIVE);
            } else {
                loadMrecAd(GoogleADConstant.NOVEL_POPUP_BELOW_MREC);
            }
        } else if (ADUtil.isShowAdViewByCode(GoogleADConstant.SHORT_PLAY_POPUP_BELOW_NATIVE)) {
            loadBanner(GoogleADConstant.SHORT_PLAY_POPUP_BELOW_NATIVE);
        } else {
            loadMrecAd(GoogleADConstant.SHORT_PLAY_POPUP_BELOW_MREC);
        }
        getBinding().f28418L1iI1.setVisibility(8);
        if (this.mulRemainNum > 0) {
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
            getBinding().f10644I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RepeatEarnPointAdRewardDialog.initView$lambda$0(this.f13665ill, view);
                }
            });
            return;
        }
        getBinding().f10658li11.setVisibility(0);
        getBinding().f10659i11i.setVisibility(4);
        getBinding().f10651LlLiLL.setVisibility(8);
        getBinding().f10654iiIIi11.setText(String.valueOf(this.rewardGold));
        getBinding().f10644I1L11L.setVisibility(8);
        getBinding().f10657lliiI1.setVisibility(0);
        getBinding().f28417I1.setVisibility(8);
        getBinding().f10657lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.i丨ILiiLl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RepeatEarnPointAdRewardDialog.initView$lambda$1(this.f13630ill, view);
            }
        });
    }
}
