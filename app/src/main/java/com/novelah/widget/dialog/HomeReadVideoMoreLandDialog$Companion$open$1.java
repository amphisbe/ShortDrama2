package com.novelah.widget.dialog;

import android.app.Activity;
import com.lxj.xpopup.enums.PopupPosition;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.util.xpopUp.PopupBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.dialog.HomeReadVideoMoreLandDialog$Companion$open$1", f = "HomeReadVideoMoreLandDialog.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
public final class HomeReadVideoMoreLandDialog$Companion$open$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ long $playletEpisodesId;
    final /* synthetic */ long $playletId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeReadVideoMoreLandDialog$Companion$open$1(Activity activity, long j, long j2, Continuation<? super HomeReadVideoMoreLandDialog$Companion$open$1> continuation) {
        super(2, continuation);
        this.$context = activity;
        this.$playletId = j;
        this.$playletEpisodesId = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeReadVideoMoreLandDialog$Companion$open$1(this.$context, this.$playletId, this.$playletEpisodesId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeReadVideoMoreLandDialog$Companion$open$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            CoroutineDispatcher io2 = Dispatchers.getIO();
            HomeReadVideoMoreLandDialog$Companion$open$1$bean$1 homeReadVideoMoreLandDialog$Companion$open$1$bean$1 = new HomeReadVideoMoreLandDialog$Companion$open$1$bean$1(this.$playletId, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, homeReadVideoMoreLandDialog$Companion$open$1$bean$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GetNovelShareUrlResp getNovelShareUrlResp = (GetNovelShareUrlResp) obj;
        if (getNovelShareUrlResp != null) {
            if (getNovelShareUrlResp.originList.size() >= 4) {
                getNovelShareUrlResp.originList = getNovelShareUrlResp.originList.subList(0, 4);
            }
            int size = getNovelShareUrlResp.originList.size();
            if (2 <= size && size < 4) {
                while (getNovelShareUrlResp.originList.size() < 4) {
                    getNovelShareUrlResp.originList.add(new GetNovelShareUrlResp.Origin("", "", ""));
                }
            }
            PopupBuilder.INSTANCE.Builder(this.$context).m2546il(true).m2544llL1ii(PopupPosition.Right).ILil(new HomeReadVideoMoreLandDialog(this.$context, this.$playletId, getNovelShareUrlResp, this.$playletEpisodesId)).show();
        }
        return Unit.INSTANCE;
    }
}
