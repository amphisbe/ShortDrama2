package com.novelah.page.bookTag;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.response.BookTagResp;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/novelah/page/bookTag/BookTagVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookTagRepository", "Lcom/novelah/page/bookTag/BookTagRepository;", "getBookTagRepository", "()Lcom/novelah/page/bookTag/BookTagRepository;", "bookTagRepository$delegate", "Lkotlin/Lazy;", "vmBookTagResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/BookTagResp;", "getVmBookTagResp", "()Landroidx/lifecycle/MutableLiveData;", "initData", "", "labelId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookTagVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookTagRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookTagRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookTag.I丨iL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookTagVM.bookTagRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<BookTagResp> vmBookTagResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.bookTag.BookTagVM$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookTag.BookTagVM$initData$1", f = "BookTagVM.kt", i = {0}, l = {17}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nBookTagVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookTagVM.kt\ncom/novelah/page/bookTag/BookTagVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $labelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$labelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookTagVM.this.new AnonymousClass1(this.$labelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r5.L$1
                kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
                java.lang.Object r1 = r5.L$0
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4b
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                com.novelah.page.bookTag.BookTagVM r6 = com.novelah.page.bookTag.BookTagVM.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.Loading
                r6.setDataState(r1)
                kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                r6.<init>()
                com.novelah.page.bookTag.BookTagVM r1 = com.novelah.page.bookTag.BookTagVM.this
                com.novelah.page.bookTag.BookTagRepository r1 = com.novelah.page.bookTag.BookTagVM.access$getBookTagRepository(r1)
                com.novelah.net.request.QueryNovelTagReq r3 = new com.novelah.net.request.QueryNovelTagReq
                java.lang.String r4 = r5.$labelId
                r3.<init>(r4)
                r5.L$0 = r6
                r5.L$1 = r6
                r5.label = r2
                java.lang.Object r1 = r1.queryNovelTagList(r3, r5)
                if (r1 != r0) goto L48
                return r0
            L48:
                r0 = r6
                r6 = r1
                r1 = r0
            L4b:
                r0.element = r6
                com.novelah.page.bookTag.BookTagVM r6 = com.novelah.page.bookTag.BookTagVM.this
                r0 = 0
                r6.setRefreshState(r0)
                com.novelah.page.bookTag.BookTagVM r6 = com.novelah.page.bookTag.BookTagVM.this
                r6.setLoadMoreStatus(r0)
                T r6 = r1.element
                com.novelah.net.response.BookTagResp r6 = (com.novelah.net.response.BookTagResp) r6
                if (r6 == 0) goto L82
                java.util.List r6 = r6.getNovelTagList()
                if (r6 == 0) goto L82
                r0 = r6
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L6e
                goto L6f
            L6e:
                r6 = 0
            L6f:
                if (r6 == 0) goto L82
                com.novelah.page.bookTag.BookTagVM r6 = com.novelah.page.bookTag.BookTagVM.this
                androidx.lifecycle.MutableLiveData r0 = r6.getVmBookTagResp()
                T r1 = r1.element
                r0.setValue(r1)
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.ShowContent
                r6.setDataState(r0)
                goto L89
            L82:
                com.novelah.page.bookTag.BookTagVM r6 = com.novelah.page.bookTag.BookTagVM.this
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.Empty
                r6.setDataState(r0)
            L89:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookTag.BookTagVM.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookTag.BookTagVM$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookTag.BookTagVM$initData$2", f = "BookTagVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookTagVM.this.new AnonymousClass2(continuation);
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
                BookTagVM.this.setDataState(DataState.Error);
                BookTagVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookTagRepository bookTagRepository_delegate$lambda$0() {
        return new BookTagRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookTagRepository getBookTagRepository() {
        return (BookTagRepository) this.bookTagRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<BookTagResp> getVmBookTagResp() {
        return this.vmBookTagResp;
    }

    public final void initData(@NotNull String labelId) {
        Intrinsics.checkNotNullParameter(labelId, "labelId");
        launch(new AnonymousClass1(labelId, null), new AnonymousClass2(null));
    }
}
