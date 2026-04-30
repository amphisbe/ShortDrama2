package com.novelah.page.read.commentAndErrorDialog;

import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.novelah.busEvent.AddParagraphCorrectionNumBean;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Correction;
import com.novelah.net.response.GetUserCorrectionRewardConfigResp;
import com.novelah.net.response.GetUserParagraphCorrectionListResp;
import com.novelah.net.response.Paragraph;
import com.novelah.net.response.VoteResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteFragment;
import com.novelah.page.read.errorRewarded.ErrorRewardedActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentErrorRewardedVoteLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.util.l;
import com.novelah.widget.MaxHeightRelativeLayout;
import com.novelah.widget.dialog.RewardPointDialog;
import com.ruite.ad.utils.ScreenUtils;
import com.safedk.android.utils.Logger;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import l1.lLi1LL;
import p251l.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003+,-B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J \u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001a\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0011H\u0002J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0014J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteFragment;", "Lcom/example/mvvm/base/BaseStateLayoutModelFragment;", "Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteViewModel;", "Lcom/novelah/storyon/databinding/FragmentErrorRewardedVoteLayoutBinding;", "<init>", "()V", "getLayoutRes", "", "maxHeight", "mIndex", "mChapterBean", "Lcom/novelah/net/response/ChapterBean;", "mParagraph", "Lcom/novelah/net/response/Paragraph;", "mRewardConfigResp", "Lcom/novelah/net/response/GetUserCorrectionRewardConfigResp;", "isHeadViewSelect", "", "initView", "", "clearSelectedState", "initRecycleViewFoot", "initBundle", "lazyInitData", "observe", "setRlMaxHeight", "setStartEllipsis", "mTextView", "Landroid/widget/TextView;", "maxLines", "content", "", "removeGlobalOnLayoutListener", "obs", "Landroid/view/ViewTreeObserver;", "listener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "changeTheme", "isNight", "getViewModelClass", "Ljava/lang/Class;", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "Companion", "Header", "Footer", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorRewardedVoteFragment extends BaseStateLayoutModelFragment<ErrorRewardedVoteViewModel, FragmentErrorRewardedVoteLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isHeadViewSelect;
    private ChapterBean mChapterBean;
    private Paragraph mParagraph;
    private GetUserCorrectionRewardConfigResp mRewardConfigResp;
    private int maxHeight = -1;
    private int mIndex = -1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteFragment$Companion;", "", "<init>", "()V", "getInstance", "Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteFragment;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", ErrorRewardedActivity.CHAPTERBEAN, "Lcom/novelah/net/response/ChapterBean;", "maxHeight", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ErrorRewardedVoteFragment getInstance(int index, ChapterBean chapterBean, int maxHeight) {
            Intrinsics.checkNotNullParameter(chapterBean, "chapterBean");
            Bundle bundle = new Bundle();
            bundle.putInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, index);
            bundle.putSerializable(ErrorRewardedActivity.CHAPTERBEAN, chapterBean);
            bundle.putInt("maxHeight", maxHeight);
            ErrorRewardedVoteFragment errorRewardedVoteFragment = new ErrorRewardedVoteFragment();
            errorRewardedVoteFragment.setArguments(bundle);
            return errorRewardedVoteFragment;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteFragment$Footer;", "", "<init>", "()V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Footer {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteFragment$Header;", "", "<init>", "()V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Header {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void changeTheme(boolean isNight) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        if (isNight) {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            l1.ILil.IL1Iii(fragmentErrorRewardedVoteLayoutBinding != null ? fragmentErrorRewardedVoteLayoutBinding.f28531i1 : null, R$drawable.icon_vote_under_night);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding2 != null ? fragmentErrorRewardedVoteLayoutBinding2.f11419LIl : null, R$color.colorD4D4D4);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding3 != null ? fragmentErrorRewardedVoteLayoutBinding3.f11417I : null, 2131099959);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            l1.ILil.IL1Iii(fragmentErrorRewardedVoteLayoutBinding4 != null ? fragmentErrorRewardedVoteLayoutBinding4.f11425ili11 : null, R$drawable.icon_error_rewarded_tip_night);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            l.IL1Iii(fragmentErrorRewardedVoteLayoutBinding5 != null ? fragmentErrorRewardedVoteLayoutBinding5.f11415IIiI : null, 2131233156);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding6 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            l.IL1Iii(fragmentErrorRewardedVoteLayoutBinding6 != null ? fragmentErrorRewardedVoteLayoutBinding6.f11427lliiI1 : null, 2131231103);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding7 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding7 != null ? fragmentErrorRewardedVoteLayoutBinding7.f11424iiIIi11 : null, 2131099934);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding8 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding8 != null ? fragmentErrorRewardedVoteLayoutBinding8.f11424iiIIi11 : null, R$drawable.icon_vote_integral_night);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding9 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding9 != null ? fragmentErrorRewardedVoteLayoutBinding9.f11423iILilI : null, 2131099959);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding10 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding10 != null ? fragmentErrorRewardedVoteLayoutBinding10.f11423iILilI : null, R$drawable.icon_vote_question_mark_night);
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding11 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding11 == null || (frameLayout2 = fragmentErrorRewardedVoteLayoutBinding11.f11420LlIl) == null) {
                return;
            }
            frameLayout2.setVisibility(0);
            return;
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding12 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        l1.ILil.IL1Iii(fragmentErrorRewardedVoteLayoutBinding12 != null ? fragmentErrorRewardedVoteLayoutBinding12.f28531i1 : null, R$drawable.icon_vote_under);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding13 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        l1.ILil.IL1Iii(fragmentErrorRewardedVoteLayoutBinding13 != null ? fragmentErrorRewardedVoteLayoutBinding13.f11425ili11 : null, R$drawable.icon_error_rewarded_tip);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding14 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding14 != null ? fragmentErrorRewardedVoteLayoutBinding14.f11417I : null, 2131099989);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding15 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding15 != null ? fragmentErrorRewardedVoteLayoutBinding15.f11419LIl : null, 2131101199);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding16 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        l.IL1Iii(fragmentErrorRewardedVoteLayoutBinding16 != null ? fragmentErrorRewardedVoteLayoutBinding16.f11415IIiI : null, 2131233155);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding17 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        l.IL1Iii(fragmentErrorRewardedVoteLayoutBinding17 != null ? fragmentErrorRewardedVoteLayoutBinding17.f11427lliiI1 : null, 2131231102);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding18 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding18 != null ? fragmentErrorRewardedVoteLayoutBinding18.f11424iiIIi11 : null, 2131100058);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding19 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding19 != null ? fragmentErrorRewardedVoteLayoutBinding19.f11424iiIIi11 : null, R$drawable.icon_vote_integral);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding20 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.Ilil(fragmentErrorRewardedVoteLayoutBinding20 != null ? fragmentErrorRewardedVoteLayoutBinding20.f11423iILilI : null, 2131099989);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding21 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding21 != null ? fragmentErrorRewardedVoteLayoutBinding21.f11423iILilI : null, R$drawable.icon_vote_question_mark);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding22 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding22 == null || (frameLayout = fragmentErrorRewardedVoteLayoutBinding22.f11420LlIl) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$12$lambda$0(Correction addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_error_rewarded_vote_content_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$12$lambda$1(Header addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_error_rewarded_vote_head_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initView$lambda$12$lambda$2(Footer addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_error_rewarded_vote_foot_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$37$lambda$26(ErrorRewardedVoteFragment errorRewardedVoteFragment, GetUserCorrectionRewardConfigResp getUserCorrectionRewardConfigResp) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        if (getUserCorrectionRewardConfigResp != null) {
            errorRewardedVoteFragment.mRewardConfigResp = getUserCorrectionRewardConfigResp;
            if (getUserCorrectionRewardConfigResp.getIsVoteRightReward() == 1) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding != null && (textView5 = fragmentErrorRewardedVoteLayoutBinding.f11423iILilI) != null) {
                    textView5.setText(errorRewardedVoteFragment.requireActivity().getString(R$string.voting_content_adopted_points_added, getUserCorrectionRewardConfigResp.getVoteRightRewardRange()));
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding2 != null && (textView4 = fragmentErrorRewardedVoteLayoutBinding2.f11423iILilI) != null) {
                    textView4.setVisibility(0);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding3 != null && (textView = fragmentErrorRewardedVoteLayoutBinding3.f11423iILilI) != null) {
                    textView.setVisibility(8);
                }
            }
            if (getUserCorrectionRewardConfigResp.getIsVoteReward() == 1) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding4 != null && (textView3 = fragmentErrorRewardedVoteLayoutBinding4.f11424iiIIi11) != null) {
                    textView3.setText(errorRewardedVoteFragment.requireActivity().getString(R$string.vote) + "  +" + getUserCorrectionRewardConfigResp.getVoteRewardValue());
                }
                if (ReadSettingUtil.INSTANCE.isDay()) {
                    FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                    lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding5 != null ? fragmentErrorRewardedVoteLayoutBinding5.f11424iiIIi11 : null, R$drawable.icon_vote_integral);
                } else {
                    FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding6 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                    lLi1LL.I1I(fragmentErrorRewardedVoteLayoutBinding6 != null ? fragmentErrorRewardedVoteLayoutBinding6.f11424iiIIi11 : null, R$drawable.icon_vote_integral_night);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding7 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding7 != null && (textView2 = fragmentErrorRewardedVoteLayoutBinding7.f11424iiIIi11) != null) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_error_rewarded_vote_layout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRecycleViewFoot() {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        BindingAdapter bindingAdapter2;
        RecyclerView recyclerView3;
        BindingAdapter bindingAdapter3;
        RecyclerView recyclerView4;
        BindingAdapter bindingAdapter4;
        RecyclerView recyclerView5;
        BindingAdapter bindingAdapter5;
        Paragraph paragraph = this.mParagraph;
        if (paragraph != null) {
            Intrinsics.checkNotNull(paragraph);
            if (!TextUtils.isEmpty(paragraph.getParagraphContent())) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding != null && (recyclerView5 = fragmentErrorRewardedVoteLayoutBinding.f11428li11) != null && (bindingAdapter5 = RecyclerUtilsKt.getBindingAdapter(recyclerView5)) != null) {
                    BindingAdapter.clearHeader$default(bindingAdapter5, false, 1, null);
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding2 != null && (recyclerView4 = fragmentErrorRewardedVoteLayoutBinding2.f11428li11) != null && (bindingAdapter4 = RecyclerUtilsKt.getBindingAdapter(recyclerView4)) != null) {
                    BindingAdapter.addHeader$default(bindingAdapter4, new Header(), 0, true, 2, null);
                }
            }
        }
        ChapterBean chapterBean = this.mChapterBean;
        if (chapterBean != null) {
            Intrinsics.checkNotNull(chapterBean);
            if (chapterBean.getCorrectionState() == 0) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding3 == null || (recyclerView3 = fragmentErrorRewardedVoteLayoutBinding3.f11428li11) == null || (bindingAdapter3 = RecyclerUtilsKt.getBindingAdapter(recyclerView3)) == null) {
                    return;
                }
                BindingAdapter.clearFooter$default(bindingAdapter3, false, 1, null);
                return;
            }
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding4 != null && (recyclerView2 = fragmentErrorRewardedVoteLayoutBinding4.f11428li11) != null && (bindingAdapter2 = RecyclerUtilsKt.getBindingAdapter(recyclerView2)) != null) {
            BindingAdapter.clearFooter$default(bindingAdapter2, false, 1, null);
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding5 == null || (recyclerView = fragmentErrorRewardedVoteLayoutBinding5.f11428li11) == null || (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) == null) {
            return;
        }
        BindingAdapter.addFooter$default(bindingAdapter, new Footer(), 0, true, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$12(final ErrorRewardedVoteFragment errorRewardedVoteFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.iIi1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ErrorRewardedVoteFragment.initView$lambda$12$lambda$0((Correction) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(Correction.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(Correction.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(Correction.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        Function2 function22 = new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.iIlLiL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ErrorRewardedVoteFragment.initView$lambda$12$lambda$1((ErrorRewardedVoteFragment.Header) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(Header.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(Header.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function22, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(Header.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function22, 2));
        }
        Function2 function23 = new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.I11li1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ErrorRewardedVoteFragment.initView$lambda$12$lambda$2((ErrorRewardedVoteFragment.Footer) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(Footer.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(Footer.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function23, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(Footer.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function23, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.I11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedVoteFragment.initView$lambda$12$lambda$11(this.f9387ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$12$lambda$11(final ErrorRewardedVoteFragment errorRewardedVoteFragment, final BindingAdapter bindingAdapter, final BindingAdapter.BindingViewHolder onBind) {
        GetUserParagraphCorrectionListResp value;
        String paragraphContent;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        switch (onBind.getItemViewType()) {
            case R$layout.item_error_rewarded_vote_content_layout /* 2131558708 */:
                Correction correction = (Correction) onBind.getModel();
                TextView textView = (TextView) onBind.findView(R$id.tv_paragraph_content);
                int modelPosition = onBind.getModelPosition() + 1;
                StringBuilder sb = new StringBuilder();
                sb.append(modelPosition);
                String string = sb.toString();
                String changedParagraphContent = correction.getChangedParagraphContent();
                Intrinsics.checkNotNullExpressionValue(changedParagraphContent, "getChangedParagraphContent(...)");
                int iDip2px = ScreenUtils.dip2px(onBind.getContext(), 17.0f);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("<big><i><strong><font style=\"font-size:%s;\">%s&nbsp&nbsp</font></strong></i></big>", Arrays.copyOf(new Object[]{Integer.valueOf(iDip2px), string}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(Html.fromHtml(str + changedParagraphContent));
                GetUserParagraphCorrectionListResp value2 = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp().getValue();
                if ((value2 == null || value2.getMyVoteCorrectionId() != correction.getCorrectionId() || ((value = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp().getValue()) != null && value.getMyVoteCorrectionId() == 0)) && !correction.isSelected()) {
                    RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_vote_bg);
                    if (relativeLayout != null) {
                        relativeLayout.setBackgroundResource(2131231039);
                    }
                    textView.setTextColor(ContextCompat.getColor(onBind.getContext(), 2131099960));
                    ImageView imageView = (ImageView) onBind.findView(R$id.iv_vote_select);
                    if (imageView != null) {
                        imageView.setVisibility(4);
                    }
                } else {
                    RelativeLayout relativeLayout2 = (RelativeLayout) onBind.findView(R$id.rl_vote_bg);
                    if (relativeLayout2 != null) {
                        relativeLayout2.setBackgroundResource(2131231040);
                    }
                    textView.setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100058));
                    ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_vote_select);
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                }
                ((RelativeLayout) onBind.findView(R$id.rl_vote_bg)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.lIi丨I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ErrorRewardedVoteFragment.initView$lambda$12$lambda$11$lambda$4(this.f9418ill, onBind, bindingAdapter, view);
                    }
                });
                ((RelativeLayout) onBind.findView(R$id.rl_vote_bg)).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.IL丨丨l
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return ErrorRewardedVoteFragment.initView$lambda$12$lambda$11$lambda$6(this.f9393ill, onBind, view);
                    }
                });
                break;
            case R$layout.item_error_rewarded_vote_foot_layout /* 2131558709 */:
                ((RelativeLayout) onBind.findView(R$id.rl_root)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.ll丨L1ii
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ErrorRewardedVoteFragment.initView$lambda$12$lambda$11$lambda$10(this.f9424ill, onBind, view);
                    }
                });
                break;
            case R$layout.item_error_rewarded_vote_head_layout /* 2131558710 */:
                Paragraph paragraph = errorRewardedVoteFragment.mParagraph;
                SpannableString spannableString = new SpannableString("icon " + ((paragraph == null || (paragraphContent = paragraph.getParagraphContent()) == null) ? null : StringsKt.replaceFirst$default(paragraphContent, "(^\\s*)", "", false, 4, (Object) null)));
                Context context = onBind.getContext();
                Drawable drawable = context != null ? ContextCompat.getDrawable(context, R$drawable.icon_original) : null;
                if (drawable != null) {
                    drawable.setBounds(0, 0, (int) (((double) drawable.getMinimumWidth()) * 0.9d), (int) (((double) drawable.getMinimumHeight()) * 0.9d));
                }
                spannableString.setSpan(new IL(drawable), 0, 4, 1);
                TextView textView2 = (TextView) onBind.findView(R$id.tv_original_content_head);
                if (textView2 != null) {
                    textView2.setText(spannableString);
                }
                if (errorRewardedVoteFragment.isHeadViewSelect) {
                    RelativeLayout relativeLayout3 = (RelativeLayout) onBind.findView(R$id.rl_vote_bg_head);
                    if (relativeLayout3 != null) {
                        relativeLayout3.setBackgroundResource(2131231040);
                    }
                    TextView textView3 = (TextView) onBind.findView(R$id.tv_original_content_head);
                    if (textView3 != null) {
                        textView3.setTextColor(ContextCompat.getColor(errorRewardedVoteFragment.requireActivity(), 2131100058));
                    }
                    ImageView imageView3 = (ImageView) onBind.findView(R$id.iv_vote_select_head);
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                } else {
                    RelativeLayout relativeLayout4 = (RelativeLayout) onBind.findView(R$id.rl_vote_bg_head);
                    if (relativeLayout4 != null) {
                        relativeLayout4.setBackgroundResource(2131231039);
                    }
                    TextView textView4 = (TextView) onBind.findView(R$id.tv_original_content_head);
                    if (textView4 != null) {
                        textView4.setTextColor(ContextCompat.getColor(errorRewardedVoteFragment.requireActivity(), 2131099960));
                    }
                    ImageView imageView4 = (ImageView) onBind.findView(R$id.iv_vote_select_head);
                    if (imageView4 != null) {
                        imageView4.setVisibility(4);
                    }
                }
                ((RelativeLayout) onBind.findView(R$id.rl_root)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.Lil
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ErrorRewardedVoteFragment.initView$lambda$12$lambda$11$lambda$8(this.f9403ill, view);
                    }
                });
                ((RelativeLayout) onBind.findView(R$id.rl_root)).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.LlLI1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return ErrorRewardedVoteFragment.initView$lambda$12$lambda$11$lambda$9(this.f9405ill, onBind, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$23(View onLoading, Object obj) {
        Intrinsics.checkNotNullParameter(onLoading, "$this$onLoading");
        ViewGroup.LayoutParams layoutParams = ((ProgressBar) onLoading.findViewById(R$id.pb_loading)).getLayoutParams();
        layoutParams.width = 40;
        layoutParams.height = 40;
        ((ProgressBar) onLoading.findViewById(R$id.pb_loading)).setLayoutParams(layoutParams);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$37$lambda$32(final ErrorRewardedVoteFragment errorRewardedVoteFragment, GetUserParagraphCorrectionListResp getUserParagraphCorrectionListResp) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        BindingAdapter bindingAdapter2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        RelativeLayout relativeLayout;
        TextView textView6;
        RecyclerView recyclerView3;
        RelativeLayout relativeLayout2;
        TextView textView7;
        TextView textView8;
        RecyclerView recyclerView4;
        BindingAdapter bindingAdapter3;
        if (getUserParagraphCorrectionListResp != null) {
            T t = 0;
            Object obj = null;
            if (getUserParagraphCorrectionListResp.allowCorrection == 0) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding != null && (recyclerView4 = fragmentErrorRewardedVoteLayoutBinding.f11428li11) != null && (bindingAdapter3 = RecyclerUtilsKt.getBindingAdapter(recyclerView4)) != null) {
                    BindingAdapter.clearFooter$default(bindingAdapter3, false, 1, null);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding2 != null && (recyclerView2 = fragmentErrorRewardedVoteLayoutBinding2.f11428li11) != null && (bindingAdapter2 = RecyclerUtilsKt.getBindingAdapter(recyclerView2)) != null) {
                    BindingAdapter.clearFooter$default(bindingAdapter2, false, 1, null);
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding3 != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding3.f11428li11) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                    BindingAdapter.addFooter$default(bindingAdapter, new Footer(), 0, false, 6, null);
                }
            }
            if (TextUtils.isEmpty(getUserParagraphCorrectionListResp.getPrevContent())) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding4 != null && (textView8 = fragmentErrorRewardedVoteLayoutBinding4.f11417I) != null) {
                    textView8.setVisibility(8);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding5 != null && (textView3 = fragmentErrorRewardedVoteLayoutBinding5.f11417I) != null) {
                    textView3.setVisibility(0);
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding6 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding6 != null && (textView2 = fragmentErrorRewardedVoteLayoutBinding6.f11417I) != null) {
                    String prevContent = getUserParagraphCorrectionListResp.getPrevContent();
                    Intrinsics.checkNotNullExpressionValue(prevContent, "getPrevContent(...)");
                    textView2.setText(StringsKt.replaceFirst$default(prevContent, "(^\\s*)", "", false, 4, (Object) null));
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding7 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding7 != null && (textView = fragmentErrorRewardedVoteLayoutBinding7.f11417I) != null) {
                    String prevContent2 = getUserParagraphCorrectionListResp.getPrevContent();
                    Intrinsics.checkNotNullExpressionValue(prevContent2, "getPrevContent(...)");
                    errorRewardedVoteFragment.setStartEllipsis(textView, 3, StringsKt.replaceFirst$default(prevContent2, "(^\\s*)", "", false, 4, (Object) null));
                }
            }
            if (TextUtils.isEmpty(getUserParagraphCorrectionListResp.getNextContent())) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding8 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding8 != null && (textView7 = fragmentErrorRewardedVoteLayoutBinding8.f28532iI) != null) {
                    textView7.setVisibility(8);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding9 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding9 != null && (textView5 = fragmentErrorRewardedVoteLayoutBinding9.f28532iI) != null) {
                    textView5.setVisibility(0);
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding10 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding10 != null && (textView4 = fragmentErrorRewardedVoteLayoutBinding10.f28532iI) != null) {
                    String nextContent = getUserParagraphCorrectionListResp.getNextContent();
                    Intrinsics.checkNotNullExpressionValue(nextContent, "getNextContent(...)");
                    textView4.setText(StringsKt.replaceFirst$default(nextContent, "(^\\s*)", "", false, 4, (Object) null));
                }
            }
            if (getUserParagraphCorrectionListResp.getMyVoteCorrectionId() != 0) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                List<Correction> correctionList = getUserParagraphCorrectionListResp.getCorrectionList();
                if (correctionList != null) {
                    Iterator<T> it = correctionList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((Correction) next).getCorrectionId() == getUserParagraphCorrectionListResp.getMyVoteCorrectionId()) {
                            obj = next;
                            break;
                        }
                    }
                    t = (Correction) obj;
                }
                objectRef.element = t;
                if (t != 0) {
                    getUserParagraphCorrectionListResp.getCorrectionList().remove(objectRef.element);
                    getUserParagraphCorrectionListResp.getCorrectionList().add(0, objectRef.element);
                }
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding11 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding11 != null && (relativeLayout2 = fragmentErrorRewardedVoteLayoutBinding11.f11416ILLIi) != null) {
                    relativeLayout2.setVisibility(8);
                }
            } else {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding12 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding12 != null && (relativeLayout = fragmentErrorRewardedVoteLayoutBinding12.f11416ILLIi) != null) {
                    relativeLayout.setVisibility(0);
                }
            }
            if (getUserParagraphCorrectionListResp.getMyVoteCorrectionId() == -1) {
                errorRewardedVoteFragment.isHeadViewSelect = true;
            }
            if (getUserParagraphCorrectionListResp.getCorrectionList() != null) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.Error_Rewarded_List, Integer.class).I1I(Integer.valueOf(getUserParagraphCorrectionListResp.getCorrectionList().size()));
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding13 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding13 != null && (recyclerView3 = fragmentErrorRewardedVoteLayoutBinding13.f11428li11) != null) {
                    RecyclerUtilsKt.setModels(recyclerView3, getUserParagraphCorrectionListResp.getCorrectionList());
                }
                errorRewardedVoteFragment.initRecycleViewFoot();
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding14 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding14 != null && (textView6 = fragmentErrorRewardedVoteLayoutBinding14.f11417I) != null) {
                textView6.post(new Runnable() { // from class: com.novelah.page.read.commentAndErrorDialog.lI丨lii
                    @Override // java.lang.Runnable
                    public final void run() {
                        ErrorRewardedVoteFragment.observe$lambda$37$lambda$32$lambda$31$lambda$30(this.f9420ill);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeGlobalOnLayoutListener(ViewTreeObserver obs, ViewTreeObserver.OnGlobalLayoutListener listener) {
        if (obs == null) {
            return;
        }
        obs.removeOnGlobalLayoutListener(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setRlMaxHeight() {
        TextView textView;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView;
        MaxHeightRelativeLayout maxHeightRelativeLayout;
        TextView textView2;
        TextView textView3;
        LinearLayout linearLayout;
        TextView textView4;
        TextView textView5;
        int i = this.maxHeight;
        int dimensionPixelSize = getResources().getDimensionPixelSize(2131165756);
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        Integer numValueOf = null;
        Integer numValueOf2 = (fragmentErrorRewardedVoteLayoutBinding == null || (textView5 = fragmentErrorRewardedVoteLayoutBinding.f11417I) == null) ? null : Integer.valueOf(textView5.getHeight());
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        Integer numValueOf3 = (fragmentErrorRewardedVoteLayoutBinding2 == null || (textView4 = fragmentErrorRewardedVoteLayoutBinding2.f11417I) == null) ? null : Integer.valueOf(textView4.getHeight());
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        Integer numValueOf4 = (fragmentErrorRewardedVoteLayoutBinding3 == null || (linearLayout = fragmentErrorRewardedVoteLayoutBinding3.f11427lliiI1) == null) ? null : Integer.valueOf(linearLayout.getHeight());
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        Integer numValueOf5 = (fragmentErrorRewardedVoteLayoutBinding4 == null || (textView3 = fragmentErrorRewardedVoteLayoutBinding4.f11423iILilI) == null) ? null : Integer.valueOf(textView3.getHeight());
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        Integer numValueOf6 = (fragmentErrorRewardedVoteLayoutBinding5 == null || (textView2 = fragmentErrorRewardedVoteLayoutBinding5.f28532iI) == null) ? null : Integer.valueOf(textView2.getHeight());
        if (numValueOf5 == null || numValueOf5.intValue() != 0) {
            dimensionPixelSize += getResources().getDimensionPixelSize(2131165753);
        }
        Intrinsics.checkNotNull(numValueOf2);
        int iIntValue = (i - dimensionPixelSize) - numValueOf2.intValue();
        Intrinsics.checkNotNull(numValueOf3);
        int iIntValue2 = iIntValue - numValueOf3.intValue();
        Intrinsics.checkNotNull(numValueOf6);
        int iIntValue3 = iIntValue2 - numValueOf6.intValue();
        Intrinsics.checkNotNull(numValueOf5);
        int iIntValue4 = iIntValue3 - numValueOf5.intValue();
        Intrinsics.checkNotNull(numValueOf4);
        int iIntValue5 = iIntValue4 - numValueOf4.intValue();
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding6 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding6 != null && (maxHeightRelativeLayout = fragmentErrorRewardedVoteLayoutBinding6.f28530LLL) != null) {
            maxHeightRelativeLayout.setmMaxHeight(iIntValue5);
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding7 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding7 != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding7.f11428li11) != null) {
            numValueOf = Integer.valueOf(recyclerView.getHeight());
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() >= iIntValue5) {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding8 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding8 == null || (relativeLayout = fragmentErrorRewardedVoteLayoutBinding8.f11422iI1iI) == null) {
                return;
            }
            relativeLayout.setVisibility(0);
            return;
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding9 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding9 == null || (textView = fragmentErrorRewardedVoteLayoutBinding9.f28532iI) == null) {
            return;
        }
        textView.setMaxLines(Integer.MAX_VALUE);
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    public Class<ErrorRewardedVoteViewModel> getViewModelClass() {
        return ErrorRewardedVoteViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        ChapterBean chapterBean = this.mChapterBean;
        if (chapterBean != null) {
            Intrinsics.checkNotNull(chapterBean);
            this.mParagraph = chapterBean.getParagraphList().get(this.mIndex);
            changeTheme(!ReadSettingUtil.INSTANCE.isDay());
            ErrorRewardedVoteViewModel errorRewardedVoteViewModel = (ErrorRewardedVoteViewModel) getMViewModel();
            Paragraph paragraph = this.mParagraph;
            errorRewardedVoteViewModel.getInfo(String.valueOf(paragraph != null ? Integer.valueOf(paragraph.getParagraphId()) : null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ErrorRewardedVoteViewModel access$getMViewModel(ErrorRewardedVoteFragment errorRewardedVoteFragment) {
        return (ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void clearSelectedState() {
        List<Object> models;
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        List<Object> models2 = null;
        if (fragmentErrorRewardedVoteLayoutBinding != null && (recyclerView3 = fragmentErrorRewardedVoteLayoutBinding.f11428li11) != null) {
            models = RecyclerUtilsKt.getModels(recyclerView3);
        } else {
            models = null;
        }
        if (models != null) {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding2 != null && (recyclerView2 = fragmentErrorRewardedVoteLayoutBinding2.f11428li11) != null) {
                models2 = RecyclerUtilsKt.getModels(recyclerView2);
            }
            Intrinsics.checkNotNull(models2, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.Correction>");
            Iterator<T> it = models2.iterator();
            while (it.hasNext()) {
                ((Correction) it.next()).setSelected(false);
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding3 != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding3.f11428li11) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                bindingAdapter.notifyDataSetChanged();
            }
        }
    }

    private final void initBundle() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mIndex = arguments.getInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
            this.mChapterBean = (ChapterBean) arguments.getSerializable(ErrorRewardedActivity.CHAPTERBEAN);
            this.maxHeight = arguments.getInt("maxHeight");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$12$lambda$11$lambda$10(ErrorRewardedVoteFragment errorRewardedVoteFragment, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            errorRewardedVoteFragment.clearSelectedState();
            GetUserParagraphCorrectionListResp value = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp().getValue();
            if (value != null && value.getMyVoteCorrectionId() == 0) {
                errorRewardedVoteFragment.isHeadViewSelect = false;
                RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = bindingViewHolder.getBindingAdapter();
                if (bindingAdapter != null) {
                    bindingAdapter.notifyDataSetChanged();
                }
            }
            LoginUtil loginUtil = LoginUtil.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = errorRewardedVoteFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            if (loginUtil.isLogin(fragmentActivityRequireActivity)) {
                ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).queryDetectionErrorCorrection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$12$lambda$11$lambda$4(ErrorRewardedVoteFragment errorRewardedVoteFragment, BindingAdapter.BindingViewHolder bindingViewHolder, BindingAdapter bindingAdapter, View view) {
        MutableLiveData<GetUserParagraphCorrectionListResp> vmUserParagraphCorrectionListResp;
        GetUserParagraphCorrectionListResp value;
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if ((fragmentErrorRewardedVoteLayoutBinding == null || (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) == null || relativeLayout.getVisibility() != 0) && (vmUserParagraphCorrectionListResp = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp()) != null && (value = vmUserParagraphCorrectionListResp.getValue()) != null && value.getMyVoteCorrectionId() == 0) {
            Correction correction = (Correction) bindingViewHolder.getModel();
            List<Object> models = bindingAdapter.getModels();
            Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.Correction>");
            Iterator<T> it = models.iterator();
            while (it.hasNext()) {
                ((Correction) it.next()).setSelected(false);
            }
            correction.setSelected(true);
            errorRewardedVoteFragment.isHeadViewSelect = false;
            RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter2 = bindingViewHolder.getBindingAdapter();
            if (bindingAdapter2 != null) {
                bindingAdapter2.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean initView$lambda$12$lambda$11$lambda$6(ErrorRewardedVoteFragment errorRewardedVoteFragment, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        ErrorRewardedComplaintDialog errorRewardedComplaintDialog;
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding != null && (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) != null) {
            relativeLayout.getVisibility();
        }
        Object model = bindingViewHolder.getModel();
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(errorRewardedVoteFragment.getContext());
        FragmentActivity activity = errorRewardedVoteFragment.getActivity();
        if (activity != null) {
            errorRewardedComplaintDialog = new ErrorRewardedComplaintDialog(activity, errorRewardedVoteFragment.mIndex, errorRewardedVoteFragment.mChapterBean, ((Correction) model).getCorrectionId());
        } else {
            errorRewardedComplaintDialog = null;
        }
        c0067IL1Iii.ILil(errorRewardedComplaintDialog).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$12$lambda$11$lambda$8(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view) {
        GetUserParagraphCorrectionListResp value;
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if ((fragmentErrorRewardedVoteLayoutBinding == null || (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) == null || relativeLayout.getVisibility() != 0) && (value = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp().getValue()) != null && value.getMyVoteCorrectionId() == 0) {
            errorRewardedVoteFragment.isHeadViewSelect = true;
            errorRewardedVoteFragment.clearSelectedState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean initView$lambda$12$lambda$11$lambda$9(ErrorRewardedVoteFragment errorRewardedVoteFragment, BindingAdapter.BindingViewHolder bindingViewHolder, View view) {
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding != null && (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) != null && relativeLayout.getVisibility() == 0) {
            return false;
        }
        new IL1Iii.C0067IL1Iii(bindingViewHolder.getContext()).ILil(new ErrorRewardedComplaintDialog(errorRewardedVoteFragment.requireActivity(), errorRewardedVoteFragment.mIndex, errorRewardedVoteFragment.mChapterBean, 0)).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean initView$lambda$13(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view, MotionEvent motionEvent) {
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding == null || (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) == null || relativeLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$14(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view) {
        RecyclerView recyclerView;
        Integer numValueOf;
        RecyclerView recyclerView2;
        TextView textView;
        RelativeLayout relativeLayout;
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding != null && (relativeLayout = fragmentErrorRewardedVoteLayoutBinding.f11422iI1iI) != null) {
            relativeLayout.setVisibility(4);
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding2 != null && (textView = fragmentErrorRewardedVoteLayoutBinding2.f28532iI) != null) {
            textView.setMaxLines(Integer.MAX_VALUE);
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding3 != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding3.f11428li11) != null) {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding4 != null && (recyclerView2 = fragmentErrorRewardedVoteLayoutBinding4.f11428li11) != null) {
                numValueOf = Integer.valueOf(recyclerView2.getHeight());
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            recyclerView.scrollBy(0, numValueOf.intValue() / 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$16(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view) {
        Context context = errorRewardedVoteFragment.getContext();
        if (context != null) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, H5Activity.INSTANCE.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$18(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view) {
        Context context = errorRewardedVoteFragment.getContext();
        if (context != null) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, H5Activity.INSTANCE.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$22(ErrorRewardedVoteFragment errorRewardedVoteFragment, View view) {
        GetUserParagraphCorrectionListResp value;
        GetUserParagraphCorrectionListResp value2;
        List<Object> models;
        RecyclerView recyclerView;
        Context context = errorRewardedVoteFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            Object objValueOf = null;
            if (errorRewardedVoteFragment.isHeadViewSelect && errorRewardedVoteFragment.mParagraph != null) {
                ErrorRewardedVoteViewModel errorRewardedVoteViewModel = (ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel();
                Paragraph paragraph = errorRewardedVoteFragment.mParagraph;
                if (paragraph != null) {
                    objValueOf = Integer.valueOf(paragraph.getParagraphId());
                }
                errorRewardedVoteViewModel.saveUserVoteOriginal(String.valueOf(objValueOf));
                return;
            }
            MutableLiveData<GetUserParagraphCorrectionListResp> vmUserParagraphCorrectionListResp = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp();
            if (vmUserParagraphCorrectionListResp != null) {
                value = vmUserParagraphCorrectionListResp.getValue();
            } else {
                value = null;
            }
            if (value != null && (value2 = ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).getVmUserParagraphCorrectionListResp().getValue()) != null && value2.getMyVoteCorrectionId() == 0) {
                FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) errorRewardedVoteFragment.getBinding();
                if (fragmentErrorRewardedVoteLayoutBinding != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding.f11428li11) != null) {
                    models = RecyclerUtilsKt.getModels(recyclerView);
                } else {
                    models = null;
                }
                Intrinsics.checkNotNull(models, "null cannot be cast to non-null type kotlin.collections.List<com.novelah.net.response.Correction>");
                Iterator<T> it = models.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Correction) next).isSelected()) {
                        objValueOf = next;
                        break;
                    }
                }
                Correction correction = (Correction) objValueOf;
                if (correction != null) {
                    ((ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel()).saveUserVoteCorrection(String.valueOf(correction.getCorrectionId()));
                    return;
                }
                return;
            }
            ILLIi.m8522lLi1LL(errorRewardedVoteFragment.getContext(), R$string.please_choose_you_think_correct);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$37$lambda$32$lambda$31$lambda$30(ErrorRewardedVoteFragment errorRewardedVoteFragment) {
        if (errorRewardedVoteFragment.isAdded()) {
            errorRewardedVoteFragment.setRlMaxHeight();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$37$lambda$34(ErrorRewardedVoteFragment errorRewardedVoteFragment, Boolean bool) {
        ChapterBean chapterBean;
        if (bool.booleanValue() && (chapterBean = errorRewardedVoteFragment.mChapterBean) != null) {
            ErrorRewardedActivity.Companion companion = ErrorRewardedActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = errorRewardedVoteFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            companion.open(fragmentActivityRequireActivity, errorRewardedVoteFragment.mIndex, chapterBean);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$37$lambda$36(ErrorRewardedVoteFragment errorRewardedVoteFragment, VoteResponse voteResponse) {
        RewardPointDialog rewardPointDialog;
        ILLIi.ILil(errorRewardedVoteFragment.getContext(), R$string.thank_your_support);
        GetUserCorrectionRewardConfigResp getUserCorrectionRewardConfigResp = errorRewardedVoteFragment.mRewardConfigResp;
        Integer numValueOf = null;
        int i = 1;
        if (getUserCorrectionRewardConfigResp != null) {
            Intrinsics.checkNotNull(getUserCorrectionRewardConfigResp);
            if (getUserCorrectionRewardConfigResp.getIsVoteReward() == 1) {
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(errorRewardedVoteFragment.getContext());
                FragmentActivity activity = errorRewardedVoteFragment.getActivity();
                if (activity != null) {
                    GetUserCorrectionRewardConfigResp getUserCorrectionRewardConfigResp2 = errorRewardedVoteFragment.mRewardConfigResp;
                    Intrinsics.checkNotNull(getUserCorrectionRewardConfigResp2);
                    int voteRewardValue = getUserCorrectionRewardConfigResp2.getVoteRewardValue();
                    StringBuilder sb = new StringBuilder();
                    sb.append(voteRewardValue);
                    rewardPointDialog = new RewardPointDialog(activity, sb.toString());
                } else {
                    rewardPointDialog = null;
                }
                c0067IL1Iii.ILil(rewardPointDialog).show();
            }
        }
        if (voteResponse != null && voteResponse.getAdoption() == 1) {
            Paragraph paragraph = errorRewardedVoteFragment.mParagraph;
            Intrinsics.checkNotNull(paragraph);
            paragraph.setCorrectionNum(0);
        }
        if (voteResponse != null && voteResponse.getAdoptionChapter() == 1) {
            ChapterBean chapterBean = errorRewardedVoteFragment.mChapterBean;
            Intrinsics.checkNotNull(chapterBean);
            chapterBean.setCorrectionState(0);
        }
        Bus bus = Bus.INSTANCE;
        int i2 = errorRewardedVoteFragment.mIndex;
        Paragraph paragraph2 = errorRewardedVoteFragment.mParagraph;
        ChapterBean chapterBean2 = errorRewardedVoteFragment.mChapterBean;
        if (voteResponse == null || voteResponse.getAdoption() != 1) {
            i = 0;
        }
        p2691lIii.IL1Iii.ILil(BusKeyKt.Add_Paragraph_Correction_Num, AddParagraphCorrectionNumBean.class).I1I(new AddParagraphCorrectionNumBean(i2, paragraph2, chapterBean2, i));
        ErrorRewardedVoteViewModel errorRewardedVoteViewModel = (ErrorRewardedVoteViewModel) errorRewardedVoteFragment.getMViewModel();
        Paragraph paragraph3 = errorRewardedVoteFragment.mParagraph;
        if (paragraph3 != null) {
            numValueOf = Integer.valueOf(paragraph3.getParagraphId());
        }
        errorRewardedVoteViewModel.getInfo(String.valueOf(numValueOf));
        return Unit.INSTANCE;
    }

    private final void setStartEllipsis(final TextView mTextView, final int maxLines, final String content) {
        mTextView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteFragment.setStartEllipsis.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    mTextView.setText(content);
                    if (mTextView.getLineCount() > maxLines) {
                        int length = (content.length() - mTextView.getLayout().getLineEnd(maxLines - 1)) + 6;
                        if (length >= content.length()) {
                            length = content.length() - 1;
                        }
                        String str = content;
                        if (length <= -1) {
                            length = 0;
                        }
                        mTextView.setText("..." + ((Object) str.subSequence(length, str.length())));
                    }
                    this.removeGlobalOnLayoutListener(mTextView.getViewTreeObserver(), this);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment
    public StateLayout getStateLayout() {
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding != null) {
            return fragmentErrorRewardedVoteLayoutBinding.f28533iIilII1;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        StateLayout stateLayout;
        StateLayout stateLayout2;
        StateLayout stateLayout3;
        StateLayout stateLayout4;
        StateLayout stateLayout5;
        StateLayout stateLayout6;
        StateLayout stateLayout7;
        LinearLayout linearLayout;
        TextView textView;
        ImageView imageView;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerViewLinear$default;
        initBundle();
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding != null && (recyclerView3 = fragmentErrorRewardedVoteLayoutBinding.f11428li11) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView3, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.ILL
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorRewardedVoteFragment.initView$lambda$12(this.f9391ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding2 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding2 != null && (recyclerView2 = fragmentErrorRewardedVoteLayoutBinding2.f11428li11) != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding3 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding3 != null && (recyclerView = fragmentErrorRewardedVoteLayoutBinding3.f11428li11) != null) {
            recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.novelah.page.read.commentAndErrorDialog.丨lL
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return ErrorRewardedVoteFragment.initView$lambda$13(this.f9434ill, view, motionEvent);
                }
            });
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding4 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding4 != null && (relativeLayout = fragmentErrorRewardedVoteLayoutBinding4.f11422iI1iI) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.llliI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ErrorRewardedVoteFragment.initView$lambda$14(this.f9423ill, view);
                }
            });
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding5 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding5 != null && (imageView = fragmentErrorRewardedVoteLayoutBinding5.f11425ili11) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.丨l丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ErrorRewardedVoteFragment.initView$lambda$16(this.f9435ill, view);
                }
            });
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding6 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding6 != null && (textView = fragmentErrorRewardedVoteLayoutBinding6.f11423iILilI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.丨丨丨1丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ErrorRewardedVoteFragment.initView$lambda$18(this.f9437ill, view);
                }
            });
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding7 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding7 != null && (linearLayout = fragmentErrorRewardedVoteLayoutBinding7.f11427lliiI1) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.L丨lLLL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ErrorRewardedVoteFragment.initView$lambda$22(this.f9410ill, view);
                }
            });
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding8 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding8 != null && (stateLayout7 = fragmentErrorRewardedVoteLayoutBinding8.f28533iIilII1) != null) {
                stateLayout7.setEmptyLayout(R$layout.empty_view);
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding9 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding9 != null && (stateLayout6 = fragmentErrorRewardedVoteLayoutBinding9.f28533iIilII1) != null) {
                stateLayout6.setErrorLayout(R$layout.error_view);
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding10 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding10 != null && (stateLayout5 = fragmentErrorRewardedVoteLayoutBinding10.f28533iIilII1) != null) {
                stateLayout5.setLoadingLayout(R$layout.loading_view);
            }
        } else {
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding11 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding11 != null && (stateLayout3 = fragmentErrorRewardedVoteLayoutBinding11.f28533iIilII1) != null) {
                stateLayout3.setEmptyLayout(R$layout.empty_view_night);
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding12 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding12 != null && (stateLayout2 = fragmentErrorRewardedVoteLayoutBinding12.f28533iIilII1) != null) {
                stateLayout2.setErrorLayout(R$layout.error_view_night);
            }
            FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding13 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
            if (fragmentErrorRewardedVoteLayoutBinding13 != null && (stateLayout = fragmentErrorRewardedVoteLayoutBinding13.f28533iIilII1) != null) {
                stateLayout.setLoadingLayout(R$layout.loading_view_night);
            }
        }
        FragmentErrorRewardedVoteLayoutBinding fragmentErrorRewardedVoteLayoutBinding14 = (FragmentErrorRewardedVoteLayoutBinding) getBinding();
        if (fragmentErrorRewardedVoteLayoutBinding14 != null && (stateLayout4 = fragmentErrorRewardedVoteLayoutBinding14.f28533iIilII1) != null) {
            stateLayout4.onLoading(new Function2() { // from class: com.novelah.page.read.commentAndErrorDialog.lI丨II
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorRewardedVoteFragment.initView$lambda$23((View) obj, obj2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ErrorRewardedVoteViewModel errorRewardedVoteViewModel = (ErrorRewardedVoteViewModel) getMViewModel();
        errorRewardedVoteViewModel.getVmUserCorrectionRewardConfigResp().observe(getViewLifecycleOwner(), new ErrorRewardedVoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.LL1IL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedVoteFragment.observe$lambda$37$lambda$26(this.f9402ill, (GetUserCorrectionRewardConfigResp) obj);
            }
        }));
        errorRewardedVoteViewModel.getVmUserParagraphCorrectionListResp().observe(getViewLifecycleOwner(), new ErrorRewardedVoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.L11丨丨丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedVoteFragment.observe$lambda$37$lambda$32(this.f9400ill, (GetUserParagraphCorrectionListResp) obj);
            }
        }));
        errorRewardedVoteViewModel.getVmCanSubmitNewErrorRewarded().observe(getViewLifecycleOwner(), new ErrorRewardedVoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.丨丨LLlI1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedVoteFragment.observe$lambda$37$lambda$34(this.f9436ill, (Boolean) obj);
            }
        }));
        errorRewardedVoteViewModel.getVmVoteResponse().observe(getViewLifecycleOwner(), new ErrorRewardedVoteFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.commentAndErrorDialog.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ErrorRewardedVoteFragment.observe$lambda$37$lambda$36(this.f9407ill, (VoteResponse) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ErrorRewardedVoteViewModel errorRewardedVoteViewModelAccess$getMViewModel = ErrorRewardedVoteFragment.access$getMViewModel(this.this$0);
                Paragraph paragraph = this.this$0.mParagraph;
                errorRewardedVoteViewModelAccess$getMViewModel.getInfo(String.valueOf(paragraph != null ? Integer.valueOf(paragraph.getParagraphId()) : null));
            }
        });
    }
}
