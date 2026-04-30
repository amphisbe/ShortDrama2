package com.dylanc.viewbinding;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a)\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0086\b\u001a\u001e\u0010\u0007\u001a\u0002H\u0002\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"binding", "Lkotlin/Lazy;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroid/view/ViewGroup;", "attachToParent", "", "inflate", "(Landroid/view/ViewGroup;)Landroidx/viewbinding/ViewBinding;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewGroupKt {

    /* JADX INFO: Add missing generic type declarations: [VB] */
    /* JADX INFO: renamed from: com.dylanc.viewbinding.ViewGroupKt$binding$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "VB", "Landroidx/viewbinding/ViewBinding;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass1<VB> extends Lambda implements Function0<VB> {
        final /* synthetic */ boolean $attachToParent;
        final /* synthetic */ ViewGroup $this_binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewGroup viewGroup, boolean z) {
            super(0);
            this.$this_binding = viewGroup;
            this.$attachToParent = z;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TVB; */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ViewBinding invoke() throws IllegalAccessException, InvocationTargetException {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.$this_binding.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
            boolean z = this.$attachToParent;
            ViewGroup viewGroup = z ? this.$this_binding : null;
            Intrinsics.reifiedOperationMarker(4, "VB");
            Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class, ViewGroup.class, Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, Boolean.valueOf(z));
            Intrinsics.reifiedOperationMarker(1, "VB");
            return (ViewBinding) objInvoke;
        }
    }

    public static final /* synthetic */ <VB extends ViewBinding> Lazy<VB> binding(ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass1(viewGroup, z));
    }

    public static /* synthetic */ Lazy binding$default(ViewGroup viewGroup, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Intrinsics.needClassReification();
        return LazyKt.lazy(lazyThreadSafetyMode, (Function0) new AnonymousClass1(viewGroup, z));
    }

    public static final /* synthetic */ <VB extends ViewBinding> VB inflate(ViewGroup viewGroup) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        Intrinsics.reifiedOperationMarker(4, "VB");
        Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class, ViewGroup.class, Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, Boolean.TRUE);
        Intrinsics.reifiedOperationMarker(1, "VB");
        return (VB) objInvoke;
    }
}
