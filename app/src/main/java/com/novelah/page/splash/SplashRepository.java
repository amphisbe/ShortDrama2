package com.novelah.page.splash;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\t\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/novelah/page/splash/SplashRepository;", "", "<init>", "()V", "getConfiguration", "", "Lcom/novelah/net/response/GetConfigurationBean;", "Lcom/novelah/net/request/GetConfiguration;", "(Lcom/novelah/net/request/GetConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWapPageMenu", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "Lcom/novelah/net/request/GetWapPageMenu;", "(Lcom/novelah/net/request/GetWapPageMenu;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdListPosition", "Lcom/ruite/ad/AdListPositionResponse;", "adListPosition", "Lcom/novelah/net/request/AdListPosition;", "(Lcom/novelah/net/request/AdListPosition;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pangelAdConfig", "Lcom/novelah/net/response/PangelAdConfigResp;", "pangelAdConfigReq", "Lcom/novelah/net/request/PangelAdConfigReq;", "(Lcom/novelah/net/request/PangelAdConfigReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelDetailInfoReq", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "req", "Lcom/novelah/net/request/GetNovelDetailInfoReq;", "(Lcom/novelah/net/request/GetNovelDetailInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkVesionAppso", "Lcom/novelah/net/response/CheckVesionAppsoResp;", "Lcom/novelah/net/request/CheckVesionAppsoRequest;", "(Lcom/novelah/net/request/CheckVesionAppsoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SplashRepository {

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$checkVesionAppso$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {36}, m = "checkVesionAppso", n = {}, s = {})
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
            return SplashRepository.this.checkVesionAppso(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$getAdListPosition$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {21}, m = "getAdListPosition", n = {}, s = {})
    public static final class C30461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C30461(Continuation<? super C30461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashRepository.this.getAdListPosition(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$getConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {11}, m = "getConfiguration", n = {}, s = {})
    public static final class C30471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C30471(Continuation<? super C30471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashRepository.this.getConfiguration(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$getNovelDetailInfoReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {31}, m = "getNovelDetailInfoReq", n = {}, s = {})
    public static final class C30481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C30481(Continuation<? super C30481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashRepository.this.getNovelDetailInfoReq(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$getWapPageMenu$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {16}, m = "getWapPageMenu", n = {}, s = {})
    public static final class C30491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C30491(Continuation<? super C30491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashRepository.this.getWapPageMenu(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashRepository$pangelAdConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashRepository", f = "SplashRepository.kt", i = {}, l = {26}, m = "pangelAdConfig", n = {}, s = {})
    public static final class C30501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C30501(Continuation<? super C30501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SplashRepository.this.pangelAdConfig(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkVesionAppso(@org.jetbrains.annotations.NotNull com.novelah.net.request.CheckVesionAppsoRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.CheckVesionAppsoResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$checkVesionAppso$1 r0 = (com.novelah.page.splash.SplashRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$checkVesionAppso$1 r0 = new com.novelah.page.splash.SplashRepository$checkVesionAppso$1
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
            java.lang.Object r6 = r6.checkVesionAppso(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.checkVesionAppso(com.novelah.net.request.CheckVesionAppsoRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAdListPosition(@org.jetbrains.annotations.NotNull com.novelah.net.request.AdListPosition r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<? extends com.ruite.ad.AdListPositionResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.C30461
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$getAdListPosition$1 r0 = (com.novelah.page.splash.SplashRepository.C30461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$getAdListPosition$1 r0 = new com.novelah.page.splash.SplashRepository$getAdListPosition$1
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
            java.lang.Object r6 = r6.getAdListPosition(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.getAdListPosition(com.novelah.net.request.AdListPosition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getConfiguration(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetConfiguration r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetConfigurationBean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.C30471
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$getConfiguration$1 r0 = (com.novelah.page.splash.SplashRepository.C30471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$getConfiguration$1 r0 = new com.novelah.page.splash.SplashRepository$getConfiguration$1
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
            java.lang.Object r6 = r6.getConfiguration(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.getConfiguration(com.novelah.net.request.GetConfiguration, kotlin.coroutines.Continuation):java.lang.Object");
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
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.C30481
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$getNovelDetailInfoReq$1 r0 = (com.novelah.page.splash.SplashRepository.C30481) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$getNovelDetailInfoReq$1 r0 = new com.novelah.page.splash.SplashRepository$getNovelDetailInfoReq$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.getNovelDetailInfoReq(com.novelah.net.request.GetNovelDetailInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getWapPageMenu(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetWapPageMenu r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetMyPageMenuItemBean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.C30491
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$getWapPageMenu$1 r0 = (com.novelah.page.splash.SplashRepository.C30491) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$getWapPageMenu$1 r0 = new com.novelah.page.splash.SplashRepository$getWapPageMenu$1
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
            java.lang.Object r6 = r6.getWapPageMenu(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.getWapPageMenu(com.novelah.net.request.GetWapPageMenu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object pangelAdConfig(@org.jetbrains.annotations.NotNull com.novelah.net.request.PangelAdConfigReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.PangelAdConfigResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.splash.SplashRepository.C30501
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.splash.SplashRepository$pangelAdConfig$1 r0 = (com.novelah.page.splash.SplashRepository.C30501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.splash.SplashRepository$pangelAdConfig$1 r0 = new com.novelah.page.splash.SplashRepository$pangelAdConfig$1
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
            java.lang.Object r6 = r6.pangelAdConfig(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashRepository.pangelAdConfig(com.novelah.net.request.PangelAdConfigReq, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
