package com.novelah.page.follow;

import com.novelah.App;
import com.novelah.net.response.GetUserFavoriteNovelsResp;
import com.novelah.util.FileUtils;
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
@DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$initData$1$1$2", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BookRackViewModel$initData$1$1$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ GetUserFavoriteNovelsResp $list;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookRackViewModel$initData$1$1$2(GetUserFavoriteNovelsResp getUserFavoriteNovelsResp, Continuation<? super BookRackViewModel$initData$1$1$2> continuation) {
        super(1, continuation);
        this.$list = getUserFavoriteNovelsResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BookRackViewModel$initData$1$1$2(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BookRackViewModel$initData$1$1$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FileUtils.Ilil(App.INSTANCE.getInstance(), "collect.json", new com.google.gson.I1I().I11li1(this.$list));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
