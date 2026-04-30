package com.novelah.page.offerTask;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/page/offerTask/OfferTaskRepository;", "", "<init>", "()V", "getHomePageTaskInfo", "Lcom/novelah/net/response/GetHomePageTaskInfoResp;", "req", "Lcom/novelah/net/request/GetHomePageTaskInfoReq;", "(Lcom/novelah/net/request/GetHomePageTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOwnWallTaskInfo", "", "Lcom/novelah/net/response/GetOwnWallTaskInfoResp;", "Lcom/novelah/net/request/GetOwnWallTaskInfoReq;", "(Lcom/novelah/net/request/GetOwnWallTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferTaskRepository {

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskRepository$getHomePageTaskInfo$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskRepository", f = "OfferTaskRepository.kt", i = {}, l = {20}, m = "getHomePageTaskInfo", n = {}, s = {})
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
            return OfferTaskRepository.this.getHomePageTaskInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskRepository$getOwnWallTaskInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskRepository", f = "OfferTaskRepository.kt", i = {}, l = {25}, m = "getOwnWallTaskInfo", n = {}, s = {})
    public static final class C29121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29121(Continuation<? super C29121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OfferTaskRepository.this.getOwnWallTaskInfo(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getHomePageTaskInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetHomePageTaskInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetHomePageTaskInfoResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.offerTask.OfferTaskRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.offerTask.OfferTaskRepository$getHomePageTaskInfo$1 r0 = (com.novelah.page.offerTask.OfferTaskRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.offerTask.OfferTaskRepository$getHomePageTaskInfo$1 r0 = new com.novelah.page.offerTask.OfferTaskRepository$getHomePageTaskInfo$1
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
            java.lang.Object r6 = r6.getHomePageTaskInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.offerTask.OfferTaskRepository.getHomePageTaskInfo(com.novelah.net.request.GetHomePageTaskInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getOwnWallTaskInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetOwnWallTaskInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetOwnWallTaskInfoResp>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.offerTask.OfferTaskRepository.C29121
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.offerTask.OfferTaskRepository$getOwnWallTaskInfo$1 r0 = (com.novelah.page.offerTask.OfferTaskRepository.C29121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.offerTask.OfferTaskRepository$getOwnWallTaskInfo$1 r0 = new com.novelah.page.offerTask.OfferTaskRepository$getOwnWallTaskInfo$1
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
            java.lang.Object r6 = r6.getOwnWallTaskInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.offerTask.OfferTaskRepository.getOwnWallTaskInfo(com.novelah.net.request.GetOwnWallTaskInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
