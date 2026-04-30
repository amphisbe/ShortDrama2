package com.dylanc.viewbinding.nonreflection;

import android.view.LayoutInflater;
import androidx.activity.ComponentActivity;
import androidx.databinding.ViewDataBinding;
import androidx.viewbinding.ViewBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a8\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"binding", "Lkotlin/Lazy;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/activity/ComponentActivity;", "inflate", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "setContentView", "", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ActivityKt {
    @NotNull
    public static final <VB extends ViewBinding> Lazy<VB> binding(@NotNull final ComponentActivity componentActivity, @NotNull final Function1<? super LayoutInflater, ? extends VB> inflate, final boolean z) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VB>() { // from class: com.dylanc.viewbinding.nonreflection.ActivityKt.binding.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVB; */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewBinding invoke() {
                Function1<LayoutInflater, VB> function1 = inflate;
                LayoutInflater layoutInflater = componentActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
                VB vbInvoke = function1.invoke(layoutInflater);
                boolean z2 = z;
                ComponentActivity componentActivity2 = componentActivity;
                ViewBinding viewBinding = (ViewBinding) vbInvoke;
                if (z2) {
                    componentActivity2.setContentView(viewBinding.getRoot());
                }
                if (viewBinding instanceof ViewDataBinding) {
                    ((ViewDataBinding) viewBinding).setLifecycleOwner(componentActivity2);
                }
                return viewBinding;
            }
        });
    }

    public static /* synthetic */ Lazy binding$default(ComponentActivity componentActivity, Function1 function1, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return binding(componentActivity, function1, z);
    }
}
