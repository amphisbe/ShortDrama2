package com.novelah.page.wordCollectTask;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/wordCollectTask/WordCollectTaskRepository;", "", "<init>", "()V", "queryHeChengTaskDetail", "Lcom/novelah/net/response/QueryHeChengTaskDetailResp;", "req", "Lcom/novelah/net/request/QueryHeChengTaskDetailReq;", "(Lcom/novelah/net/request/QueryHeChengTaskDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countAllTaskCard", "Lcom/novelah/net/response/CountAllTaskCardResp;", "Lcom/novelah/net/request/CountAllTaskCardReq;", "(Lcom/novelah/net/request/CountAllTaskCardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardList", "Lcom/novelah/net/response/QueryTaskCardListResp;", "Lcom/novelah/net/request/QueryTaskCardListReq;", "(Lcom/novelah/net/request/QueryTaskCardListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordCollectTaskRepository {

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskRepository$countAllTaskCard$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskRepository", f = "WordCollectTaskRepository.kt", i = {}, l = {23}, m = "countAllTaskCard", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordCollectTaskRepository.this.countAllTaskCard(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryHeChengTaskDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskRepository", f = "WordCollectTaskRepository.kt", i = {}, l = {18}, m = "queryHeChengTaskDetail", n = {}, s = {})
    public static final class C31501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C31501(Continuation<? super C31501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordCollectTaskRepository.this.queryHeChengTaskDetail(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryTaskCardList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskRepository", f = "WordCollectTaskRepository.kt", i = {}, l = {28}, m = "queryTaskCardList", n = {}, s = {})
    public static final class C31511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C31511(Continuation<? super C31511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WordCollectTaskRepository.this.queryTaskCardList(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object countAllTaskCard(@org.jetbrains.annotations.NotNull com.novelah.net.request.CountAllTaskCardReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.CountAllTaskCardResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.wordCollectTask.WordCollectTaskRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$countAllTaskCard$1 r0 = (com.novelah.page.wordCollectTask.WordCollectTaskRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$countAllTaskCard$1 r0 = new com.novelah.page.wordCollectTask.WordCollectTaskRepository$countAllTaskCard$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.countAllTaskCard(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.WordCollectTaskRepository.countAllTaskCard(com.novelah.net.request.CountAllTaskCardReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryHeChengTaskDetail(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryHeChengTaskDetailReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryHeChengTaskDetailResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.wordCollectTask.WordCollectTaskRepository.C31501
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryHeChengTaskDetail$1 r0 = (com.novelah.page.wordCollectTask.WordCollectTaskRepository.C31501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryHeChengTaskDetail$1 r0 = new com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryHeChengTaskDetail$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.queryHeChengTaskDetail(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.WordCollectTaskRepository.queryHeChengTaskDetail(com.novelah.net.request.QueryHeChengTaskDetailReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryTaskCardList(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryTaskCardListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryTaskCardListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.wordCollectTask.WordCollectTaskRepository.C31511
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryTaskCardList$1 r0 = (com.novelah.page.wordCollectTask.WordCollectTaskRepository.C31511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryTaskCardList$1 r0 = new com.novelah.page.wordCollectTask.WordCollectTaskRepository$queryTaskCardList$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.queryTaskCardList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.WordCollectTaskRepository.queryTaskCardList(com.novelah.net.request.QueryTaskCardListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
