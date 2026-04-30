package com.novelah.page.bookCity;

import androidx.fragment.app.FragmentActivity;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.ReadActivity;
import com.novelah.util.IiL;
import iLl.IL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$observe$1$7$1$2$1", f = "BookCityFragment.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {})
public final class BookCityFragment$observe$1$7$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GetNovelDetailInfoResp $it;
    int label;
    final /* synthetic */ BookCityFragment this$0;

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityFragment$observe$1$7$1$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityFragment$observe$1$7$1$2$1$1", f = "BookCityFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GetNovelDetailInfoResp $it;
        int label;
        final /* synthetic */ BookCityFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GetNovelDetailInfoResp getNovelDetailInfoResp, BookCityFragment bookCityFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = getNovelDetailInfoResp;
            this.this$0 = bookCityFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IiL.ILil().I1I("chapterBeans", this.$it.getChapterList());
                NovelBean novelBeanI1I = IL.m10291IL().I1I(this.$it.getNovelInfo().getNovelId());
                if (novelBeanI1I != null) {
                    this.$it.getNovelInfo().setLastReadPosition(novelBeanI1I.getLastReadPosition());
                }
                this.$it.getNovelInfo().setHisttoryChapterNum(Integer.parseInt(this.this$0.tempNovelChapterNo));
                this.$it.getNovelInfo().setHistoryChapterId(Long.parseLong(this.this$0.tempNovelChapterId));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookCityFragment$observe$1$7$1$2$1(BookCityFragment bookCityFragment, GetNovelDetailInfoResp getNovelDetailInfoResp, Continuation<? super BookCityFragment$observe$1$7$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = bookCityFragment;
        this.$it = getNovelDetailInfoResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BookCityFragment$observe$1$7$1$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BookCityFragment$observe$1$7$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            ReadActivity.INSTANCE.open(activity, this.$it.getNovelInfo());
        }
        return Unit.INSTANCE;
    }
}
