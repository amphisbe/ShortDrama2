package com.novelah.page.bookCity;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.novelah.net.response.NovelBean;
import com.novelah.storyon.databinding.FragmentBookCityBinding;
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
@DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$observe$1$6$5", f = "BookCityFragment.kt", i = {}, l = {TTAdConstant.LANDING_PAGE_TYPE_CODE}, m = "invokeSuspend", n = {}, s = {})
public final class BookCityFragment$observe$1$6$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BookCityFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookCityFragment$observe$1$6$5(BookCityFragment bookCityFragment, Continuation<? super BookCityFragment$observe$1$6$5> continuation) {
        super(2, continuation);
        this.this$0 = bookCityFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BookCityFragment$observe$1$6$5(this.this$0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(int i) {
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BookCityFragment$observe$1$6$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(BookCityFragment bookCityFragment, NovelBean novelBean, View view) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bookCityFragment), null, null, new BookCityFragment$observe$1$6$5$1$1(view, bookCityFragment, novelBean, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(BookCityFragment bookCityFragment) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(bookCityFragment);
        if (fragmentBookCityBindingAccess$getBinding != null && (guideBookHistoryView = fragmentBookCityBindingAccess$getBinding.f11325L11) != null) {
            guideBookHistoryView.setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3(BookCityFragment bookCityFragment, View view) {
        GuideBookHistoryView guideBookHistoryView;
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(bookCityFragment);
        if (fragmentBookCityBindingAccess$getBinding != null && (guideBookHistoryView = fragmentBookCityBindingAccess$getBinding.f11325L11) != null) {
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
            BookCityFragment$observe$1$6$5$local$1 bookCityFragment$observe$1$6$5$local$1 = new BookCityFragment$observe$1$6$5$local$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, bookCityFragment$observe$1$6$5$local$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (AbstractC3165ILl.IL1Iii(list)) {
            FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding = BookCityFragment.access$getBinding(this.this$0);
            if (fragmentBookCityBindingAccess$getBinding != null && (guideBookHistoryView8 = fragmentBookCityBindingAccess$getBinding.f11325L11) != null) {
                guideBookHistoryView8.setVisibility(4);
            }
            return Unit.INSTANCE;
        }
        final NovelBean novelBean = (NovelBean) list.get(0);
        if (novelBean == null) {
            FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding2 = BookCityFragment.access$getBinding(this.this$0);
            if (fragmentBookCityBindingAccess$getBinding2 != null && (guideBookHistoryView7 = fragmentBookCityBindingAccess$getBinding2.f11325L11) != null) {
                guideBookHistoryView7.setVisibility(4);
            }
            return Unit.INSTANCE;
        }
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding3 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding3 != null && (guideBookHistoryView6 = fragmentBookCityBindingAccess$getBinding3.f11325L11) != null) {
            guideBookHistoryView6.setVisibility(0);
        }
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding4 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding4 != null && (guideBookHistoryView5 = fragmentBookCityBindingAccess$getBinding4.f11325L11) != null) {
            guideBookHistoryView5.setTitle(novelBean.name);
        }
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding5 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding5 != null && (guideBookHistoryView4 = fragmentBookCityBindingAccess$getBinding5.f11325L11) != null) {
            int histtoryChapterNum = novelBean.getHisttoryChapterNum();
            StringBuilder sb = new StringBuilder();
            sb.append(histtoryChapterNum);
            guideBookHistoryView4.setchapterNo(sb.toString());
        }
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding6 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding6 != null && (guideBookHistoryView3 = fragmentBookCityBindingAccess$getBinding6.f11325L11) != null) {
            guideBookHistoryView3.setBookPhoto(novelBean.getPhoto());
        }
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding7 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding7 != null && (guideBookHistoryView2 = fragmentBookCityBindingAccess$getBinding7.f11325L11) != null) {
            final BookCityFragment bookCityFragment = this.this$0;
            guideBookHistoryView2.setRootViewListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.L丨lLLL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment$observe$1$6$5.invokeSuspend$lambda$0(bookCityFragment, novelBean, view);
                }
            });
        }
        BookCityFragment bookCityFragment2 = this.this$0;
        Function1 function1 = new Function1() { // from class: com.novelah.page.bookCity.lI丨II
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BookCityFragment$observe$1$6$5.invokeSuspend$lambda$1(((Integer) obj2).intValue());
            }
        };
        final BookCityFragment bookCityFragment3 = this.this$0;
        BookCityFragment.countDownCoroutines$default(bookCityFragment2, 15, function1, new Function0() { // from class: com.novelah.page.bookCity.LL1IL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookCityFragment$observe$1$6$5.invokeSuspend$lambda$2(bookCityFragment3);
            }
        }, null, 8, null);
        FragmentBookCityBinding fragmentBookCityBindingAccess$getBinding8 = BookCityFragment.access$getBinding(this.this$0);
        if (fragmentBookCityBindingAccess$getBinding8 != null && (guideBookHistoryView = fragmentBookCityBindingAccess$getBinding8.f11325L11) != null) {
            final BookCityFragment bookCityFragment4 = this.this$0;
            guideBookHistoryView.setLeftListener(new View.OnClickListener() { // from class: com.novelah.page.bookCity.L11丨丨丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BookCityFragment$observe$1$6$5.invokeSuspend$lambda$3(bookCityFragment4, view);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
