package com.dylanc.viewbinding.nonreflection;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.navigation.NavigationView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aR\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00020\b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"updateHeaderView", "", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/google/android/material/navigation/NavigationView;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "bind", "Lkotlin/Function1;", "Landroid/view/View;", "block", "Lkotlin/ExtensionFunctionType;", "(Lcom/google/android/material/navigation/NavigationView;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavigationViewKt {
    @Nullable
    public static final <VB extends ViewBinding> Unit updateHeaderView(@NotNull NavigationView navigationView, int i, @NotNull Function1<? super View, ? extends VB> bind, @NotNull Function1<? super VB, Unit> block) {
        VB vbInvoke;
        Intrinsics.checkNotNullParameter(navigationView, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        Intrinsics.checkNotNullParameter(block, "block");
        View headerView = navigationView.getHeaderView(i);
        if (headerView == null || (vbInvoke = bind.invoke(headerView)) == null) {
            return null;
        }
        block.invoke(vbInvoke);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit updateHeaderView$default(NavigationView navigationView, int i, Function1 function1, Function1 function12, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return updateHeaderView(navigationView, i, function1, function12);
    }
}
