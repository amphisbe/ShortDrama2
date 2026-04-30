package com.google.common.collect;

import com.google.common.collect.il1L;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ll1l {

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Field f26601IL1Iii;

        public ILil(Field field) {
            this.f26601IL1Iii = field;
            field.setAccessible(true);
        }

        public void IL1Iii(Object obj, int i) {
            try {
                this.f26601IL1Iii.set(obj, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        public void ILil(Object obj, Object obj2) {
            try {
                this.f26601IL1Iii.set(obj, obj2);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static void I1I(Map map, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void Ilil(Li1iLi li1iLi, ObjectInputStream objectInputStream, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            Collection<Object> collection = li1iLi.get(objectInputStream.readObject());
            int i3 = objectInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m6246iILLL1(il1L il1l, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            il1l.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static ILil IL1Iii(Class cls, String str) {
        try {
            return new ILil(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e) {
            throw new AssertionError(e);
        }
    }

    public static void ILL(il1L il1l, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(il1l.entrySet().size());
        for (il1L.IL1Iii iL1Iii : il1l.entrySet()) {
            objectOutputStream.writeObject(iL1Iii.getElement());
            objectOutputStream.writeInt(iL1Iii.getCount());
        }
    }

    public static void ILil(Map map, ObjectInputStream objectInputStream) {
        I1I(map, objectInputStream, objectInputStream.readInt());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m6243IL(Li1iLi li1iLi, ObjectInputStream objectInputStream) throws IOException {
        Ilil(li1iLi, objectInputStream, objectInputStream.readInt());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m6244IiL(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m6245L11I(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m6247lLi1LL(il1L il1l, ObjectInputStream objectInputStream) {
        m6246iILLL1(il1l, objectInputStream, objectInputStream.readInt());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m6248il(Li1iLi li1iLi, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(li1iLi.asMap().size());
        for (Map.Entry<Object, Collection<Object>> entry : li1iLi.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(entry.getValue().size());
            Iterator<Object> it = entry.getValue().iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
