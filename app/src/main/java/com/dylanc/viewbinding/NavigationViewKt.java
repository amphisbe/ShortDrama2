package com.dylanc.viewbinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.navigation.NavigationView;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"updateHeaderView", "", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/google/android/material/navigation/NavigationView;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Lcom/google/android/material/navigation/NavigationView;ILkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavigationViewKt {
    public static final /* synthetic */ <VB extends ViewBinding> Unit updateHeaderView(NavigationView navigationView, int i, Function1<? super VB, Unit> block) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(navigationView, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        View headerView = navigationView.getHeaderView(i);
        if (headerView == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "VB");
        ViewBinding binding = ViewKt.getBinding(headerView, ViewBinding.class);
        if (binding == null) {
            return null;
        }
        block.invoke(binding);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit updateHeaderView$default(NavigationView navigationView, int i, Function1 block, int i2, Object obj) throws IllegalAccessException, InvocationTargetException {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(navigationView, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        View headerView = navigationView.getHeaderView(i);
        if (headerView == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "VB");
        ViewBinding binding = ViewKt.getBinding(headerView, ViewBinding.class);
        if (binding == null) {
            return null;
        }
        block.invoke(binding);
        return Unit.INSTANCE;
    }
}
