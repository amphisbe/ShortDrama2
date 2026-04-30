package com.dylanc.viewbinding;

import android.app.Activity;
import android.view.LayoutInflater;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a[\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\n\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0019\b\u0004\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0086\bø\u0001\u0000\u001a[\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\n\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0004*\u00020\u000f2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0019\b\u0004\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"popupWindow", "Lkotlin/Lazy;", "Landroid/widget/PopupWindow;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroid/app/Activity;", "width", "", "height", "focusable", "", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/fragment/app/Fragment;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PopupWindowKt {

    /* JADX INFO: renamed from: com.dylanc.viewbinding.PopupWindowKt$popupWindow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/widget/PopupWindow;", "VB", "Landroidx/viewbinding/ViewBinding;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function0<PopupWindow> {
        final /* synthetic */ Function1<VB, Unit> $block;
        final /* synthetic */ boolean $focusable;
        final /* synthetic */ int $height;
        final /* synthetic */ Activity $this_popupWindow;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Activity activity, Function1<? super VB, Unit> function1, int i, int i2, boolean z) {
            super(0);
            this.$this_popupWindow = activity;
            this.$block = function1;
            this.$width = i;
            this.$height = i2;
            this.$focusable = z;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PopupWindow invoke() throws IllegalAccessException, InvocationTargetException {
            LayoutInflater layoutInflater = this.$this_popupWindow.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
            Intrinsics.reifiedOperationMarker(4, "VB");
            Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class).invoke(null, layoutInflater);
            Intrinsics.reifiedOperationMarker(1, "VB");
            ViewBinding viewBinding = (ViewBinding) objInvoke;
            this.$block.invoke((VB) viewBinding);
            return new PopupWindow(viewBinding.getRoot(), this.$width, this.$height, this.$focusable);
        }
    }

    /* JADX INFO: renamed from: com.dylanc.viewbinding.PopupWindowKt$popupWindow$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/widget/PopupWindow;", "VB", "Landroidx/viewbinding/ViewBinding;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function0<PopupWindow> {
        final /* synthetic */ Function1<VB, Unit> $block;
        final /* synthetic */ boolean $focusable;
        final /* synthetic */ int $height;
        final /* synthetic */ Fragment $this_popupWindow;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Fragment fragment, Function1<? super VB, Unit> function1, int i, int i2, boolean z) {
            super(0);
            this.$this_popupWindow = fragment;
            this.$block = function1;
            this.$width = i;
            this.$height = i2;
            this.$focusable = z;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PopupWindow invoke() throws IllegalAccessException, InvocationTargetException {
            LayoutInflater layoutInflater = this.$this_popupWindow.getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
            Intrinsics.reifiedOperationMarker(4, "VB");
            Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class).invoke(null, layoutInflater);
            Intrinsics.reifiedOperationMarker(1, "VB");
            ViewBinding viewBinding = (ViewBinding) objInvoke;
            this.$block.invoke((VB) viewBinding);
            return new PopupWindow(viewBinding.getRoot(), this.$width, this.$height, this.$focusable);
        }
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<PopupWindow> popupWindow(Activity activity, int i, int i2, boolean z, Function1<? super VB, Unit> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass1(activity, block, i, i2, z));
    }

    public static /* synthetic */ Lazy popupWindow$default(Activity activity, int i, int i2, boolean z, Function1 block, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -2;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass1(activity, block, i, i2, z2));
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<PopupWindow> popupWindow(Fragment fragment, int i, int i2, boolean z, Function1<? super VB, Unit> block) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass2(fragment, block, i, i2, z));
    }

    public static /* synthetic */ Lazy popupWindow$default(Fragment fragment, int i, int i2, boolean z, Function1 block, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = -2;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass2(fragment, block, i, i2, z2));
    }
}
