package com.novelah.page.author;

import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.author.AuthorVM$doReading$1$1$1", f = "AuthorVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AuthorVM$doReading$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChapterBean $it;
    int label;
    final /* synthetic */ AuthorVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorVM$doReading$1$1$1(AuthorVM authorVM, ChapterBean chapterBean, Continuation<? super AuthorVM$doReading$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = authorVM;
        this.$it = chapterBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorVM$doReading$1$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthorVM$doReading$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GetNovelDetailInfoResp value = this.this$0.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value);
            IiL.ILil().I1I("chapterBeans", value.getChapterList());
            NovelBean novelBeanI1I = IL.m10291IL().I1I(this.$it.getNovelId());
            if (novelBeanI1I != null) {
                GetNovelDetailInfoResp value2 = this.this$0.getVmNovelDetailInfoResp().getValue();
                Intrinsics.checkNotNull(value2);
                value2.getNovelInfo().setLastReadPosition(novelBeanI1I.getLastReadPosition());
            }
            GetNovelDetailInfoResp value3 = this.this$0.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value3);
            value3.getNovelInfo().setHisttoryChapterNum(this.$it.getChapterNo());
            GetNovelDetailInfoResp value4 = this.this$0.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value4);
            value4.getNovelInfo().setHistoryChapterId(this.$it.getNovelChapterId());
            IL ilM10291IL = IL.m10291IL();
            GetNovelDetailInfoResp value5 = this.this$0.getVmNovelDetailInfoResp().getValue();
            Intrinsics.checkNotNull(value5);
            ilM10291IL.Ilil(value5.getNovelInfo());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
