package com.novelah.page.bookCity.recommend;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.novelah.net.response.NovelBean;
import com.novelah.storyon.databinding.FragmentRecommendNovelBinding;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.widget.GuideBookHistoryView;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$observe$1$5$5", f = "RecommendFragment.kt", i = {}, l = {979}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendFragment$observe$1$5$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecommendFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFragment$observe$1$5$5(RecommendFragment recommendFragment, Continuation<? super RecommendFragment$observe$1$5$5> continuation) {
        super(2, continuation);
        this.this$0 = recommendFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFragment$observe$1$5$5(this.this$0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(int i) {
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendFragment$observe$1$5$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(RecommendFragment recommendFragment, NovelBean novelBean, View view) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(recommendFragment), null, null, new RecommendFragment$observe$1$5$5$1$1(view, recommendFragment, novelBean, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(RecommendFragment recommendFragment) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding = RecommendFragment.access$getBinding(recommendFragment);
        if (fragmentRecommendNovelBindingAccess$getBinding != null && (guideBookHistoryView = fragmentRecommendNovelBindingAccess$getBinding.f11526) != null) {
            guideBookHistoryView.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3(RecommendFragment recommendFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding = RecommendFragment.access$getBinding(recommendFragment);
        if (fragmentRecommendNovelBindingAccess$getBinding != null && (guideBookHistoryView = fragmentRecommendNovelBindingAccess$getBinding.f11526) != null) {
            guideBookHistoryView.setVisibility(4);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        GuideBookHistoryView guideBookHistoryView;
        GuideBookHistoryView guideBookHistoryView2;
        GuideBookHistoryView guideBookHistoryView3;
        GuideBookHistoryView guideBookHistoryView4;
        GuideBookHistoryView guideBookHistoryView5;
        GuideBookHistoryView guideBookHistoryView6;
        GuideBookHistoryView guideBookHistoryView7;
        GuideBookHistoryView guideBookHistoryView8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RecommendFragment$observe$1$5$5$local$1 recommendFragment$observe$1$5$5$local$1 = new RecommendFragment$observe$1$5$5$local$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, recommendFragment$observe$1$5$5$local$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (AbstractC3165ILl.IL1Iii(list)) {
            FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding = RecommendFragment.access$getBinding(this.this$0);
            if (fragmentRecommendNovelBindingAccess$getBinding != null && (guideBookHistoryView8 = fragmentRecommendNovelBindingAccess$getBinding.f11526) != null) {
                guideBookHistoryView8.setVisibility(4);
            }
            return Unit.INSTANCE;
        }
        final NovelBean novelBean = (NovelBean) list.get(0);
        if (novelBean == null) {
            FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding2 = RecommendFragment.access$getBinding(this.this$0);
            if (fragmentRecommendNovelBindingAccess$getBinding2 != null && (guideBookHistoryView7 = fragmentRecommendNovelBindingAccess$getBinding2.f11526) != null) {
                guideBookHistoryView7.setVisibility(4);
            }
            return Unit.INSTANCE;
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding3 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding3 != null && (guideBookHistoryView6 = fragmentRecommendNovelBindingAccess$getBinding3.f11526) != null) {
            guideBookHistoryView6.setVisibility(0);
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding4 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding4 != null && (guideBookHistoryView5 = fragmentRecommendNovelBindingAccess$getBinding4.f11526) != null) {
            guideBookHistoryView5.setTitle(novelBean.name);
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding5 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding5 != null && (guideBookHistoryView4 = fragmentRecommendNovelBindingAccess$getBinding5.f11526) != null) {
            int histtoryChapterNum = novelBean.getHisttoryChapterNum();
            StringBuilder sb = new StringBuilder();
            sb.append(histtoryChapterNum);
            guideBookHistoryView4.setchapterNo(sb.toString());
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding6 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding6 != null && (guideBookHistoryView3 = fragmentRecommendNovelBindingAccess$getBinding6.f11526) != null) {
            guideBookHistoryView3.setBookPhoto(novelBean.getPhoto());
        }
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding7 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding7 != null && (guideBookHistoryView2 = fragmentRecommendNovelBindingAccess$getBinding7.f11526) != null) {
            final RecommendFragment recommendFragment = this.this$0;
            guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.il丨l丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecommendFragment$observe$1$5$5.invokeSuspend$lambda$0(recommendFragment, novelBean, view);
                }
            });
        }
        RecommendFragment recommendFragment2 = this.this$0;
        Function1 function1 = new Function1() { // from class: com.novelah.page.bookCity.recommend.丨丨丨丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RecommendFragment$observe$1$5$5.invokeSuspend$lambda$1(((Integer) obj2).intValue());
            }
        };
        final RecommendFragment recommendFragment3 = this.this$0;
        RecommendFragment.countDownCoroutines$default(recommendFragment2, 15, function1, new Function0() { // from class: com.novelah.page.bookCity.recommend.L11丨
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecommendFragment$observe$1$5$5.invokeSuspend$lambda$2(recommendFragment3);
            }
        }, null, 8, null);
        FragmentRecommendNovelBinding fragmentRecommendNovelBindingAccess$getBinding8 = RecommendFragment.access$getBinding(this.this$0);
        if (fragmentRecommendNovelBindingAccess$getBinding8 != null && (guideBookHistoryView = fragmentRecommendNovelBindingAccess$getBinding8.f11526) != null) {
            final RecommendFragment recommendFragment4 = this.this$0;
            guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.recommend.LlIl丨
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecommendFragment$observe$1$5$5.invokeSuspend$lambda$3(recommendFragment4, view);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
