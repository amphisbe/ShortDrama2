package com.novelah.page.bookCity;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\n\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020'2\u0006\u0010\n\u001a\u00020(H\u0086@¢\u0006\u0002\u0010)¨\u0006*"}, d2 = {"Lcom/novelah/page/bookCity/BookCityRepository;", "", "<init>", "()V", "queryNovelTag", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelCatalogList", "", "Lcom/novelah/net/response/GetNovelCatalogListResp;", "req", "Lcom/novelah/net/request/GetNovelCatalogListReq;", "(Lcom/novelah/net/request/GetNovelCatalogListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelCatalogListByNet", "getBookTypeTopList", "Lcom/novelah/net/response/GetBookTypeTopListResp;", "Lcom/novelah/net/request/GetBookTypeTopListReq;", "(Lcom/novelah/net/request/GetBookTypeTopListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendList", "Lcom/novelah/net/response/RecommendPageResp;", "Lcom/novelah/net/request/RecommendReq;", "(Lcom/novelah/net/request/RecommendReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePageFloatInfo", "Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "Lcom/novelah/net/request/GetHomePageFloatInfoReq;", "(Lcom/novelah/net/request/GetHomePageFloatInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastRead", "Lcom/novelah/net/response/GetLastReadResp;", "Lcom/novelah/net/request/GetLastReadReq;", "(Lcom/novelah/net/request/GetLastReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppTaskState", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "Lcom/novelah/net/request/GetAppTaskStateReq;", "(Lcom/novelah/net/request/GetAppTaskStateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePageTaskList", "Lcom/novelah/net/response/GetHomePageTaskListResp;", "Lcom/novelah/net/request/GetHomePageTaskListReq;", "(Lcom/novelah/net/request/GetHomePageTaskListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopRatedShort", "Lcom/novelah/net/response/ShortVideoListResp;", "Lcom/novelah/net/request/GetTopRatedShortReq;", "(Lcom/novelah/net/request/GetTopRatedShortReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookCityRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookCityRepository.kt\ncom/novelah/page/bookCity/BookCityRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
public final class BookCityRepository {

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getAppTaskState$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {101}, m = "getAppTaskState", n = {}, s = {})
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
            return BookCityRepository.this.getAppTaskState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getBookTypeTopList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {80}, m = "getBookTypeTopList", n = {}, s = {})
    public static final class C26441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26441(Continuation<? super C26441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getBookTypeTopList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getHomePageFloatInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {91}, m = "getHomePageFloatInfo", n = {}, s = {})
    public static final class C26451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26451(Continuation<? super C26451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getHomePageFloatInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getHomePageTaskList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {106}, m = "getHomePageTaskList", n = {}, s = {})
    public static final class C26461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26461(Continuation<? super C26461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getHomePageTaskList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {96}, m = "getLastRead", n = {}, s = {})
    public static final class C26471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26471(Continuation<? super C26471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getLastRead(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getNovelCatalogList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {0, 0}, l = {30}, m = "getNovelCatalogList", n = {"TAG", "list"}, s = {"L$0", "L$1"})
    public static final class C26481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C26481(Continuation<? super C26481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getNovelCatalogList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getNovelCatalogListByNet$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {0, 0, 0, 0, 0}, l = {65}, m = "getNovelCatalogListByNet", n = {"TAG", "gson", "cacheTime", "mCache", "list"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C26491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C26491(Continuation<? super C26491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getNovelCatalogListByNet(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getRecommendList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {86}, m = "getRecommendList", n = {}, s = {})
    public static final class C26501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26501(Continuation<? super C26501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getRecommendList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$getTopRatedShort$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {111}, m = "getTopRatedShort", n = {}, s = {})
    public static final class C26511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26511(Continuation<? super C26511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.getTopRatedShort(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityRepository$queryNovelTag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityRepository", f = "BookCityRepository.kt", i = {}, l = {24}, m = "queryNovelTag", n = {}, s = {})
    public static final class C26521 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26521(Continuation<? super C26521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BookCityRepository.this.queryNovelTag(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAppTaskState(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetAppTaskStateReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetAppTaskStateResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getAppTaskState$1 r0 = (com.novelah.page.bookCity.BookCityRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getAppTaskState$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getAppTaskState$1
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
            java.lang.Object r6 = r6.getAppTaskState(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getAppTaskState(com.novelah.net.request.GetAppTaskStateReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getBookTypeTopList(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetBookTypeTopListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetBookTypeTopListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26441
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getBookTypeTopList$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getBookTypeTopList$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getBookTypeTopList$1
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
            java.lang.Object r6 = r6.getBookTypeTopList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getBookTypeTopList(com.novelah.net.request.GetBookTypeTopListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getHomePageFloatInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetHomePageFloatInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetHomePageFloatInfoResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26451
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getHomePageFloatInfo$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getHomePageFloatInfo$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getHomePageFloatInfo$1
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
            java.lang.Object r6 = r6.getHomePageFloatInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getHomePageFloatInfo(com.novelah.net.request.GetHomePageFloatInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getHomePageTaskList(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetHomePageTaskListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetHomePageTaskListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26461
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getHomePageTaskList$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getHomePageTaskList$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getHomePageTaskList$1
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
            java.lang.Object r6 = r6.getHomePageTaskList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getHomePageTaskList(com.novelah.net.request.GetHomePageTaskListReq, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26471
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getLastRead$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getLastRead$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getLastRead$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getLastRead(com.novelah.net.request.GetLastReadReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNovelCatalogList(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetNovelCatalogListReq r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetNovelCatalogListResp>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.novelah.page.bookCity.BookCityRepository.C26481
            if (r0 == 0) goto L13
            r0 = r7
            com.novelah.page.bookCity.BookCityRepository$getNovelCatalogList$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getNovelCatalogList$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getNovelCatalogList$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r1 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L67
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.String r2 = "CatalogList"
            r7.element = r2
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.novelah.net.ApiEngine r4 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r4 = r4.getApiService()
            r0.L$0 = r7
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r4.getNovelCatalogList(r6, r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            r0 = r7
            r1 = r2
            r7 = r6
            r6 = r1
        L67:
            com.example.mvvm.baseNet.BaseResponse r7 = (com.example.mvvm.baseNet.BaseResponse) r7
            java.lang.Object r7 = r7.getResponseData()
            r6.element = r7
            T r6 = r1.element
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto Lc1
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L7f
            goto L80
        L7f:
            r7 = 0
        L80:
            if (r7 == 0) goto Lc1
            com.google.gson.I1I r6 = new com.google.gson.I1I
            r6.<init>()
            com.example.mvvm.mmkv.MMKVUtils r2 = com.example.mvvm.mmkv.MMKVUtils.INSTANCE     // Catch: java.lang.Exception -> L96
            java.lang.String r3 = "app_article_list_cache_time"
            java.lang.String r4 = "120"
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Exception -> L96
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Exception -> L96
            goto L98
        L96:
            r2 = 120(0x78, float:1.68E-43)
        L98:
            com.novelah.App$Companion r3 = com.novelah.App.INSTANCE
            com.novelah.App r4 = r3.getInstance()
            iii.I丨L r4 = iii.IL.IL1Iii(r4)
            T r0 = r0.element
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r6 = r6.I11li1(r7)
            r4.m10316lLi1LL(r0, r6, r2)
            com.novelah.App r6 = r3.getInstance()
            com.google.gson.I1I r7 = new com.google.gson.I1I
            r7.<init>()
            T r0 = r1.element
            java.lang.String r7 = r7.I11li1(r0)
            java.lang.String r0 = "category.json"
            com.novelah.util.FileUtils.Ilil(r6, r0, r7)
        Lc1:
            T r6 = r1.element
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getNovelCatalogList(com.novelah.net.request.GetNovelCatalogListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, iii.I丨L] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNovelCatalogListByNet(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetNovelCatalogListReq r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetNovelCatalogListResp>> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getNovelCatalogListByNet(com.novelah.net.request.GetNovelCatalogListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getRecommendList(@org.jetbrains.annotations.NotNull com.novelah.net.request.RecommendReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.RecommendPageResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26501
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getRecommendList$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getRecommendList$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getRecommendList$1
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
            java.lang.Object r6 = r6.getRecommendList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getRecommendList(com.novelah.net.request.RecommendReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getTopRatedShort(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetTopRatedShortReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.ShortVideoListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.BookCityRepository.C26511
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.BookCityRepository$getTopRatedShort$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26511) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$getTopRatedShort$1 r0 = new com.novelah.page.bookCity.BookCityRepository$getTopRatedShort$1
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
            java.lang.Object r6 = r6.getTopRatedShort(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.getTopRatedShort(com.novelah.net.request.GetTopRatedShortReq, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r5 instanceof com.novelah.page.bookCity.BookCityRepository.C26521
            if (r0 == 0) goto L13
            r0 = r5
            com.novelah.page.bookCity.BookCityRepository$queryNovelTag$1 r0 = (com.novelah.page.bookCity.BookCityRepository.C26521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.BookCityRepository$queryNovelTag$1 r0 = new com.novelah.page.bookCity.BookCityRepository$queryNovelTag$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.BookCityRepository.queryNovelTag(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
