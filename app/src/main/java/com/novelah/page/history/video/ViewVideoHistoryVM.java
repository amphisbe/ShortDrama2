package com.novelah.page.history.video;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.BatchDeletePlayletReadRecordReq;
import com.novelah.net.request.ListShortPlaysHistoryReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0006\u0010\u0019\u001a\u00020\u0017J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001e\u001a\u00020\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/novelah/page/history/video/ViewVideoHistoryVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "viewVideoHistoryRepository", "Lcom/novelah/page/history/video/ViewVideoHistoryRepository;", "getViewVideoHistoryRepository", "()Lcom/novelah/page/history/video/ViewVideoHistoryRepository;", "viewVideoHistoryRepository$delegate", "Lkotlin/Lazy;", "myReadHistoryBeanList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/ShortVideoPlay;", "getMyReadHistoryBeanList", "()Landroidx/lifecycle/MutableLiveData;", "vmShowSelectState", "", "getVmShowSelectState", "pageIndex", "", "pageSize", "initData", "", "getMyReadHistory", "loadMore", "addMyCollect", "playletId", "", "removePlayletFavorites", "batchDeletePlayletReadRecord", "playletIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewVideoHistoryVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: viewVideoHistoryRepository$delegate, reason: from kotlin metadata */
    private final Lazy viewVideoHistoryRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.history.video.lIi丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ViewVideoHistoryVM.viewVideoHistoryRepository_delegate$lambda$0();
        }
    });
    private final MutableLiveData<List<ShortVideoPlay>> myReadHistoryBeanList = new MutableLiveData<>();
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$addMyCollect$1", f = "ViewVideoHistoryVM.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$playletId, continuation);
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
                AddPlayletFavoritesReq addPlayletFavoritesReq = new AddPlayletFavoritesReq(this.$playletId);
                this.label = 1;
                obj = apiService.addPlayletFavorites(addPlayletFavoritesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$batchDeletePlayletReadRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$batchDeletePlayletReadRecord$1", f = "ViewVideoHistoryVM.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27741 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $playletIdList;
        int label;
        final /* synthetic */ ViewVideoHistoryVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27741(List<Long> list, ViewVideoHistoryVM viewVideoHistoryVM, Continuation<? super C27741> continuation) {
            super(1, continuation);
            this.$playletIdList = list;
            this.this$0 = viewVideoHistoryVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27741(this.$playletIdList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27741) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BatchDeletePlayletReadRecordReq batchDeletePlayletReadRecordReq = new BatchDeletePlayletReadRecordReq(this.$playletIdList);
                this.label = 1;
                obj = apiService.batchDeletePlayletReadRecord(batchDeletePlayletReadRecordReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmShowSelectState().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$getMyReadHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$getMyReadHistory$1", f = "ViewVideoHistoryVM.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C27761 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27761(Continuation<? super C27761> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewVideoHistoryVM.this.new C27761(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            List<ShortVideoPlay> list = null;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ViewVideoHistoryRepository viewVideoHistoryRepository = ViewVideoHistoryVM.this.getViewVideoHistoryRepository();
                ListShortPlaysHistoryReq listShortPlaysHistoryReq = new ListShortPlaysHistoryReq(ViewVideoHistoryVM.this.pageIndex, 0, 2, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objListShortPlaysHistory = viewVideoHistoryRepository.listShortPlaysHistory(listShortPlaysHistoryReq, this);
                if (objListShortPlaysHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objListShortPlaysHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            List<ShortVideoPlay> value = ViewVideoHistoryVM.this.getMyReadHistoryBeanList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (!value.isEmpty()) {
                list = value;
            }
            if (list != null) {
                ViewVideoHistoryVM viewVideoHistoryVM = ViewVideoHistoryVM.this;
                value.addAll(((ShortVideoListResp) objectRef2.element).getShortSeriesList());
                viewVideoHistoryVM.getMyReadHistoryBeanList().setValue(value);
                if (((ShortVideoListResp) objectRef2.element).getShortSeriesList().size() >= viewVideoHistoryVM.pageSize) {
                    z = true;
                }
                viewVideoHistoryVM.setLoadMoreStatus(z);
            } else {
                ViewVideoHistoryVM.this.setLoadMoreStatus(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$initData$1", f = "ViewVideoHistoryVM.kt", i = {0}, l = {35}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C27781 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27781(Continuation<? super C27781> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewVideoHistoryVM.this.new C27781(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27781) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ViewVideoHistoryVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ViewVideoHistoryRepository viewVideoHistoryRepository = ViewVideoHistoryVM.this.getViewVideoHistoryRepository();
                ListShortPlaysHistoryReq listShortPlaysHistoryReq = new ListShortPlaysHistoryReq(ViewVideoHistoryVM.this.pageIndex, 0, 2, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objListShortPlaysHistory = viewVideoHistoryRepository.listShortPlaysHistory(listShortPlaysHistoryReq, this);
                if (objListShortPlaysHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objListShortPlaysHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            ViewVideoHistoryVM.this.setRefreshState(false);
            T t2 = objectRef2.element;
            ViewVideoHistoryVM viewVideoHistoryVM = ViewVideoHistoryVM.this;
            if (((ShortVideoListResp) t2).getShortSeriesList().isEmpty()) {
                viewVideoHistoryVM.setDataState(DataState.Empty);
            } else {
                viewVideoHistoryVM.setDataState(DataState.ShowContent);
            }
            MutableLiveData<List<ShortVideoPlay>> myReadHistoryBeanList = viewVideoHistoryVM.getMyReadHistoryBeanList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((ShortVideoListResp) objectRef2.element).getShortSeriesList());
            myReadHistoryBeanList.setValue(arrayList);
            if (((ShortVideoListResp) objectRef2.element).getShortSeriesList().size() >= viewVideoHistoryVM.pageSize) {
                z = true;
            }
            viewVideoHistoryVM.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$removePlayletFavorites$1", f = "ViewVideoHistoryVM.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27801 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27801(long j, Continuation<? super C27801> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27801(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27801) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(this.$playletId, null, 2, null);
                this.label = 1;
                obj = apiService.removePlayletFavorites(removePlayletFavoritesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new C27781(null), new C27792(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$addMyCollect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$addMyCollect$2", f = "ViewVideoHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$batchDeletePlayletReadRecord$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$batchDeletePlayletReadRecord$2", f = "ViewVideoHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27752 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27752(Continuation<? super C27752> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewVideoHistoryVM.this.new C27752(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27752) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewVideoHistoryVM.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$getMyReadHistory$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$getMyReadHistory$2", f = "ViewVideoHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27772 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27772(Continuation<? super C27772> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewVideoHistoryVM.this.new C27772(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27772) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewVideoHistoryVM.this.pageIndex--;
                ViewVideoHistoryVM.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.video.ViewVideoHistoryVM$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.video.ViewVideoHistoryVM$initData$2", f = "ViewVideoHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27792 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27792(Continuation<? super C27792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewVideoHistoryVM.this.new C27792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27792) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewVideoHistoryVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void getMyReadHistory() {
        launch(new C27761(null), new C27772(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewVideoHistoryRepository getViewVideoHistoryRepository() {
        return (ViewVideoHistoryRepository) this.viewVideoHistoryRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewVideoHistoryRepository viewVideoHistoryRepository_delegate$lambda$0() {
        return new ViewVideoHistoryRepository();
    }

    public final void addMyCollect(long playletId) {
        launch(new AnonymousClass1(playletId, null), new AnonymousClass2(null));
    }

    public final void batchDeletePlayletReadRecord(List<Long> playletIdList) {
        Intrinsics.checkNotNullParameter(playletIdList, "playletIdList");
        launch(new C27741(playletIdList, this, null), new C27752(null));
    }

    public final MutableLiveData<List<ShortVideoPlay>> getMyReadHistoryBeanList() {
        return this.myReadHistoryBeanList;
    }

    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    public final void loadMore() {
        this.pageIndex++;
        getMyReadHistory();
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C27801(playletId, null), null, 2, null);
    }
}
