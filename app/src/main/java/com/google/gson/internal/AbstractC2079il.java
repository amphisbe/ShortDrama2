package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter$FilterResult;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.gson.internal.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC2079il {

    /* JADX INFO: renamed from: com.google.gson.internal.丨il$ILil */
    public static abstract class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f27453IL1Iii;

        /* JADX INFO: renamed from: com.google.gson.internal.丨il$ILil$IL1Iii */
        public class IL1Iii extends ILil {

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ Method f27454ILil;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IL1Iii(Method method) {
                super();
                this.f27454ILil = method;
            }

            @Override // com.google.gson.internal.AbstractC2079il.ILil
            public boolean IL1Iii(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f27454ILil.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e) {
                    throw new RuntimeException("Failed invoking canAccess", e);
                }
            }
        }

        /* JADX INFO: renamed from: com.google.gson.internal.丨il$ILil$ILil, reason: collision with other inner class name */
        public class C0475ILil extends ILil {
            public C0475ILil() {
                super();
            }

            @Override // com.google.gson.internal.AbstractC2079il.ILil
            public boolean IL1Iii(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        public ILil() {
        }

        public abstract boolean IL1Iii(AccessibleObject accessibleObject, Object obj);

        static {
            ILil iL1Iii;
            if (IL.m6902IL()) {
                try {
                    iL1Iii = new IL1Iii(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                    iL1Iii = null;
                }
            } else {
                iL1Iii = null;
            }
            if (iL1Iii == null) {
                iL1Iii = new C0475ILil();
            }
            f27453IL1Iii = iL1Iii;
        }
    }

    public static boolean IL1Iii(AccessibleObject accessibleObject, Object obj) {
        return ILil.f27453IL1Iii.IL1Iii(accessibleObject, obj);
    }

    public static ReflectionAccessFilter$FilterResult ILil(List list, Class cls) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return ReflectionAccessFilter$FilterResult.ALLOW;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }
}
