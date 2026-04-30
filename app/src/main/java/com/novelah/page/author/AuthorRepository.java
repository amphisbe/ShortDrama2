package com.novelah.page.author;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/author/AuthorRepository;", "", "<init>", "()V", "getAuthonHomePageInfo", "Lcom/novelah/net/response/Author;", "req", "Lcom/novelah/net/request/GetAuthonHomePageInfoReq;", "(Lcom/novelah/net/request/GetAuthonHomePageInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthonNovelList", "Lcom/novelah/net/response/AuthorContent;", "Lcom/novelah/net/request/GetAuthonNovelListReq;", "(Lcom/novelah/net/request/GetAuthonNovelListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "followAuthor", "", "followAuthorReq", "Lcom/novelah/net/request/FollowAuthorReq;", "(Lcom/novelah/net/request/FollowAuthorReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doReading", "Lcom/novelah/net/response/ChapterBean;", "Lcom/novelah/net/request/DoReadingReq;", "(Lcom/novelah/net/request/DoReadingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelDetailInfoReq", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "Lcom/novelah/net/request/GetNovelDetailInfoReq;", "(Lcom/novelah/net/request/GetNovelDetailInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthorRepository {

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorRepository$doReading$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorRepository", f = "AuthorRepository.kt", i = {}, l = {35}, m = "doReading", n = {}, s = {})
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
            return AuthorRepository.this.doReading(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorRepository$followAuthor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorRepository", f = "AuthorRepository.kt", i = {}, l = {30}, m = "followAuthor", n = {}, s = {})
    public static final class C26321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26321(Continuation<? super C26321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorRepository.this.followAuthor(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorRepository$getAuthonHomePageInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorRepository", f = "AuthorRepository.kt", i = {}, l = {20}, m = "getAuthonHomePageInfo", n = {}, s = {})
    public static final class C26331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26331(Continuation<? super C26331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorRepository.this.getAuthonHomePageInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorRepository$getAuthonNovelList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorRepository", f = "AuthorRepository.kt", i = {}, l = {25}, m = "getAuthonNovelList", n = {}, s = {})
    public static final class C26341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26341(Continuation<? super C26341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorRepository.this.getAuthonNovelList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorRepository$getNovelDetailInfoReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorRepository", f = "AuthorRepository.kt", i = {}, l = {40}, m = "getNovelDetailInfoReq", n = {}, s = {})
    public static final class C26351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26351(Continuation<? super C26351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorRepository.this.getNovelDetailInfoReq(null, this);
        }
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
            boolean r0 = r6 instanceof com.novelah.page.author.AuthorRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.author.AuthorRepository$doReading$1 r0 = (com.novelah.page.author.AuthorRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.author.AuthorRepository$doReading$1 r0 = new com.novelah.page.author.AuthorRepository$doReading$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorRepository.doReading(com.novelah.net.request.DoReadingReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object followAuthor(@org.jetbrains.annotations.NotNull com.novelah.net.request.FollowAuthorReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.author.AuthorRepository.C26321
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.author.AuthorRepository$followAuthor$1 r0 = (com.novelah.page.author.AuthorRepository.C26321) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.author.AuthorRepository$followAuthor$1 r0 = new com.novelah.page.author.AuthorRepository$followAuthor$1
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
            java.lang.Object r6 = r6.followAuthor(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorRepository.followAuthor(com.novelah.net.request.FollowAuthorReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAuthonHomePageInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetAuthonHomePageInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.Author> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.author.AuthorRepository.C26331
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.author.AuthorRepository$getAuthonHomePageInfo$1 r0 = (com.novelah.page.author.AuthorRepository.C26331) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.author.AuthorRepository$getAuthonHomePageInfo$1 r0 = new com.novelah.page.author.AuthorRepository$getAuthonHomePageInfo$1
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
            java.lang.Object r6 = r6.getAuthonHomePageInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorRepository.getAuthonHomePageInfo(com.novelah.net.request.GetAuthonHomePageInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAuthonNovelList(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetAuthonNovelListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.AuthorContent> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.author.AuthorRepository.C26341
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.author.AuthorRepository$getAuthonNovelList$1 r0 = (com.novelah.page.author.AuthorRepository.C26341) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.author.AuthorRepository$getAuthonNovelList$1 r0 = new com.novelah.page.author.AuthorRepository$getAuthonNovelList$1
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
            java.lang.Object r6 = r6.getAuthonNovelList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorRepository.getAuthonNovelList(com.novelah.net.request.GetAuthonNovelListReq, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r6 instanceof com.novelah.page.author.AuthorRepository.C26351
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.author.AuthorRepository$getNovelDetailInfoReq$1 r0 = (com.novelah.page.author.AuthorRepository.C26351) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.author.AuthorRepository$getNovelDetailInfoReq$1 r0 = new com.novelah.page.author.AuthorRepository$getNovelDetailInfoReq$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.author.AuthorRepository.getNovelDetailInfoReq(com.novelah.net.request.GetNovelDetailInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
