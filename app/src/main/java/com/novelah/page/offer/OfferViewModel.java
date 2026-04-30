package com.novelah.page.offer;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.request.RecordingReq;
import com.novelah.net.request.SaveOfferwallOperateInfoReq;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/novelah/page/offer/OfferViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "offerRepository", "Lcom/novelah/page/offer/OfferRepository;", "getOfferRepository", "()Lcom/novelah/page/offer/OfferRepository;", "offerRepository$delegate", "Lkotlin/Lazy;", "vmTomeOut", "Landroidx/lifecycle/MutableLiveData;", "", "getVmTomeOut", "()Landroidx/lifecycle/MutableLiveData;", "showLoading", "", "recording", "offerwallType", "", "timeOut", "saveOfferWallOperateInfo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: offerRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offerRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.offer.ILL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OfferViewModel.offerRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<Boolean> vmTomeOut = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.offer.OfferViewModel$recording$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offer.OfferViewModel$recording$1", f = "OfferViewModel.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $offerwallType;
        final /* synthetic */ boolean $timeOut;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$offerwallType = str;
            this.$timeOut = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferViewModel.this.new AnonymousClass1(this.$offerwallType, this.$timeOut, continuation);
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
                OfferViewModel.this.setDataState(DataState.Error);
                OfferRepository offerRepository = OfferViewModel.this.getOfferRepository();
                RecordingReq recordingReq = new RecordingReq(this.$offerwallType, MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, ""), this.$timeOut);
                this.label = 1;
                if (offerRepository.recording(recordingReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offer.OfferViewModel$saveOfferWallOperateInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offer.OfferViewModel$saveOfferWallOperateInfo$1", f = "OfferViewModel.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29081 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $offerwallType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29081(String str, Continuation<? super C29081> continuation) {
            super(1, continuation);
            this.$offerwallType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferViewModel.this.new C29081(this.$offerwallType, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29081) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                OfferRepository offerRepository = OfferViewModel.this.getOfferRepository();
                SaveOfferwallOperateInfoReq saveOfferwallOperateInfoReq = new SaveOfferwallOperateInfoReq(this.$offerwallType, MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, ""));
                this.label = 1;
                if (offerRepository.saveOfferwallOperateInfo(saveOfferwallOperateInfoReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offer.OfferViewModel$showLoading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offer.OfferViewModel$showLoading$1", f = "OfferViewModel.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29091 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C29091(Continuation<? super C29091> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferViewModel.this.new C29091(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29091) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                OfferViewModel.this.setDataState(DataState.Loading);
                this.label = 1;
                if (DelayKt.delay(15000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            OfferViewModel.this.setDataState(DataState.Error);
            OfferViewModel.this.getVmTomeOut().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OfferRepository getOfferRepository() {
        return (OfferRepository) this.offerRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferRepository offerRepository_delegate$lambda$0() {
        return new OfferRepository();
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmTomeOut() {
        return this.vmTomeOut;
    }

    public final void recording(@NotNull String offerwallType, boolean timeOut) {
        Intrinsics.checkNotNullParameter(offerwallType, "offerwallType");
        BaseViewModel.launch$default(this, new AnonymousClass1(offerwallType, timeOut, null), null, 2, null);
    }

    public final void saveOfferWallOperateInfo(@NotNull String offerwallType) {
        Intrinsics.checkNotNullParameter(offerwallType, "offerwallType");
        BaseViewModel.launch$default(this, new C29081(offerwallType, null), null, 2, null);
    }

    public final void showLoading() {
        BaseViewModel.launch$default(this, new C29091(null), null, 2, null);
    }
}
