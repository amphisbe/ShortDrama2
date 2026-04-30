package com.novelah.page.video.dialog.comment;

import LlIILI.IL1Iii;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.adapter.VP2Adapter;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogPlayletCommentLayoutBinding;
import com.novelah.util.xpopUp.PopupBuilder;
import com.novelah.widget.dialog.BaseBottomPopupView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001'B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020#H\u0014J\b\u0010$\u001a\u00020!H\u0014J\b\u0010%\u001a\u00020#H\u0014J\b\u0010&\u001a\u00020!H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentDiaolg;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroidx/fragment/app/FragmentActivity;", "playletId", "", "playletEpisodesId", "<init>", "(Landroidx/fragment/app/FragmentActivity;JJ)V", "getContext", "()Landroidx/fragment/app/FragmentActivity;", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "binding", "Lcom/novelah/storyon/databinding/DialogPlayletCommentLayoutBinding;", "fragments", "", "Landroidx/fragment/app/Fragment;", "getFragments", "()Ljava/util/List;", "setFragments", "(Ljava/util/List;)V", "adapter", "Lcom/novelah/adapter/VP2Adapter;", "getAdapter", "()Lcom/novelah/adapter/VP2Adapter;", "setAdapter", "(Lcom/novelah/adapter/VP2Adapter;)V", "onCreate", "", "getImplLayoutId", "", "onShow", "getPopupHeight", "onDismiss", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayLetCommentDiaolg.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayLetCommentDiaolg.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentDiaolg\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,85:1\n10#2,2:86\n10#2,2:88\n*S KotlinDebug\n*F\n+ 1 PlayLetCommentDiaolg.kt\ncom/novelah/page/video/dialog/comment/PlayLetCommentDiaolg\n*L\n54#1:86,2\n63#1:88,2\n*E\n"})
public final class PlayLetCommentDiaolg extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public VP2Adapter adapter;
    private DialogPlayletCommentLayoutBinding binding;

    @NotNull
    private final FragmentActivity context;

    @NotNull
    private List<Fragment> fragments;
    private long playletEpisodesId;
    private long playletId;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/video/dialog/comment/PlayLetCommentDiaolg$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroidx/fragment/app/FragmentActivity;", "playletId", "", "playletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull FragmentActivity context, long playletId, long playletEpisodesId) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = PopupBuilder.INSTANCE.Builder(context).m2546il(true);
            Boolean bool = Boolean.TRUE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).m2542lIiI(Boolean.FALSE).ILil(new PlayLetCommentDiaolg(context, playletId, playletEpisodesId)).show();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_playlet_comment_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayLetCommentDiaolg(@NotNull FragmentActivity context, long j, long j2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.fragments = new ArrayList();
    }

    @NotNull
    public final VP2Adapter getAdapter() {
        VP2Adapter vP2Adapter = this.adapter;
        if (vP2Adapter != null) {
            return vP2Adapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @Override // android.view.View
    @NotNull
    public final FragmentActivity getContext() {
        return this.context;
    }

    @NotNull
    public final List<Fragment> getFragments() {
        return this.fragments;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final void setAdapter(@NotNull VP2Adapter vP2Adapter) {
        Intrinsics.checkNotNullParameter(vP2Adapter, "<set-?>");
        this.adapter = vP2Adapter;
    }

    public final void setFragments(@NotNull List<Fragment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fragments = list;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupHeight() {
        return (int) (lLi1LL.m7383llL1ii(getContext()) * 0.6f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.binding = DialogPlayletCommentLayoutBinding.bind(getPopupContentView());
        setAdapter(new VP2Adapter(this.context, this.fragments));
        DialogPlayletCommentLayoutBinding dialogPlayletCommentLayoutBinding = this.binding;
        DialogPlayletCommentLayoutBinding dialogPlayletCommentLayoutBinding2 = null;
        if (dialogPlayletCommentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogPlayletCommentLayoutBinding = null;
        }
        dialogPlayletCommentLayoutBinding.f11027LlIl.setAdapter(getAdapter());
        this.fragments.add(PlayLetCommentFragment.INSTANCE.getInstance(this.playletId, this.playletEpisodesId));
        getAdapter().notifyDataSetChanged();
        DialogPlayletCommentLayoutBinding dialogPlayletCommentLayoutBinding3 = this.binding;
        if (dialogPlayletCommentLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogPlayletCommentLayoutBinding2 = dialogPlayletCommentLayoutBinding3;
        }
        dialogPlayletCommentLayoutBinding2.f11029.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10015ill.dismiss();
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
