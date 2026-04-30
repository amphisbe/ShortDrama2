package com.novelah.page.read.errorRewarded;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.busEvent.AddParagraphCorrectionNumBean;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetUserCorrectionRewardConfigResp;
import com.novelah.net.response.Paragraph;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityErrorRewardedLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.safedk.android.utils.Logger;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l1.IL;
import l1.iILLL1;
import l1.lLi1LL;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0014R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/novelah/page/read/errorRewarded/ErrorRewardedActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/read/errorRewarded/ErrorRewardedViewModel;", "Lcom/novelah/storyon/databinding/ActivityErrorRewardedLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "mChapterBean", "Lcom/novelah/net/response/ChapterBean;", "mSelectIndex", "mParagraph", "Lcom/novelah/net/response/Paragraph;", "mContent", "", "initView", "", "initData", "observe", "initTitle", "dayOrNightTheme", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorRewardedActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorRewardedActivity.kt\ncom/novelah/page/read/errorRewarded/ErrorRewardedActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,224:1\n108#2:225\n80#2,22:226\n257#3,2:248\n257#3,2:250\n257#3,2:252\n10#4,2:254\n*S KotlinDebug\n*F\n+ 1 ErrorRewardedActivity.kt\ncom/novelah/page/read/errorRewarded/ErrorRewardedActivity\n*L\n92#1:225\n92#1:226,22\n138#1:248,2\n140#1:250,2\n146#1:252,2\n121#1:254,2\n*E\n"})
public final class ErrorRewardedActivity extends BaseViewModelActivity<ErrorRewardedViewModel, ActivityErrorRewardedLayoutBinding> {

    @NotNull
    public static final String CHAPTERBEAN = "chapterBean";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String SELECTINDEX = "selectIndex";

    @Nullable
    private ChapterBean mChapterBean;

    @Nullable
    private String mContent;

