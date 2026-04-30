package com.novelah.page.follow;

import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import iLl.IiL;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/novelah/net/response/ChapterBean;", "kotlin.jvm.PlatformType", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$getNovelInfo$2$chapterBeanList$1", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BookRackViewModel$getNovelInfo$2$chapterBeanList$1 extends SuspendLambda implements Function1<Continuation<? super List<ChapterBean>>, Object> {
    final /* synthetic */ NovelBean $local;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookRackViewModel$getNovelInfo$2$chapterBeanList$1(NovelBean novelBean, Continuation<? super BookRackViewModel$getNovelInfo$2$chapterBeanList$1> continuation) {
        super(1, continuation);
        this.$local = novelBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BookRackViewModel$getNovelInfo$2$chapterBeanList$1(this.$local, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<ChapterBean>> continuation) {
        return ((BookRackViewModel$getNovelInfo$2$chapterBeanList$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return IiL.m10293IiL().m10296iILLL1(this.$local.getNovelId());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
