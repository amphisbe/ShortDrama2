package com.novelah.page.wordCollectTask.record;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/page/wordCollectTask/record/CardRecordRepository;", "", "<init>", "()V", "queryTaskCardRecordReceive", "Lcom/novelah/net/response/QueryTaskCardRecordReceivedResp;", "req", "Lcom/novelah/net/request/QueryTaskCardRecordReceivedReq;", "(Lcom/novelah/net/request/QueryTaskCardRecordReceivedReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardRecordGive", "Lcom/novelah/net/request/QueryTaskCardRecordGiveReq;", "(Lcom/novelah/net/request/QueryTaskCardRecordGiveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardRecordRepository {

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordGive$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordRepository", f = "CardRecordRepository.kt", i = {}, l = {22}, m = "queryTaskCardRecordGive", n = {}, s = {})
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
            return CardRecordRepository.this.queryTaskCardRecordGive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordReceive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordRepository", f = "CardRecordRepository.kt", i = {}, l = {17}, m = "queryTaskCardRecordReceive", n = {}, s = {})
    public static final class C31561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C31561(Continuation<? super C31561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CardRecordRepository.this.queryTaskCardRecordReceive(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryTaskCardRecordGive(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryTaskCardRecordGiveReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryTaskCardRecordReceivedResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.wordCollectTask.record.CardRecordRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordGive$1 r0 = (com.novelah.page.wordCollectTask.record.CardRecordRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordGive$1 r0 = new com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordGive$1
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
            java.lang.Object r6 = r6.queryTaskCardRecordGive(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.record.CardRecordRepository.queryTaskCardRecordGive(com.novelah.net.request.QueryTaskCardRecordGiveReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryTaskCardRecordReceive(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryTaskCardRecordReceivedReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryTaskCardRecordReceivedResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.wordCollectTask.record.CardRecordRepository.C31561
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordReceive$1 r0 = (com.novelah.page.wordCollectTask.record.CardRecordRepository.C31561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordReceive$1 r0 = new com.novelah.page.wordCollectTask.record.CardRecordRepository$queryTaskCardRecordReceive$1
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
            java.lang.Object r6 = r6.queryTaskCardRecordReceive(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.wordCollectTask.record.CardRecordRepository.queryTaskCardRecordReceive(com.novelah.net.request.QueryTaskCardRecordReceivedReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
