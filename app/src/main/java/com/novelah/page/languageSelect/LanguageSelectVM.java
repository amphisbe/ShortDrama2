package com.novelah.page.languageSelect;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.novelah.net.request.GetLanguageListReq;
import com.novelah.net.request.SaveUserNovelLanguageReq;
import com.novelah.net.response.GetLanguageListResp;
import com.novelah.net.response.LanguageBean;
import com.novelah.page.video.LandscapeVideoActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/languageSelect/LanguageSelectVM;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "beans", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/LanguageBean;", "getBeans", "()Landroidx/lifecycle/MutableLiveData;", "saveState", "", "getSaveState", "getLanguageList", "", "saveLanguageList", LandscapeVideoActivity.EXTRA_ITEM, "", "getLanguageListR", "Lcom/novelah/net/response/GetLanguageListResp;", "req", "Lcom/novelah/net/request/GetLanguageListReq;", "(Lcom/novelah/net/request/GetLanguageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLanguageListR", "Lcom/novelah/net/request/SaveUserNovelLanguageReq;", "(Lcom/novelah/net/request/SaveUserNovelLanguageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguageSelectVM extends BaseViewModel {

    @NotNull
    private final MutableLiveData<List<LanguageBean>> beans = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> saveState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$getLanguageList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM$getLanguageList$1", f = "LanguageSelectVM.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nLanguageSelectVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectVM.kt\ncom/novelah/page/languageSelect/LanguageSelectVM$getLanguageList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LanguageSelectVM.this.new AnonymousClass1(continuation);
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
                LanguageSelectVM languageSelectVM = LanguageSelectVM.this;
                GetLanguageListReq getLanguageListReq = new GetLanguageListReq();
                this.label = 1;
                obj = languageSelectVM.getLanguageListR(getLanguageListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetLanguageListResp getLanguageListResp = (GetLanguageListResp) obj;
            if (getLanguageListResp != null) {
                MutableLiveData<List<LanguageBean>> beans = LanguageSelectVM.this.getBeans();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(getLanguageListResp.getLanguageList());
                beans.setValue(arrayList);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$getLanguageListR$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM", f = "LanguageSelectVM.kt", i = {}, l = {43}, m = "getLanguageListR", n = {}, s = {})
    public static final class C28191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28191(Continuation<? super C28191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LanguageSelectVM.this.getLanguageListR(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageList$1", f = "LanguageSelectVM.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28201 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28201(String str, Continuation<? super C28201> continuation) {
            super(1, continuation);
            this.$item = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LanguageSelectVM.this.new C28201(this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28201) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                LanguageSelectVM languageSelectVM = LanguageSelectVM.this;
                SaveUserNovelLanguageReq saveUserNovelLanguageReq = new SaveUserNovelLanguageReq(this.$item);
                this.label = 1;
                if (languageSelectVM.saveLanguageListR(saveUserNovelLanguageReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LanguageSelectVM.this.getSaveState().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageListR$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM", f = "LanguageSelectVM.kt", i = {}, l = {48}, m = "saveLanguageListR", n = {}, s = {})
    public static final class C28221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28221(Continuation<? super C28221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LanguageSelectVM.this.saveLanguageListR(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$getLanguageList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM$getLanguageList$2", f = "LanguageSelectVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LanguageSelectVM.this.new AnonymousClass2(continuation);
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
                LanguageSelectVM.this.getBeans().setValue(new ArrayList());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageList$2", f = "LanguageSelectVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28212 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28212(Continuation<? super C28212> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LanguageSelectVM.this.new C28212(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28212) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LanguageSelectVM.this.getSaveState().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getLanguageListR(com.novelah.net.request.GetLanguageListReq r5, kotlin.coroutines.Continuation<? super com.novelah.net.response.GetLanguageListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.languageSelect.LanguageSelectVM.C28191
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.languageSelect.LanguageSelectVM$getLanguageListR$1 r0 = (com.novelah.page.languageSelect.LanguageSelectVM.C28191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.languageSelect.LanguageSelectVM$getLanguageListR$1 r0 = new com.novelah.page.languageSelect.LanguageSelectVM$getLanguageListR$1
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
            java.lang.Object r6 = r6.getLanguageList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.languageSelect.LanguageSelectVM.getLanguageListR(com.novelah.net.request.GetLanguageListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveLanguageListR(com.novelah.net.request.SaveUserNovelLanguageReq r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.languageSelect.LanguageSelectVM.C28221
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageListR$1 r0 = (com.novelah.page.languageSelect.LanguageSelectVM.C28221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageListR$1 r0 = new com.novelah.page.languageSelect.LanguageSelectVM$saveLanguageListR$1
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
            java.lang.Object r6 = r6.saveNovelLanguage(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.languageSelect.LanguageSelectVM.saveLanguageListR(com.novelah.net.request.SaveUserNovelLanguageReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final MutableLiveData<List<LanguageBean>> getBeans() {
        return this.beans;
    }

    public final void getLanguageList() {
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<Boolean> getSaveState() {
        return this.saveState;
    }

    public final void saveLanguageList(@NotNull String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        launch(new C28201(item, null), new C28212(null));
    }
}
