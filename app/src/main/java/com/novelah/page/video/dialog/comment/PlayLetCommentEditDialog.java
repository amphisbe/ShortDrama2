package com.novelah.page.video.dialog.comment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.page.read.commentAndErrorDialog.i1;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.util.KeyboardUtils;
import com.novelah.util.LLL;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0016\u0010\u0013J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001a\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentEditDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", "Landroid/app/Activity;", AdminPermission.CONTEXT, "", "playletId", "playletEpisodesId", "", "commentStr", "Lcom/novelah/page/read/commentAndErrorDialog/i1;", "listener", "<init>", "(Landroid/app/Activity;JJLjava/lang/String;Lcom/novelah/page/read/commentAndErrorDialog/i1;)V", "", "setSendColor", "()V", "sendComment", "", "getImplLayoutId", "()I", "onDismiss", "getMaxWidth", "getMaxHeight", "Lcom/lxj/xpopup/core/BasePopupView;", "show", "()Lcom/lxj/xpopup/core/BasePopupView;", "onCreate", "J", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "Ljava/lang/String;", "getCommentStr", "()Ljava/lang/String;", "setCommentStr", "(Ljava/lang/String;)V", "Lcom/novelah/page/read/commentAndErrorDialog/i1;", "getListener", "()Lcom/novelah/page/read/commentAndErrorDialog/i1;", "mContext", "Landroid/app/Activity;", "Landroid/widget/TextView;", "tv_user_protocol", "Landroid/widget/TextView;", "tv_send", "Landroid/widget/RelativeLayout;", "rl_root", "Landroid/widget/RelativeLayout;", "rl_comment", "Landroid/widget/EditText;", "et_comment_content", "Landroid/widget/EditText;", "Landroid/widget/ImageView;", "iv_edit", "Landroid/widget/ImageView;", "", "canSendMsg", "Z", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayLetCommentEditDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayLetCommentEditDialog.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentEditDialog\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,194:1\n108#2:195\n80#2,22:196\n108#2:218\n80#2,22:219\n*S KotlinDebug\n*F\n+ 1 PlayLetCommentEditDialog.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentEditDialog\n*L\n105#1:195\n105#1:196,22\n166#1:218\n166#1:219,22\n*E\n"})
public final class PlayLetCommentEditDialog extends BaseBottomPopupView {
    private boolean canSendMsg;

    @NotNull
    private String commentStr;

    @Nullable
    private EditText et_comment_content;

    @Nullable
    private ImageView iv_edit;

    @Nullable
    private final i1 listener;

    @NotNull
    private final Activity mContext;
    private long playletEpisodesId;
    private long playletId;

    @Nullable
    private RelativeLayout rl_comment;

    @Nullable
    private RelativeLayout rl_root;

    @Nullable
    private TextView tv_send;

    @Nullable
    private TextView tv_user_protocol;

