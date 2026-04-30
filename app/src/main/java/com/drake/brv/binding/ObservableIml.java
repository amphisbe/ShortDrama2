package com.drake.brv.binding;

import androidx.databinding.Observable;
import androidx.databinding.PropertyChangeRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/drake/brv/binding/ObservableIml;", "Landroidx/databinding/Observable;", "registry", "Landroidx/databinding/PropertyChangeRegistry;", "getRegistry", "()Landroidx/databinding/PropertyChangeRegistry;", "addOnPropertyChangedCallback", "", "callback", "Landroidx/databinding/Observable$OnPropertyChangedCallback;", "notifyChange", "notifyPropertyChanged", "fieldId", "", "removeOnPropertyChangedCallback", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ObservableIml extends Observable {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void addOnPropertyChangedCallback(@NotNull ObservableIml observableIml, @NotNull Observable.OnPropertyChangedCallback callback) {
            Intrinsics.checkNotNullParameter(observableIml, "this");
            Intrinsics.checkNotNullParameter(callback, "callback");
            observableIml.getRegistry().add(callback);
        }

        public static void notifyChange(@NotNull ObservableIml observableIml) {
            Intrinsics.checkNotNullParameter(observableIml, "this");
            observableIml.getRegistry().notifyCallbacks(observableIml, 0, null);
        }

        public static void notifyPropertyChanged(@NotNull ObservableIml observableIml, int i) {
            Intrinsics.checkNotNullParameter(observableIml, "this");
            observableIml.getRegistry().notifyCallbacks(observableIml, i, null);
        }

        public static void removeOnPropertyChangedCallback(@NotNull ObservableIml observableIml, @NotNull Observable.OnPropertyChangedCallback callback) {
            Intrinsics.checkNotNullParameter(observableIml, "this");
            Intrinsics.checkNotNullParameter(callback, "callback");
            observableIml.getRegistry().remove(callback);
        }
    }

    @Override // androidx.databinding.Observable
    void addOnPropertyChangedCallback(@NotNull Observable.OnPropertyChangedCallback callback);

    @NotNull
    PropertyChangeRegistry getRegistry();

    void notifyChange();

    void notifyPropertyChanged(int fieldId);

    @Override // androidx.databinding.Observable
    void removeOnPropertyChangedCallback(@NotNull Observable.OnPropertyChangedCallback callback);
}
