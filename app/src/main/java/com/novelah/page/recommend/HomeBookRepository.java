package com.novelah.page.recommend;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+¨\u0006,"}, d2 = {"Lcom/novelah/page/recommend/HomeBookRepository;", "", "<init>", "()V", "getHomeBookList", "", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "pageIndex", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "likeNovels", "", "novelId", "feelCode", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addToMyCollect", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeMyCollect", "queryNovelTag", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelDetailInfoReq", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "req", "Lcom/novelah/net/request/GetNovelDetailInfoReq;", "(Lcom/novelah/net/request/GetNovelDetailInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doReading", "Lcom/novelah/net/response/ChapterBean;", "Lcom/novelah/net/request/DoReadingReq;", "(Lcom/novelah/net/request/DoReadingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastRead", "Lcom/novelah/net/response/GetLastReadResp;", "Lcom/novelah/net/request/GetLastReadReq;", "(Lcom/novelah/net/request/GetLastReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayIntegrityNonce", "Lcom/novelah/net/response/GetPlayIntegrityNonceResponse;", "Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;", "(Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveInterGrityError", "Lcom/novelah/net/request/SaveInterGrityErrorRequest;", "(Lcom/novelah/net/request/SaveInterGrityErrorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "googleDecryAndVer", "Lcom/novelah/net/request/GoogleDecryAndVerRequest;", "(Lcom/novelah/net/request/GoogleDecryAndVerRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeBookRepository {

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$addToMyCollect$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {26}, m = "addToMyCollect", n = {}, s = {})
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
            return HomeBookRepository.this.addToMyCollect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {48}, m = "doReading", n = {}, s = {})
    public static final class C29721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29721(Continuation<? super C29721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.doReading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$getHomeBookList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {14}, m = "getHomeBookList", n = {}, s = {})
    public static final class C29731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29731(Continuation<? super C29731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.getHomeBookList(0, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {53}, m = "getLastRead", n = {}, s = {})
    public static final class C29741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29741(Continuation<? super C29741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.getLastRead(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$getNovelDetailInfoReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {43}, m = "getNovelDetailInfoReq", n = {}, s = {})
    public static final class C29751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29751(Continuation<? super C29751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.getNovelDetailInfoReq(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$getPlayIntegrityNonce$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {58}, m = "getPlayIntegrityNonce", n = {}, s = {})
    public static final class C29761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29761(Continuation<? super C29761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.getPlayIntegrityNonce(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$googleDecryAndVer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {68}, m = "googleDecryAndVer", n = {}, s = {})
    public static final class C29771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29771(Continuation<? super C29771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.googleDecryAndVer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$likeNovels$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {20}, m = "likeNovels", n = {}, s = {})
    public static final class C29781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29781(Continuation<? super C29781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.likeNovels(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$queryNovelTag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {38}, m = "queryNovelTag", n = {}, s = {})
    public static final class C29791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29791(Continuation<? super C29791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.queryNovelTag(this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$removeMyCollect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {32}, m = "removeMyCollect", n = {}, s = {})
    public static final class C29801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29801(Continuation<? super C29801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.removeMyCollect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookRepository$saveInterGrityError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookRepository", f = "HomeBookRepository.kt", i = {}, l = {63}, m = "saveInterGrityError", n = {}, s = {})
    public static final class C29811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29811(Continuation<? super C29811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeBookRepository.this.saveInterGrityError(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addToMyCollect(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$addToMyCollect$1 r0 = (com.novelah.page.recommend.HomeBookRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$addToMyCollect$1 r0 = new com.novelah.page.recommend.HomeBookRepository$addToMyCollect$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.request.AddCollectReq r6 = new com.novelah.net.request.AddCollectReq
            r6.<init>(r5)
            com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r5 = r5.getApiService()
            r0.label = r3
            java.lang.Object r6 = r5.addCollect(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.addToMyCollect(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29721
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$doReading$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$doReading$1 r0 = new com.novelah.page.recommend.HomeBookRepository$doReading$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.doReading(com.novelah.net.request.DoReadingReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getHomeBookList(int r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GuessLikeNovelsResp>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29731
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$getHomeBookList$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$getHomeBookList$1 r0 = new com.novelah.page.recommend.HomeBookRepository$getHomeBookList$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.request.HomeNovelPlayLetsReq r6 = new com.novelah.net.request.HomeNovelPlayLetsReq
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r6.<init>(r5)
            com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r5 = r5.getApiService()
            r0.label = r3
            java.lang.Object r6 = r5.guessLikeNovels(r6, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            com.novelah.net.response.GuessLikeNovelsRespParent r5 = (com.novelah.net.response.GuessLikeNovelsRespParent) r5
            java.util.List r5 = r5.getGuessLikeList()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.getHomeBookList(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getLastRead(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetLastReadReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetLastReadResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29741
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$getLastRead$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29741) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$getLastRead$1 r0 = new com.novelah.page.recommend.HomeBookRepository$getLastRead$1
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
            java.lang.Object r6 = r6.getLastRead(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.getLastRead(com.novelah.net.request.GetLastReadReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNovelDetailInfoReq(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetNovelDetailInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetNovelDetailInfoResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29751
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$getNovelDetailInfoReq$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29751) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$getNovelDetailInfoReq$1 r0 = new com.novelah.page.recommend.HomeBookRepository$getNovelDetailInfoReq$1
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
            java.lang.Object r6 = r6.getNovelDetailInfoReq(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.getNovelDetailInfoReq(com.novelah.net.request.GetNovelDetailInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getPlayIntegrityNonce(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetPlayIntegrityNonceRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetPlayIntegrityNonceResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29761
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$getPlayIntegrityNonce$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$getPlayIntegrityNonce$1 r0 = new com.novelah.page.recommend.HomeBookRepository$getPlayIntegrityNonce$1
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
            java.lang.Object r6 = r6.getPlayIntegrityNonce(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.getPlayIntegrityNonce(com.novelah.net.request.GetPlayIntegrityNonceRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object googleDecryAndVer(@org.jetbrains.annotations.NotNull com.novelah.net.request.GoogleDecryAndVerRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29771
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$googleDecryAndVer$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$googleDecryAndVer$1 r0 = new com.novelah.page.recommend.HomeBookRepository$googleDecryAndVer$1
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
            java.lang.Object r6 = r6.googleDecryAndVer(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.googleDecryAndVer(com.novelah.net.request.GoogleDecryAndVerRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object likeNovels(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.novelah.page.recommend.HomeBookRepository.C29781
            if (r0 == 0) goto L13
            r0 = r7
            com.novelah.page.recommend.HomeBookRepository$likeNovels$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$likeNovels$1 r0 = new com.novelah.page.recommend.HomeBookRepository$likeNovels$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            com.novelah.net.request.LikeNovelsReq r7 = new com.novelah.net.request.LikeNovelsReq
            r7.<init>(r5, r6)
            com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r5 = r5.getApiService()
            r0.label = r3
            java.lang.Object r7 = r5.likeNovels(r7, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            com.example.mvvm.baseNet.BaseResponse r7 = (com.example.mvvm.baseNet.BaseResponse) r7
            java.lang.Object r5 = r7.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.likeNovels(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryNovelTag(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.page.search.entity.QueryNovelTagResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.novelah.page.recommend.HomeBookRepository.C29791
            if (r0 == 0) goto L13
            r0 = r5
            com.novelah.page.recommend.HomeBookRepository$queryNovelTag$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$queryNovelTag$1 r0 = new com.novelah.page.recommend.HomeBookRepository$queryNovelTag$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.novelah.page.search.entity.QueryNovelTagRequest r5 = new com.novelah.page.search.entity.QueryNovelTagRequest
            java.lang.String r2 = com.example.mvvm.utils.Lil.m4426IL()
            r5.<init>(r2)
            com.novelah.net.ApiEngine r2 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r2 = r2.getApiService()
            r0.label = r3
            java.lang.Object r5 = r2.queryDefaultNovel(r5, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            com.example.mvvm.baseNet.BaseResponse r5 = (com.example.mvvm.baseNet.BaseResponse) r5
            java.lang.Object r5 = r5.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.queryNovelTag(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeMyCollect(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29801
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$removeMyCollect$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$removeMyCollect$1 r0 = new com.novelah.page.recommend.HomeBookRepository$removeMyCollect$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.request.RemoveCollectReq r6 = new com.novelah.net.request.RemoveCollectReq
            r6.<init>(r5)
            com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r5 = r5.getApiService()
            r0.label = r3
            java.lang.Object r6 = r5.removeCollect(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.removeMyCollect(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveInterGrityError(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveInterGrityErrorRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.recommend.HomeBookRepository.C29811
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.recommend.HomeBookRepository$saveInterGrityError$1 r0 = (com.novelah.page.recommend.HomeBookRepository.C29811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.recommend.HomeBookRepository$saveInterGrityError$1 r0 = new com.novelah.page.recommend.HomeBookRepository$saveInterGrityError$1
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
            java.lang.Object r6 = r6.saveInterGrityError(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookRepository.saveInterGrityError(com.novelah.net.request.SaveInterGrityErrorRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
