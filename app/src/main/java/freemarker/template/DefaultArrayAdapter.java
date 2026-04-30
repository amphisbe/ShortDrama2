package freemarker.template;

import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class DefaultArrayAdapter extends LlIl implements InterfaceC3345ill, freemarker.template.IL1Iii, p082LlllL.I1I, Serializable {

    public static class I1I extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final byte[] f15015ill;

        public I1I(byte[] bArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15015ill = bArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            byte[] bArr = this.f15015ill;
            if (i < bArr.length) {
                return wrap(Byte.valueOf(bArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15015ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15015ill.length;
        }
    }

    public static class ILL extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object[] f15016ill;

        public ILL(Object[] objArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15016ill = objArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            Object[] objArr = this.f15016ill;
            if (i < objArr.length) {
                return wrap(objArr[i]);
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15016ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15016ill.length;
        }
    }

    public static class ILil extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final boolean[] f15017ill;

        public ILil(boolean[] zArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15017ill = zArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            boolean[] zArr = this.f15017ill;
            if (i < zArr.length) {
                return wrap(Boolean.valueOf(zArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15017ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15017ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$I丨L, reason: invalid class name */
    public static class IL extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final char[] f15018ill;

        public IL(char[] cArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15018ill = cArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            char[] cArr = this.f15018ill;
            if (i < cArr.length) {
                return wrap(Character.valueOf(cArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15018ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15018ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$I丨iL, reason: invalid class name */
    public static class IiL extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f15019ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f15020;

        public IiL(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15019ill = obj;
            this.f15020 = Array.getLength(obj);
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0 || i >= this.f15020) {
                return null;
            }
            return wrap(Array.get(this.f15019ill, i));
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15019ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15020;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$Ll丨1, reason: invalid class name */
    public static class Ll1 extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final short[] f15021ill;

        public Ll1(short[] sArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15021ill = sArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            short[] sArr = this.f15021ill;
            if (i < sArr.length) {
                return wrap(Short.valueOf(sArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15021ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15021ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$L丨1丨1丨I, reason: invalid class name */
    public static class L11I extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int[] f15022ill;

        public L11I(int[] iArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15022ill = iArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            int[] iArr = this.f15022ill;
            if (i < iArr.length) {
                return wrap(Integer.valueOf(iArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15022ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15022ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final float[] f15023ill;

        public iILLL1(float[] fArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15023ill = fArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            float[] fArr = this.f15023ill;
            if (i < fArr.length) {
                return wrap(Float.valueOf(fArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15023ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15023ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final double[] f15024ill;

        public lLi1LL(double[] dArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15024ill = dArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            double[] dArr = this.f15024ill;
            if (i < dArr.length) {
                return wrap(Double.valueOf(dArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15024ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15024ill.length;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.DefaultArrayAdapter$丨il, reason: invalid class name and case insensitive filesystem */
    public static class C3343il extends DefaultArrayAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final long[] f15025ill;

        public C3343il(long[] jArr, InterfaceC3344ILl interfaceC3344ILl) {
            super(interfaceC3344ILl);
            this.f15025ill = jArr;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public L111 get(int i) {
            if (i < 0) {
                return null;
            }
            long[] jArr = this.f15025ill;
            if (i < jArr.length) {
                return wrap(Long.valueOf(jArr[i]));
            }
            return null;
        }

        @Override // freemarker.template.DefaultArrayAdapter, p082LlllL.I1I
        public Object getWrappedObject() {
            return this.f15025ill;
        }

        @Override // freemarker.template.DefaultArrayAdapter, freemarker.template.InterfaceC3345ill
        public int size() {
            return this.f15025ill.length;
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public abstract /* synthetic */ L111 get(int i) throws TemplateModelException;

    @Override // p082LlllL.I1I
    public abstract /* synthetic */ Object getWrappedObject();

    @Override // freemarker.template.InterfaceC3345ill
    public abstract /* synthetic */ int size() throws TemplateModelException;

    private DefaultArrayAdapter(InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
    }

    public static DefaultArrayAdapter adapt(Object obj, Lil lil) {
        Class<?> componentType = obj.getClass().getComponentType();
        if (componentType != null) {
            if (componentType.isPrimitive()) {
                if (componentType == Integer.TYPE) {
                    return new L11I((int[]) obj, lil);
                }
                if (componentType == Double.TYPE) {
                    return new lLi1LL((double[]) obj, lil);
                }
                if (componentType == Long.TYPE) {
                    return new C3343il((long[]) obj, lil);
                }
                if (componentType == Boolean.TYPE) {
                    return new ILil((boolean[]) obj, lil);
                }
                if (componentType == Float.TYPE) {
                    return new iILLL1((float[]) obj, lil);
                }
                if (componentType == Character.TYPE) {
                    return new IL((char[]) obj, lil);
                }
                if (componentType == Short.TYPE) {
                    return new Ll1((short[]) obj, lil);
                }
                if (componentType == Byte.TYPE) {
                    return new I1I((byte[]) obj, lil);
                }
                return new IiL(obj, lil);
            }
            return new ILL((Object[]) obj, lil);
        }
        throw new IllegalArgumentException("Not an array");
    }

    @Override // freemarker.template.IL1Iii
    public final Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }
}