    @Nullable
    private Paragraph mParagraph;
    private int mSelectIndex;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/novelah/page/read/errorRewarded/ErrorRewardedActivity$Companion;", "", "<init>", "()V", "SELECTINDEX", "", "CHAPTERBEAN", "open", "Landroid/content/Intent;", AdminPermission.CONTEXT, "Landroid/content/Context;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", ErrorRewardedActivity.CHAPTERBEAN, "Lcom/novelah/net/response/ChapterBean;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        @Nullable
        public final Intent open(@NotNull Context context, int index, @NotNull ChapterBean chapterBean) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(chapterBean, "chapterBean");
            Intent intent = new Intent(context, (Class<?>) ErrorRewardedActivity.class);
            intent.putExtra(ErrorRewardedActivity.SELECTINDEX, index);
            intent.putExtra(ErrorRewardedActivity.CHAPTERBEAN, chapterBean);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$6$lambda$4(ErrorRewardedActivity errorRewardedActivity, GetUserCorrectionRewardConfigResp getUserCorrectionRewardConfigResp) {
        if (getUserCorrectionRewardConfigResp != null) {
            if (getUserCorrectionRewardConfigResp.getIsCorrectionReward() == 1 || getUserCorrectionRewardConfigResp.getIsCorrectionRightReward() == 1) {
                TextView textView = ((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f28268iIilII1;
                int correctionRewardValue = getUserCorrectionRewardConfigResp.getCorrectionRewardValue();
                StringBuilder sb = new StringBuilder();
                sb.append(correctionRewardValue);
                textView.setText(errorRewardedActivity.getString(R$string.tip_improve_quality_content_next, sb.toString(), getUserCorrectionRewardConfigResp.getCorrectionRightRewardRange()));
                ((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f28268iIilII1.setVisibility(0);
            } else {
                ((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f28268iIilII1.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_error_rewarded_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dayOrNightTheme() {
        if (ReadSettingUtil.INSTANCE.isDay()) {
            iILLL1.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12660, 2131100261);
            iILLL1.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f28267i1, 2131100266);
            IL.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12658lliiI1, 2131100057);
            l1.ILil.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12654L11, R$drawable.back);
            l1.ILil.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12655LlIl, R$drawable.icon_error_rewarded_tip);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10253I1L11L, 2131101199);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12653ILLIi, 2131099727);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f28266LLL, 2131101199);
            lLi1LL.ILil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10261lliiI1, 2131231350);
            l1.IL1Iii.I1I(((ActivityErrorRewardedLayoutBinding) getBinding()).f10260ill, 2131231104);
            l1.IL1Iii.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10260ill, 2131099822);
            lLi1LL.ILil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10255ILLIi, 2131231102);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10255ILLIi, 2131100058);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10262li11, 2131101199);
            lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f28268iIilII1, 2131099989);
            l1.I1I.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10257LlIl, 2131101285);
            BaseActivity.setStatusBarState$default(this, true, null, 2, null);
            return;
        }
        iILLL1.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12660, 2131099891);
        iILLL1.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f28267i1, 2131099724);
        IL.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12658lliiI1, 2131099881);
        l1.ILil.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12654L11, R$drawable.icon_random);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12653ILLIi, R$color.colorD4D4D4);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f28266LLL, 2131100018);
        l1.ILil.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12655LlIl, R$drawable.icon_error_rewarded_tip_night);
        lLi1LL.ILil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10261lliiI1, 2131231351);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10253I1L11L, 2131100018);
        l1.IL1Iii.I1I(((ActivityErrorRewardedLayoutBinding) getBinding()).f10260ill, 2131231197);
        l1.IL1Iii.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10260ill, R$color.color666666);
        lLi1LL.ILil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10255ILLIi, 2131231103);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10255ILLIi, R$color.colorCDCDCD);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f10262li11, 2131100238);
        lLi1LL.Ilil(((ActivityErrorRewardedLayoutBinding) getBinding()).f28268iIilII1, 2131099977);
        l1.I1I.IL1Iii(((ActivityErrorRewardedLayoutBinding) getBinding()).f10257LlIl, 2131099881);
        BaseActivity.setStatusBarState$default(this, false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTitle$lambda$8(ErrorRewardedActivity errorRewardedActivity, View view) {
        H5Activity.INSTANCE.open(errorRewardedActivity, AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$0(ErrorRewardedActivity errorRewardedActivity, View view) {
        if (errorRewardedActivity.mContent != null) {
            l1.IL1Iii.IL1Iii(((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f10260ill);
            l1.IL1Iii.m12777lLi1LL(((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f10260ill, errorRewardedActivity.mContent);
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<ErrorRewardedViewModel> getViewModelClass() {
        return ErrorRewardedViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTitle() {
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12654L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.errorRewarded.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9467ill.finish();
            }
        });
        ImageView titleIvLeftImage = ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12654L11;
        Intrinsics.checkNotNullExpressionValue(titleIvLeftImage, "titleIvLeftImage");
        titleIvLeftImage.setVisibility(0);
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12654L11.setImageResource(R$drawable.back);
        View bottomLine = ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12660;
        Intrinsics.checkNotNullExpressionValue(bottomLine, "bottomLine");
        bottomLine.setVisibility(0);
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12653ILLIi.setText(R$string.error_correction1);
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12655LlIl.setImageResource(R$drawable.icon_error_rewarded_tip);
        ImageView titleIvRightImage = ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12655LlIl;
        Intrinsics.checkNotNullExpressionValue(titleIvRightImage, "titleIvRightImage");
        titleIvRightImage.setVisibility(0);
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10254IIiI.f12655LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.errorRewarded.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorRewardedActivity.initTitle$lambda$8(this.f9470ill, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$1(ErrorRewardedActivity errorRewardedActivity, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            String strILil = l1.IL1Iii.ILil(((ActivityErrorRewardedLayoutBinding) errorRewardedActivity.getBinding()).f10260ill);
            if (TextUtils.isEmpty(strILil)) {
                ILLIi.ILil(errorRewardedActivity, R$string.modify_content_not_null);
                return;
            }
            if (Intrinsics.areEqual(strILil, errorRewardedActivity.mContent)) {
                ILLIi.ILil(errorRewardedActivity, R$string.please_correct_content);
                return;
            }
            if (errorRewardedActivity.mParagraph != null && errorRewardedActivity.mChapterBean != null) {
                ErrorRewardedViewModel mViewModel = errorRewardedActivity.getMViewModel();
                ChapterBean chapterBean = errorRewardedActivity.mChapterBean;
                Intrinsics.checkNotNull(chapterBean);
                long novelId = chapterBean.getNovelId();
                StringBuilder sb = new StringBuilder();
                sb.append(novelId);
                String string = sb.toString();
                ChapterBean chapterBean2 = errorRewardedActivity.mChapterBean;
                Intrinsics.checkNotNull(chapterBean2);
                long novelChapterId = chapterBean2.getNovelChapterId();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(novelChapterId);
                String string2 = sb2.toString();
                Paragraph paragraph = errorRewardedActivity.mParagraph;
                Intrinsics.checkNotNull(paragraph);
                int paragraphId = paragraph.getParagraphId();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(paragraphId);
                String string3 = sb3.toString();
                Paragraph paragraph2 = errorRewardedActivity.mParagraph;
                Intrinsics.checkNotNull(paragraph2);
                int paragraphNo = paragraph2.getParagraphNo();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(paragraphNo);
                String string4 = sb4.toString();
                Intrinsics.checkNotNull(strILil);
                mViewModel.saveUserParagraphCorrection(string, string2, string3, string4, strILil);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$6$lambda$5(ErrorRewardedActivity errorRewardedActivity, Boolean bool) {
        if (bool.booleanValue()) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Add_Paragraph_Correction_Num, AddParagraphCorrectionNumBean.class).I1I(new AddParagraphCorrectionNumBean(errorRewardedActivity.mSelectIndex, errorRewardedActivity.mParagraph, errorRewardedActivity.mChapterBean));
            ILLIi.ILil(errorRewardedActivity, R$string.thanks_your_feedback);
            errorRewardedActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        ChapterBean chapterBean;
        String paragraphContent;
        int i;
        boolean z;
        if (getIntent().hasExtra(CHAPTERBEAN) && getIntent().hasExtra(SELECTINDEX)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(CHAPTERBEAN);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.novelah.net.response.ChapterBean");
            this.mChapterBean = (ChapterBean) serializableExtra;
            int intExtra = getIntent().getIntExtra(SELECTINDEX, -1);
            this.mSelectIndex = intExtra;
            if (intExtra != -1 && (chapterBean = this.mChapterBean) != null) {
                Intrinsics.checkNotNull(chapterBean);
                if (chapterBean.getParagraphList() != null) {
                    ChapterBean chapterBean2 = this.mChapterBean;
                    Intrinsics.checkNotNull(chapterBean2);
                    if (chapterBean2.getParagraphList().size() > 0) {
                        int i2 = this.mSelectIndex;
                        ChapterBean chapterBean3 = this.mChapterBean;
                        Intrinsics.checkNotNull(chapterBean3);
                        if (i2 < chapterBean3.getParagraphList().size()) {
                            ChapterBean chapterBean4 = this.mChapterBean;
                            Intrinsics.checkNotNull(chapterBean4);
                            Paragraph paragraph = chapterBean4.getParagraphList().get(this.mSelectIndex);
                            this.mParagraph = paragraph;
                            String string = null;
                            if (paragraph != null) {
                                paragraphContent = paragraph.getParagraphContent();
                            } else {
                                paragraphContent = null;
                            }
                            this.mContent = paragraphContent;
                            if (paragraphContent != null) {
                                int length = paragraphContent.length() - 1;
                                int i3 = 0;
                                boolean z2 = false;
                                while (i3 <= length) {
                                    if (!z2) {
                                        i = i3;
                                    } else {
                                        i = length;
                                    }
                                    if (Intrinsics.compare((int) paragraphContent.charAt(i), 32) <= 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z2) {
                                        if (!z) {
                                            z2 = true;
                                        } else {
                                            i3++;
                                        }
                                    } else if (!z) {
                                        break;
                                    } else {
                                        length--;
                                    }
                                }
                                string = paragraphContent.subSequence(i3, length + 1).toString();
                            }
                            this.mContent = string;
                            AppUtils.INSTANCE.copy2Clipboard(this, string);
                            lLi1LL.m12778IL(((ActivityErrorRewardedLayoutBinding) getBinding()).f10258iI1iI, this.mContent);
                        }
                    }
                }
            }
            getMViewModel().getInfo();
            return;
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        initTitle();
        dayOrNightTheme();
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10261lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.errorRewarded.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorRewardedActivity.initView$lambda$0(this.f9468ill, view);
            }
        });
        ((ActivityErrorRewardedLayoutBinding) getBinding()).f10255ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.errorRewarded.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorRewardedActivity.initView$lambda$1(this.f9469ill, view);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        ErrorRewardedViewModel mViewModel = getMViewModel();
        mViewModel.getVmUserCorrectionRewardConfigResp().observe(this, new ErrorRewardedActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.errorRewarded.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedActivity.observe$lambda$6$lambda$4(this.f9472ill, (GetUserCorrectionRewardConfigResp) obj);
            }
        }));
        mViewModel.getVmSubmitState().observe(this, new ErrorRewardedActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.errorRewarded.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedActivity.observe$lambda$6$lambda$5(this.f9471ill, (Boolean) obj);
            }
        }));
    }
}
