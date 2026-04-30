package com.drake.brv.reflect;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086\b\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a\u0014\u0010\t\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\n"}, d2 = {"copyType", "Lcom/drake/brv/reflect/TypeList;", "T", "", "equalInstance", "", "Lkotlin/reflect/KType;", "other", "", "isInstance", "brv_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TypeListKt {
    public static final /* synthetic */ <T> TypeList<T> copyType(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        Intrinsics.reifiedOperationMarker(6, "T");
        return new TypeList<>(Reflection.typeOf(TypeList.class, companion.invariant(null)), list);
    }

    public static final boolean equalInstance(@NotNull KType kType, @NotNull Object other) {
        Intrinsics.checkNotNullParameter(kType, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        KClassifier classifier = kType.getClassifier();
        if (classifier == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        }
        Class javaObjectType = JvmClassMappingKt.getJavaObjectType((KClass) classifier);
        return other instanceof TypeList ? Intrinsics.areEqual(javaObjectType, other.getClass()) && Intrinsics.areEqual(kType.getArguments(), ((TypeList) other).getType().getArguments()) : Intrinsics.areEqual(javaObjectType, other.getClass());
    }

    public static final boolean isInstance(@NotNull KType kType, @NotNull Object other) {
        Intrinsics.checkNotNullParameter(kType, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        KClassifier classifier = kType.getClassifier();
        if (classifier == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        }
        Class javaObjectType = JvmClassMappingKt.getJavaObjectType((KClass) classifier);
        return other instanceof TypeList ? javaObjectType.isInstance(other) && Intrinsics.areEqual(kType.getArguments(), ((TypeList) other).getType().getArguments()) : javaObjectType.isInstance(other);
    }
}
