package com.dylanc.viewbinding.nonreflection;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042 \u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b\u001a;\u0010\u0005\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042 \u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00020\u0006¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"binding", "Lkotlin/Lazy;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroid/view/ViewGroup;", "inflate", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "", "attachToParent", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function3;)Landroidx/viewbinding/ViewBinding;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewGroupKt {
    @NotNull
    public static final <VB extends ViewBinding> Lazy<VB> binding(@NotNull final ViewGroup viewGroup, @NotNull final Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends VB> inflate, final boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        return LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VB>() { // from class: com.dylanc.viewbinding.nonreflection.ViewGroupKt.binding.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVB; */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewBinding invoke() {
                Function3<LayoutInflater, ViewGroup, Boolean, VB> function3 = inflate;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
                boolean z2 = z;
                return (ViewBinding) function3.invoke(layoutInflaterFrom, z2 ? viewGroup : null, Boolean.valueOf(z2));
            }
        });
    }

    public static /* synthetic */ Lazy binding$default(ViewGroup viewGroup, Function3 function3, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return binding(viewGroup, function3, z);
    }

    @NotNull
    public static final <VB extends ViewBinding> VB inflate(@NotNull ViewGroup viewGroup, @NotNull Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends VB> inflate) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        return inflate.invoke(layoutInflaterFrom, viewGroup, Boolean.TRUE);
    }
}
