package com.novelah.page.novelDetail;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/novelah/page/novelDetail/NovelDetailRepository;", "", "<init>", "()V", "addCollect", "", "req", "Lcom/novelah/net/request/AddCollectReq;", "(Lcom/novelah/net/request/AddCollectReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeCollect", "Lcom/novelah/net/request/RemoveCollectReq;", "(Lcom/novelah/net/request/RemoveCollectReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guessULike", "Lcom/novelah/net/response/GuessLikeResp;", "Lcom/novelah/net/request/GuessULikeReq;", "(Lcom/novelah/net/request/GuessULikeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelRelatedPlaylets", "Lcom/novelah/net/response/GetNovelRelatedPlayletsResp;", "Lcom/novelah/net/request/GetNovelRelatedPlayletsReq;", "(Lcom/novelah/net/request/GetNovelRelatedPlayletsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "novelDetailCommentsList", "Lcom/novelah/net/response/NovelDetailCommentsResp;", "Lcom/novelah/net/request/QueryNovelDetailCommentsReq;", "(Lcom/novelah/net/request/QueryNovelDetailCommentsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRewardConfiguration", "Lcom/novelah/net/response/PointsConfiguration;", "Lcom/novelah/net/request/RewardConfigurationReq;", "(Lcom/novelah/net/request/RewardConfigurationReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doReading", "Lcom/novelah/net/response/ChapterBean;", "Lcom/novelah/net/request/DoReadingReq;", "(Lcom/novelah/net/request/DoReadingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelDetailRepository {

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$addCollect$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {17}, m = "addCollect", n = {}, s = {})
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
            return NovelDetailRepository.this.addCollect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {47}, m = "doReading", n = {}, s = {})
    public static final class C28881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28881(Continuation<? super C28881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.doReading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$getNovelRelatedPlaylets$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {32}, m = "getNovelRelatedPlaylets", n = {}, s = {})
    public static final class C28891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28891(Continuation<? super C28891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.getNovelRelatedPlaylets(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$getRewardConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {42}, m = "getRewardConfiguration", n = {}, s = {})
    public static final class C28901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28901(Continuation<? super C28901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.getRewardConfiguration(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$guessULike$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {27}, m = "guessULike", n = {}, s = {})
    public static final class C28911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28911(Continuation<? super C28911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.guessULike(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$novelDetailCommentsList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {37}, m = "novelDetailCommentsList", n = {}, s = {})
    public static final class C28921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28921(Continuation<? super C28921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.novelDetailCommentsList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelDetailRepository$removeCollect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailRepository", f = "NovelDetailRepository.kt", i = {}, l = {22}, m = "removeCollect", n = {}, s = {})
    public static final class C28931 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28931(Continuation<? super C28931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NovelDetailRepository.this.removeCollect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addCollect(@org.jetbrains.annotations.NotNull com.novelah.net.request.AddCollectReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$addCollect$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$addCollect$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$addCollect$1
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
            java.lang.Object r6 = r6.addCollect(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.addCollect(com.novelah.net.request.AddCollectReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doReading(@org.jetbrains.annotations.NotNull com.novelah.net.request.DoReadingReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.ChapterBean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28881
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$doReading$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$doReading$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$doReading$1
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
            java.lang.Object r6 = r6.doReading(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.novelah.net.response.ResponseForChapterBean r6 = (com.novelah.net.response.ResponseForChapterBean) r6
            com.novelah.net.response.ChapterBean r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.doReading(com.novelah.net.request.DoReadingReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNovelRelatedPlaylets(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetNovelRelatedPlayletsReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetNovelRelatedPlayletsResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28891
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$getNovelRelatedPlaylets$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$getNovelRelatedPlaylets$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$getNovelRelatedPlaylets$1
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
            java.lang.Object r6 = r6.getNovelRelatedPlaylets(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.getNovelRelatedPlaylets(com.novelah.net.request.GetNovelRelatedPlayletsReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getRewardConfiguration(@org.jetbrains.annotations.NotNull com.novelah.net.request.RewardConfigurationReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.PointsConfiguration> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28901
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$getRewardConfiguration$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$getRewardConfiguration$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$getRewardConfiguration$1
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
            java.lang.Object r6 = r6.getRewardConfiguration(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.getRewardConfiguration(com.novelah.net.request.RewardConfigurationReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object guessULike(@org.jetbrains.annotations.NotNull com.novelah.net.request.GuessULikeReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GuessLikeResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28911
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$guessULike$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$guessULike$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$guessULike$1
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
            java.lang.Object r6 = r6.guessULike(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.guessULike(com.novelah.net.request.GuessULikeReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object novelDetailCommentsList(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryNovelDetailCommentsReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.NovelDetailCommentsResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28921
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$novelDetailCommentsList$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$novelDetailCommentsList$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$novelDetailCommentsList$1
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
            java.lang.Object r6 = r6.novelDetailCommentsList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.novelDetailCommentsList(com.novelah.net.request.QueryNovelDetailCommentsReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeCollect(@org.jetbrains.annotations.NotNull com.novelah.net.request.RemoveCollectReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.novelDetail.NovelDetailRepository.C28931
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.novelDetail.NovelDetailRepository$removeCollect$1 r0 = (com.novelah.page.novelDetail.NovelDetailRepository.C28931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.novelDetail.NovelDetailRepository$removeCollect$1 r0 = new com.novelah.page.novelDetail.NovelDetailRepository$removeCollect$1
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
            java.lang.Object r6 = r6.removeCollect(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.novelDetail.NovelDetailRepository.removeCollect(com.novelah.net.request.RemoveCollectReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
