package com.novelah.page.download;

import com.novelah.net.response.ChapterListResp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1", f = "DownloadViewModel.kt", i = {0}, l = {76, 78}, m = "invokeSuspend", n = {"temp"}, s = {"L$0"})
public final class DownloadViewModel$downloadFile$1$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ ChapterListResp.ChapterChild $it;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadViewModel$downloadFile$1$2$1(DownloadViewModel downloadViewModel, ChapterListResp.ChapterChild chapterChild, Continuation<? super DownloadViewModel$downloadFile$1$2$1> continuation) {
        super(1, continuation);
        this.this$0 = downloadViewModel;
        this.$it = chapterChild;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DownloadViewModel$downloadFile$1$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((DownloadViewModel$downloadFile$1$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            com.novelah.page.download.DownloadViewModel r8 = r7.this$0
            com.novelah.page.download.DownloadRepository r8 = com.novelah.page.download.DownloadViewModel.access$getDownloadRepository(r8)
            com.novelah.net.request.ChapterDownloadReq r4 = new com.novelah.net.request.ChapterDownloadReq
            com.novelah.net.response.ChapterListResp$ChapterChild r5 = r7.$it
            long r5 = r5.chapterId
            r4.<init>(r5)
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r8.downloadChapter(r4, r7)
            if (r8 != r0) goto L4a
            goto L6d
        L4a:
            r3 = r1
        L4b:
            r1.element = r8
            T r8 = r3.element
            com.novelah.net.response.ChapterBean r8 = (com.novelah.net.response.ChapterBean) r8
            r1 = 0
            if (r8 == 0) goto L71
            com.novelah.net.response.ChapterListResp$ChapterChild r8 = r7.$it
            com.novelah.page.download.DownloadViewModel r4 = r7.this$0
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1$1$1 r6 = new com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1$1$1
            r6.<init>(r3, r8, r4, r1)
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r8 != r0) goto L6e
        L6d:
            return r0
        L6e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
