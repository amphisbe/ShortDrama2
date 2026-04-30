package com.dylanc.viewbinding.nonreflection;

import android.app.Activity;
import android.view.LayoutInflater;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001ae\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0002\b\u0010\u001ae\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u00020\u00112\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0002\b\u0010¨\u0006\u0012"}, d2 = {"popupWindow", "Lkotlin/Lazy;", "Landroid/widget/PopupWindow;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroid/app/Activity;", "inflate", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "width", "", "height", "focusable", "", "block", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/fragment/app/Fragment;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PopupWindowKt {
    @NotNull
    public static final <VB extends ViewBinding> Lazy<PopupWindow> popupWindow(@NotNull final Activity activity, @NotNull final Function1<? super LayoutInflater, ? extends VB> inflate, final int i, final int i2, final boolean z, @NotNull final Function1<? super VB, Unit> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        Intrinsics.checkNotNullParameter(block, "block");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PopupWindow>() { // from class: com.dylanc.viewbinding.nonreflection.PopupWindowKt.popupWindow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PopupWindow invoke() {
                Function1<LayoutInflater, VB> function1 = inflate;
                LayoutInflater layoutInflater = activity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
                Object objInvoke = function1.invoke(layoutInflater);
                block.invoke((VB) objInvoke);
                return new PopupWindow(((ViewBinding) objInvoke).getRoot(), i, i2, z);
            }
        });
    }

    public static /* synthetic */ Lazy popupWindow$default(Activity activity, Function1 function1, int i, int i2, boolean z, Function1 function12, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = -2;
        }
        if ((i3 & 4) != 0) {
            i2 = -2;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return popupWindow(activity, function1, i, i2, z, function12);
    }

    @NotNull
    public static final <VB extends ViewBinding> Lazy<PopupWindow> popupWindow(@NotNull final Fragment fragment, @NotNull final Function1<? super LayoutInflater, ? extends VB> inflate, final int i, final int i2, final boolean z, @NotNull final Function1<? super VB, Unit> block) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        Intrinsics.checkNotNullParameter(block, "block");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PopupWindow>() { // from class: com.dylanc.viewbinding.nonreflection.PopupWindowKt.popupWindow.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PopupWindow invoke() {
                Function1<LayoutInflater, VB> function1 = inflate;
                LayoutInflater layoutInflater = fragment.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
                Object objInvoke = function1.invoke(layoutInflater);
                block.invoke((VB) objInvoke);
                return new PopupWindow(((ViewBinding) objInvoke).getRoot(), i, i2, z);
            }
        });
    }

    public static /* synthetic */ Lazy popupWindow$default(Fragment fragment, Function1 function1, int i, int i2, boolean z, Function1 function12, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = -2;
        }
        if ((i3 & 4) != 0) {
            i2 = -2;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return popupWindow(fragment, function1, i, i2, z, function12);
    }
}
