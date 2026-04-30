package com.novelah.page.follow;

import com.novelah.net.response.NovelBean;
import iLl.IL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$initData$1$1$1$1", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BookRackViewModel$initData$1$1$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ NovelBean $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookRackViewModel$initData$1$1$1$1(NovelBean novelBean, Continuation<? super BookRackViewModel$initData$1$1$1$1> continuation) {
        super(1, continuation);
        this.$it = novelBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BookRackViewModel$initData$1$1$1$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BookRackViewModel$initData$1$1$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NovelBean novelBeanI1I = IL.m10291IL().I1I(this.$it.getNovelId());
            if (novelBeanI1I != null && novelBeanI1I.downloaded == 1) {
                this.$it.downloaded = 1;
            } else {
                this.$it.downloaded = 0;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
