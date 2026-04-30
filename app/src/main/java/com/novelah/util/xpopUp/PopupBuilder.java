package com.novelah.util.xpopUp;

import LlIILI.IL1Iii;
import android.content.Context;
import com.lxj.xpopup.core.BasePopupView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import p131iI1II.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/novelah/util/xpopUp/PopupBuilder;", "", "<init>", "()V", "Landroid/content/Context;", AdminPermission.CONTEXT, "LLlIILI/IL1Iii$IL1Iii;", "Builder", "(Landroid/content/Context;)LLlIILI/IL1Iii$IL1Iii;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PopupBuilder {

    @NotNull
    public static final PopupBuilder INSTANCE = new PopupBuilder();

    @NotNull
    public final IL1Iii.C0067IL1Iii Builder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IL1Iii.C0067IL1Iii c0067IL1IiiIIi1 = new IL1Iii.C0067IL1Iii(context).m2546il(true).iIi1(new IL() { // from class: com.novelah.util.xpopUp.PopupBuilder.Builder.1
            @Override // p131iI1II.IL, p131iI1II.lLi1LL
            public void onDismiss(BasePopupView popupView) {
                Intrinsics.checkNotNullParameter(popupView, "popupView");
                PopupManager.INSTANCE.unregister(popupView);
            }

            @Override // p131iI1II.IL, p131iI1II.lLi1LL
            public void onShow(BasePopupView popupView) {
                Intrinsics.checkNotNullParameter(popupView, "popupView");
                PopupManager.INSTANCE.register(popupView);
            }
        });
        Intrinsics.checkNotNullExpressionValue(c0067IL1IiiIIi1, "setPopupCallback(...)");
        return c0067IL1IiiIIi1;
    }

    private PopupBuilder() {
    }
}
