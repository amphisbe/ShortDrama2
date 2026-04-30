package com.novelah.page.myComment.fragment.book;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/novelah/page/myComment/fragment/book/MyBookCommentRepository;", "", "<init>", "()V", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyBookCommentRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/myComment/fragment/book/MyBookCommentRepository$Companion;", "", "<init>", "()V", "updateCommendZan", "", "updateCommendZanRequest", "Lcom/novelah/page/myComment/entity/UpdateCommendZanRequest;", "(Lcom/novelah/page/myComment/entity/UpdateCommendZanRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMessage", "deleteMessageRequest", "Lcom/novelah/page/myComment/entity/DeleteBookCommentRequest;", "(Lcom/novelah/page/myComment/entity/DeleteBookCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteNovelParagraphComment", "deleteNovelParagraphCommentRequest", "Lcom/novelah/page/myComment/entity/DeleteNovelParagraphCommentRequest;", "(Lcom/novelah/page/myComment/entity/DeleteNovelParagraphCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        public final java.lang.Object deleteMessage(@org.jetbrains.annotations.NotNull com.novelah.page.myComment.entity.DeleteBookCommentRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteMessage$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteMessage$1 r0 = (com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteMessage$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteMessage$1 r0 = new com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteMessage$1
                r0.<init>(r4, r6)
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
                java.lang.Object r6 = r6.deleteBookComment(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                r6.getResponseData()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.myComment.fragment.book.MyBookCommentRepository.Companion.deleteMessage(com.novelah.page.myComment.entity.DeleteBookCommentRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object deleteNovelParagraphComment(@org.jetbrains.annotations.NotNull com.novelah.page.myComment.entity.DeleteNovelParagraphCommentRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteNovelParagraphComment$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteNovelParagraphComment$1 r0 = (com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteNovelParagraphComment$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteNovelParagraphComment$1 r0 = new com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$deleteNovelParagraphComment$1
                r0.<init>(r4, r6)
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
                java.lang.Object r6 = r6.deleteNovelParagraphComment(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                r6.getResponseData()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.myComment.fragment.book.MyBookCommentRepository.Companion.deleteNovelParagraphComment(com.novelah.page.myComment.entity.DeleteNovelParagraphCommentRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object updateCommendZan(@org.jetbrains.annotations.NotNull com.novelah.page.myComment.entity.UpdateCommendZanRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$updateCommendZan$1
                if (r0 == 0) goto L13
                r0 = r6
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$updateCommendZan$1 r0 = (com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$updateCommendZan$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$updateCommendZan$1 r0 = new com.novelah.page.myComment.fragment.book.MyBookCommentRepository$Companion$updateCommendZan$1
                r0.<init>(r4, r6)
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
                java.lang.Object r6 = r6.updateCommendZan(r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
                r6.getResponseData()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.myComment.fragment.book.MyBookCommentRepository.Companion.updateCommendZan(com.novelah.page.myComment.entity.UpdateCommendZanRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
