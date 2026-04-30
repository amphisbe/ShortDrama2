package com.novelah.page.video.dialog.comment;

import android.text.Editable;
import android.widget.EditText;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.AddCommentReq;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentEditDialog$sendComment$2$bean$1", f = "PlayLetCommentEditDialog.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {})
public final class PlayLetCommentEditDialog$sendComment$2$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ PlayLetCommentEditDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayLetCommentEditDialog$sendComment$2$bean$1(PlayLetCommentEditDialog playLetCommentEditDialog, Continuation<? super PlayLetCommentEditDialog$sendComment$2$bean$1> continuation) {
        super(2, continuation);
        this.this$0 = playLetCommentEditDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayLetCommentEditDialog$sendComment$2$bean$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((PlayLetCommentEditDialog$sendComment$2$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Editable text;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                long playletId = this.this$0.getPlayletId();
                long playletEpisodesId = this.this$0.getPlayletEpisodesId();
                EditText editText = this.this$0.et_comment_content;
                if (editText != null) {
                    text = editText.getText();
                } else {
                    text = null;
                }
                AddCommentReq addCommentReq = new AddCommentReq(playletId, playletEpisodesId, String.valueOf(text));
                this.label = 1;
                obj = apiService.addComment(addCommentReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (String) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return JavaToKotlinNet.ServiceFail;
        }
    }
}
