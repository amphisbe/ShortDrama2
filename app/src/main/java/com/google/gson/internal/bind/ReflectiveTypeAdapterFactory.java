package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.AbstractC2079il;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.L11I;
import com.google.gson.internal.iILLL1;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ReflectiveTypeAdapterFactory implements LlLI1 {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final List f7683IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Excluder f7684L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final JsonAdapterAnnotationTypeAdapterFactory f7685LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.gson.internal.I1I f7686ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final com.google.gson.ILil f7687;

    public class IL1Iii extends I1I {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public final /* synthetic */ iiLIL.IL1Iii f27404ILL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ boolean f7690IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final /* synthetic */ boolean f7691Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ Lil f7692L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ Method f7693iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final /* synthetic */ boolean f7694lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ boolean f7695lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ com.google.gson.I1I f7696il;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(String str, Field field, boolean z, boolean z2, boolean z3, Method method, boolean z4, Lil lil, com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii, boolean z5, boolean z6) {
            super(str, field, z, z2);
            this.f7695lLi1LL = z3;
            this.f7693iILLL1 = method;
            this.f7690IiL = z4;
            this.f7692L11I = lil;
            this.f7696il = i1i;
            this.f27404ILL = iL1Iii;
            this.f7691Ll1 = z5;
            this.f7694lIiI = z6;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.I1I
        public void I1I(p028IILLI.ILil iLil, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f7688IL) {
                if (this.f7695lLi1LL) {
                    Method method = this.f7693iILLL1;
                    if (method == null) {
                        ReflectiveTypeAdapterFactory.I1I(obj, this.f27402ILil);
                    } else {
                        ReflectiveTypeAdapterFactory.I1I(obj, method);
                    }
                }
                Method method2 = this.f7693iILLL1;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e) {
                        throw new JsonIOException("Accessor " + Ii1I1LlI.IL1Iii.m363iILLL1(this.f7693iILLL1, false) + " threw exception", e.getCause());
                    }
                } else {
                    objInvoke = this.f27402ILil.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                iLil.LlLI1(this.f27401IL1Iii);
                (this.f7690IiL ? this.f7692L11I : new com.google.gson.internal.bind.lLi1LL(this.f7696il, this.f7692L11I, this.f27404ILL.getType())).mo4432IL(iLil, objInvoke);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.I1I
        public void IL1Iii(p028IILLI.IL1Iii iL1Iii, int i, Object[] objArr) {
            Object objILil = this.f7692L11I.ILil(iL1Iii);
            if (objILil != null || !this.f7691Ll1) {
                objArr[i] = objILil;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f27400I1I + "' of primitive type; at path " + iL1Iii.getPath());
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.I1I
        public void ILil(p028IILLI.IL1Iii iL1Iii, Object obj) throws IllegalAccessException {
            Object objILil = this.f7692L11I.ILil(iL1Iii);
            if (objILil == null && this.f7691Ll1) {
                return;
            }
            if (this.f7695lLi1LL) {
                ReflectiveTypeAdapterFactory.I1I(obj, this.f27402ILil);
            } else if (this.f7694lIiI) {
                throw new JsonIOException("Cannot set value of 'static final' " + Ii1I1LlI.IL1Iii.m363iILLL1(this.f27402ILil, false));
            }
            this.f27402ILil.set(obj, objILil);
        }
    }

    public static abstract class ILil extends Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f27405IL1Iii;

        public abstract Object Ilil();

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public abstract void mo6929iILLL1(Object obj, p028IILLI.IL1Iii iL1Iii, I1I i1i);

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract Object mo6930lLi1LL(Object obj);

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: I丨L */
        public void mo4432IL(p028IILLI.ILil iLil, Object obj) throws IOException {
            if (obj == null) {
                iLil.iIi1();
                return;
            }
            iLil.Ilil();
            try {
                Iterator it = this.f27405IL1Iii.values().iterator();
                while (it.hasNext()) {
                    ((I1I) it.next()).I1I(iLil, obj);
                }
                iLil.mo1136IiL();
            } catch (IllegalAccessException e) {
                throw Ii1I1LlI.IL1Iii.Ilil(e);
            }
        }

        public ILil(Map map) {
            this.f27405IL1Iii = map;
        }

        @Override // com.google.gson.Lil
        public Object ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            Object objIlil = Ilil();
            try {
                iL1Iii.I1I();
                while (iL1Iii.Lil()) {
                    I1I i1i = (I1I) this.f27405IL1Iii.get(iL1Iii.mo1121LlLLL());
                    if (i1i != null && i1i.f27403Ilil) {
                        mo6929iILLL1(objIlil, iL1Iii, i1i);
                    } else {
                        iL1Iii.LLL();
                    }
                }
                iL1Iii.mo1115IiL();
                return mo6930lLi1LL(objIlil);
            } catch (IllegalAccessException e) {
                throw Ii1I1LlI.IL1Iii.Ilil(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$I丨L, reason: invalid class name */
    public static final class IL extends ILil {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final iILLL1 f27406ILil;

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        /* JADX INFO: renamed from: l丨Li1LL */
        public Object mo6930lLi1LL(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        public Object Ilil() {
            return this.f27406ILil.construct();
        }

        public IL(iILLL1 iilll1, Map map) {
            super(map);
            this.f27406ILil = iilll1;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6929iILLL1(Object obj, p028IILLI.IL1Iii iL1Iii, I1I i1i) {
            i1i.ILil(iL1Iii, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Map f27407Ilil = m6931il();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Object[] f27408I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Constructor f27409ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Map f7697IL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public static Map m6931il() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public void mo6929iILLL1(Object[] objArr, p028IILLI.IL1Iii iL1Iii, I1I i1i) {
            Integer num = (Integer) this.f7697IL.get(i1i.f27400I1I);
            if (num != null) {
                i1i.IL1Iii(iL1Iii, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27409ILil) + "' for field with name '" + i1i.f27400I1I + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Object[] Ilil() {
            return (Object[]) this.f27408I1I.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.ILil
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Object mo6930lLi1LL(Object[] objArr) {
            try {
                return this.f27409ILil.newInstance(objArr);
            } catch (IllegalAccessException e) {
                throw Ii1I1LlI.IL1Iii.Ilil(e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Failed to invoke constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27409ILil) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e3) {
                e = e3;
                throw new RuntimeException("Failed to invoke constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27409ILil) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to invoke constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27409ILil) + "' with args " + Arrays.toString(objArr), e4.getCause());
            }
        }

        public lLi1LL(Class cls, Map map, boolean z) {
            super(map);
            this.f7697IL = new HashMap();
            Constructor constructorM362L11I = Ii1I1LlI.IL1Iii.m362L11I(cls);
            this.f27409ILil = constructorM362L11I;
            if (z) {
                ReflectiveTypeAdapterFactory.I1I(null, constructorM362L11I);
            } else {
                Ii1I1LlI.IL1Iii.m361Ll1(constructorM362L11I);
            }
            String[] strArrM366il = Ii1I1LlI.IL1Iii.m366il(cls);
            for (int i = 0; i < strArrM366il.length; i++) {
                this.f7697IL.put(strArrM366il[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.f27409ILil.getParameterTypes();
            this.f27408I1I = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.f27408I1I[i2] = f27407Ilil.get(parameterTypes[i2]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void I1I(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (AbstractC2079il.IL1Iii(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(Ii1I1LlI.IL1Iii.m363iILLL1(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    public static abstract class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f27400I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f27401IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Field f27402ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final boolean f27403Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean f7688IL;

        public abstract void I1I(p028IILLI.ILil iLil, Object obj);

        public abstract void IL1Iii(p028IILLI.IL1Iii iL1Iii, int i, Object[] objArr);

        public abstract void ILil(p028IILLI.IL1Iii iL1Iii, Object obj);

        public I1I(String str, Field field, boolean z, boolean z2) {
            this.f27401IL1Iii = str;
            this.f27402ILil = field;
            this.f27400I1I = field.getName();
            this.f7688IL = z;
            this.f27403Ilil = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map Ilil(com.google.gson.I1I r22, iiLIL.IL1Iii r23, java.lang.Class r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Ilil(com.google.gson.I1I, iiLIL.IL1Iii, java.lang.Class, boolean, boolean):java.util.Map");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I1I m6926IL(com.google.gson.I1I i1i, Field field, Method method, String str, iiLIL.IL1Iii iL1Iii, boolean z, boolean z2, boolean z3) {
        boolean zIL1Iii = L11I.IL1Iii(iL1Iii.getRawType());
        int modifiers = field.getModifiers();
        boolean z4 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        Ii11i.ILil iLil = (Ii11i.ILil) field.getAnnotation(Ii11i.ILil.class);
        Lil lilILil = iLil != null ? this.f7685LlIl.ILil(this.f7686ill, i1i, iL1Iii, iLil) : null;
        boolean z5 = lilILil != null;
        if (lilILil == null) {
            lilILil = i1i.m6851ILl(iL1Iii);
        }
        return new IL1Iii(str, field, z, z2, z3, method, z5, lilILil, i1i, iL1Iii, zIL1Iii, z4);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m6927iILLL1(Field field, boolean z) {
        return (this.f7684L11.I1I(field.getType(), z) || this.f7684L11.m6887lLi1LL(field, z)) ? false : true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List m6928lLi1LL(Field field) {
        Ii11i.I1I i1i = (Ii11i.I1I) field.getAnnotation(Ii11i.I1I.class);
        if (i1i == null) {
            return Collections.singletonList(this.f7687.translateName(field));
        }
        String strValue = i1i.value();
        String[] strArrAlternate = i1i.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.I1I i1i, com.google.gson.ILil iLil, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f7686ill = i1i;
        this.f7687 = iLil;
        this.f7684L11 = excluder;
        this.f7685LlIl = jsonAdapterAnnotationTypeAdapterFactory;
        this.f7683IIiI = list;
    }

    @Override // com.google.gson.LlLI1
    public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
        boolean z;
        Class rawType = iL1Iii.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultILil = AbstractC2079il.ILil(this.f7683IIiI, rawType);
        if (reflectionAccessFilter$FilterResultILil != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            if (reflectionAccessFilter$FilterResultILil == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (Ii1I1LlI.IL1Iii.ILL(rawType)) {
                return new lLi1LL(rawType, Ilil(i1i, iL1Iii, rawType, z2, true), z2);
            }
            return new IL(this.f7686ill.ILil(iL1Iii), Ilil(i1i, iL1Iii, rawType, z2, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
