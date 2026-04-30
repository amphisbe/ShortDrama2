package p016IiL;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p016IiL.I11L;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I11L {

    public static class I1I implements lL, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f287ill;

        public boolean equals(Object obj) {
            if (obj instanceof I1I) {
                return lIiI.IL1Iii(this.f287ill, ((I1I) obj).f287ill);
            }
            return false;
        }

        @Override // p016IiL.lL
        public Object get() {
            return this.f287ill;
        }

        public int hashCode() {
            return lIiI.ILil(this.f287ill);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f287ill + ")";
        }

        public I1I(Object obj) {
            this.f287ill = obj;
        }
    }

    public static class IL1Iii implements lL, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public volatile transient boolean f288L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public transient Object f289LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient Object f290ill = new Object();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final lL f291;

        @Override // p016IiL.lL
        public Object get() {
            if (!this.f288L11) {
                synchronized (this.f290ill) {
                    try {
                        if (!this.f288L11) {
                            Object obj = this.f291.get();
                            this.f289LlIl = obj;
                            this.f288L11 = true;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return Ll1.IL1Iii(this.f289LlIl);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f288L11) {
                obj = "<supplier that returned " + this.f289LlIl + ">";
            } else {
                obj = this.f291;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }

        public IL1Iii(lL lLVar) {
            this.f291 = (lL) LlLI1.m416llL1ii(lLVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f290ill = new Object();
        }
    }

    public static class ILil implements lL {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final lL f292LlIl = new lL() { // from class: IiL丨丨.llliI
            @Override // p016IiL.lL
            public final Object get() {
                return I11L.ILil.IL1Iii();
            }
        };

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f293L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f294ill = new Object();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public volatile lL f295;

        public static /* synthetic */ Void IL1Iii() {
            throw new IllegalStateException();
        }

        @Override // p016IiL.lL
        public Object get() {
            lL lLVar = this.f295;
            lL lLVar2 = f292LlIl;
            if (lLVar != lLVar2) {
                synchronized (this.f294ill) {
                    try {
                        if (this.f295 != lLVar2) {
                            Object obj = this.f295.get();
                            this.f293L11 = obj;
                            this.f295 = lLVar2;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return Ll1.IL1Iii(this.f293L11);
        }

        public String toString() {
            Object obj = this.f295;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == f292LlIl) {
                obj = "<supplier that returned " + this.f293L11 + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }

        public ILil(lL lLVar) {
            this.f295 = (lL) LlLI1.m416llL1ii(lLVar);
        }
    }

    public static lL IL1Iii(lL lLVar) {
        return ((lLVar instanceof ILil) || (lLVar instanceof IL1Iii)) ? lLVar : lLVar instanceof Serializable ? new IL1Iii(lLVar) : new ILil(lLVar);
    }

    public static lL ILil(Object obj) {
        return new I1I(obj);
    }
}
