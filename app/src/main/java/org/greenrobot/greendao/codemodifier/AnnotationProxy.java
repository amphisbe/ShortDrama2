package org.greenrobot.greendao.codemodifier;

import androidx.activity.Ll1;
import com.tapjoy.TJAdUnitConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p2841.AbstractC3826Lil;
import p2841.C3841IiIi;
import p2841.C3847lL;
import p2841.I;
import p2841.IL1;
import p2841.IliI;
import p2841.L111;
import p2841.LIiiILi;
import p2841.i1iL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\u0010\b\u0001\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0010\u001a\u00028\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0086\n¢\u0006\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/AnnotationProxy;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "C", "L丨丨丨1/I丨;", "", "methodName", "expected", "javaValue", "(L丨丨丨1/I丨;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "L丨丨丨1/Lil;", "jdtAnnotation", "type", "invoke", "(L丨丨丨1/Lil;Ljava/lang/Class;)Ljava/lang/Object;", "", "(L丨丨丨1/Lil;)Ljava/lang/annotation/Annotation;", "Handler", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class AnnotationProxy {
    public static final AnnotationProxy INSTANCE = new AnnotationProxy();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/AnnotationProxy$Handler;", "Ljava/lang/reflect/InvocationHandler;", "L丨丨丨1/Lil;", "jdtAnnotation", "<init>", "(L丨丨丨1/Lil;)V", "", "proxy", "Ljava/lang/reflect/Method;", TJAdUnitConstants.String.METHOD, "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "L丨丨丨1/Lil;", "getJdtAnnotation", "()L丨丨丨1/Lil;", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
    public static final class Handler implements InvocationHandler {
        private final AbstractC3826Lil jdtAnnotation;

        public final AbstractC3826Lil getJdtAnnotation() {
            return this.jdtAnnotation;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, java.lang.reflect.Method method, Object[] args) {
            AbstractC3826Lil abstractC3826Lil = this.jdtAnnotation;
            if (abstractC3826Lil instanceof IliI) {
                if (!Intrinsics.areEqual(method.getName(), "value")) {
                    return method.getDefaultValue();
                }
                AnnotationProxy annotationProxy = AnnotationProxy.INSTANCE;
                I iM17284i11i = ((IliI) this.jdtAnnotation).m17284i11i();
                Intrinsics.checkExpressionValueIsNotNull(iM17284i11i, "jdtAnnotation.value");
                String name = method.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "method.name");
                return annotationProxy.javaValue(iM17284i11i, name, method.getReturnType());
            }
            if (!(abstractC3826Lil instanceof IL1)) {
                return method.getDefaultValue();
            }
            String name2 = method.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "method.name");
            I i = JdtUtilsKt.get((IL1) abstractC3826Lil, name2);
            if (i != null) {
                AnnotationProxy annotationProxy2 = AnnotationProxy.INSTANCE;
                String name3 = method.getName();
                Intrinsics.checkExpressionValueIsNotNull(name3, "method.name");
                Object objJavaValue = annotationProxy2.javaValue(i, name3, method.getReturnType());
                if (objJavaValue != null) {
                    return objJavaValue;
                }
            }
            return method.getDefaultValue();
        }

        public Handler(AbstractC3826Lil abstractC3826Lil) {
            this.jdtAnnotation = abstractC3826Lil;
        }
    }

    public final Object invoke(AbstractC3826Lil jdtAnnotation, Class<?> type) {
        Object objNewProxyInstance = Proxy.newProxyInstance(type.getClassLoader(), new Class[]{type}, new Handler(jdtAnnotation));
        Intrinsics.checkExpressionValueIsNotNull(objNewProxyInstance, "Proxy.newProxyInstance(t…, Handler(jdtAnnotation))");
        return objNewProxyInstance;
    }

    public final /* synthetic */ <T extends Annotation> T invoke(AbstractC3826Lil jdtAnnotation) {
        Intrinsics.reifiedOperationMarker(4, "T");
        Object objInvoke = invoke(jdtAnnotation, Annotation.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        return (T) objInvoke;
    }

    private AnnotationProxy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T, C extends Class<? extends T>> T javaValue(I i, String str, C c) {
        T t;
        T t2;
        if (c.isArray()) {
            if (i instanceof C3847lL) {
                Class<?> componentType = c.getComponentType();
                List expressions = ((C3847lL) i).m17786LlLiLL();
                T t3 = (T) Array.newInstance(componentType, expressions.size());
                Intrinsics.checkExpressionValueIsNotNull(expressions, "expressions");
                int i2 = 0;
                for (T t4 : expressions) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    AnnotationProxy annotationProxy = INSTANCE;
                    if (t4 != null) {
                        Array.set(t3, i2, annotationProxy.javaValue((I) t4, str, componentType));
                        i2 = i3;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.eclipse.jdt.core.dom.Expression");
                    }
                }
                if (t3 != null) {
                    return t3;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
        } else if (Intrinsics.areEqual(c, Boolean.TYPE)) {
            if (i instanceof L111) {
                return (T) Boolean.valueOf(((L111) i).m17344LlLiLL());
            }
            if (Ll1.IL1Iii(i) && (t2 = (T) i.iI()) != null && (t2 instanceof Boolean)) {
                return t2;
            }
        } else if (Intrinsics.areEqual(c, Integer.TYPE)) {
            if ((i instanceof LIiiILi) || (i instanceof C3841IiIi)) {
                T t5 = (T) Integer.decode(i.toString());
                if (t5 != null) {
                    return t5;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
        } else if (Intrinsics.areEqual(c, String.class)) {
            if (i instanceof i1iL1) {
                T t6 = (T) ((i1iL1) i).m17439I();
                if (t6 != null) {
                    return t6;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
            if (Ll1.IL1Iii(i) && (t = (T) i.iI()) != null && (t instanceof String)) {
                return t;
            }
        } else if (c.isAnnotation() && (i instanceof AbstractC3826Lil)) {
            T t7 = (T) INSTANCE.invoke((AbstractC3826Lil) i, c);
            if (t7 != null) {
                return t7;
            }
            throw new TypeCastException("null cannot be cast to non-null type T");
        }
        throw new RuntimeException("Value for " + str + " should be of type " + c.getSimpleName() + " (could not convert from " + i.getClass() + "). Note: only inline constants are supported.");
    }
}
