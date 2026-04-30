package com.dylanc.viewbinding.nonreflection;

import android.view.LayoutInflater;
import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.tabs.TabLayout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0091\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u00062!\b\u0002\u0010\b\u001a\u001b\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\u0002\b\u000b2!\b\u0002\u0010\f\u001a\u001b\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\u0002\b\u000b2!\b\u0002\u0010\r\u001a\u001b\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¢\u0006\u0002\b\u000b\u001aA\u0010\u000e\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u00020\u00062\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u000b\u001aP\u0010\u0012\u001a\u0004\u0018\u0001H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"doOnCustomTabSelected", "", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/google/android/material/tabs/TabLayout;", "bind", "Lkotlin/Function1;", "Landroid/view/View;", "onTabUnselected", "Lkotlin/Function2;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "Lkotlin/ExtensionFunctionType;", "onTabReselected", "onTabSelected", "setCustomView", "inflate", "Landroid/view/LayoutInflater;", "block", "updateCustomTab", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "(Lcom/google/android/material/tabs/TabLayout;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Landroidx/viewbinding/ViewBinding;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TabLayoutKt {
    public static final <VB extends ViewBinding> void doOnCustomTabSelected(@NotNull TabLayout tabLayout, @NotNull final Function1<? super View, ? extends VB> bind, @Nullable final Function2<? super VB, ? super TabLayout.Tab, Unit> function2, @Nullable final Function2<? super VB, ? super TabLayout.Tab, Unit> function22, @Nullable final Function2<? super VB, ? super TabLayout.Tab, Unit> function23) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.dylanc.viewbinding.nonreflection.TabLayoutKt.doOnCustomTabSelected.1
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(@NotNull TabLayout.Tab tab) {
                ViewBinding binding;
                Function2<VB, TabLayout.Tab, Unit> function24;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                if (customView == null || (binding = ViewKt.getBinding(customView, bind)) == null || (function24 = function22) == 0) {
                    return;
                }
                function24.invoke((VB) binding, tab);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(@NotNull TabLayout.Tab tab) {
                ViewBinding binding;
                Function2<VB, TabLayout.Tab, Unit> function24;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                if (customView == null || (binding = ViewKt.getBinding(customView, bind)) == null || (function24 = function23) == 0) {
                    return;
                }
                function24.invoke((VB) binding, tab);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(@NotNull TabLayout.Tab tab) {
                ViewBinding binding;
                Function2<VB, TabLayout.Tab, Unit> function24;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View customView = tab.getCustomView();
                if (customView == null || (binding = ViewKt.getBinding(customView, bind)) == null || (function24 = function2) == 0) {
                    return;
                }
                function24.invoke((VB) binding, tab);
            }
        });
    }

    public static /* synthetic */ void doOnCustomTabSelected$default(TabLayout tabLayout, Function1 function1, Function2 function2, Function2 function22, Function2 function23, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function22 = null;
        }
        if ((i & 8) != 0) {
            function23 = null;
        }
        doOnCustomTabSelected(tabLayout, function1, function2, function22, function23);
    }

    public static final <VB extends ViewBinding> void setCustomView(@NotNull TabLayout.Tab tab, @NotNull Function1<? super LayoutInflater, ? extends VB> inflate, @NotNull Function1<? super VB, Unit> block) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        Intrinsics.checkNotNullParameter(block, "block");
        TabLayout tabLayout = tab.parent;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        Intrinsics.checkNotNull(tabLayout);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(tabLayout.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(parent!!.context)");
        ViewBinding viewBindingInvoke = inflate.invoke(layoutInflaterFrom);
        block.invoke(viewBindingInvoke);
        tab.setCustomView(viewBindingInvoke.getRoot());
    }

    @Nullable
    public static final <VB extends ViewBinding> VB updateCustomTab(@NotNull TabLayout tabLayout, @NotNull Function1<? super View, ? extends VB> bind, int i, @NotNull Function1<? super VB, Unit> block) {
        View customView;
        ViewBinding binding;
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        Intrinsics.checkNotNullParameter(block, "block");
        TabLayout.Tab tabAt = tabLayout.getTabAt(i);
        if (tabAt == null || (customView = tabAt.getCustomView()) == null || (binding = ViewKt.getBinding(customView, bind)) == null) {
            return null;
        }
        block.invoke(binding);
        return binding;
    }
}
