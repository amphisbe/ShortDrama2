package com.dylanc.viewbinding.nonreflection;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.I1I;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewbinding.ViewBinding;
import com.dylanc.viewbinding.nonreflection.FragmentInflateBindingDelegate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\bJ\"\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00042\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0096\u0002¢\u0006\u0002\u0010\u0015R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/dylanc/viewbinding/nonreflection/FragmentInflateBindingDelegate;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lkotlin/properties/ReadOnlyProperty;", "Landroidx/fragment/app/Fragment;", "inflate", "Lkotlin/Function1;", "Landroid/view/LayoutInflater;", "(Lkotlin/jvm/functions/Function1;)V", "binding", "Landroidx/viewbinding/ViewBinding;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KProperty;)Landroidx/viewbinding/ViewBinding;", "viewbinding-nonreflection-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FragmentInflateBindingDelegate<VB extends ViewBinding> implements ReadOnlyProperty<Fragment, VB> {

    @Nullable
    private VB binding;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy handler;

    @NotNull
    private final Function1<LayoutInflater, VB> inflate;

    /* JADX INFO: renamed from: com.dylanc.viewbinding.nonreflection.FragmentInflateBindingDelegate$getValue$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/dylanc/viewbinding/nonreflection/FragmentInflateBindingDelegate$getValue$2", "Landroidx/lifecycle/DefaultLifecycleObserver;", "onDestroy", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "viewbinding-nonreflection-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class AnonymousClass2 implements DefaultLifecycleObserver {
        final /* synthetic */ FragmentInflateBindingDelegate<VB> this$0;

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

        public AnonymousClass2(FragmentInflateBindingDelegate<VB> fragmentInflateBindingDelegate) {
            this.this$0 = fragmentInflateBindingDelegate;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onDestroy$lambda-0, reason: not valid java name */
        public static final void m4409onDestroy$lambda0(FragmentInflateBindingDelegate this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.binding = null;
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(@NotNull LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Handler handler = this.this$0.getHandler();
            final FragmentInflateBindingDelegate<VB> fragmentInflateBindingDelegate = this.this$0;
            handler.post(new Runnable() { // from class: com.dylanc.viewbinding.nonreflection.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentInflateBindingDelegate.AnonymousClass2.m4409onDestroy$lambda0(fragmentInflateBindingDelegate);
                }
            });
        }
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public /* bridge */ /* synthetic */ Object getValue(Fragment fragment, KProperty kProperty) {
        return getValue2(fragment, (KProperty<?>) kProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentInflateBindingDelegate(@NotNull Function1<? super LayoutInflater, ? extends VB> inflate) {
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        this.inflate = inflate;
        this.handler = LazyKt.lazy(new Function0<Handler>() { // from class: com.dylanc.viewbinding.nonreflection.FragmentInflateBindingDelegate$handler$2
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
    public VB getValue2(@NotNull Fragment thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.binding == null) {
            try {
                Function1<LayoutInflater, VB> function1 = this.inflate;
                LayoutInflater layoutInflater = thisRef.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "thisRef.layoutInflater");
                VB vbInvoke = function1.invoke(layoutInflater);
                VB vb = vbInvoke;
                if (vb instanceof ViewDataBinding) {
                    ((ViewDataBinding) vb).setLifecycleOwner(thisRef.getViewLifecycleOwner());
                }
                Unit unit = Unit.INSTANCE;
                this.binding = vbInvoke;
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
