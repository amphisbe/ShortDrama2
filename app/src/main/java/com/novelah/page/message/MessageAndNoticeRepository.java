package com.novelah.page.message;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/novelah/page/message/MessageAndNoticeRepository;", "", "<init>", "()V", "getNoticeList", "", "Lcom/novelah/net/response/NoticePageListResponse;", "req", "Lcom/novelah/net/request/NoticePageListReq;", "(Lcom/novelah/net/request/NoticePageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateNoticeRead", "", "Lcom/novelah/net/request/UpdateNoticeIsReadReq;", "(Lcom/novelah/net/request/UpdateNoticeIsReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessageList", "Lcom/novelah/net/response/MessageListResponse;", "Lcom/novelah/net/request/MessageListReq;", "(Lcom/novelah/net/request/MessageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessageRead", "Lcom/novelah/net/request/UpdateMessageReadReq;", "(Lcom/novelah/net/request/UpdateMessageReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emptyMessage", "Lcom/novelah/net/request/EmptyMessageReq;", "(Lcom/novelah/net/request/EmptyMessageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageAndNoticeRepository {

    /* JADX INFO: renamed from: com.novelah.page.message.MessageAndNoticeRepository$emptyMessage$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageAndNoticeRepository", f = "MessageAndNoticeRepository.kt", i = {}, l = {30}, m = "emptyMessage", n = {}, s = {})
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
            return MessageAndNoticeRepository.this.emptyMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageAndNoticeRepository$getMessageList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageAndNoticeRepository", f = "MessageAndNoticeRepository.kt", i = {}, l = {22}, m = "getMessageList", n = {}, s = {})
    public static final class C28631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28631(Continuation<? super C28631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageAndNoticeRepository.this.getMessageList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageAndNoticeRepository$getNoticeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageAndNoticeRepository", f = "MessageAndNoticeRepository.kt", i = {}, l = {14}, m = "getNoticeList", n = {}, s = {})
    public static final class C28641 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28641(Continuation<? super C28641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageAndNoticeRepository.this.getNoticeList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageAndNoticeRepository$updateMessageRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageAndNoticeRepository", f = "MessageAndNoticeRepository.kt", i = {}, l = {26}, m = "updateMessageRead", n = {}, s = {})
    public static final class C28651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28651(Continuation<? super C28651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageAndNoticeRepository.this.updateMessageRead(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageAndNoticeRepository$updateNoticeRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageAndNoticeRepository", f = "MessageAndNoticeRepository.kt", i = {}, l = {18}, m = "updateNoticeRead", n = {}, s = {})
    public static final class C28661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28661(Continuation<? super C28661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageAndNoticeRepository.this.updateNoticeRead(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emptyMessage(@org.jetbrains.annotations.NotNull com.novelah.net.request.EmptyMessageReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.message.MessageAndNoticeRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.message.MessageAndNoticeRepository$emptyMessage$1 r0 = (com.novelah.page.message.MessageAndNoticeRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.message.MessageAndNoticeRepository$emptyMessage$1 r0 = new com.novelah.page.message.MessageAndNoticeRepository$emptyMessage$1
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
            java.lang.Object r6 = r6.emptyMessage(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageAndNoticeRepository.emptyMessage(com.novelah.net.request.EmptyMessageReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getMessageList(@org.jetbrains.annotations.NotNull com.novelah.net.request.MessageListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.MessageListResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.message.MessageAndNoticeRepository.C28631
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.message.MessageAndNoticeRepository$getMessageList$1 r0 = (com.novelah.page.message.MessageAndNoticeRepository.C28631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.message.MessageAndNoticeRepository$getMessageList$1 r0 = new com.novelah.page.message.MessageAndNoticeRepository$getMessageList$1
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
            java.lang.Object r6 = r6.getMessageList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageAndNoticeRepository.getMessageList(com.novelah.net.request.MessageListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNoticeList(@org.jetbrains.annotations.NotNull com.novelah.net.request.NoticePageListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.NoticePageListResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.message.MessageAndNoticeRepository.C28641
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.message.MessageAndNoticeRepository$getNoticeList$1 r0 = (com.novelah.page.message.MessageAndNoticeRepository.C28641) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.message.MessageAndNoticeRepository$getNoticeList$1 r0 = new com.novelah.page.message.MessageAndNoticeRepository$getNoticeList$1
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
            java.lang.Object r6 = r6.getNoticeList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageAndNoticeRepository.getNoticeList(com.novelah.net.request.NoticePageListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateMessageRead(@org.jetbrains.annotations.NotNull com.novelah.net.request.UpdateMessageReadReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.message.MessageAndNoticeRepository.C28651
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.message.MessageAndNoticeRepository$updateMessageRead$1 r0 = (com.novelah.page.message.MessageAndNoticeRepository.C28651) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.message.MessageAndNoticeRepository$updateMessageRead$1 r0 = new com.novelah.page.message.MessageAndNoticeRepository$updateMessageRead$1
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
            java.lang.Object r6 = r6.updateMessageRead(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageAndNoticeRepository.updateMessageRead(com.novelah.net.request.UpdateMessageReadReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateNoticeRead(@org.jetbrains.annotations.NotNull com.novelah.net.request.UpdateNoticeIsReadReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.message.MessageAndNoticeRepository.C28661
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.message.MessageAndNoticeRepository$updateNoticeRead$1 r0 = (com.novelah.page.message.MessageAndNoticeRepository.C28661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.message.MessageAndNoticeRepository$updateNoticeRead$1 r0 = new com.novelah.page.message.MessageAndNoticeRepository$updateNoticeRead$1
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
            java.lang.Object r6 = r6.updateNoticeRead(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.message.MessageAndNoticeRepository.updateNoticeRead(com.novelah.net.request.UpdateNoticeIsReadReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
