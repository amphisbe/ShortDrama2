package com.novelah.util.customExtension;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0007¨\u0006\b"}, d2 = {"safeObserve", "", "T", "Landroidx/lifecycle/MutableLiveData;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onChange", "Lkotlin/Function1;", "app_StoryMorphOnlineRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CustomExtensionKt {
    public static final <T> void safeObserve(@NotNull final MutableLiveData<T> mutableLiveData, @NotNull LifecycleOwner owner, @NotNull final Function1<? super T, Unit> onChange) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        mutableLiveData.observe(owner, new CustomExtensionKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.util.customExtension.IL1Iii
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomExtensionKt.safeObserve$lambda$0(onChange, mutableLiveData, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeObserve$lambda$0(Function1 function1, MutableLiveData mutableLiveData, Object obj) throws IllegalAccessException, NoSuchFieldException {
        try {
            function1.invoke(obj);
        } catch (Exception unused) {
            Field declaredField = mutableLiveData.getClass().getSuperclass().getDeclaredField("mDispatchingValue");
            declaredField.setAccessible(true);
            declaredField.setBoolean(mutableLiveData, false);
        }
        return Unit.INSTANCE;
    }
}
