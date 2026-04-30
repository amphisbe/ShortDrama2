package com.novelah.page.recommend;

import LlIILI.IL1Iii;
import android.app.Activity;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.storyon.R$string;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.recommend.HomeReadMoreDialog$Companion$open$1", f = "HomeReadMoreDialog.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
public final class HomeReadMoreDialog$Companion$open$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $context;
    final /* synthetic */ GuessLikeNovelsResp $item;
    final /* synthetic */ String $novelId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeReadMoreDialog$Companion$open$1(Activity activity, String str, GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super HomeReadMoreDialog$Companion$open$1> continuation) {
        super(2, continuation);
        this.$context = activity;
        this.$novelId = str;
        this.$item = guessLikeNovelsResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeReadMoreDialog$Companion$open$1(this.$context, this.$novelId, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeReadMoreDialog$Companion$open$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            HomeReadMoreDialog$Companion$open$1$bean$1 homeReadMoreDialog$Companion$open$1$bean$1 = new HomeReadMoreDialog$Companion$open$1$bean$1(this.$novelId, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, homeReadMoreDialog$Companion$open$1$bean$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GetNovelShareUrlResp getNovelShareUrlResp = (GetNovelShareUrlResp) obj;
        if (getNovelShareUrlResp != null) {
            if (getNovelShareUrlResp.originList.size() > 4) {
                getNovelShareUrlResp.originList = getNovelShareUrlResp.originList.subList(0, 4);
            }
            int size = getNovelShareUrlResp.originList.size();
            if (2 <= size && size < 4) {
                while (getNovelShareUrlResp.originList.size() < 4) {
                    getNovelShareUrlResp.originList.add(new GetNovelShareUrlResp.Origin("", "", ""));
                }
            }
            getNovelShareUrlResp.originList.add(new GetNovelShareUrlResp.Origin("", MainConstant.Share_DisLike, this.$context.getResources().getString(R$string.no_interested)));
            getNovelShareUrlResp.originList.add(new GetNovelShareUrlResp.Origin("", MainConstant.ARTICLEREPORT, this.$context.getResources().getString(R$string.article_complain)));
            new IL1Iii.C0067IL1Iii(this.$context).ILil(new HomeReadMoreDialog(this.$context, this.$novelId, getNovelShareUrlResp, this.$item)).show();
        }
        return Unit.INSTANCE;
    }
}
