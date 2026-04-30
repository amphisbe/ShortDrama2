package com.novelah.widget.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/novelah/widget/dialog/SexSelectDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", "Landroid/content/Context;", AdminPermission.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Ll丨ll/I1I;", "sexClickListen", "(Landroid/content/Context;Ll丨ll/I1I;)V", "", "getImplLayoutId", "()I", "", "onCreate", "()V", "getMaxWidth", "mSexClickListen", "Ll丨ll/I1I;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SexSelectDialog extends BaseBottomPopupView {
    private p183lll.I1I mSexClickListen;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SexSelectDialog(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_edit_sex_layout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SexSelectDialog(@NotNull Context context, @NotNull p183lll.I1I sexClickListen) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sexClickListen, "sexClickListen");
        this.mSexClickListen = sexClickListen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(SexSelectDialog sexSelectDialog, View view) {
        p183lll.I1I i1i = sexSelectDialog.mSexClickListen;
        if (i1i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSexClickListen");
            i1i = null;
        }
        i1i.IL1Iii(view, 1);
        sexSelectDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(SexSelectDialog sexSelectDialog, View view) {
        p183lll.I1I i1i = sexSelectDialog.mSexClickListen;
        if (i1i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSexClickListen");
            i1i = null;
        }
        i1i.IL1Iii(view, 2);
        sexSelectDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(SexSelectDialog sexSelectDialog, View view) {
        p183lll.I1I i1i = sexSelectDialog.mSexClickListen;
        if (i1i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSexClickListen");
            i1i = null;
        }
        i1i.IL1Iii(view, 3);
        sexSelectDialog.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        View viewFindViewById = findViewById(R$id.tv_man);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R$id.tv_woman);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = findViewById(R$id.tv_not_show);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ((TextView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨ll丨I11I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SexSelectDialog.onCreate$lambda$0(this.f13683ill, view);
            }
        });
        ((TextView) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.I11II丨i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SexSelectDialog.onCreate$lambda$1(this.f13440ill, view);
            }
        });
        ((TextView) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LL丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SexSelectDialog.onCreate$lambda$2(this.f13503ill, view);
            }
        });
        ((TextView) viewFindViewById4).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨IL1i丨LI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13667ill.dismiss();
            }
        });
    }
}