    /* JADX INFO: renamed from: com.novelah.page.video.dialog.comment.PlayLetCommentEditDialog$sendComment$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.dialog.comment.PlayLetCommentEditDialog$sendComment$2", f = "PlayLetCommentEditDialog.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PlayLetCommentEditDialog.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                PlayLetCommentEditDialog$sendComment$2$bean$1 playLetCommentEditDialog$sendComment$2$bean$1 = new PlayLetCommentEditDialog$sendComment$2$bean$1(PlayLetCommentEditDialog.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, playLetCommentEditDialog$sendComment$2$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!Intrinsics.areEqual((String) obj, JavaToKotlinNet.ServiceFail)) {
                PlayLetCommentEditDialog.this.canSendMsg = true;
                EditText editText = PlayLetCommentEditDialog.this.et_comment_content;
                Intrinsics.checkNotNull(editText);
                editText.setText("");
                PlayLetCommentEditDialog.this.dismiss();
                i1 listener = PlayLetCommentEditDialog.this.getListener();
                if (listener != null) {
                    listener.commitSuccess();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_playlet_comment_edit_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayLetCommentEditDialog(@NotNull Activity context, long j, long j2, @NotNull String commentStr, @Nullable i1 i1Var) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commentStr, "commentStr");
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.commentStr = commentStr;
        this.listener = i1Var;
        this.mContext = context;
        this.canSendMsg = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(PlayLetCommentEditDialog playLetCommentEditDialog) {
        EditText editText = playLetCommentEditDialog.et_comment_content;
        Intrinsics.checkNotNull(editText);
        KeyboardUtils.ILil(editText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(PlayLetCommentEditDialog playLetCommentEditDialog, View view) {
        Activity activity = playLetCommentEditDialog.mContext;
        H5Activity.Companion companion = H5Activity.INSTANCE;
        Context context = playLetCommentEditDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, companion.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_COMMENT_FORBIDDEN)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendComment() {
        EditText editText = this.et_comment_content;
        String strValueOf = String.valueOf(editText != null ? editText.getText() : null);
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strValueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (strValueOf.subSequence(i, length + 1).toString().length() != 0 && this.canSendMsg) {
            this.canSendMsg = false;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSendColor() {
        EditText editText = this.et_comment_content;
        Intrinsics.checkNotNull(editText);
        if (editText.getText().toString().length() == 0) {
            if (ReadSettingUtil.INSTANCE.isDay()) {
                TextView textView = this.tv_send;
                Intrinsics.checkNotNull(textView);
                Activity activity = this.mContext;
                Intrinsics.checkNotNull(activity);
                textView.setTextColor(activity.getResources().getColor(2131101285));
                TextView textView2 = this.tv_send;
                Intrinsics.checkNotNull(textView2);
                textView2.setBackgroundResource(R$drawable.button_gray_5);
                return;
            }
            TextView textView3 = this.tv_send;
            Intrinsics.checkNotNull(textView3);
            Activity activity2 = this.mContext;
            Intrinsics.checkNotNull(activity2);
            textView3.setTextColor(activity2.getResources().getColor(2131100069));
            TextView textView4 = this.tv_send;
            Intrinsics.checkNotNull(textView4);
            textView4.setBackgroundResource(R$drawable.button_gray_5_night);
            return;
        }
        if (ReadSettingUtil.INSTANCE.isDay()) {
            TextView textView5 = this.tv_send;
            Intrinsics.checkNotNull(textView5);
            Activity activity3 = this.mContext;
            Intrinsics.checkNotNull(activity3);
            textView5.setTextColor(activity3.getResources().getColor(2131101285));
            TextView textView6 = this.tv_send;
            Intrinsics.checkNotNull(textView6);
            textView6.setBackgroundResource(R$drawable.button_green_5);
            return;
        }
        TextView textView7 = this.tv_send;
        Intrinsics.checkNotNull(textView7);
        Activity activity4 = this.mContext;
        Intrinsics.checkNotNull(activity4);
        textView7.setTextColor(activity4.getResources().getColor(2131099939));
        TextView textView8 = this.tv_send;
        Intrinsics.checkNotNull(textView8);
        textView8.setBackgroundResource(R$drawable.button_green_5_night);
    }

    @NotNull
    public final String getCommentStr() {
        return this.commentStr;
    }

    @Nullable
    public final i1 getListener() {
        return this.listener;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        EditText editText = this.et_comment_content;
        if (editText != null) {
            KeyboardUtils.IL1Iii(editText);
            i1 i1Var = this.listener;
            if (i1Var != null) {
                i1Var.saveComment(editText.getText().toString());
            }
        }
        super.onDismiss();
    }

    public final void setCommentStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentStr = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        Activity activity = this.mContext;
        if (activity == null || activity.isDestroyed() || this.mContext.isFinishing()) {
            return null;
        }
        return super.show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        int i;
        boolean z;
        super.onCreate();
        if (this.playletId != 0 && this.playletEpisodesId != 0) {
            this.tv_user_protocol = (TextView) findViewById(R$id.tv_user_protocol);
            this.rl_root = (RelativeLayout) findViewById(R$id.rl_root);
            this.rl_comment = (RelativeLayout) findViewById(R$id.rl_comment);
            this.tv_send = (TextView) findViewById(R$id.tv_send);
            this.et_comment_content = (EditText) findViewById(R$id.et_comment_content);
            this.iv_edit = (ImageView) findViewById(R$id.iv_edit);
            this.handler.postDelayed(new Runnable() { // from class: com.novelah.page.video.dialog.comment.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    PlayLetCommentEditDialog.onCreate$lambda$1(this.f10019ill);
                }
            }, 10L);
            RelativeLayout relativeLayout = this.rl_root;
            if (relativeLayout != null) {
                Activity activity = this.mContext;
                Intrinsics.checkNotNull(activity);
                relativeLayout.setBackgroundColor(activity.getResources().getColor(2131101285));
            }
            TextView textView = this.tv_user_protocol;
            if (textView != null) {
                textView.setTextColor(this.mContext.getResources().getColor(2131099924));
            }
            RelativeLayout relativeLayout2 = this.rl_comment;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(R$drawable.bg_playlet_comment_edit);
            }
            EditText editText = this.et_comment_content;
            if (editText != null) {
                editText.setHighlightColor(this.mContext.getResources().getColor(2131100005));
            }
            ImageView imageView = this.iv_edit;
            if (imageView != null) {
                imageView.setImageResource(R$drawable.icon_playlet_comment_edit);
            }
            String str = this.commentStr;
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i2, length + 1).toString().length() > 0) {
                EditText editText2 = this.et_comment_content;
                if (editText2 != null) {
                    editText2.setText(this.commentStr);
                }
                EditText editText3 = this.et_comment_content;
                if (editText3 != null) {
                    Intrinsics.checkNotNull(editText3);
                    editText3.setSelection(editText3.getText().toString().length());
                }
            }
            TextView textView2 = this.tv_send;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.I1I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f10014ill.sendComment();
                    }
                });
            }
            EditText editText4 = this.et_comment_content;
            if (editText4 != null) {
                editText4.addTextChangedListener(new TextWatcher() { // from class: com.novelah.page.video.dialog.comment.PlayLetCommentEditDialog.onCreate.4
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        PlayLetCommentEditDialog.this.setSendColor();
                    }
                });
            }
            TextView textView3 = this.tv_user_protocol;
            p251l.I1I i1i = new p251l.I1I(getContext(), new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayLetCommentEditDialog.onCreate$lambda$4(this.f10022ill, view);
                }
            });
            AppUtils appUtils = AppUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String string = appUtils.getString(context, R$string.note_please_follow);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LLL.m8530IL(textView3, i1i, string, appUtils.getString(context2, R$string.community_policy_word));
            setSendColor();
            return;
        }
        dismiss();
    }
}
