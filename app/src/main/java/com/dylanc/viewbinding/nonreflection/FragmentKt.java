package com.dylanc.viewbinding.nonreflection;

import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u0006\u001a.\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00020\u0006¨\u0006\u000b"}, d2 = {"binding", "Lcom/dylanc/viewbinding/nonreflection/FragmentInflateBindingDelegate;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/fragment/app/Fragment;", "inflate", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "Lcom/dylanc/viewbinding/nonreflection/FragmentBindingDelegate;", "bind", "Landroid/view/View;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class FragmentKt {
    @NotNull
    public static final <VB extends ViewBinding> FragmentBindingDelegate<VB> binding(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends VB> bind) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        return new FragmentBindingDelegate<>(bind);
    }

    @NotNull
    /* JADX INFO: renamed from: binding, reason: collision with other method in class */
    public static final <VB extends ViewBinding> FragmentInflateBindingDelegate<VB> m4410binding(@NotNull Fragment fragment, @NotNull Function1<? super LayoutInflater, ? extends VB> inflate) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        return new FragmentInflateBindingDelegate<>(inflate);
    }
}
