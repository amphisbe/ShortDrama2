package com.dylanc.viewbinding;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.I1I;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import com.dylanc.viewbinding.FragmentInflateBindingProperty;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00042\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/dylanc/viewbinding/FragmentInflateBindingProperty;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "binding", "Landroidx/viewbinding/ViewBinding;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "viewbinding-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FragmentInflateBindingProperty<VB extends ViewBinding> implements ReadOnlyProperty<Fragment, VB> {

    @Nullable
    private VB binding;

    @NotNull
    private final Class<VB> clazz;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy handler;

    /* JADX INFO: renamed from: com.dylanc.viewbinding.FragmentInflateBindingProperty$getValue$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/dylanc/viewbinding/FragmentInflateBindingProperty$getValue$2", "Landroidx/lifecycle/DefaultLifecycleObserver;", "onDestroy", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "viewbinding-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 implements DefaultLifecycleObserver {
        final /* synthetic */ FragmentInflateBindingProperty<VB> this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            I1I.IL1Iii(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            I1I.I1I(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            I1I.m2989IL(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            I1I.Ilil(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            I1I.m2990lLi1LL(this, lifecycleOwner);
        }

        public AnonymousClass2(FragmentInflateBindingProperty<VB> fragmentInflateBindingProperty) {
            this.this$0 = fragmentInflateBindingProperty;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onDestroy$lambda-0, reason: not valid java name */
        public static final void m4405onDestroy$lambda0(FragmentInflateBindingProperty this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.binding = null;
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(@NotNull LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Handler handler = this.this$0.getHandler();
            final FragmentInflateBindingProperty<VB> fragmentInflateBindingProperty = this.this$0;
            handler.post(new Runnable() { // from class: com.dylanc.viewbinding.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentInflateBindingProperty.AnonymousClass2.m4405onDestroy$lambda0(fragmentInflateBindingProperty);
                }
            });
        }
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public /* bridge */ /* synthetic */ Object getValue(Fragment fragment, KProperty kProperty) {
        return getValue2(fragment, (KProperty<?>) kProperty);
    }

    public FragmentInflateBindingProperty(@NotNull Class<VB> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.clazz = clazz;
        this.handler = LazyKt.lazy(new Function0<Handler>() { // from class: com.dylanc.viewbinding.FragmentInflateBindingProperty$handler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: getValue, reason: avoid collision after fix types in other method */
    public VB getValue2(@NotNull Fragment thisRef, @NotNull KProperty<?> property) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.binding == null) {
            try {
                Object objInvoke = this.clazz.getMethod("inflate", LayoutInflater.class).invoke(null, thisRef.getLayoutInflater());
                if (objInvoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type VB of com.dylanc.viewbinding.FragmentInflateBindingProperty");
                }
                VB vb = (VB) objInvoke;
                if (vb instanceof ViewDataBinding) {
                    ((ViewDataBinding) vb).setLifecycleOwner(thisRef.getViewLifecycleOwner());
                }
                Unit unit = Unit.INSTANCE;
                this.binding = vb;
                thisRef.getViewLifecycleOwner().getLifecycle().addObserver(new AnonymousClass2(this));
            } catch (IllegalStateException unused) {
                throw new IllegalStateException("The property of " + property.getName() + " has been destroyed.");
            }
        }
        VB vb2 = this.binding;
        Intrinsics.checkNotNull(vb2);
        return vb2;
    }
}
