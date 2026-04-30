package com.google.common.reflect;

import com.google.common.collect.AbstractC2021liIi;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.reflect.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f26674IL1Iii = AbstractC2021liIi.m6227iILLL1();

    public void I1I(GenericArrayType genericArrayType) {
    }

    public final void IL1Iii(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f26674IL1Iii.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        Ilil((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        mo6358lLi1LL((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        mo6357IL((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        ILil((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            throw new AssertionError("Unknown type: " + type);
                        }
                        I1I((GenericArrayType) type);
                    }
                } catch (Throwable th) {
                    this.f26674IL1Iii.remove(type);
                    throw th;
                }
            }
        }
    }

    public void ILil(Class cls) {
    }

    public abstract void Ilil(TypeVariable typeVariable);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo6357IL(ParameterizedType parameterizedType) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract void mo6358lLi1LL(WildcardType wildcardType);
}
