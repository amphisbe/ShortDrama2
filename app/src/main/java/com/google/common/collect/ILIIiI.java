package com.google.common.collect;

import com.google.common.collect.InterfaceC2008iiilI;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import p016IiL.L11I;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILIIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final L11I f26503IL1Iii = new IL1Iii();

    public static final class I1I extends ILil implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Object f6590L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6591ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Object f6592;

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object IL1Iii() {
            return this.f6592;
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object ILil() {
            return this.f6591ill;
        }

        @Override // com.google.common.collect.InterfaceC2008iiilI.IL1Iii
        public Object getValue() {
            return this.f6590L11;
        }

        public I1I(Object obj, Object obj2, Object obj3) {
            this.f6591ill = obj;
            this.f6592 = obj2;
            this.f6590L11 = obj3;
        }
    }

    public static abstract class ILil implements InterfaceC2008iiilI.IL1Iii {
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof InterfaceC2008iiilI.IL1Iii) {
                InterfaceC2008iiilI.IL1Iii iL1Iii = (InterfaceC2008iiilI.IL1Iii) obj;
                if (lIiI.IL1Iii(ILil(), iL1Iii.ILil()) && lIiI.IL1Iii(IL1Iii(), iL1Iii.IL1Iii()) && lIiI.IL1Iii(getValue(), iL1Iii.getValue())) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return "(" + ILil() + "," + IL1Iii() + ")=" + getValue();
        }

        public int hashCode() {
            return lIiI.ILil(ILil(), IL1Iii(), getValue());
        }
    }

    public class IL1Iii implements L11I {
        @Override // p016IiL.L11I
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map apply(Map map) {
            return Collections.unmodifiableMap(map);
        }
    }

    public static boolean IL1Iii(InterfaceC2008iiilI interfaceC2008iiilI, Object obj) {
        if (obj == interfaceC2008iiilI) {
            return true;
        }
        if (obj instanceof InterfaceC2008iiilI) {
            return interfaceC2008iiilI.cellSet().equals(((InterfaceC2008iiilI) obj).cellSet());
        }
        return false;
    }

    public static InterfaceC2008iiilI.IL1Iii ILil(Object obj, Object obj2, Object obj3) {
        return new I1I(obj, obj2, obj3);
    }
}
