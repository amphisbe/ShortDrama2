package com.novelah.page.bookCity.recommend;

import com.novelah.net.response.NovelBean;
import com.novelah.util.AbstractC3165ILl;
import iLl.IiL;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$observe$1$5$5$1$1$shouldContinue$1", f = "RecommendFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendFragment$observe$1$5$5$1$1$shouldContinue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ NovelBean $novelBean;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFragment$observe$1$5$5$1$1$shouldContinue$1(NovelBean novelBean, Continuation<? super RecommendFragment$observe$1$5$5$1$1$shouldContinue$1> continuation) {
        super(2, continuation);
        this.$novelBean = novelBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFragment$observe$1$5$5$1$1$shouldContinue$1(this.$novelBean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RecommendFragment$observe$1$5$5$1$1$shouldContinue$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List listM10296iILLL1 = IiL.m10293IiL().m10296iILLL1(this.$novelBean.getNovelId());
            Intrinsics.checkNotNullExpressionValue(listM10296iILLL1, "getChapterList(...)");
            if (AbstractC3165ILl.IL1Iii(listM10296iILLL1)) {
                return Boxing.boxBoolean(false);
            }
            com.novelah.util.IiL.ILil().I1I("chapterBeans", listM10296iILLL1);
            return Boxing.boxBoolean(true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
