package com.dylanc.viewbinding;

import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\u0086\b\u001a-\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0005\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\b¨\u0006\b"}, d2 = {"binding", "Lcom/dylanc/viewbinding/FragmentBindingProperty;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/fragment/app/Fragment;", "Lkotlin/properties/ReadOnlyProperty;", TJAdUnitConstants.String.METHOD, "Lcom/dylanc/viewbinding/Method;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class FragmentKt {
    public static final /* synthetic */ <VB extends ViewBinding> FragmentBindingProperty<VB> binding(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.reifiedOperationMarker(4, "VB");
        return new FragmentBindingProperty<>(ViewBinding.class);
    }

    public static final /* synthetic */ <VB extends ViewBinding> ReadOnlyProperty<Fragment, VB> binding(Fragment fragment, Method method) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        if (method == Method.BIND) {
            Intrinsics.reifiedOperationMarker(4, "VB");
            return new FragmentBindingProperty(ViewBinding.class);
        }
        Intrinsics.reifiedOperationMarker(4, "VB");
        return new FragmentInflateBindingProperty(ViewBinding.class);
    }
}
