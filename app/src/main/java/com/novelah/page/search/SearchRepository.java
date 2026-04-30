package com.novelah.page.search;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/novelah/page/search/SearchRepository;", "", "<init>", "()V", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0006J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/novelah/page/search/SearchRepository$Companion;", "", "<init>", "()V", "queryNovelTag", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryHistory", "Lcom/novelah/page/search/entity/QueryHistoryResponse;", "delHistory", "", "querySearch", "Lcom/novelah/page/search/entity/QuerySearchResponse;", "content", "pageIndex", "", "pageSize", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "topSearchedNovels", "Lcom/novelah/net/response/TopSearchedNovelsResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object delHistory(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof com.novelah.page.search.SearchRepository$Companion$delHistory$1
                if (r0 == 0) goto L13
                r0 = r5
                com.novelah.page.search.SearchRepository$Companion$delHistory$1 r0 = (com.novelah.page.search.SearchRepository$Companion$delHistory$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.search.SearchRepository$Companion$delHistory$1 r0 = new com.novelah.page.search.SearchRepository$Companion$delHistory$1
                r0.<init>(r4, r5)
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
                com.novelah.page.search.entity.DelHistoryRequest r5 = new com.novelah.page.search.entity.DelHistoryRequest
                java.lang.String r2 = com.example.mvvm.utils.Lil.m4426IL()
                r5.<init>(r2)
                com.novelah.net.ApiEngine r2 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r2 = r2.getApiService()
                r0.label = r3
                java.lang.Object r5 = r2.delHistory(r5, r0)
                if (r5 != r1) goto L4c
                return r1
            L4c:
                com.example.mvvm.baseNet.BaseResponse r5 = (com.example.mvvm.baseNet.BaseResponse) r5
                java.lang.Object r5 = r5.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.search.SearchRepository.Companion.delHistory(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object queryHistory(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.page.search.entity.QueryHistoryResponse> r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof com.novelah.page.search.SearchRepository$Companion$queryHistory$1
                if (r0 == 0) goto L13
                r0 = r5
                com.novelah.page.search.SearchRepository$Companion$queryHistory$1 r0 = (com.novelah.page.search.SearchRepository$Companion$queryHistory$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.search.SearchRepository$Companion$queryHistory$1 r0 = new com.novelah.page.search.SearchRepository$Companion$queryHistory$1
                r0.<init>(r4, r5)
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
                com.novelah.page.search.entity.QueryHistoryRequest r5 = new com.novelah.page.search.entity.QueryHistoryRequest
                java.lang.String r2 = com.example.mvvm.utils.Lil.m4426IL()
                r5.<init>(r2)
                com.novelah.net.ApiEngine r2 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r2 = r2.getApiService()
                r0.label = r3
                java.lang.Object r5 = r2.queryHistory(r5, r0)
                if (r5 != r1) goto L4c
                return r1
            L4c:
                com.example.mvvm.baseNet.BaseResponse r5 = (com.example.mvvm.baseNet.BaseResponse) r5
                java.lang.Object r5 = r5.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.search.SearchRepository.Companion.queryHistory(kotlin.coroutines.Continuation):java.lang.Object");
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
                boolean r0 = r5 instanceof com.novelah.page.search.SearchRepository$Companion$queryNovelTag$1
                if (r0 == 0) goto L13
                r0 = r5
                com.novelah.page.search.SearchRepository$Companion$queryNovelTag$1 r0 = (com.novelah.page.search.SearchRepository$Companion$queryNovelTag$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.search.SearchRepository$Companion$queryNovelTag$1 r0 = new com.novelah.page.search.SearchRepository$Companion$queryNovelTag$1
                r0.<init>(r4, r5)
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
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.search.SearchRepository.Companion.queryNovelTag(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object querySearch(@org.jetbrains.annotations.NotNull java.lang.String r5, int r6, int r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.page.search.entity.QuerySearchResponse> r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof com.novelah.page.search.SearchRepository$Companion$querySearch$1
                if (r0 == 0) goto L13
                r0 = r8
                com.novelah.page.search.SearchRepository$Companion$querySearch$1 r0 = (com.novelah.page.search.SearchRepository$Companion$querySearch$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.search.SearchRepository$Companion$querySearch$1 r0 = new com.novelah.page.search.SearchRepository$Companion$querySearch$1
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r8)
                goto L48
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r8)
                com.novelah.page.search.entity.QuerySearchRequest r8 = new com.novelah.page.search.entity.QuerySearchRequest
                r8.<init>(r5, r6, r7)
                com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r5 = r5.getApiService()
                r0.label = r3
                java.lang.Object r8 = r5.querySearch(r8, r0)
                if (r8 != r1) goto L48
                return r1
            L48:
                com.example.mvvm.baseNet.BaseResponse r8 = (com.example.mvvm.baseNet.BaseResponse) r8
                java.lang.Object r5 = r8.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.search.SearchRepository.Companion.querySearch(java.lang.String, int, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object topSearchedNovels(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.TopSearchedNovelsResp> r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof com.novelah.page.search.SearchRepository$Companion$topSearchedNovels$1
                if (r0 == 0) goto L13
                r0 = r5
                com.novelah.page.search.SearchRepository$Companion$topSearchedNovels$1 r0 = (com.novelah.page.search.SearchRepository$Companion$topSearchedNovels$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.search.SearchRepository$Companion$topSearchedNovels$1 r0 = new com.novelah.page.search.SearchRepository$Companion$topSearchedNovels$1
                r0.<init>(r4, r5)
            L18:
                java.lang.Object r5 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.throwOnFailure(r5)
                goto L49
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L31:
                kotlin.ResultKt.throwOnFailure(r5)
                com.novelah.net.request.TopSearchedNovelsReq r5 = new com.novelah.net.request.TopSearchedNovelsReq
                r2 = 0
                r5.<init>(r2, r3, r2)
                com.novelah.net.ApiEngine r2 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r2 = r2.getApiService()
                r0.label = r3
                java.lang.Object r5 = r2.topSearchedNovels(r5, r0)
                if (r5 != r1) goto L49
                return r1
            L49:
                com.example.mvvm.baseNet.BaseResponse r5 = (com.example.mvvm.baseNet.BaseResponse) r5
                java.lang.Object r5 = r5.getResponseData()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.search.SearchRepository.Companion.topSearchedNovels(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
