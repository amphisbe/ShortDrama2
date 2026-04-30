package com.novelah.page.video.dialog.comment;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.utils.AppUtils;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddCommentReq;
import com.novelah.net.request.CommentListReq;
import com.novelah.net.request.CommentZanReq;
import com.novelah.net.request.DeleteCommentReq;
import com.novelah.net.request.QueryCommentNumReq;
import com.novelah.net.request.QueryUserCommentStatusReq;
import com.novelah.net.response.CommentListResp;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.PlayLetComment;
import com.novelah.net.response.QueryCommentNumResp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020\"J\u0016\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\u0016\u0010'\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%J\u0016\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bJ\u000e\u0010+\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u000bJ\u001e\u0010,\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010-\u001a\u00020.J\u0016\u0010/\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u001b\u0010\u0010\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00120\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u00060"}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "vmListInfo2", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/PlayLetComment;", "getVmListInfo2", "()Landroidx/lifecycle/MutableLiveData;", "vmDeleteCommentId", "", "getVmDeleteCommentId", "vmSendState", "", "getVmSendState", "vmForbiddenInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo;", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "getVmForbiddenInfo", "vmQueryCommentNumResp", "Lcom/novelah/net/response/QueryCommentNumResp;", "getVmQueryCommentNumResp", "vmCommentCount", "getVmCommentCount", "pageIndex", "getPageIndex", "()I", "setPageIndex", "(I)V", "pageSize", "getPageSize", "setPageSize", "queryUserCommentStatus", "", "initData", "playletId", "", "playletEpisodesId", "loadMoreData", "zan", "episodesCommentId", "zanStatus", "deleteComment", "sendComment", "content", "", "queryCommentNum", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayLetCommentViewModel extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<List<PlayLetComment>> vmListInfo2 = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Integer> vmDeleteCommentId = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmSendState = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo> vmForbiddenInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryCommentNumResp> vmQueryCommentNumResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Integer> vmCommentCount = new MutableLiveData<>();
    private int pageIndex = 1;
    private int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$deleteComment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$deleteComment$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $episodesCommentId;
        int label;
        final /* synthetic */ PlayLetCommentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, PlayLetCommentViewModel playLetCommentViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$episodesCommentId = i;
            this.this$0 = playLetCommentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$episodesCommentId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DeleteCommentReq deleteCommentReq = new DeleteCommentReq(this.$episodesCommentId);
                this.label = 1;
                obj = apiService.deleteComment(deleteCommentReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmDeleteCommentId().setValue(Boxing.boxInt(this.$episodesCommentId));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$initData$1", f = "PlayLetCommentViewModel.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nPlayLetCommentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayLetCommentViewModel.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentViewModel$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
    public static final class C31171 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31171(long j, long j2, Continuation<? super C31171> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new C31171(this.$playletId, this.$playletEpisodesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31171) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v7, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<PlayLetComment> commentList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PlayLetCommentViewModel.this.setPageIndex(1);
                PlayLetCommentViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                CommentListReq commentListReq = new CommentListReq(this.$playletId, this.$playletEpisodesId, PlayLetCommentViewModel.this.getPageIndex(), PlayLetCommentViewModel.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objCommentList = apiService.commentList(commentListReq, this);
                if (objCommentList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = objCommentList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            ArrayList arrayList = new ArrayList();
            CommentListResp commentListResp = (CommentListResp) objectRef2.element;
            ArrayList arrayList2 = null;
            if (commentListResp != null && (commentList = commentListResp.getCommentList()) != null) {
                if (commentList.isEmpty()) {
                    commentList = null;
                }
                if (commentList != null) {
                    Boxing.boxBoolean(arrayList.addAll(commentList));
                }
            }
            if (((CommentListResp) objectRef2.element) != null) {
                PlayLetCommentViewModel.this.getVmCommentCount().setValue(Boxing.boxInt(((CommentListResp) objectRef2.element).getTotal()));
            }
            if (!arrayList.isEmpty()) {
                arrayList2 = arrayList;
            }
            if (arrayList2 != null) {
                PlayLetCommentViewModel playLetCommentViewModel = PlayLetCommentViewModel.this;
                playLetCommentViewModel.setDataState(DataState.ShowContent);
                playLetCommentViewModel.getVmListInfo2().setValue(arrayList);
                if (arrayList2.size() < playLetCommentViewModel.getPageSize()) {
                    z = false;
                }
                playLetCommentViewModel.setLoadMoreStatus(z);
                return Unit.INSTANCE;
            }
            PlayLetCommentViewModel.this.setDataState(DataState.Empty);
            PlayLetCommentViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$loadMoreData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$loadMoreData$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPlayLetCommentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayLetCommentViewModel.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentViewModel$loadMoreData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
    public static final class C31181 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31181(long j, long j2, Continuation<? super C31181> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new C31181(this.$playletId, this.$playletEpisodesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31181) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r11)
                goto L4a
            Lf:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L17:
                kotlin.ResultKt.throwOnFailure(r11)
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r11 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                int r11 = r11.getPageIndex()
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r1 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                int r11 = r11 + r2
                r1.setPageIndex(r11)
                com.novelah.net.ApiEngine r11 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r11 = r11.getApiService()
                com.novelah.net.request.CommentListReq r3 = new com.novelah.net.request.CommentListReq
                long r4 = r10.$playletId
                long r6 = r10.$playletEpisodesId
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r1 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                int r8 = r1.getPageIndex()
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r1 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                int r9 = r1.getPageSize()
                r3.<init>(r4, r6, r8, r9)
                r10.label = r2
                java.lang.Object r11 = r11.commentList(r3, r10)
                if (r11 != r0) goto L4a
                return r0
            L4a:
                com.example.mvvm.baseNet.BaseResponse r11 = (com.example.mvvm.baseNet.BaseResponse) r11
                java.lang.Object r11 = r11.getResponseData()
                com.novelah.net.response.CommentListResp r11 = (com.novelah.net.response.CommentListResp) r11
                r0 = 0
                if (r11 == 0) goto L98
                java.util.List r11 = r11.getCommentList()
                if (r11 == 0) goto L98
                r1 = r11
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L65
                goto L66
            L65:
                r11 = 0
            L66:
                if (r11 == 0) goto L98
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r1 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                androidx.lifecycle.MutableLiveData r3 = r1.getVmListInfo2()
                java.lang.Object r3 = r3.getValue()
                java.util.List r3 = (java.util.List) r3
                if (r3 != 0) goto L7b
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
            L7b:
                r4 = r11
                java.util.Collection r4 = (java.util.Collection) r4
                r3.addAll(r4)
                androidx.lifecycle.MutableLiveData r4 = r1.getVmListInfo2()
                r4.setValue(r3)
                int r11 = r11.size()
                int r3 = r1.getPageSize()
                if (r11 < r3) goto L93
                goto L94
            L93:
                r2 = r0
            L94:
                r1.setLoadMoreStatus(r2)
                goto L9d
            L98:
                com.novelah.page.video.dialog.comment.PlayLetCommentViewModel r11 = com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.this
                r11.setLoadMoreStatus(r0)
            L9d:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel.C31181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$queryCommentNum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$queryCommentNum$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31201 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ PlayLetCommentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31201(long j, long j2, PlayLetCommentViewModel playLetCommentViewModel, Continuation<? super C31201> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.this$0 = playLetCommentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31201(this.$playletId, this.$playletEpisodesId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31201) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                QueryCommentNumReq queryCommentNumReq = new QueryCommentNumReq(this.$playletId, this.$playletEpisodesId);
                this.label = 1;
                obj = apiService.queryCommentNum(queryCommentNumReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryCommentNumResp queryCommentNumResp = (QueryCommentNumResp) ((BaseResponse) obj).getResponseData();
            if (queryCommentNumResp != null) {
                this.this$0.getVmQueryCommentNumResp().setValue(queryCommentNumResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$queryUserCommentStatus$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$queryUserCommentStatus$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31211 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C31211(Continuation<? super C31211> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new C31211(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31211) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                QueryUserCommentStatusReq queryUserCommentStatusReq = new QueryUserCommentStatusReq();
                this.label = 1;
                obj = apiService.queryUserCommentStatus(queryUserCommentStatusReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PlayLetCommentViewModel.this.getVmForbiddenInfo().setValue((GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$sendComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$sendComment$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31221 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ PlayLetCommentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31221(long j, long j2, String str, PlayLetCommentViewModel playLetCommentViewModel, Continuation<? super C31221> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.$content = str;
            this.this$0 = playLetCommentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31221(this.$playletId, this.$playletEpisodesId, this.$content, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31221) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                AddCommentReq addCommentReq = new AddCommentReq(this.$playletId, this.$playletEpisodesId, this.$content);
                this.label = 1;
                obj = apiService.addComment(addCommentReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmSendState().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$zan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$zan$1", f = "PlayLetCommentViewModel.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31241 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $episodesCommentId;
        final /* synthetic */ int $zanStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31241(int i, int i2, Continuation<? super C31241> continuation) {
            super(1, continuation);
            this.$episodesCommentId = i;
            this.$zanStatus = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31241(this.$episodesCommentId, this.$zanStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31241) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                CommentZanReq commentZanReq = new CommentZanReq(this.$episodesCommentId, this.$zanStatus);
                this.label = 1;
                obj = apiService.commentZan(commentZanReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$initData$2", f = "PlayLetCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PlayLetCommentViewModel.this.setRefreshState(false);
                PlayLetCommentViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$loadMoreData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$loadMoreData$2", f = "PlayLetCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31192 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31192(Continuation<? super C31192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new C31192(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31192) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PlayLetCommentViewModel.this.setPageIndex(PlayLetCommentViewModel.this.getPageIndex() - 1);
                PlayLetCommentViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$sendComment$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentViewModel$sendComment$2", f = "PlayLetCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31232 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31232(Continuation<? super C31232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayLetCommentViewModel.this.new C31232(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31232) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PlayLetCommentViewModel.this.getVmSendState().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void deleteComment(int episodesCommentId) {
        BaseViewModel.launch$default(this, new AnonymousClass1(episodesCommentId, this, null), null, 2, null);
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final MutableLiveData<Integer> getVmCommentCount() {
        return this.vmCommentCount;
    }

    @NotNull
    public final MutableLiveData<Integer> getVmDeleteCommentId() {
        return this.vmDeleteCommentId;
    }

    @NotNull
    public final MutableLiveData<GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo> getVmForbiddenInfo() {
        return this.vmForbiddenInfo;
    }

    @NotNull
    public final MutableLiveData<List<PlayLetComment>> getVmListInfo2() {
        return this.vmListInfo2;
    }

    @NotNull
    public final MutableLiveData<QueryCommentNumResp> getVmQueryCommentNumResp() {
        return this.vmQueryCommentNumResp;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmSendState() {
        return this.vmSendState;
    }

    public final void initData(long playletId, long playletEpisodesId) {
        launch(new C31171(playletId, playletEpisodesId, null), new AnonymousClass2(null));
    }

    public final void loadMoreData(long playletId, long playletEpisodesId) {
        launch(new C31181(playletId, playletEpisodesId, null), new C31192(null));
    }

    public final void queryCommentNum(long playletId, long playletEpisodesId) {
        BaseViewModel.launch$default(this, new C31201(playletId, playletEpisodesId, this, null), null, 2, null);
    }

    public final void queryUserCommentStatus() {
        String userId = AppUtils.INSTANCE.getUserId();
        if (userId == null || userId.length() == 0) {
            return;
        }
        BaseViewModel.launch$default(this, new C31211(null), null, 2, null);
    }

    public final void sendComment(long playletId, long playletEpisodesId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        launch(new C31221(playletId, playletEpisodesId, content, this, null), new C31232(null));
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void zan(int episodesCommentId, int zanStatus) {
        BaseViewModel.launch$default(this, new C31241(episodesCommentId, zanStatus, null), null, 2, null);
    }
}
