package com.novelah.page.me;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.request.EditUserinfoDetailedReq;
import com.novelah.net.request.FacebookGoogleBindleReq;
import com.novelah.net.request.SubscriptionSwitchReq;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0006\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0006\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0006\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0006\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#¨\u0006$"}, d2 = {"Lcom/novelah/page/me/MeRepository;", "", "<init>", "()V", "getMyInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "req", "Lcom/novelah/net/request/GetMyInfo;", "(Lcom/novelah/net/request/GetMyInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMenuBeans", "", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "Lcom/novelah/net/request/GetMyPageMenuReq;", "(Lcom/novelah/net/request/GetMyPageMenuReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNoticePageList", "Lcom/novelah/net/response/NoticePageListRes;", "Lcom/novelah/net/request/NoticePageListReq;", "(Lcom/novelah/net/request/NoticePageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkVersion", "Lcom/novelah/net/response/CheckVersionRes;", "Lcom/novelah/net/request/CheckVersionReq;", "(Lcom/novelah/net/request/CheckVersionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facebookGoogleBindle", "Lcom/example/mvvm/baseNet/BaseResponse;", "Lcom/novelah/net/request/FacebookGoogleBindleReq;", "(Lcom/novelah/net/request/FacebookGoogleBindleReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "editUserInfo", "Lcom/novelah/net/request/EditUserinfoDetailedReq;", "(Lcom/novelah/net/request/EditUserinfoDetailedReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "editUserPhotoOSS", "Lcom/novelah/net/response/EditUserPhotoOSSResp;", "Lcom/novelah/net/request/EditUserPhotoOSSReq;", "(Lcom/novelah/net/request/EditUserPhotoOSSReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriptionSwitch", "Lcom/novelah/net/request/SubscriptionSwitchReq;", "(Lcom/novelah/net/request/SubscriptionSwitchReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MeRepository {

    /* JADX INFO: renamed from: com.novelah.page.me.MeRepository$checkVersion$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeRepository", f = "MeRepository.kt", i = {}, l = {33}, m = "checkVersion", n = {}, s = {})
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
            return MeRepository.this.checkVersion(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeRepository$editUserPhotoOSS$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeRepository", f = "MeRepository.kt", i = {}, l = {46}, m = "editUserPhotoOSS", n = {}, s = {})
    public static final class C28371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28371(Continuation<? super C28371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeRepository.this.editUserPhotoOSS(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeRepository$getMenuBeans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeRepository", f = "MeRepository.kt", i = {}, l = {23}, m = "getMenuBeans", n = {}, s = {})
    public static final class C28381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28381(Continuation<? super C28381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeRepository.this.getMenuBeans(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeRepository$getMyInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeRepository", f = "MeRepository.kt", i = {}, l = {18}, m = "getMyInfo", n = {}, s = {})
    public static final class C28391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28391(Continuation<? super C28391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeRepository.this.getMyInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeRepository$getNoticePageList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeRepository", f = "MeRepository.kt", i = {}, l = {28}, m = "getNoticePageList", n = {}, s = {})
    public static final class C28401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28401(Continuation<? super C28401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeRepository.this.getNoticePageList(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object checkVersion(@org.jetbrains.annotations.NotNull com.novelah.net.request.CheckVersionReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.CheckVersionRes> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.me.MeRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.me.MeRepository$checkVersion$1 r0 = (com.novelah.page.me.MeRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.me.MeRepository$checkVersion$1 r0 = new com.novelah.page.me.MeRepository$checkVersion$1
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
            java.lang.Object r6 = r6.checkVersion(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeRepository.checkVersion(com.novelah.net.request.CheckVersionReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object editUserInfo(@NotNull EditUserinfoDetailedReq editUserinfoDetailedReq, @NotNull Continuation<? super BaseResponse<Object>> continuation) {
        return ApiEngine.INSTANCE.getApiService().editUserInfo(editUserinfoDetailedReq, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object editUserPhotoOSS(@org.jetbrains.annotations.NotNull com.novelah.net.request.EditUserPhotoOSSReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.EditUserPhotoOSSResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.me.MeRepository.C28371
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.me.MeRepository$editUserPhotoOSS$1 r0 = (com.novelah.page.me.MeRepository.C28371) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.me.MeRepository$editUserPhotoOSS$1 r0 = new com.novelah.page.me.MeRepository$editUserPhotoOSS$1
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
            java.lang.Object r6 = r6.editUserPhotoOSS(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeRepository.editUserPhotoOSS(com.novelah.net.request.EditUserPhotoOSSReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object facebookGoogleBindle(@NotNull FacebookGoogleBindleReq facebookGoogleBindleReq, @NotNull Continuation<? super BaseResponse<Object>> continuation) {
        return ApiEngine.INSTANCE.getApiService().facebookGoogleBindle(facebookGoogleBindleReq, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getMenuBeans(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetMyPageMenuReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetMyPageMenuItemBean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.me.MeRepository.C28381
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.me.MeRepository$getMenuBeans$1 r0 = (com.novelah.page.me.MeRepository.C28381) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.me.MeRepository$getMenuBeans$1 r0 = new com.novelah.page.me.MeRepository$getMenuBeans$1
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
            java.lang.Object r6 = r6.getMenuBeans(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeRepository.getMenuBeans(com.novelah.net.request.GetMyPageMenuReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getMyInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetMyInfo r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.example.mvvm.baseNet.UserInfo> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.me.MeRepository.C28391
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.me.MeRepository$getMyInfo$1 r0 = (com.novelah.page.me.MeRepository.C28391) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.me.MeRepository$getMyInfo$1 r0 = new com.novelah.page.me.MeRepository$getMyInfo$1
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
            java.lang.Object r6 = r6.getMyInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeRepository.getMyInfo(com.novelah.net.request.GetMyInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getNoticePageList(@org.jetbrains.annotations.NotNull com.novelah.net.request.NoticePageListReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.NoticePageListRes>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.me.MeRepository.C28401
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.me.MeRepository$getNoticePageList$1 r0 = (com.novelah.page.me.MeRepository.C28401) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.me.MeRepository$getNoticePageList$1 r0 = new com.novelah.page.me.MeRepository$getNoticePageList$1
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
            java.lang.Object r6 = r6.getNoticePageList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeRepository.getNoticePageList(com.novelah.net.request.NoticePageListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object subscriptionSwitch(@NotNull SubscriptionSwitchReq subscriptionSwitchReq, @NotNull Continuation<? super BaseResponse<Object>> continuation) {
        return ApiEngine.INSTANCE.getApiService().subscriptionSwitch(subscriptionSwitchReq, continuation);
    }
}
