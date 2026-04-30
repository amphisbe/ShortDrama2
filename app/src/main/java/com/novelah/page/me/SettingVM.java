package com.novelah.page.me;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.CheckVersionReq;
import com.novelah.net.request.GetMyPageMenuReq;
import com.novelah.net.request.SubscriptionSwitchReq;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetMyPageMenuItemBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/novelah/page/me/SettingVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "meRepository", "Lcom/novelah/page/me/MeRepository;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "vmMenuBeans", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "getVmMenuBeans", "()Landroidx/lifecycle/MutableLiveData;", "vmVersionInfo", "Lcom/novelah/net/response/CheckVersionRes;", "getVmVersionInfo", "getMenuBeans", "", "checkVersion", "OpenOrCloseSub", "subscribeState", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.IIi丨丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SettingVM.meRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<GetMyPageMenuItemBean>> vmMenuBeans = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<CheckVersionRes> vmVersionInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.me.SettingVM$OpenOrCloseSub$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.SettingVM$OpenOrCloseSub$1", f = "SettingVM.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $subscribeState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$subscribeState = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingVM.this.new AnonymousClass1(this.$subscribeState, continuation);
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
                MeRepository meRepository = SettingVM.this.getMeRepository();
                SubscriptionSwitchReq subscriptionSwitchReq = new SubscriptionSwitchReq("", this.$subscribeState);
                this.label = 1;
                if (meRepository.subscriptionSwitch(subscriptionSwitchReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.SettingVM$checkVersion$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.SettingVM$checkVersion$1", f = "SettingVM.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28511 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28511(Continuation<? super C28511> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingVM.this.new C28511(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28511) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = SettingVM.this.getMeRepository();
                CheckVersionReq checkVersionReq = new CheckVersionReq();
                this.label = 1;
                obj = meRepository.checkVersion(checkVersionReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CheckVersionRes checkVersionRes = (CheckVersionRes) obj;
            if (checkVersionRes != null) {
                SettingVM.this.getVmVersionInfo().setValue(checkVersionRes);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.SettingVM$getMenuBeans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.SettingVM$getMenuBeans$1", f = "SettingVM.kt", i = {0}, l = {28}, m = "invokeSuspend", n = {"beans"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSettingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingVM.kt\ncom/novelah/page/me/SettingVM$getMenuBeans$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class C28521 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28521(Continuation<? super C28521> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingVM.this.new C28521(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28521) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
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
                SettingVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                MeRepository meRepository = SettingVM.this.getMeRepository();
                GetMyPageMenuReq getMyPageMenuReq = new GetMyPageMenuReq("2", "2");
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object menuBeans = meRepository.getMenuBeans(getMyPageMenuReq, this);
                if (menuBeans == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = menuBeans;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((List) objectRef2.element) != null) {
                SettingVM settingVM = SettingVM.this;
                settingVM.setDataState(DataState.ShowContent);
                settingVM.setLoadMoreStatus(false);
                MutableLiveData<List<GetMyPageMenuItemBean>> vmMenuBeans = settingVM.getVmMenuBeans();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) objectRef2.element);
                vmMenuBeans.setValue(arrayList);
            }
            SettingVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.SettingVM$getMenuBeans$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.SettingVM$getMenuBeans$2", f = "SettingVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingVM.this.new AnonymousClass2(continuation);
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
                SettingVM.this.setRefreshState(false);
                SettingVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeRepository getMeRepository() {
        return (MeRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$0() {
        return new MeRepository();
    }

    public final void OpenOrCloseSub(int subscribeState) {
        BaseViewModel.launch$default(this, new AnonymousClass1(subscribeState, null), null, 2, null);
    }

    public final void checkVersion() {
        BaseViewModel.launch$default(this, new C28511(null), null, 2, null);
    }

    public final void getMenuBeans() {
        launch(new C28521(null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<List<GetMyPageMenuItemBean>> getVmMenuBeans() {
        return this.vmMenuBeans;
    }

    @NotNull
    public final MutableLiveData<CheckVersionRes> getVmVersionInfo() {
        return this.vmVersionInfo;
    }
}
