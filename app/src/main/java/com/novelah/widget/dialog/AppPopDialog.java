package com.novelah.widget.dialog;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.App;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.EventUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/novelah/widget/dialog/AppPopDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroid/app/Activity;", AdminPermission.CONTEXT, "Lcom/novelah/net/response/AppPopupResponse;", "bean", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/AppPopupResponse;)V", "", "onCreate", "()V", "", "getMaxWidth", "()I", "getImplLayoutId", "dismiss", "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "Lcom/novelah/net/response/AppPopupResponse;", "getBean", "()Lcom/novelah/net/response/AppPopupResponse;", "LiIilII1/I1I;", "Landroid/graphics/Bitmap;", TypedValues.AttributesType.S_TARGET, "LiIilII1/I1I;", "getTarget", "()LiIilII1/I1I;", "setTarget", "(LiIilII1/I1I;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppPopDialog extends CenterPopupView {

    @NotNull
    private final AppPopupResponse bean;

    @NotNull
    private final Activity context;

    @Nullable
    private iIilII1.I1I target;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_app_popup_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppPopDialog(@NotNull Activity context, @NotNull AppPopupResponse bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.context = context;
        this.bean = bean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(AppPopDialog appPopDialog, View view) {
        Activity activity = appPopDialog.context;
        if (activity != null && !activity.isFinishing()) {
            com.novelah.util.llliI.m8553L11I(appPopDialog.context, appPopDialog.bean.getProptype(), appPopDialog.bean.getPopurl(), appPopDialog.bean.getExtra());
            EventUtils.INSTANCE.postJumpEvent(appPopDialog.bean.getProptype(), appPopDialog.bean.getPopid(), "Home_popups");
        }
        appPopDialog.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).Ilil(this.target);
        super.dismiss();
    }

    @NotNull
    public final AppPopupResponse getBean() {
        return this.bean;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(this.context) * 0.9f);
    }

    @Nullable
    public final iIilII1.I1I getTarget() {
        return this.target;
    }

    public final void setTarget(@Nullable iIilII1.I1I i1i) {
        this.target = i1i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.view.View] */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = findViewById(R$id.iv_popup_bg);
        ImageView imageView = (ImageView) findViewById(R$id.redpacket_close);
        this.target = (iIilII1.I1I) com.bumptech.glide.ILil.I11li1(App.INSTANCE.getInstance()).ILil().m4202l1L(this.bean.getPopcontent()).m4195IL1iLI(new iIilII1.I1I() { // from class: com.novelah.widget.dialog.AppPopDialog.onCreate.1
            @Override // iIilII1.ILL
            public void onLoadCleared(Drawable placeholder) {
                ImageView imageView2 = objectRef.element;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(placeholder);
                }
            }

            @Override // iIilII1.ILL
            public void onResourceReady(Bitmap resource, i1.lLi1LL transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                if (resource.isRecycled()) {
                    return;
                }
                ImageView imageView2 = objectRef.element;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(resource);
                }
                App.INSTANCE.getFireBaseInstance().IL1Iii("app_pop_load", new Bundle());
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13642ill.dismiss();
            }
        });
        ((ImageView) objectRef.element).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lI丨lii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppPopDialog.onCreate$lambda$1(this.f13637ill, view);
            }
        });
    }
}
