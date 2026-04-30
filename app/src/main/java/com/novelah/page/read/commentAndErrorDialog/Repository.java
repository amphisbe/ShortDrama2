package com.novelah.page.read.commentAndErrorDialog;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&¨\u0006'"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "", "<init>", "()V", "getParagraphComment", "Lcom/novelah/net/response/GetNovelParagraphCommentListResp;", "req", "Lcom/novelah/net/request/GetNovelParagraphCommentListReq;", "(Lcom/novelah/net/request/GetNovelParagraphCommentListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zanParagraphComment", "Lcom/novelah/net/request/ParagraphCommentZanStateReq;", "(Lcom/novelah/net/request/ParagraphCommentZanStateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteParagraphComment", "Lcom/novelah/net/request/DeleteParagraphCommentReq;", "(Lcom/novelah/net/request/DeleteParagraphCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendParagraphComment", "Lcom/novelah/net/request/SendParagraphCommentReq;", "(Lcom/novelah/net/request/SendParagraphCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserCorrectionRewardConfig", "Lcom/novelah/net/response/GetUserCorrectionRewardConfigResp;", "Lcom/novelah/net/request/GetUserCorrectionRewardConfigReq;", "(Lcom/novelah/net/request/GetUserCorrectionRewardConfigReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserParagraphCorrectionList", "Lcom/novelah/net/response/GetUserParagraphCorrectionListResp;", "Lcom/novelah/net/request/GetUserParagraphCorrectionListReq;", "(Lcom/novelah/net/request/GetUserParagraphCorrectionListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryDetectionErrorCorrection", "Lcom/novelah/net/request/QueryDetectionErrorCorrectionReq;", "(Lcom/novelah/net/request/QueryDetectionErrorCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserParagraphCorrection", "Lcom/novelah/net/request/SaveUserParagraphCorrectionReq;", "(Lcom/novelah/net/request/SaveUserParagraphCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserVoteOriginal", "Lcom/novelah/net/response/VoteResponse;", "Lcom/novelah/net/request/SaveUserVoteOriginalReq;", "(Lcom/novelah/net/request/SaveUserVoteOriginalReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserVoteCorrection", "Lcom/novelah/net/request/SaveUserVoteCorrectionReq;", "(Lcom/novelah/net/request/SaveUserVoteCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Repository {

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$deleteParagraphComment$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {26}, m = "deleteParagraphComment", n = {}, s = {})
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
            return Repository.this.deleteParagraphComment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$getParagraphComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {16}, m = "getParagraphComment", n = {}, s = {})
    public static final class C29431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29431(Continuation<? super C29431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.getParagraphComment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$getUserCorrectionRewardConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {36}, m = "getUserCorrectionRewardConfig", n = {}, s = {})
    public static final class C29441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29441(Continuation<? super C29441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.getUserCorrectionRewardConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$getUserParagraphCorrectionList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {41}, m = "getUserParagraphCorrectionList", n = {}, s = {})
    public static final class C29451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29451(Continuation<? super C29451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.getUserParagraphCorrectionList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$queryDetectionErrorCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {46}, m = "queryDetectionErrorCorrection", n = {}, s = {})
    public static final class C29461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29461(Continuation<? super C29461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.queryDetectionErrorCorrection(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$saveUserParagraphCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {52}, m = "saveUserParagraphCorrection", n = {}, s = {})
    public static final class C29471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29471(Continuation<? super C29471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.saveUserParagraphCorrection(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {62}, m = "saveUserVoteCorrection", n = {}, s = {})
    public static final class C29481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29481(Continuation<? super C29481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.saveUserVoteCorrection(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteOriginal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {57}, m = "saveUserVoteOriginal", n = {}, s = {})
    public static final class C29491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29491(Continuation<? super C29491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.saveUserVoteOriginal(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$sendParagraphComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {31}, m = "sendParagraphComment", n = {}, s = {})
    public static final class C29501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29501(Continuation<? super C29501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.sendParagraphComment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.Repository$zanParagraphComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.Repository", f = "Repository.kt", i = {}, l = {21}, m = "zanParagraphComment", n = {}, s = {})
    public static final class C29511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29511(Continuation<? super C29511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Repository.this.zanParagraphComment(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object deleteParagraphComment(@org.jetbrains.annotations.NotNull com.novelah.net.request.DeleteParagraphCommentReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$deleteParagraphComment$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$deleteParagraphComment$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$deleteParagraphComment$1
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
            java.lang.Object r6 = r6.deleteParagraphComment(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.deleteParagraphComment(com.novelah.net.request.DeleteParagraphCommentReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getParagraphComment(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetNovelParagraphCommentListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetNovelParagraphCommentListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29431
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$getParagraphComment$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29431) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$getParagraphComment$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$getParagraphComment$1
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
            java.lang.Object r6 = r6.getParagraphComment(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.getParagraphComment(com.novelah.net.request.GetNovelParagraphCommentListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserCorrectionRewardConfig(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetUserCorrectionRewardConfigReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetUserCorrectionRewardConfigResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29441
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$getUserCorrectionRewardConfig$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$getUserCorrectionRewardConfig$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$getUserCorrectionRewardConfig$1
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
            java.lang.Object r6 = r6.getUserCorrectionRewardConfig(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.getUserCorrectionRewardConfig(com.novelah.net.request.GetUserCorrectionRewardConfigReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserParagraphCorrectionList(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetUserParagraphCorrectionListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetUserParagraphCorrectionListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29451
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$getUserParagraphCorrectionList$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$getUserParagraphCorrectionList$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$getUserParagraphCorrectionList$1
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
            java.lang.Object r6 = r6.getUserParagraphCorrectionList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.getUserParagraphCorrectionList(com.novelah.net.request.GetUserParagraphCorrectionListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryDetectionErrorCorrection(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryDetectionErrorCorrectionReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29461
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$queryDetectionErrorCorrection$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$queryDetectionErrorCorrection$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$queryDetectionErrorCorrection$1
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
            java.lang.Object r6 = r6.queryDetectionErrorCorrection(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.queryDetectionErrorCorrection(com.novelah.net.request.QueryDetectionErrorCorrectionReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveUserParagraphCorrection(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveUserParagraphCorrectionReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29471
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserParagraphCorrection$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserParagraphCorrection$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$saveUserParagraphCorrection$1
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
            java.lang.Object r6 = r6.saveUserParagraphCorrection(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.saveUserParagraphCorrection(com.novelah.net.request.SaveUserParagraphCorrectionReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveUserVoteCorrection(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveUserVoteCorrectionReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.VoteResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29481
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteCorrection$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteCorrection$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteCorrection$1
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
            java.lang.Object r6 = r6.saveUserVoteCorrection(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.saveUserVoteCorrection(com.novelah.net.request.SaveUserVoteCorrectionReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveUserVoteOriginal(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveUserVoteOriginalReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.VoteResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29491
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteOriginal$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29491) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteOriginal$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$saveUserVoteOriginal$1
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
            java.lang.Object r6 = r6.saveUserVoteOriginal(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.saveUserVoteOriginal(com.novelah.net.request.SaveUserVoteOriginalReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sendParagraphComment(@org.jetbrains.annotations.NotNull com.novelah.net.request.SendParagraphCommentReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29501
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$sendParagraphComment$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$sendParagraphComment$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$sendParagraphComment$1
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
            java.lang.Object r6 = r6.sendParagraphComment(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.sendParagraphComment(com.novelah.net.request.SendParagraphCommentReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zanParagraphComment(@org.jetbrains.annotations.NotNull com.novelah.net.request.ParagraphCommentZanStateReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.read.commentAndErrorDialog.Repository.C29511
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.read.commentAndErrorDialog.Repository$zanParagraphComment$1 r0 = (com.novelah.page.read.commentAndErrorDialog.Repository.C29511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.read.commentAndErrorDialog.Repository$zanParagraphComment$1 r0 = new com.novelah.page.read.commentAndErrorDialog.Repository$zanParagraphComment$1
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
            java.lang.Object r6 = r6.zanParagraphComment(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.Repository.zanParagraphComment(com.novelah.net.request.ParagraphCommentZanStateReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
