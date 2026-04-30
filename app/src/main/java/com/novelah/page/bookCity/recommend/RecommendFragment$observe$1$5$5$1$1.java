package com.novelah.page.bookCity.recommend;

import android.content.Context;
import android.view.View;
import com.novelah.net.response.NovelBean;
import com.novelah.page.read.ReadActivity;
import com.novelah.util.AbstractC3169il;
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
@DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendFragment$observe$1$5$5$1$1", f = "RecommendFragment.kt", i = {}, l = {1001}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendFragment$observe$1$5$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NovelBean $novelBean;
    final /* synthetic */ View $v;
    int label;
    final /* synthetic */ RecommendFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFragment$observe$1$5$5$1$1(View view, RecommendFragment recommendFragment, NovelBean novelBean, Continuation<? super RecommendFragment$observe$1$5$5$1$1> continuation) {
        super(2, continuation);
        this.$v = view;
        this.this$0 = recommendFragment;
        this.$novelBean = novelBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFragment$observe$1$5$5$1$1(this.$v, this.this$0, this.$novelBean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendFragment$observe$1$5$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Context context;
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
            if (AbstractC3169il.I1I(this.$v.getId())) {
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RecommendFragment$observe$1$5$5$1$1$shouldContinue$1 recommendFragment$observe$1$5$5$1$1$shouldContinue$1 = new RecommendFragment$observe$1$5$5$1$1$shouldContinue$1(this.$novelBean, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, recommendFragment$observe$1$5$5$1$1$shouldContinue$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue() && (context = this.this$0.getContext()) != null) {
            ReadActivity.INSTANCE.open(context, this.$novelBean);
        }
        return Unit.INSTANCE;
    }
}
