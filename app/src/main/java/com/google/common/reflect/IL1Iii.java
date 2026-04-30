package com.google.common.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final boolean f26671I1I = ILil();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AccessibleObject f26672IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Member f26673ILil;

    /* JADX INFO: renamed from: com.google.common.reflect.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0418IL1Iii extends IL1Iii {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Constructor f7130IL;

        public Type[] I1I() {
            Type[] genericParameterTypes = this.f7130IL.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !m6356IL()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f7130IL.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean m6356IL() {
            Class declaringClass = this.f7130IL.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        public C0418IL1Iii(Constructor constructor) {
            super(constructor);
            this.f7130IL = constructor;
        }
    }

    public abstract TypeToken IL1Iii();

    public static class ILil extends IL1Iii {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Method f7131IL;

        public ILil(Method method) {
            super(method);
            this.f7131IL = method;
        }
    }

    public static boolean ILil() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof IL1Iii) {
            IL1Iii iL1Iii = (IL1Iii) obj;
            if (IL1Iii().equals(iL1Iii.IL1Iii()) && this.f26673ILil.equals(iL1Iii.f26673ILil)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class cls) {
        return this.f26672IL1Iii.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f26672IL1Iii.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f26672IL1Iii.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.f26673ILil.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f26673ILil.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f26673ILil.getName();
    }

    public int hashCode() {
        return this.f26673ILil.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class cls) {
        return this.f26672IL1Iii.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f26673ILil.isSynthetic();
    }

    public String toString() {
        return this.f26673ILil.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IL1Iii(AccessibleObject accessibleObject) {
        LlLI1.m416llL1ii(accessibleObject);
        this.f26672IL1Iii = accessibleObject;
        this.f26673ILil = (Member) accessibleObject;
    }
}
