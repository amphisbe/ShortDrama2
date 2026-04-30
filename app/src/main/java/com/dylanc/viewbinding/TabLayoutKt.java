package com.dylanc.viewbinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.tabs.TabLayout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u007f\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u001f\b\u0006\u0010\u0005\u001a\u0019\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\b2\u001f\b\u0006\u0010\t\u001a\u0019\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\b2\u001f\b\u0006\u0010\n\u001a\u0019\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000\u001a5\u0010\u000b\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00072\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000\u001aD\u0010\u000e\u001a\u0004\u0018\u0001H\u0002\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"doOnCustomTabSelected", "", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/google/android/material/tabs/TabLayout;", "onTabUnselected", "Lkotlin/Function2;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "Lkotlin/ExtensionFunctionType;", "onTabReselected", "onTabSelected", "setCustomView", "block", "Lkotlin/Function1;", "updateCustomTab", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "(Lcom/google/android/material/tabs/TabLayout;ILkotlin/jvm/functions/Function1;)Landroidx/viewbinding/ViewBinding;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class TabLayoutKt {

    /* JADX INFO: renamed from: com.dylanc.viewbinding.TabLayoutKt$doOnCustomTabSelected$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/dylanc/viewbinding/TabLayoutKt$doOnCustomTabSelected$4", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "viewbinding-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass4 implements TabLayout.OnTabSelectedListener {
        final /* synthetic */ Function2<VB, TabLayout.Tab, Unit> $onTabReselected;
        final /* synthetic */ Function2<VB, TabLayout.Tab, Unit> $onTabSelected;
        final /* synthetic */ Function2<VB, TabLayout.Tab, Unit> $onTabUnselected;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function2<? super VB, ? super TabLayout.Tab, Unit> function2, Function2<? super VB, ? super TabLayout.Tab, Unit> function22, Function2<? super VB, ? super TabLayout.Tab, Unit> function23) {
            this.$onTabSelected = function2;
            this.$onTabUnselected = function22;
            this.$onTabReselected = function23;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(@NotNull TabLayout.Tab tab) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View customView = tab.getCustomView();
            if (customView == null) {
                return;
            }
            Intrinsics.reifiedOperationMarker(4, "VB");
            ViewBinding binding = ViewKt.getBinding(customView, ViewBinding.class);
            if (binding == null) {
                return;
            }
            this.$onTabReselected.invoke((VB) binding, tab);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(@NotNull TabLayout.Tab tab) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View customView = tab.getCustomView();
            if (customView == null) {
                return;
            }
            Intrinsics.reifiedOperationMarker(4, "VB");
            ViewBinding binding = ViewKt.getBinding(customView, ViewBinding.class);
            if (binding == null) {
                return;
            }
            this.$onTabSelected.invoke((VB) binding, tab);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(@NotNull TabLayout.Tab tab) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(tab, "tab");
            View customView = tab.getCustomView();
            if (customView == null) {
                return;
            }
            Intrinsics.reifiedOperationMarker(4, "VB");
            ViewBinding binding = ViewKt.getBinding(customView, ViewBinding.class);
            if (binding == null) {
                return;
            }
            this.$onTabUnselected.invoke((VB) binding, tab);
        }
    }

    public static final /* synthetic */ <VB extends ViewBinding> void setCustomView(TabLayout.Tab tab, Function1<? super VB, Unit> block) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TabLayout tabLayout = tab.parent;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        Intrinsics.checkNotNull(tabLayout);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(tabLayout.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(parent!!.context)");
        Intrinsics.reifiedOperationMarker(4, "VB");
        Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class).invoke(null, layoutInflaterFrom);
        Intrinsics.reifiedOperationMarker(1, "VB");
        ViewBinding viewBinding = (ViewBinding) objInvoke;
        block.invoke(viewBinding);
        tab.setCustomView(viewBinding.getRoot());
        View customView = tab.getCustomView();
        if (customView == null) {
            return;
        }
        customView.setTag(viewBinding);
    }

    public static final /* synthetic */ <VB extends ViewBinding> void doOnCustomTabSelected(TabLayout tabLayout, Function2<? super VB, ? super TabLayout.Tab, Unit> onTabUnselected, Function2<? super VB, ? super TabLayout.Tab, Unit> onTabReselected, Function2<? super VB, ? super TabLayout.Tab, Unit> onTabSelected) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(onTabUnselected, "onTabUnselected");
        Intrinsics.checkNotNullParameter(onTabReselected, "onTabReselected");
        Intrinsics.checkNotNullParameter(onTabSelected, "onTabSelected");
        Intrinsics.needClassReification();
        tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new AnonymousClass4(onTabSelected, onTabUnselected, onTabReselected));
    }

    public static /* synthetic */ void doOnCustomTabSelected$default(TabLayout tabLayout, Function2 onTabUnselected, Function2 onTabReselected, Function2 onTabSelected, int i, Object obj) {
        if ((i & 1) != 0) {
            onTabUnselected = new Function2() { // from class: com.dylanc.viewbinding.TabLayoutKt.doOnCustomTabSelected.1
                public final void invoke(@NotNull ViewBinding viewBinding, @NotNull TabLayout.Tab it) {
                    Intrinsics.checkNotNullParameter(viewBinding, "$this$null");
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((ViewBinding) obj2, (TabLayout.Tab) obj3);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            onTabReselected = new Function2() { // from class: com.dylanc.viewbinding.TabLayoutKt.doOnCustomTabSelected.2
                public final void invoke(@NotNull ViewBinding viewBinding, @NotNull TabLayout.Tab it) {
                    Intrinsics.checkNotNullParameter(viewBinding, "$this$null");
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((ViewBinding) obj2, (TabLayout.Tab) obj3);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            onTabSelected = new Function2() { // from class: com.dylanc.viewbinding.TabLayoutKt.doOnCustomTabSelected.3
                public final void invoke(@NotNull ViewBinding viewBinding, @NotNull TabLayout.Tab it) {
                    Intrinsics.checkNotNullParameter(viewBinding, "$this$null");
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((ViewBinding) obj2, (TabLayout.Tab) obj3);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(onTabUnselected, "onTabUnselected");
        Intrinsics.checkNotNullParameter(onTabReselected, "onTabReselected");
        Intrinsics.checkNotNullParameter(onTabSelected, "onTabSelected");
        Intrinsics.needClassReification();
        tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new AnonymousClass4(onTabSelected, onTabUnselected, onTabReselected));
    }

    public static final /* synthetic */ <VB extends ViewBinding> VB updateCustomTab(TabLayout tabLayout, int i, Function1<? super VB, Unit> block) throws IllegalAccessException, InvocationTargetException {
        View customView;
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        TabLayout.Tab tabAt = tabLayout.getTabAt(i);
        if (tabAt == null || (customView = tabAt.getCustomView()) == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(4, "VB");
        ViewBinding binding = ViewKt.getBinding(customView, ViewBinding.class);
        if (binding == null) {
            return null;
        }
        block.invoke(binding);
        return binding;
    }
}
