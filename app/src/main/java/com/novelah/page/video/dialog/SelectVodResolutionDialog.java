package com.novelah.page.video.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.PlayletUrl;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogSelectResolutionLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LoginUtil;
import com.novelah.util.xpopUp.PopupBuilder;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0002)*B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\"\u001a\u00020#H\u0014J\b\u0010$\u001a\u00020%H\u0014J\b\u0010&\u001a\u00020%H\u0014J\b\u0010'\u001a\u00020#H\u0014J\b\u0010(\u001a\u00020#H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/novelah/page/video/dialog/SelectVodResolutionDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "resolutions", "", "Lcom/novelah/net/response/PlayletUrl;", "currentResolution", "playletId", "", "playletEpisodesId", "selectResolutionCallBack", "Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;", "<init>", "(Landroid/app/Activity;Ljava/util/List;Lcom/novelah/net/response/PlayletUrl;JJLcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;)V", "getContext", "()Landroid/app/Activity;", "getResolutions", "()Ljava/util/List;", "setResolutions", "(Ljava/util/List;)V", "getCurrentResolution", "()Lcom/novelah/net/response/PlayletUrl;", "setCurrentResolution", "(Lcom/novelah/net/response/PlayletUrl;)V", "getPlayletId", "()J", "getPlayletEpisodesId", "getSelectResolutionCallBack", "()Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;", "setSelectResolutionCallBack", "(Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;)V", "binding", "Lcom/novelah/storyon/databinding/DialogSelectResolutionLayoutBinding;", "onCreate", "", "getMaxHeight", "", "getImplLayoutId", "onShow", "onDismiss", "SelectVodResolutionCallBack", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectVodResolutionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectVodResolutionDialog.kt\ncom/novelah/page/video/dialog/SelectVodResolutionDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,155:1\n10#2,2:156\n10#2,2:158\n243#3,6:160\n*S KotlinDebug\n*F\n+ 1 SelectVodResolutionDialog.kt\ncom/novelah/page/video/dialog/SelectVodResolutionDialog\n*L\n100#1:156,2\n105#1:158,2\n46#1:160,6\n*E\n"})
public final class SelectVodResolutionDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogSelectResolutionLayoutBinding binding;

    @NotNull
    private final Activity context;

    @NotNull
    private PlayletUrl currentResolution;
    private final long playletEpisodesId;
    private final long playletId;

    @NotNull
    private List<PlayletUrl> resolutions;

    @NotNull
    private SelectVodResolutionCallBack selectResolutionCallBack;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "resolutions", "", "Lcom/novelah/net/response/PlayletUrl;", "currentResolution", "playletId", "", "playletEpisodesId", "selectVodResolutionCallBack", "Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull List<PlayletUrl> resolutions, @NotNull PlayletUrl currentResolution, long playletId, long playletEpisodesId, @NotNull SelectVodResolutionCallBack selectVodResolutionCallBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(resolutions, "resolutions");
            Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
            Intrinsics.checkNotNullParameter(selectVodResolutionCallBack, "selectVodResolutionCallBack");
            if (context.getResources().getConfiguration().orientation == 2) {
                SelectVodResolutionLandDialog.INSTANCE.open(context, resolutions, currentResolution, playletId, playletEpisodesId, selectVodResolutionCallBack);
                return;
            }
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = PopupBuilder.INSTANCE.Builder(context).m2546il(true);
            Boolean bool = Boolean.TRUE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).m2538IiL(Boolean.FALSE).ILil(new SelectVodResolutionDialog(context, resolutions, currentResolution, playletId, playletEpisodesId, selectVodResolutionCallBack)).show();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/novelah/page/video/dialog/SelectVodResolutionDialog$SelectVodResolutionCallBack;", "", "selectVodResolution", "", "selResolution", "Lcom/novelah/net/response/PlayletUrl;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SelectVodResolutionCallBack {
        void selectVodResolution(@NotNull PlayletUrl selResolution);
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
        return R$layout.dialog_select_resolution_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectVodResolutionDialog(@NotNull Activity context, @NotNull List<PlayletUrl> resolutions, @NotNull PlayletUrl currentResolution, long j, long j2, @NotNull SelectVodResolutionCallBack selectResolutionCallBack) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resolutions, "resolutions");
        Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
        Intrinsics.checkNotNullParameter(selectResolutionCallBack, "selectResolutionCallBack");
        this.context = context;
        this.resolutions = resolutions;
        this.currentResolution = currentResolution;
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.selectResolutionCallBack = selectResolutionCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(final SelectVodResolutionDialog selectVodResolutionDialog, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zIsInterface = Modifier.isInterface(PlayletUrl.class.getModifiers());
        final int i = R$layout.item_resolution_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(PlayletUrl.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.SelectVodResolutionDialog$onCreate$lambda$2$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(PlayletUrl.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.video.dialog.SelectVodResolutionDialog$onCreate$lambda$2$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.video.dialog.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectVodResolutionDialog.onCreate$lambda$2$lambda$1(this.f10006ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final Unit onCreate$lambda$2$lambda$1(final SelectVodResolutionDialog selectVodResolutionDialog, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = onBind.getModel();
        TextView textView = (TextView) onBind.findView(R$id.tv_resolution);
        textView.setText(((PlayletUrl) objectRef.element).getEpisodesQuality());
        textView.setBackground(ContextCompat.getDrawable(onBind.getContext(), Intrinsics.areEqual(objectRef.element, selectVodResolutionDialog.currentResolution) ? R$drawable.bg_resolution_select : R$drawable.bg_resolution_select_no));
        textView.setTextColor(ContextCompat.getColor(onBind.getContext(), Intrinsics.areEqual(objectRef.element, selectVodResolutionDialog.currentResolution) ? 2131100058 : 2131099907));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectVodResolutionDialog.onCreate$lambda$2$lambda$1$lambda$0(this.f10001ill, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$2$lambda$1$lambda$0(SelectVodResolutionDialog selectVodResolutionDialog, Ref.ObjectRef objectRef, View view) {
        if (Intrinsics.areEqual(selectVodResolutionDialog.currentResolution, objectRef.element)) {
            return;
        }
        selectVodResolutionDialog.selectResolutionCallBack.selectVodResolution((PlayletUrl) objectRef.element);
        selectVodResolutionDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(SelectVodResolutionDialog selectVodResolutionDialog, View view) {
        if (LoginUtil.INSTANCE.isLogin(selectVodResolutionDialog.context)) {
            selectVodResolutionDialog.dismiss();
            Activity activity = selectVodResolutionDialog.context;
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, AbstractC0675.ILil(MainConstant.APP_H5_REPORT_AN_INTERMEDIATE_PAGE) + "novelId=" + selectVodResolutionDialog.playletId + "&novelChapter=" + selectVodResolutionDialog.playletEpisodesId + "&complaintType=playlet_complaint&"));
        }
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @NotNull
    public final PlayletUrl getCurrentResolution() {
        return this.currentResolution;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7383llL1ii(this.context) * 0.8f);
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @NotNull
    public final List<PlayletUrl> getResolutions() {
        return this.resolutions;
    }

    @NotNull
    public final SelectVodResolutionCallBack getSelectResolutionCallBack() {
        return this.selectResolutionCallBack;
    }

    public final void setCurrentResolution(@NotNull PlayletUrl playletUrl) {
        Intrinsics.checkNotNullParameter(playletUrl, "<set-?>");
        this.currentResolution = playletUrl;
    }

    public final void setResolutions(@NotNull List<PlayletUrl> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.resolutions = list;
    }

    public final void setSelectResolutionCallBack(@NotNull SelectVodResolutionCallBack selectVodResolutionCallBack) {
        Intrinsics.checkNotNullParameter(selectVodResolutionCallBack, "<set-?>");
        this.selectResolutionCallBack = selectVodResolutionCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogSelectResolutionLayoutBinding dialogSelectResolutionLayoutBindingBind = DialogSelectResolutionLayoutBinding.bind(getPopupImplView());
        this.binding = dialogSelectResolutionLayoutBindingBind;
        DialogSelectResolutionLayoutBinding dialogSelectResolutionLayoutBinding = null;
        if (dialogSelectResolutionLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogSelectResolutionLayoutBindingBind = null;
        }
        RecyclerView recyclerView = dialogSelectResolutionLayoutBindingBind.f11171;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerUtilsKt.setup(RecyclerUtilsKt.grid$default(recyclerView, 3, 0, false, false, 14, null), new Function2() { // from class: com.novelah.page.video.dialog.IL1Iii
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SelectVodResolutionDialog.onCreate$lambda$2(this.f10003ill, (BindingAdapter) obj, (RecyclerView) obj2);
            }
        }).setModels(this.resolutions);
        DialogSelectResolutionLayoutBinding dialogSelectResolutionLayoutBinding2 = this.binding;
        if (dialogSelectResolutionLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogSelectResolutionLayoutBinding = dialogSelectResolutionLayoutBinding2;
        }
        dialogSelectResolutionLayoutBinding.f11169L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectVodResolutionDialog.onCreate$lambda$3(this.f10005ill, view);
            }
        });
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(1);
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(2);
    }
}
