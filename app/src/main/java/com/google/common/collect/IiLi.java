package com.google.common.collect;

import com.google.common.base.Equivalence;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IiLi extends AbstractMap implements ConcurrentMap, Serializable {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final InterfaceC1995lIII f6596ILLIi = new IL1Iii();
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public transient Set f6597I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Equivalence f6598IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final transient AbstractC1994ILl[] f6599L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public transient Set f26505LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final int f6600LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public transient Collection f6601iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient int f6602ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final transient ILL f6603lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient int f6604;

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I11L */
    public static class I11L extends IL implements InterfaceC1996il {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public volatile Object f26506ILil;

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I11L$IL1Iii */
        public static final class IL1Iii implements ILL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final IL1Iii f26507IL1Iii = new IL1Iii();

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public static IL1Iii m5911IiL() {
                return f26507IL1Iii;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 I1I() {
                return LlLI1.WEAK;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 Ilil() {
                return LlLI1.STRONG;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public I11L mo5915lLi1LL(llliI lllii, Object obj, int i, I11L i11l) {
                return i11l == null ? new I11L(lllii.f26517LLL, obj, i, null) : new ILil(lllii.f26517LLL, obj, i, i11l, null);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public llliI IL1Iii(IiLi iiLi, int i) {
                return new llliI(iiLi, i);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public void ILil(llliI lllii, I11L i11l, Object obj) {
                i11l.f26506ILil = obj;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public I11L mo5912IL(llliI lllii, I11L i11l, I11L i11l2) {
                Object key = i11l.getKey();
                if (key == null) {
                    return null;
                }
                I11L i11lMo5915lLi1LL = mo5915lLi1LL(lllii, key, i11l.f26511IL1Iii, i11l2);
                i11lMo5915lLi1LL.f26506ILil = i11l.f26506ILil;
                return i11lMo5915lLi1LL;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I11L$ILil */
        public static final class ILil extends I11L {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final I11L f26508I1I;

            public /* synthetic */ ILil(ReferenceQueue referenceQueue, Object obj, int i, I11L i11l, IL1Iii iL1Iii) {
                this(referenceQueue, obj, i, i11l);
            }

            public ILil(ReferenceQueue referenceQueue, Object obj, int i, I11L i11l) {
                super(referenceQueue, obj, i, null);
                this.f26508I1I = i11l;
            }

            @Override // com.google.common.collect.IiLi.IL, com.google.common.collect.IiLi.InterfaceC1996il
            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public I11L ILil() {
                return this.f26508I1I;
            }
        }

        public /* synthetic */ I11L(ReferenceQueue referenceQueue, Object obj, int i, IL1Iii iL1Iii) {
            this(referenceQueue, obj, i);
        }

        public I11L(ReferenceQueue referenceQueue, Object obj, int i) {
            super(referenceQueue, obj, i);
            this.f26506ILil = null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getValue() {
            return this.f26506ILil;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I11li1 */
    public final class I11li1 extends L11I {
        public I11li1() {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return I1I().getValue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I1I */
    public static abstract class I1I implements InterfaceC1996il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f26509IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26510ILil;

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public InterfaceC1996il ILil() {
            return null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final int I1I() {
            return this.f26510ILil;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getKey() {
            return this.f26509IL1Iii;
        }

        public I1I(Object obj, int i) {
            this.f26509IL1Iii = obj;
            this.f26510ILil = i;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$ILL */
    public interface ILL {
        LlLI1 I1I();

        AbstractC1994ILl IL1Iii(IiLi iiLi, int i);

        void ILil(AbstractC1994ILl abstractC1994ILl, InterfaceC1996il interfaceC1996il, Object obj);

        LlLI1 Ilil();

        /* JADX INFO: renamed from: I丨L */
        InterfaceC1996il mo5912IL(AbstractC1994ILl abstractC1994ILl, InterfaceC1996il interfaceC1996il, InterfaceC1996il interfaceC1996il2);

        /* JADX INFO: renamed from: l丨Li1LL */
        InterfaceC1996il mo5915lLi1LL(AbstractC1994ILl abstractC1994ILl, Object obj, int i, InterfaceC1996il interfaceC1996il);
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$ILil */
    public static abstract class ILil extends LIIlL implements Serializable {
        private static final long serialVersionUID = 3;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final int f6606IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Equivalence f6607L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Equivalence f6608LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final LlLI1 f6609ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public transient ConcurrentMap f6610lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final LlLI1 f6611;

        @Override // com.google.common.collect.AbstractC2032L, com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ConcurrentMap delegate() {
            return this.f6610lliiI1;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m5919IL(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.f6610lliiI1.size());
            for (Map.Entry entry : this.f6610lliiI1.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        public ILil(LlLI1 llLI1, LlLI1 llLI12, Equivalence equivalence, Equivalence equivalence2, int i, ConcurrentMap concurrentMap) {
            this.f6609ill = llLI1;
            this.f6611 = llLI12;
            this.f6607L11 = equivalence;
            this.f6608LlIl = equivalence2;
            this.f6606IIiI = i;
            this.f6610lliiI1 = concurrentMap;
        }

        public LLlIiil I1I(ObjectInputStream objectInputStream) throws IOException {
            return new LLlIiil().m6068iILLL1(objectInputStream.readInt()).m6070il(this.f6609ill).ILL(this.f6611).m6065IiL(this.f6607L11).IL1Iii(this.f6606IIiI);
        }

        public void ILil(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f6610lliiI1.put(object, objectInputStream.readObject());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC1994ILl extends ReentrantLock {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public volatile AtomicReferenceArray f6612IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6613L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f6614LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IiLi f6615ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final AtomicInteger f6616lliiI1 = new AtomicInteger();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public volatile int f6617;

        public void Ilil(ReferenceQueue referenceQueue) {
            int i = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.f6615ill.m5909lLi1LL((InterfaceC1996il) objPoll);
                i++;
            } while (i != 16);
        }

        /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
        public abstract AbstractC1994ILl mo5923L111();

        public void Lil() {
        }

        public void LlLI1() {
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5932lLi1LL(ReferenceQueue referenceQueue) {
            int i = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.f6615ill.m5908iILLL1((InterfaceC1995lIII) objPoll);
                i++;
            } while (i != 16);
        }

        public boolean I1I(Object obj, int i) {
            try {
                boolean z = false;
                if (this.f6617 == 0) {
                    return false;
                }
                InterfaceC1996il interfaceC1996ilILL = ILL(obj, i);
                if (interfaceC1996ilILL != null) {
                    if (interfaceC1996ilILL.getValue() != null) {
                        z = true;
                    }
                }
                return z;
            } finally {
                m5930lIlii();
            }
        }

        public void IL1Iii() {
            if (this.f6617 != 0) {
                lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    Lil();
                    this.f6616lliiI1.set(0);
                    this.f6613L11++;
                    this.f6617 = 0;
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public InterfaceC1996il m5921IL(InterfaceC1996il interfaceC1996il, InterfaceC1996il interfaceC1996il2) {
            return this.f6615ill.f6603lliiI1.mo5912IL(mo5923L111(), interfaceC1996il, interfaceC1996il2);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public InterfaceC1996il m5925L11I(Object obj, int i) {
            if (this.f6617 == 0) {
                return null;
            }
            for (InterfaceC1996il interfaceC1996ilM5933il = m5933il(i); interfaceC1996ilM5933il != null; interfaceC1996ilM5933il = interfaceC1996ilM5933il.ILil()) {
                if (interfaceC1996ilM5933il.I1I() == i) {
                    Object key = interfaceC1996ilM5933il.getKey();
                    if (key == null) {
                        m5936();
                    } else if (this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        return interfaceC1996ilM5933il;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m5927iILLL1() {
            AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.f6617;
            AtomicReferenceArray atomicReferenceArrayM5931llL1ii = m5931llL1ii(length << 1);
            this.f6614LlIl = (atomicReferenceArrayM5931llL1ii.length() * 3) / 4;
            int length2 = atomicReferenceArrayM5931llL1ii.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                InterfaceC1996il interfaceC1996ilILil = (InterfaceC1996il) atomicReferenceArray.get(i2);
                if (interfaceC1996ilILil != null) {
                    InterfaceC1996il interfaceC1996ilILil2 = interfaceC1996ilILil.ILil();
                    int iI1I = interfaceC1996ilILil.I1I() & length2;
                    if (interfaceC1996ilILil2 == null) {
                        atomicReferenceArrayM5931llL1ii.set(iI1I, interfaceC1996ilILil);
                    } else {
                        InterfaceC1996il interfaceC1996il = interfaceC1996ilILil;
                        while (interfaceC1996ilILil2 != null) {
                            int iI1I2 = interfaceC1996ilILil2.I1I() & length2;
                            if (iI1I2 != iI1I) {
                                interfaceC1996il = interfaceC1996ilILil2;
                                iI1I = iI1I2;
                            }
                            interfaceC1996ilILil2 = interfaceC1996ilILil2.ILil();
                        }
                        atomicReferenceArrayM5931llL1ii.set(iI1I, interfaceC1996il);
                        while (interfaceC1996ilILil != interfaceC1996il) {
                            int iI1I3 = interfaceC1996ilILil.I1I() & length2;
                            InterfaceC1996il interfaceC1996ilM5921IL = m5921IL(interfaceC1996ilILil, (InterfaceC1996il) atomicReferenceArrayM5931llL1ii.get(iI1I3));
                            if (interfaceC1996ilM5921IL != null) {
                                atomicReferenceArrayM5931llL1ii.set(iI1I3, interfaceC1996ilM5921IL);
                            } else {
                                i--;
                            }
                            interfaceC1996ilILil = interfaceC1996ilILil.ILil();
                        }
                    }
                }
            }
            this.f6612IIiI = atomicReferenceArrayM5931llL1ii;
            this.f6617 = i;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public void m5930lIlii() {
            if ((this.f6616lliiI1.incrementAndGet() & 63) == 0) {
                m5929lIII();
            }
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public AtomicReferenceArray m5931llL1ii(int i) {
            return new AtomicReferenceArray(i);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public InterfaceC1996il m5933il(int i) {
            return (InterfaceC1996il) this.f6612IIiI.get(i & (r0.length() - 1));
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public InterfaceC1996il m5935l(InterfaceC1996il interfaceC1996il, InterfaceC1996il interfaceC1996il2) {
            int i = this.f6617;
            InterfaceC1996il interfaceC1996ilILil = interfaceC1996il2.ILil();
            while (interfaceC1996il != interfaceC1996il2) {
                InterfaceC1996il interfaceC1996ilM5921IL = m5921IL(interfaceC1996il, interfaceC1996ilILil);
                if (interfaceC1996ilM5921IL != null) {
                    interfaceC1996ilILil = interfaceC1996ilM5921IL;
                } else {
                    i--;
                }
                interfaceC1996il = interfaceC1996il.ILil();
            }
            this.f6617 = i;
            return interfaceC1996ilILil;
        }

        /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public void m5937LLlI1(InterfaceC1996il interfaceC1996il, Object obj) {
            this.f6615ill.f6603lliiI1.ILil(mo5923L111(), interfaceC1996il, obj);
        }

        public AbstractC1994ILl(IiLi iiLi, int i) {
            this.f6615ill = iiLi;
            m5928lIiI(m5931llL1ii(i));
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public static boolean m5920ILl(InterfaceC1996il interfaceC1996il) {
            if (interfaceC1996il.getValue() == null) {
                return true;
            }
            return false;
        }

        public Object I11L(Object obj, int i) {
            lock();
            try {
                iIi1();
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    Object key = interfaceC1996ilILil.getKey();
                    if (interfaceC1996ilILil.I1I() == i && key != null && this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        Object value = interfaceC1996ilILil.getValue();
                        if (value == null && !m5920ILl(interfaceC1996ilILil)) {
                            return null;
                        }
                        this.f6613L11++;
                        InterfaceC1996il interfaceC1996ilM5935l = m5935l(interfaceC1996il, interfaceC1996ilILil);
                        int i2 = this.f6617 - 1;
                        atomicReferenceArray.set(length, interfaceC1996ilM5935l);
                        this.f6617 = i2;
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean I11li1(InterfaceC1996il interfaceC1996il, int i) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = i & (atomicReferenceArray.length() - 1);
                InterfaceC1996il interfaceC1996il2 = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il2; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    if (interfaceC1996ilILil == interfaceC1996il) {
                        this.f6613L11++;
                        InterfaceC1996il interfaceC1996ilM5935l = m5935l(interfaceC1996il2, interfaceC1996ilILil);
                        int i2 = this.f6617 - 1;
                        atomicReferenceArray.set(length, interfaceC1996ilM5935l);
                        this.f6617 = i2;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public InterfaceC1996il ILL(Object obj, int i) {
            return m5925L11I(obj, i);
        }

        public void ILil(ReferenceQueue referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public Object m5922IiL(Object obj, int i) {
            try {
                InterfaceC1996il interfaceC1996ilILL = ILL(obj, i);
                if (interfaceC1996ilILL == null) {
                    m5930lIlii();
                    return null;
                }
                Object value = interfaceC1996ilILL.getValue();
                if (value == null) {
                    m5936();
                }
                return value;
            } finally {
                m5930lIlii();
            }
        }

        public void LL1IL() {
            if (tryLock()) {
                try {
                    LlLI1();
                    this.f6616lliiI1.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public Object m5924Ll1(InterfaceC1996il interfaceC1996il) {
            if (interfaceC1996il.getKey() == null) {
                m5936();
                return null;
            }
            Object value = interfaceC1996il.getValue();
            if (value == null) {
                m5936();
                return null;
            }
            return value;
        }

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public boolean m5926LlLLL(Object obj, int i, Object obj2, Object obj3) {
            lock();
            try {
                iIi1();
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    Object key = interfaceC1996ilILil.getKey();
                    if (interfaceC1996ilILil.I1I() == i && key != null && this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        Object value = interfaceC1996ilILil.getValue();
                        if (value == null) {
                            if (m5920ILl(interfaceC1996ilILil)) {
                                this.f6613L11++;
                                InterfaceC1996il interfaceC1996ilM5935l = m5935l(interfaceC1996il, interfaceC1996ilILil);
                                int i2 = this.f6617 - 1;
                                atomicReferenceArray.set(length, interfaceC1996ilM5935l);
                                this.f6617 = i2;
                            }
                            return false;
                        }
                        if (!this.f6615ill.ILL().m5801IL(obj2, value)) {
                            return false;
                        }
                        this.f6613L11++;
                        m5937LLlI1(interfaceC1996ilILil, obj3);
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void iIi1() {
            LL1IL();
        }

        public Object iIlLiL(Object obj, int i, Object obj2, boolean z) {
            lock();
            try {
                iIi1();
                int i2 = this.f6617 + 1;
                if (i2 > this.f6614LlIl) {
                    m5927iILLL1();
                    i2 = this.f6617 + 1;
                }
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    Object key = interfaceC1996ilILil.getKey();
                    if (interfaceC1996ilILil.I1I() == i && key != null && this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        Object value = interfaceC1996ilILil.getValue();
                        if (value == null) {
                            this.f6613L11++;
                            m5937LLlI1(interfaceC1996ilILil, obj2);
                            this.f6617 = this.f6617;
                            unlock();
                            return null;
                        }
                        if (z) {
                            unlock();
                            return value;
                        }
                        this.f6613L11++;
                        m5937LLlI1(interfaceC1996ilILil, obj2);
                        unlock();
                        return value;
                    }
                }
                this.f6613L11++;
                InterfaceC1996il interfaceC1996ilMo5915lLi1LL = this.f6615ill.f6603lliiI1.mo5915lLi1LL(mo5923L111(), obj, i, interfaceC1996il);
                m5937LLlI1(interfaceC1996ilMo5915lLi1LL, obj2);
                atomicReferenceArray.set(length, interfaceC1996ilMo5915lLi1LL);
                this.f6617 = i2;
                unlock();
                return null;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public void m5928lIiI(AtomicReferenceArray atomicReferenceArray) {
            this.f6614LlIl = (atomicReferenceArray.length() * 3) / 4;
            this.f6612IIiI = atomicReferenceArray;
        }

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public void m5929lIII() {
            LL1IL();
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.f6615ill.ILL().m5801IL(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (m5920ILl(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.f6613L11++;
            r9 = m5935l(r3, r4);
            r10 = r8.f6617 - 1;
            r0.set(r1, r9);
            r8.f6617 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean llliI(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.iIi1()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray r0 = r8.f6612IIiI     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.Ii丨丨Li$丨il r3 = (com.google.common.collect.IiLi.InterfaceC1996il) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.I1I()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                com.google.common.collect.Ii丨丨Li r7 = r8.f6615ill     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r7 = r7.f6598IIiI     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.m5801IL(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.Ii丨丨Li r10 = r8.f6615ill     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r10 = r10.ILL()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.m5801IL(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = m5920ILl(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.f6613L11     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.f6613L11 = r9     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.Ii丨丨Li$丨il r9 = r8.m5935l(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.f6617     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.f6617 = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                com.google.common.collect.Ii丨丨Li$丨il r4 = r4.ILil()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.IiLi.AbstractC1994ILl.llliI(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public boolean m5934lL(Object obj, int i, InterfaceC1995lIII interfaceC1995lIII) {
            lock();
            try {
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    Object key = interfaceC1996ilILil.getKey();
                    if (interfaceC1996ilILil.I1I() == i && key != null && this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        if (((LlLLL) interfaceC1996ilILil).IL1Iii() != interfaceC1995lIII) {
                            return false;
                        }
                        this.f6613L11++;
                        InterfaceC1996il interfaceC1996ilM5935l = m5935l(interfaceC1996il, interfaceC1996ilILil);
                        int i2 = this.f6617 - 1;
                        atomicReferenceArray.set(length, interfaceC1996ilM5935l);
                        this.f6617 = i2;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
        public void m5936() {
            if (tryLock()) {
                try {
                    LlLI1();
                } finally {
                    unlock();
                }
            }
        }

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public Object m59381(Object obj, int i, Object obj2) {
            lock();
            try {
                iIi1();
                AtomicReferenceArray atomicReferenceArray = this.f6612IIiI;
                int length = (atomicReferenceArray.length() - 1) & i;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(length);
                for (InterfaceC1996il interfaceC1996ilILil = interfaceC1996il; interfaceC1996ilILil != null; interfaceC1996ilILil = interfaceC1996ilILil.ILil()) {
                    Object key = interfaceC1996ilILil.getKey();
                    if (interfaceC1996ilILil.I1I() == i && key != null && this.f6615ill.f6598IIiI.m5801IL(obj, key)) {
                        Object value = interfaceC1996ilILil.getValue();
                        if (value == null) {
                            if (m5920ILl(interfaceC1996ilILil)) {
                                this.f6613L11++;
                                InterfaceC1996il interfaceC1996ilM5935l = m5935l(interfaceC1996il, interfaceC1996ilILil);
                                int i2 = this.f6617 - 1;
                                atomicReferenceArray.set(length, interfaceC1996ilM5935l);
                                this.f6617 = i2;
                            }
                            return null;
                        }
                        this.f6613L11++;
                        m5937LLlI1(interfaceC1996ilILil, obj2);
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I丨L, reason: invalid class name */
    public static abstract class IL extends WeakReference implements InterfaceC1996il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26511IL1Iii;

        public InterfaceC1996il ILil() {
            return null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final int I1I() {
            return this.f26511IL1Iii;
        }

        public IL(ReferenceQueue referenceQueue, Object obj, int i) {
            super(obj, referenceQueue);
            this.f26511IL1Iii = i;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getKey() {
            return get();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$I丨iL, reason: invalid class name */
    public final class IiL extends AbstractSet {
        public IiL() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IiLi.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = IiLi.this.get(key)) != null && IiLi.this.ILL().m5801IL(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return IiLi.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IiLi.this.new iILLL1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && IiLi.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IiLi.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$L11丨丨丨1, reason: invalid class name */
    public final class L111 extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6620ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f6621;

        public L111(Object obj, Object obj2) {
            this.f6620ill = obj;
            this.f6621 = obj2;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.f6620ill.equals(entry.getKey()) && this.f6621.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6620ill;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            return this.f6621;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public int hashCode() {
            return this.f6620ill.hashCode() ^ this.f6621.hashCode();
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = IiLi.this.put(this.f6620ill, obj);
            this.f6621 = obj;
            return objPut;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$LL1IL */
    public static final class LL1IL extends WeakReference implements InterfaceC1995lIII {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final InterfaceC1996il f26512IL1Iii;

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public InterfaceC1996il IL1Iii() {
            return this.f26512IL1Iii;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public InterfaceC1995lIII ILil(ReferenceQueue referenceQueue, InterfaceC1996il interfaceC1996il) {
            return new LL1IL(referenceQueue, get(), interfaceC1996il);
        }

        public LL1IL(ReferenceQueue referenceQueue, Object obj, InterfaceC1996il interfaceC1996il) {
            super(obj, referenceQueue);
            this.f26512IL1Iii = interfaceC1996il;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$Lil */
    public static final class Lil extends ILil {
        private static final long serialVersionUID = 3;

        private Object readResolve() {
            return this.f6610lliiI1;
        }

        public Lil(LlLI1 llLI1, LlLI1 llLI12, Equivalence equivalence, Equivalence equivalence2, int i, ConcurrentMap concurrentMap) {
            super(llLI1, llLI12, equivalence, equivalence2, i, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f6610lliiI1 = I1I(objectInputStream).m6067L11I();
            ILil(objectInputStream);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            m5919IL(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$LlLI1 */
    public static abstract class LlLI1 {
        public static final LlLI1 STRONG = new IL1Iii("STRONG", 0);
        public static final LlLI1 WEAK = new ILil("WEAK", 1);
        private static final /* synthetic */ LlLI1[] $VALUES = IL1Iii();

        public LlLI1(String str, int i) {
        }

        public static /* synthetic */ LlLI1[] IL1Iii() {
            return new LlLI1[]{STRONG, WEAK};
        }

        public abstract Equivalence ILil();

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$LlLI1$IL1Iii */
        public enum IL1Iii extends LlLI1 {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.IiLi.LlLI1
            public Equivalence ILil() {
                return Equivalence.I1I();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$LlLI1$ILil */
        public enum ILil extends LlLI1 {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.IiLi.LlLI1
            public Equivalence ILil() {
                return Equivalence.m5800lLi1LL();
            }
        }

        public /* synthetic */ LlLI1(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static LlLI1 valueOf(String str) {
            return (LlLI1) Enum.valueOf(LlLI1.class, str);
        }

        public static LlLI1[] values() {
            return (LlLI1[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$Ll丨1, reason: invalid class name */
    public final class Ll1 extends L11I {
        public Ll1() {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return I1I().getKey();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$L丨1丨1丨I, reason: invalid class name */
    public abstract class L11I implements Iterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public InterfaceC1996il f6623IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public AbstractC1994ILl f6624L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public L111 f26513LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public AtomicReferenceArray f6625LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6627ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public L111 f6628lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6629 = -1;

        public final void IL1Iii() {
            this.f6628lliiI1 = null;
            if (m5939IL() || Ilil()) {
                return;
            }
            while (true) {
                int i = this.f6627ill;
                if (i < 0) {
                    return;
                }
                AbstractC1994ILl[] abstractC1994ILlArr = IiLi.this.f6599L11;
                this.f6627ill = i - 1;
                AbstractC1994ILl abstractC1994ILl = abstractC1994ILlArr[i];
                this.f6624L11 = abstractC1994ILl;
                if (abstractC1994ILl.f6617 != 0) {
                    this.f6625LlIl = this.f6624L11.f6612IIiI;
                    this.f6629 = r0.length() - 1;
                    if (Ilil()) {
                        return;
                    }
                }
            }
        }

        public L11I() {
            this.f6627ill = IiLi.this.f6599L11.length - 1;
            IL1Iii();
        }

        public L111 I1I() {
            L111 l111 = this.f6628lliiI1;
            if (l111 == null) {
                throw new NoSuchElementException();
            }
            this.f26513LLL = l111;
            IL1Iii();
            return this.f26513LLL;
        }

        public boolean Ilil() {
            while (true) {
                int i = this.f6629;
                if (i < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f6625LlIl;
                this.f6629 = i - 1;
                InterfaceC1996il interfaceC1996il = (InterfaceC1996il) atomicReferenceArray.get(i);
                this.f6623IIiI = interfaceC1996il;
                if (interfaceC1996il != null && (ILil(interfaceC1996il) || m5939IL())) {
                    return true;
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m5939IL() {
            InterfaceC1996il interfaceC1996il = this.f6623IIiI;
            if (interfaceC1996il == null) {
                return false;
            }
            while (true) {
                this.f6623IIiI = interfaceC1996il.ILil();
                InterfaceC1996il interfaceC1996il2 = this.f6623IIiI;
                if (interfaceC1996il2 == null) {
                    return false;
                }
                if (ILil(interfaceC1996il2)) {
                    return true;
                }
                interfaceC1996il = this.f6623IIiI;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6628lliiI1 != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC2034i.Ilil(this.f26513LLL != null);
            IiLi.this.remove(this.f26513LLL.getKey());
            this.f26513LLL = null;
        }

        public boolean ILil(InterfaceC1996il interfaceC1996il) {
            try {
                Object key = interfaceC1996il.getKey();
                Object objI1I = IiLi.this.I1I(interfaceC1996il);
                if (objI1I != null) {
                    this.f6628lliiI1 = IiLi.this.new L111(key, objI1I);
                    this.f6624L11.m5930lIlii();
                    return true;
                }
                this.f6624L11.m5930lIlii();
                return false;
            } catch (Throwable th) {
                this.f6624L11.m5930lIlii();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$L丨lLLL, reason: invalid class name */
    public interface LlLLL extends InterfaceC1996il {
        InterfaceC1995lIII IL1Iii();
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$iIi1 */
    public static class iIi1 extends I1I implements LlLLL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public volatile InterfaceC1995lIII f26514I1I;

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$iIi1$IL1Iii */
        public static final class IL1Iii implements ILL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final IL1Iii f26515IL1Iii = new IL1Iii();

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public static IL1Iii m5941IiL() {
                return f26515IL1Iii;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 I1I() {
                return LlLI1.STRONG;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 Ilil() {
                return LlLI1.WEAK;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public iIi1 mo5915lLi1LL(iIlLiL iillil, Object obj, int i, iIi1 iii1) {
                return iii1 == null ? new iIi1(obj, i, null) : new ILil(obj, i, iii1);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public iIlLiL IL1Iii(IiLi iiLi, int i) {
                return new iIlLiL(iiLi, i);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public void ILil(iIlLiL iillil, iIi1 iii1, Object obj) {
                InterfaceC1995lIII interfaceC1995lIII = iii1.f26514I1I;
                iii1.f26514I1I = new LL1IL(iillil.f26516LLL, obj, iii1);
                interfaceC1995lIII.clear();
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public iIi1 mo5912IL(iIlLiL iillil, iIi1 iii1, iIi1 iii12) {
                if (AbstractC1994ILl.m5920ILl(iii1)) {
                    return null;
                }
                iIi1 iii1Mo5915lLi1LL = mo5915lLi1LL(iillil, iii1.f26509IL1Iii, iii1.f26510ILil, iii12);
                iii1Mo5915lLi1LL.f26514I1I = iii1.f26514I1I.ILil(iillil.f26516LLL, iii1Mo5915lLi1LL);
                return iii1Mo5915lLi1LL;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$iIi1$ILil */
        public static final class ILil extends iIi1 {

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public final iIi1 f6630IL;

            public ILil(Object obj, int i, iIi1 iii1) {
                super(obj, i, null);
                this.f6630IL = iii1;
            }

            @Override // com.google.common.collect.IiLi.I1I, com.google.common.collect.IiLi.InterfaceC1996il
            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public iIi1 ILil() {
                return this.f6630IL;
            }
        }

        public /* synthetic */ iIi1(Object obj, int i, IL1Iii iL1Iii) {
            this(obj, i);
        }

        public iIi1(Object obj, int i) {
            super(obj, i);
            this.f26514I1I = IiLi.m5905il();
        }

        @Override // com.google.common.collect.IiLi.LlLLL
        public final InterfaceC1995lIII IL1Iii() {
            return this.f26514I1I;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getValue() {
            return this.f26514I1I.get();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$iIlLiL */
    public static final class iIlLiL extends AbstractC1994ILl {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final ReferenceQueue f26516LLL;

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public iIlLiL mo5923L111() {
            return this;
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void Lil() {
            ILil(this.f26516LLL);
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void LlLI1() {
            m5932lLi1LL(this.f26516LLL);
        }

        public iIlLiL(IiLi iiLi, int i) {
            super(iiLi, i);
            this.f26516LLL = new ReferenceQueue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends L11I {
        public iILLL1() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return I1I();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$lIi丨I, reason: invalid class name */
    public final class lIiI extends AbstractSet {
        public lIiI() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IiLi.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return IiLi.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return IiLi.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IiLi.this.new Ll1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return IiLi.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IiLi.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$lI丨II, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1995lIII {
        InterfaceC1996il IL1Iii();

        InterfaceC1995lIII ILil(ReferenceQueue<Object> referenceQueue, InterfaceC1996il interfaceC1996il);

        void clear();

        Object get();
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$llliI */
    public static final class llliI extends AbstractC1994ILl {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final ReferenceQueue f26517LLL;

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public llliI mo5923L111() {
            return this;
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void Lil() {
            ILil(this.f26517LLL);
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void LlLI1() {
            Ilil(this.f26517LLL);
        }

        public llliI(IiLi iiLi, int i) {
            super(iiLi, i);
            this.f26517LLL = new ReferenceQueue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$ll丨L1ii, reason: invalid class name */
    public static class llL1ii extends I1I implements InterfaceC1996il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public volatile Object f26518I1I;

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$ll丨L1ii$IL1Iii */
        public static final class IL1Iii implements ILL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final IL1Iii f26519IL1Iii = new IL1Iii();

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public static IL1Iii m5950IiL() {
                return f26519IL1Iii;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 I1I() {
                return LlLI1.STRONG;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 Ilil() {
                return LlLI1.STRONG;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public llL1ii mo5915lLi1LL(lIlii lilii, Object obj, int i, llL1ii lll1ii) {
                return lll1ii == null ? new llL1ii(obj, i, null) : new ILil(obj, i, lll1ii);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public llL1ii mo5912IL(lIlii lilii, llL1ii lll1ii, llL1ii lll1ii2) {
                llL1ii lll1iiMo5915lLi1LL = mo5915lLi1LL(lilii, lll1ii.f26509IL1Iii, lll1ii.f26510ILil, lll1ii2);
                lll1iiMo5915lLi1LL.f26518I1I = lll1ii.f26518I1I;
                return lll1iiMo5915lLi1LL;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public lIlii IL1Iii(IiLi iiLi, int i) {
                return new lIlii(iiLi, i);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public void ILil(lIlii lilii, llL1ii lll1ii, Object obj) {
                lll1ii.f26518I1I = obj;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$ll丨L1ii$ILil */
        public static final class ILil extends llL1ii {

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public final llL1ii f6633IL;

            public ILil(Object obj, int i, llL1ii lll1ii) {
                super(obj, i, null);
                this.f6633IL = lll1ii;
            }

            @Override // com.google.common.collect.IiLi.I1I, com.google.common.collect.IiLi.InterfaceC1996il
            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public llL1ii ILil() {
                return this.f6633IL;
            }
        }

        public /* synthetic */ llL1ii(Object obj, int i, IL1Iii iL1Iii) {
            this(obj, i);
        }

        public llL1ii(Object obj, int i) {
            super(obj, i);
            this.f26518I1I = null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getValue() {
            return this.f26518I1I;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements InterfaceC1996il {
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨il, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1996il {
        int I1I();

        InterfaceC1996il ILil();

        Object getKey();

        Object getValue();
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨lL, reason: invalid class name */
    public final class lL extends AbstractCollection {
        public lL() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IiLi.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return IiLi.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return IiLi.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IiLi.this.new I11li1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IiLi.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨l丨, reason: invalid class name */
    public static class l extends IL implements LlLLL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public volatile InterfaceC1995lIII f26520ILil;

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨l丨$IL1Iii */
        public static final class IL1Iii implements ILL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final IL1Iii f26521IL1Iii = new IL1Iii();

            /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
            public static IL1Iii m5956IiL() {
                return f26521IL1Iii;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 I1I() {
                return LlLI1.WEAK;
            }

            @Override // com.google.common.collect.IiLi.ILL
            public LlLI1 Ilil() {
                return LlLI1.WEAK;
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public l mo5915lLi1LL(C1 c1, Object obj, int i, l lVar) {
                return lVar == null ? new l(c1.f26523LLL, obj, i) : new ILil(c1.f26523LLL, obj, i, lVar);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public C1 IL1Iii(IiLi iiLi, int i) {
                return new C1(iiLi, i);
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public void ILil(C1 c1, l lVar, Object obj) {
                InterfaceC1995lIII interfaceC1995lIII = lVar.f26520ILil;
                lVar.f26520ILil = new LL1IL(c1.f6635iI1iI, obj, lVar);
                interfaceC1995lIII.clear();
            }

            @Override // com.google.common.collect.IiLi.ILL
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public l mo5912IL(C1 c1, l lVar, l lVar2) {
                Object key = lVar.getKey();
                if (key == null || AbstractC1994ILl.m5920ILl(lVar)) {
                    return null;
                }
                l lVarMo5915lLi1LL = mo5915lLi1LL(c1, key, lVar.f26511IL1Iii, lVar2);
                lVarMo5915lLi1LL.f26520ILil = lVar.f26520ILil.ILil(c1.f6635iI1iI, lVarMo5915lLi1LL);
                return lVarMo5915lLi1LL;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨l丨$ILil */
        public static final class ILil extends l {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final l f26522I1I;

            @Override // com.google.common.collect.IiLi.IL, com.google.common.collect.IiLi.InterfaceC1996il
            /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public l ILil() {
                return this.f26522I1I;
            }

            public ILil(ReferenceQueue referenceQueue, Object obj, int i, l lVar) {
                super(referenceQueue, obj, i);
                this.f26522I1I = lVar;
            }
        }

        @Override // com.google.common.collect.IiLi.LlLLL
        public final InterfaceC1995lIII IL1Iii() {
            return this.f26520ILil;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1996il
        public final Object getValue() {
            return this.f26520ILil.get();
        }

        public l(ReferenceQueue referenceQueue, Object obj, int i) {
            super(referenceQueue, obj, i);
            this.f26520ILil = IiLi.m5905il();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$丨丨丨1丨, reason: invalid class name */
    public static final class C1 extends AbstractC1994ILl {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final ReferenceQueue f26523LLL;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final ReferenceQueue f6635iI1iI;

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1 mo5923L111() {
            return this;
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void Lil() {
            ILil(this.f26523LLL);
        }

        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        public void LlLI1() {
            Ilil(this.f26523LLL);
            m5932lLi1LL(this.f6635iI1iI);
        }

        public C1(IiLi iiLi, int i) {
            super(iiLi, i);
            this.f26523LLL = new ReferenceQueue();
            this.f6635iI1iI = new ReferenceQueue();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m5904IiL(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).I11L(obj, iM5906IL);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        p016IiL.LlLI1.m416llL1ii(obj);
        p016IiL.LlLI1.m416llL1ii(obj3);
        if (obj2 == null) {
            return false;
        }
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).m5926LlLLL(obj, iM5906IL, obj2, obj3);
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$IL1Iii */
    public class IL1Iii implements InterfaceC1995lIII {
        public InterfaceC1995lIII I1I(ReferenceQueue referenceQueue, lLi1LL lli1ll) {
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public lLi1LL m5918IL() {
            return null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public void clear() {
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public Object get() {
            return null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public /* bridge */ /* synthetic */ InterfaceC1996il IL1Iii() {
            m5918IL();
            return null;
        }

        @Override // com.google.common.collect.IiLi.InterfaceC1995lIII
        public /* bridge */ /* synthetic */ InterfaceC1995lIII ILil(ReferenceQueue referenceQueue, InterfaceC1996il interfaceC1996il) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(interfaceC1996il);
            return I1I(referenceQueue, null);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.Ii丨丨Li$lI丨lii, reason: invalid class name */
    public static final class lIlii extends AbstractC1994ILl {
        @Override // com.google.common.collect.IiLi.AbstractC1994ILl
        /* JADX INFO: renamed from: llI, reason: merged with bridge method [inline-methods] */
        public lIlii mo5923L111() {
            return this;
        }

        public lIlii(IiLi iiLi, int i) {
            super(iiLi, i);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static InterfaceC1995lIII m5905il() {
        return f6596ILLIi;
    }

    public Equivalence ILL() {
        return this.f6603lliiI1.Ilil().ILil();
    }

    public AbstractC1994ILl ILil(int i) {
        return this.f6603lliiI1.IL1Iii(this, i);
    }

    public final AbstractC1994ILl[] Ilil(int i) {
        return new AbstractC1994ILl[i];
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m5906IL(Object obj) {
        return m5904IiL(this.f6598IIiI.Ilil(obj));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public AbstractC1994ILl m5907L11I(int i) {
        return this.f6599L11[(i >>> this.f6604) & this.f6602ill];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (AbstractC1994ILl abstractC1994ILl : this.f6599L11) {
            abstractC1994ILl.IL1Iii();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).I1I(obj, iM5906IL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        AbstractC1994ILl[] abstractC1994ILlArr = this.f6599L11;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = abstractC1994ILlArr.length;
            long j2 = 0;
            for (?? r10 = z; r10 < length; r10++) {
                AbstractC1994ILl abstractC1994ILl = abstractC1994ILlArr[r10];
                int i2 = abstractC1994ILl.f6617;
                ?? r12 = abstractC1994ILl.f6612IIiI;
                for (?? r13 = z; r13 < r12.length(); r13++) {
                    InterfaceC1996il interfaceC1996ilILil = (InterfaceC1996il) r12.get(r13);
                    while (interfaceC1996ilILil != null) {
                        Object objM5924Ll1 = abstractC1994ILl.m5924Ll1(interfaceC1996ilILil);
                        boolean z2 = z;
                        if (objM5924Ll1 != null && ILL().m5801IL(obj, objM5924Ll1)) {
                            return true;
                        }
                        interfaceC1996ilILil = interfaceC1996ilILil.ILil();
                        z = z2;
                    }
                }
                j2 += (long) abstractC1994ILl.f6613L11;
                z = z;
            }
            boolean z3 = z;
            if (j2 == j) {
                return z3;
            }
            i++;
            j = j2;
            z = z3;
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f6597I1L11L;
        if (set != null) {
            return set;
        }
        IiL iiL = new IiL();
        this.f6597I1L11L = iiL;
        return iiL;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).m5922IiL(obj, iM5906IL);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        AbstractC1994ILl[] abstractC1994ILlArr = this.f6599L11;
        long j = 0;
        for (int i = 0; i < abstractC1994ILlArr.length; i++) {
            if (abstractC1994ILlArr[i].f6617 != 0) {
                return false;
            }
            j += (long) abstractC1994ILlArr[i].f6613L11;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < abstractC1994ILlArr.length; i2++) {
            if (abstractC1994ILlArr[i2].f6617 != 0) {
                return false;
            }
            j -= (long) abstractC1994ILlArr[i2].f6613L11;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f26505LLL;
        if (set != null) {
            return set;
        }
        lIiI liii = new lIiI();
        this.f26505LLL = liii;
        return liii;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (AbstractC1994ILl abstractC1994ILl : this.f6599L11) {
            j += (long) abstractC1994ILl.f6617;
        }
        return p280LllL.L11I.Lil(j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f6601iI1iI;
        if (collection != null) {
            return collection;
        }
        lL lLVar = new lL();
        this.f6601iI1iI = lLVar;
        return lLVar;
    }

    public Object writeReplace() {
        return new Lil(this.f6603lliiI1.I1I(), this.f6603lliiI1.Ilil(), this.f6598IIiI, this.f6603lliiI1.Ilil().ILil(), this.f6600LlIl, this);
    }

    public IiLi(LLlIiil lLlIiil, ILL ill) {
        this.f6600LlIl = Math.min(lLlIiil.ILil(), 65536);
        this.f6598IIiI = lLlIiil.m6064IL();
        this.f6603lliiI1 = ill;
        int iMin = Math.min(lLlIiil.I1I(), 1073741824);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.f6600LlIl) {
            i3++;
            i4 <<= 1;
        }
        this.f6604 = 32 - i3;
        this.f6602ill = i4 - 1;
        this.f6599L11 = Ilil(i4);
        int i5 = iMin / i4;
        while (i2 < (i4 * i5 < iMin ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            AbstractC1994ILl[] abstractC1994ILlArr = this.f6599L11;
            if (i < abstractC1994ILlArr.length) {
                abstractC1994ILlArr[i] = ILil(i2);
                i++;
            } else {
                return;
            }
        }
    }

    public static IiLi IL1Iii(LLlIiil lLlIiil) {
        LlLI1 llLI1Ilil = lLlIiil.Ilil();
        LlLI1 llLI1 = LlLI1.STRONG;
        if (llLI1Ilil == llLI1 && lLlIiil.m6069lLi1LL() == llLI1) {
            return new IiLi(lLlIiil, llL1ii.IL1Iii.m5950IiL());
        }
        if (lLlIiil.Ilil() == llLI1 && lLlIiil.m6069lLi1LL() == LlLI1.WEAK) {
            return new IiLi(lLlIiil, iIi1.IL1Iii.m5941IiL());
        }
        LlLI1 llLI1Ilil2 = lLlIiil.Ilil();
        LlLI1 llLI12 = LlLI1.WEAK;
        if (llLI1Ilil2 == llLI12 && lLlIiil.m6069lLi1LL() == llLI1) {
            return new IiLi(lLlIiil, I11L.IL1Iii.m5911IiL());
        }
        if (lLlIiil.Ilil() == llLI12 && lLlIiil.m6069lLi1LL() == llLI12) {
            return new IiLi(lLlIiil, l.IL1Iii.m5956IiL());
        }
        throw new AssertionError();
    }

    public Object I1I(InterfaceC1996il interfaceC1996il) {
        if (interfaceC1996il.getKey() == null) {
            return null;
        }
        return interfaceC1996il.getValue();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5908iILLL1(InterfaceC1995lIII interfaceC1995lIII) {
        InterfaceC1996il interfaceC1996ilIL1Iii = interfaceC1995lIII.IL1Iii();
        int iI1I = interfaceC1996ilIL1Iii.I1I();
        m5907L11I(iI1I).m5934lL(interfaceC1996ilIL1Iii.getKey(), iI1I, interfaceC1995lIII);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5909lLi1LL(InterfaceC1996il interfaceC1996il) {
        int iI1I = interfaceC1996il.I1I();
        m5907L11I(iI1I).I11li1(interfaceC1996il, iI1I);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        p016IiL.LlLI1.m416llL1ii(obj);
        p016IiL.LlLI1.m416llL1ii(obj2);
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).iIlLiL(obj, iM5906IL, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        p016IiL.LlLI1.m416llL1ii(obj);
        p016IiL.LlLI1.m416llL1ii(obj2);
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).iIlLiL(obj, iM5906IL, obj2, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).llliI(obj, iM5906IL, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        p016IiL.LlLI1.m416llL1ii(obj);
        p016IiL.LlLI1.m416llL1ii(obj2);
        int iM5906IL = m5906IL(obj);
        return m5907L11I(iM5906IL).m59381(obj, iM5906IL, obj2);
    }
}
