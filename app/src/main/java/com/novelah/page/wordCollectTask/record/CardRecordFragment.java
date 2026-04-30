package com.novelah.page.wordCollectTask.record;

import LlIILI.IL1Iii;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.bus.Bus;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.CardOverTurnRequest;
import com.novelah.net.response.QueryTaskCardRecordReceivedResp;
import com.novelah.net.response.WordCard;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$anim;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.FragmentCardRecordBinding;
import com.novelah.widget.dialog.SendCardDialog;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0014J\b\u0010\u000e\u001a\u00020\fH\u0014J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/novelah/page/wordCollectTask/record/CardRecordFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/wordCollectTask/record/CardRecordViewModel;", "Lcom/novelah/storyon/databinding/FragmentCardRecordBinding;", "<init>", "()V", "recordType", "", "taskId", "", "getLayoutRes", "observe", "", "initView", "lazyInitData", "getPageRefreshLayout", "Lcom/drake/brv/PageRefreshLayout;", "getRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewModelClass", "Ljava/lang/Class;", "Companion", "Header", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardRecordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardRecordFragment.kt\ncom/novelah/page/wordCollectTask/record/CardRecordFragment\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter$BindingViewHolder\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,192:1\n19#2,4:193\n1201#3:197\n1#4:198\n243#5,6:199\n243#5,6:205\n*S KotlinDebug\n*F\n+ 1 CardRecordFragment.kt\ncom/novelah/page/wordCollectTask/record/CardRecordFragment\n*L\n73#1:193,4\n88#1:197\n85#1:199,6\n86#1:205,6\n*E\n"})
public final class CardRecordFragment extends BaseRecyclerViewModelFragment<CardRecordViewModel, FragmentCardRecordBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int recordType;

    @NotNull
    private String taskId = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/wordCollectTask/record/CardRecordFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/novelah/page/wordCollectTask/record/CardRecordFragment;", "recordType", "", "taskId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final CardRecordFragment newInstance(int recordType, @NotNull String taskId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            CardRecordFragment cardRecordFragment = new CardRecordFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("recordType", recordType);
            bundle.putString("taskId", taskId);
            cardRecordFragment.setArguments(bundle);
            return cardRecordFragment;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/novelah/page/wordCollectTask/record/CardRecordFragment$Header;", "", "cardReceived", "", "cardSend", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCardReceived", "()Ljava/lang/String;", "setCardReceived", "(Ljava/lang/String;)V", "getCardSend", "setCardSend", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Header {

        @NotNull
        private String cardReceived;

        @NotNull
        private String cardSend;

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = header.cardReceived;
            }
            if ((i & 2) != 0) {
                str2 = header.cardSend;
            }
            return header.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCardReceived() {
            return this.cardReceived;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCardSend() {
            return this.cardSend;
        }

        @NotNull
        public final Header copy(@NotNull String cardReceived, @NotNull String cardSend) {
            Intrinsics.checkNotNullParameter(cardReceived, "cardReceived");
            Intrinsics.checkNotNullParameter(cardSend, "cardSend");
            return new Header(cardReceived, cardSend);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.cardReceived, header.cardReceived) && Intrinsics.areEqual(this.cardSend, header.cardSend);
        }

        public int hashCode() {
            return (this.cardReceived.hashCode() * 31) + this.cardSend.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(cardReceived=" + this.cardReceived + ", cardSend=" + this.cardSend + ")";
        }

        public Header(@NotNull String cardReceived, @NotNull String cardSend) {
            Intrinsics.checkNotNullParameter(cardReceived, "cardReceived");
            Intrinsics.checkNotNullParameter(cardSend, "cardSend");
            this.cardReceived = cardReceived;
            this.cardSend = cardSend;
        }

        @NotNull
        public final String getCardReceived() {
            return this.cardReceived;
        }

        @NotNull
        public final String getCardSend() {
            return this.cardSend;
        }

        public final void setCardReceived(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.cardReceived = str;
        }

        public final void setCardSend(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.cardSend = str;
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_card_record;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$11(CardRecordFragment cardRecordFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((CardRecordViewModel) cardRecordFragment.getMViewModel()).initData(cardRecordFragment.recordType, cardRecordFragment.taskId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$12(CardRecordFragment cardRecordFragment, PageRefreshLayout onLoadMore) {
        Intrinsics.checkNotNullParameter(onLoadMore, "$this$onLoadMore");
        ((CardRecordViewModel) cardRecordFragment.getMViewModel()).loadMore(cardRecordFragment.recordType, cardRecordFragment.taskId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(final CardRecordFragment cardRecordFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(WordCard.class.getModifiers());
        final int i = R$layout.item_collect_card_record_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(WordCard.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$lambda$9$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(WordCard.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$lambda$9$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        final int i2 = cardRecordFragment.recordType == 0 ? R$layout.view_receive_card : R$layout.view_send_card_num;
        if (Modifier.isInterface(Header.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(Header.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$lambda$9$$inlined$addType$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i3) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(Header.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$lambda$9$$inlined$addType$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i3) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.wordCollectTask.record.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardRecordFragment.initView$lambda$9$lambda$5(setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.iv_card_book_img, new Function2() { // from class: com.novelah.page.wordCollectTask.record.iI丨LLL1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CardRecordFragment.initView$lambda$9$lambda$6((BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        setup.onClick(R$id.tv_present, new Function2() { // from class: com.novelah.page.wordCollectTask.record.I丨iL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CardRecordFragment.initView$lambda$9$lambda$8(this.f10134ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, android.view.View] */
    public static final Unit initView$lambda$9$lambda$5(final BindingAdapter bindingAdapter, final BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        Object obj = onBind.get_data();
        if (!(obj instanceof WordCard)) {
            obj = null;
        }
        final WordCard wordCard = (WordCard) obj;
        if (wordCard != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = onBind.findView(R$id.rl_collect_card_open);
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = onBind.findView(R$id.rl_collect_card_no_open);
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = onBind.findView(R$id.fl_card);
            wordCard.mIsShowBack = wordCard.cardStatus != 0;
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(onBind.getContext(), R$anim.anim_right_out);
            Intrinsics.checkNotNull(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
            final AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(onBind.getContext(), R$anim.anim_left_in);
            Intrinsics.checkNotNull(animatorLoadAnimator2, "null cannot be cast to non-null type android.animation.AnimatorSet");
            final AnimatorSet animatorSet2 = (AnimatorSet) animatorLoadAnimator2;
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$2$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    objectRef.element.setVisibility(0);
                    super.onAnimationStart(animation);
                    objectRef3.element.setClickable(false);
                }
            });
            animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$2$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    objectRef2.element.setVisibility(8);
                    super.onAnimationEnd(animation);
                    objectRef3.element.setClickable(true);
                    wordCard.cardStatus = 1;
                    bindingAdapter.notifyItemChanged(onBind.getModelPosition() + 1);
                }
            });
            ((FrameLayout) objectRef3.element).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.wordCollectTask.record.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CardRecordFragment.initView$lambda$9$lambda$5$lambda$4(wordCard, animatorSet, objectRef2, animatorSet2, objectRef, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9$lambda$5$lambda$4(final WordCard wordCard, AnimatorSet animatorSet, Ref.ObjectRef objectRef, AnimatorSet animatorSet2, Ref.ObjectRef objectRef2, View view) {
        if (wordCard.mIsShowBack) {
            return;
        }
        animatorSet.setTarget(objectRef.element);
        animatorSet2.setTarget(objectRef2.element);
        animatorSet.start();
        animatorSet2.start();
        wordCard.mIsShowBack = true;
        JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
        String taskId = wordCard.taskId;
        Intrinsics.checkNotNullExpressionValue(taskId, "taskId");
        javaToKotlinNet.cardOverTurn(new CardOverTurnRequest(taskId, CardOverTurnRequest.SINGLE, wordCard.taskCardId), new J2KCallBack() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$2$1$3$1
            @Override // com.novelah.net.J2KCallBack
            public void backT(Object any) {
                if (any != null) {
                    WordCard wordCard2 = wordCard;
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.OPEN_ONE_CARD, WordCard.class).I1I(wordCard2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9$lambda$6(BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        WordCard wordCard = (WordCard) onClick.getModel();
        if (wordCard.mIsShowBack && wordCard.itemType == 1) {
            NovelDetailActivity.INSTANCE.open(onClick.getContext(), String.valueOf(wordCard.itemId));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9$lambda$8(CardRecordFragment cardRecordFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        WordCard wordCard = (WordCard) onClick.getModel();
        IL1Iii.C0067IL1Iii c0067IL1IiiILL = new IL1Iii.C0067IL1Iii(cardRecordFragment.getActivity()).ILL(true);
        FragmentActivity activity = cardRecordFragment.getActivity();
        c0067IL1IiiILL.ILil(activity != null ? new SendCardDialog(activity, wordCard) : null).show();
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<CardRecordViewModel> getViewModelClass() {
        return CardRecordViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ CardRecordViewModel access$getMViewModel(CardRecordFragment cardRecordFragment) {
        return (CardRecordViewModel) cardRecordFragment.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$0(CardRecordFragment cardRecordFragment, List list) {
        RecyclerView recyclerView;
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) cardRecordFragment.getBinding();
        if (fragmentCardRecordBinding != null && (recyclerView = fragmentCardRecordBinding.f11350) != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$1(CardRecordFragment cardRecordFragment, QueryTaskCardRecordReceivedResp queryTaskCardRecordReceivedResp) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        RecyclerView recyclerView2;
        BindingAdapter bindingAdapter2;
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) cardRecordFragment.getBinding();
        if (fragmentCardRecordBinding != null && (recyclerView2 = fragmentCardRecordBinding.f11350) != null && (bindingAdapter2 = RecyclerUtilsKt.getBindingAdapter(recyclerView2)) != null) {
            BindingAdapter.clearHeader$default(bindingAdapter2, false, 1, null);
        }
        FragmentCardRecordBinding fragmentCardRecordBinding2 = (FragmentCardRecordBinding) cardRecordFragment.getBinding();
        if (fragmentCardRecordBinding2 != null && (recyclerView = fragmentCardRecordBinding2.f11350) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
            String cardReceived = queryTaskCardRecordReceivedResp.cardReceived;
            Intrinsics.checkNotNullExpressionValue(cardReceived, "cardReceived");
            String cardSend = queryTaskCardRecordReceivedResp.cardSend;
            Intrinsics.checkNotNullExpressionValue(cardSend, "cardSend");
            BindingAdapter.addHeader$default(bindingAdapter, new Header(cardReceived, cardSend), 0, true, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding != null) {
            return fragmentCardRecordBinding.f11349ill;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding != null) {
            return fragmentCardRecordBinding.f11350;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        RecyclerView.ItemAnimator itemAnimator;
        RecyclerView recyclerView;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerViewLinear$default;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.recordType = arguments.getInt("recordType");
            this.taskId = String.valueOf(arguments.getString("taskId"));
        }
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding != null && (recyclerView3 = fragmentCardRecordBinding.f11350) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView3, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.wordCollectTask.record.ILil
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardRecordFragment.initView$lambda$9(this.f10132ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentCardRecordBinding fragmentCardRecordBinding2 = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding2 != null && (recyclerView2 = fragmentCardRecordBinding2.f11350) != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$initView$3$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int position) {
                    return position == 0 ? 2 : 1;
                }
            });
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
        FragmentCardRecordBinding fragmentCardRecordBinding3 = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding3 != null && (pageRefreshLayout3 = fragmentCardRecordBinding3.f11349ill) != null) {
            pageRefreshLayout3.onRefresh(new Function1() { // from class: com.novelah.page.wordCollectTask.record.I1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CardRecordFragment.initView$lambda$11(this.f10126ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentCardRecordBinding fragmentCardRecordBinding4 = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding4 != null && (pageRefreshLayout2 = fragmentCardRecordBinding4.f11349ill) != null) {
            pageRefreshLayout2.onLoadMore(new Function1() { // from class: com.novelah.page.wordCollectTask.record.I丨L
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CardRecordFragment.initView$lambda$12(this.f10133ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentCardRecordBinding fragmentCardRecordBinding5 = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding5 != null && (pageRefreshLayout = fragmentCardRecordBinding5.f11349ill) != null) {
            pageRefreshLayout.setEmptyLayout(R$layout.empty_view_purple);
        }
        FragmentCardRecordBinding fragmentCardRecordBinding6 = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding6 != null && (recyclerView = fragmentCardRecordBinding6.f11350) != null) {
            itemAnimator = recyclerView.getItemAnimator();
        } else {
            itemAnimator = null;
        }
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        PageRefreshLayout pageRefreshLayout;
        FragmentCardRecordBinding fragmentCardRecordBinding = (FragmentCardRecordBinding) getBinding();
        if (fragmentCardRecordBinding != null && (pageRefreshLayout = fragmentCardRecordBinding.f11349ill) != null) {
            pageRefreshLayout.autoRefresh();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        ((CardRecordViewModel) getMViewModel()).getVmCardList().observe(getViewLifecycleOwner(), new CardRecordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.wordCollectTask.record.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardRecordFragment.observe$lambda$0(this.f10135ill, (List) obj);
            }
        }));
        ((CardRecordViewModel) getMViewModel()).getVmQueryTaskCardRecordReceivedResp().observe(getViewLifecycleOwner(), new CardRecordFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.wordCollectTask.record.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardRecordFragment.observe$lambda$1(this.f10137ill, (QueryTaskCardRecordReceivedResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.PRESENT_CARD, WordCard.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.wordCollectTask.record.CardRecordFragment$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                CardRecordFragment.access$getMViewModel(this.this$0).initData(this.this$0.recordType, this.this$0.taskId);
            }
        });
    }
}
