package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.IL11L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL11L extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final Object f6558ILLIi = new Object();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public transient Collection f6559I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public transient int f6560IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public transient Object[] f6561L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public transient Set f26502LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public transient Object[] f6562LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public transient Set f6563iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public transient Object f6564ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public transient int f6565lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public transient int[] f6566;

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$I1I */
    public class I1I extends lLi1LL {
        public I1I() {
            super(IL11L.this, null);
        }

        @Override // com.google.common.collect.IL11L.lLi1LL
        public Object ILil(int i) {
            return IL11L.this.iIilII1(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$IL1Iii */
    public class IL1Iii extends lLi1LL {
        public IL1Iii() {
            super(IL11L.this, null);
        }

        @Override // com.google.common.collect.IL11L.lLi1LL
        public Object ILil(int i) {
            return IL11L.this.m5894l1IIi1(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$ILil */
    public class ILil extends lLi1LL {
        public ILil() {
            super(IL11L.this, null);
        }

        @Override // com.google.common.collect.IL11L.lLi1LL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry ILil(int i) {
            return IL11L.this.new IiL(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$I丨L, reason: invalid class name */
    public class IL extends AbstractSet {
        public IL() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IL11L.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapLlliI = IL11L.this.llliI();
            if (mapLlliI != null) {
                return mapLlliI.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iM5899LLlI1 = IL11L.this.m5899LLlI1(entry.getKey());
                if (iM5899LLlI1 != -1 && lIiI.IL1Iii(IL11L.this.iIilII1(iM5899LLlI1), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IL11L.this.m59001();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iLL1IL;
            int iM6297lLi1LL;
            Map mapLlliI = IL11L.this.llliI();
            if (mapLlliI != null) {
                return mapLlliI.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (IL11L.this.m5886IIi() || (iM6297lLi1LL = llI11I.m6297lLi1LL(entry.getKey(), entry.getValue(), (iLL1IL = IL11L.this.LL1IL()), IL11L.this.m5887L11(), IL11L.this.m5893ill(), IL11L.this.m5901(), IL11L.this.m5890LlIl())) == -1) {
                return false;
            }
            IL11L.this.mo5825iILLl(iM6297lLi1LL, iLL1IL);
            IL11L.Ilil(IL11L.this);
            IL11L.this.m5888L111();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IL11L.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$I丨iL, reason: invalid class name */
    public final class IiL extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6572ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6573;

        public IiL(int i) {
            this.f6572ill = IL11L.this.m5894l1IIi1(i);
            this.f6573 = i;
        }

        public final void Ilil() {
            int i = this.f6573;
            if (i == -1 || i >= IL11L.this.size() || !lIiI.IL1Iii(this.f6572ill, IL11L.this.m5894l1IIi1(this.f6573))) {
                this.f6573 = IL11L.this.m5899LLlI1(this.f6572ill);
            }
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6572ill;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            Map mapLlliI = IL11L.this.llliI();
            if (mapLlliI != null) {
                return AbstractC2033L1l.IL1Iii(mapLlliI.get(this.f6572ill));
            }
            Ilil();
            int i = this.f6573;
            return i == -1 ? AbstractC2033L1l.ILil() : IL11L.this.iIilII1(i);
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapLlliI = IL11L.this.llliI();
            if (mapLlliI != null) {
                return AbstractC2033L1l.IL1Iii(mapLlliI.put(this.f6572ill, obj));
            }
            Ilil();
            int i = this.f6573;
            if (i == -1) {
                IL11L.this.put(this.f6572ill, obj);
                return AbstractC2033L1l.ILil();
            }
            Object objIIilII1 = IL11L.this.iIilII1(i);
            IL11L.this.m5896li11(this.f6573, obj);
            return objIIilII1;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends AbstractCollection {
        public L11I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IL11L.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IL11L.this.i1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IL11L.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AbstractSet {
        public iILLL1() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IL11L.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return IL11L.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IL11L.this.m5891L1l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapLlliI = IL11L.this.llliI();
            return mapLlliI != null ? mapLlliI.keySet().remove(obj) : IL11L.this.m5889LIll(obj) != IL11L.f6558ILLIi;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IL11L.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IL11L丨$l丨Li1LL, reason: invalid class name */
    public abstract class lLi1LL implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6576L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6578ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6579;

        public lLi1LL() {
            this.f6578ill = IL11L.this.f6560IIiI;
            this.f6579 = IL11L.this.mo5819LlLLL();
            this.f6576L11 = -1;
        }

        public abstract Object ILil(int i);

        public void I1I() {
            this.f6578ill += 32;
        }

        public final void IL1Iii() {
            if (IL11L.this.f6560IIiI != this.f6578ill) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6579 >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            IL1Iii();
            if (hasNext()) {
                int i = this.f6579;
                this.f6576L11 = i;
                Object objILil = ILil(i);
                this.f6579 = IL11L.this.mo5822lIII(this.f6579);
                return objILil;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            IL1Iii();
            if (this.f6576L11 >= 0) {
                z = true;
            } else {
                z = false;
            }
            AbstractC2034i.Ilil(z);
            I1I();
            IL11L il11l = IL11L.this;
            il11l.remove(il11l.m5894l1IIi1(this.f6576L11));
            this.f6579 = IL11L.this.Lil(this.f6579, this.f6576L11);
            this.f6576L11 = -1;
        }

        public /* synthetic */ lLi1LL(IL11L il11l, IL1Iii iL1Iii) {
            this();
        }
    }

    public IL11L() {
        mo5826(3);
    }

    /* JADX INFO: renamed from: IL丨丨l */
    public void mo5816ILl(int i) {
    }

    public int Lil(int i, int i2) {
        return i - 1;
    }

    public void llI(int i, Object obj, Object obj2, int i2, int i3) {
        m5892iI1iI(i, llI11I.m6293IL(i2, 0, i3));
        m5885ILLIi(i, obj);
        m5896li11(i, obj2);
    }

    /* JADX INFO: renamed from: 丨丨 */
    public void mo5826(int i) {
        p016IiL.LlLI1.Ilil(i >= 0, "Expected size must be >= 0");
        this.f6560IIiI = p280LllL.L11I.m17185IiL(i, 1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public static IL11L I11L(int i) {
        return new IL11L(i);
    }

    public static /* synthetic */ int Ilil(IL11L il11l) {
        int i = il11l.f6565lliiI1;
        il11l.f6565lliiI1 = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static IL11L m5881lIlii() {
        return new IL11L();
    }

    public Set I11li1() {
        return new iILLL1();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public boolean m5886IIi() {
        return this.f6564ill == null;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object m5887L11() {
        Object obj = this.f6564ill;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m5888L111() {
        this.f6560IIiI += 32;
    }

    public final int LL1IL() {
        return (1 << (this.f6560IIiI & 31)) - 1;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Object[] m5890LlIl() {
        Object[] objArr = this.f6562LlIl;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f6563iI1iI;
        if (set != null) {
            return set;
        }
        Set setIIi1 = iIi1();
        this.f6563iI1iI = setIIi1;
        return setIIi1;
    }

    public Set iIi1() {
        return new IL();
    }

    public Map iIlLiL(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int[] m5893ill() {
        int[] iArr = this.f6566;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f26502LLL;
        if (set != null) {
            return set;
        }
        Set setI11li1 = I11li1();
        this.f26502LLL = setI11li1;
        return setI11li1;
    }

    /* JADX INFO: renamed from: lI丨II */
    public int mo5822lIII(int i) {
        int i2 = i + 1;
        if (i2 < this.f6565lliiI1) {
            return i2;
        }
        return -1;
    }

    public Map llliI() {
        Object obj = this.f6564ill;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f6559I1L11L;
        if (collection != null) {
            return collection;
        }
        Collection collectionM5897lL = m5897lL();
        this.f6559I1L11L = collectionM5897lL;
        return collectionM5897lL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Collection m5897lL() {
        return new L11I();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Object[] m5901() {
        Object[] objArr = this.f6561L11;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public IL11L(int i) {
        mo5826(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i >= 0) {
            mo5826(i);
            for (int i2 = 0; i2 < i; i2++) {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException("Invalid size: " + i);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itM59001 = m59001();
        while (itM59001.hasNext()) {
            Map.Entry entry = (Map.Entry) itM59001.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m5884I1L11L(int i) {
        this.f6560IIiI = llI11I.m6293IL(this.f6560IIiI, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    /* JADX INFO: renamed from: IIi丨丨I */
    public void mo5815IIiI(int i) {
        this.f6566 = Arrays.copyOf(m5893ill(), i);
        this.f6561L11 = Arrays.copyOf(m5901(), i);
        this.f6562LlIl = Arrays.copyOf(m5890LlIl(), i);
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m5885ILLIi(int i, Object obj) {
        m5901()[i] = obj;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final Object m5889LIll(Object obj) {
        if (m5886IIi()) {
            return f6558ILLIi;
        }
        int iLL1IL = LL1IL();
        int iM6297lLi1LL = llI11I.m6297lLi1LL(obj, null, iLL1IL, m5887L11(), m5893ill(), m5901(), null);
        if (iM6297lLi1LL == -1) {
            return f6558ILLIi;
        }
        Object objIIilII1 = iIilII1(iM6297lLi1LL);
        mo5825iILLl(iM6297lLi1LL, iLL1IL);
        this.f6565lliiI1--;
        m5888L111();
        return objIIilII1;
    }

    public final int LLL(int i, int i2, int i3, int i4) {
        Object objIL1Iii = llI11I.IL1Iii(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            llI11I.m6295L11I(objIL1Iii, i3 & i5, i4 + 1);
        }
        Object objM5887L11 = m5887L11();
        int[] iArrM5893ill = m5893ill();
        for (int i6 = 0; i6 <= i; i6++) {
            int iM6294IiL = llI11I.m6294IiL(objM5887L11, i6);
            while (iM6294IiL != 0) {
                int i7 = iM6294IiL - 1;
                int i8 = iArrM5893ill[i7];
                int iILil = llI11I.ILil(i8, i) | i6;
                int i9 = iILil & i5;
                int iM6294IiL2 = llI11I.m6294IiL(objIL1Iii, i9);
                llI11I.m6295L11I(objIL1Iii, i9, iM6294IiL);
                iArrM5893ill[i7] = llI11I.m6293IL(iILil, iM6294IiL2, i5);
                iM6294IiL = llI11I.I1I(i8, i);
            }
        }
        this.f6564ill = objIL1Iii;
        m5884I1L11L(i5);
        return i5;
    }

    public int LlLI1() {
        p016IiL.LlLI1.I11L(m5886IIi(), "Arrays already allocated");
        int i = this.f6560IIiI;
        int iM6298il = llI11I.m6298il(i);
        this.f6564ill = llI11I.IL1Iii(iM6298il);
        m5884I1L11L(iM6298il - 1);
        this.f6566 = new int[i];
        this.f6561L11 = new Object[i];
        this.f6562LlIl = new Object[i];
        return i;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public Iterator m5891L1l() {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.keySet().iterator();
        }
        return new IL1Iii();
    }

    /* JADX INFO: renamed from: L丨lLLL */
    public int mo5819LlLLL() {
        if (isEmpty()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m5886IIi()) {
            return;
        }
        m5888L111();
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            this.f6560IIiI = p280LllL.L11I.m17185IiL(size(), 3, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
            mapLlliI.clear();
            this.f6564ill = null;
            this.f6565lliiI1 = 0;
            return;
        }
        Arrays.fill(m5901(), 0, this.f6565lliiI1, (Object) null);
        Arrays.fill(m5890LlIl(), 0, this.f6565lliiI1, (Object) null);
        llI11I.m6296iILLL1(m5887L11());
        Arrays.fill(m5893ill(), 0, this.f6565lliiI1, 0);
        this.f6565lliiI1 = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.containsKey(obj);
        }
        if (m5899LLlI1(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.containsValue(obj);
        }
        for (int i = 0; i < this.f6565lliiI1; i++) {
            if (lIiI.IL1Iii(obj, iIilII1(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.get(obj);
        }
        int iM5899LLlI1 = m5899LLlI1(obj);
        if (iM5899LLlI1 == -1) {
            return null;
        }
        mo5816ILl(iM5899LLlI1);
        return iIilII1(iM5899LLlI1);
    }

    public Iterator i1() {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.values().iterator();
        }
        return new I1I();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m5892iI1iI(int i, int i2) {
        m5893ill()[i] = i2;
    }

    public final Object iIilII1(int i) {
        return m5890LlIl()[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final Object m5894l1IIi1(int i) {
        return m5901()[i];
    }

    /* JADX INFO: renamed from: ll丨L1ii */
    public Map mo5823llL1ii() {
        Map mapIIlLiL = iIlLiL(LL1IL() + 1);
        int iMo5819LlLLL = mo5819LlLLL();
        while (iMo5819LlLLL >= 0) {
            mapIIlLiL.put(m5894l1IIi1(iMo5819LlLLL), iIilII1(iMo5819LlLLL));
            iMo5819LlLLL = mo5822lIII(iMo5819LlLLL);
        }
        this.f6564ill = mapIIlLiL;
        this.f6566 = null;
        this.f6561L11 = null;
        this.f6562LlIl = null;
        m5888L111();
        return mapIIlLiL;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m5895lliiI1(int i) {
        int iMin;
        int length = m5893ill().length;
        if (i > length && (iMin = Math.min(LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            mo5815IIiI(iMin);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m5896li11(int i, Object obj) {
        m5890LlIl()[i] = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (m5886IIi()) {
            LlLI1();
        }
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.put(obj, obj2);
        }
        int[] iArrM5893ill = m5893ill();
        Object[] objArrM5901 = m5901();
        Object[] objArrM5890LlIl = m5890LlIl();
        int i = this.f6565lliiI1;
        int i2 = i + 1;
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iLL1IL = LL1IL();
        int i3 = iM6187IL & iLL1IL;
        int iM6294IiL = llI11I.m6294IiL(m5887L11(), i3);
        if (iM6294IiL == 0) {
            if (i2 > iLL1IL) {
                iLL1IL = LLL(iLL1IL, llI11I.Ilil(iLL1IL), iM6187IL, i);
            } else {
                llI11I.m6295L11I(m5887L11(), i3, i2);
            }
        } else {
            int iILil = llI11I.ILil(iM6187IL, iLL1IL);
            int i4 = 0;
            while (true) {
                int i5 = iM6294IiL - 1;
                int i6 = iArrM5893ill[i5];
                if (llI11I.ILil(i6, iLL1IL) == iILil && lIiI.IL1Iii(obj, objArrM5901[i5])) {
                    Object obj3 = objArrM5890LlIl[i5];
                    objArrM5890LlIl[i5] = obj2;
                    mo5816ILl(i5);
                    return obj3;
                }
                int iI1I = llI11I.I1I(i6, iLL1IL);
                i4++;
                if (iI1I == 0) {
                    if (i4 >= 9) {
                        return mo5823llL1ii().put(obj, obj2);
                    }
                    if (i2 > iLL1IL) {
                        iLL1IL = LLL(iLL1IL, llI11I.Ilil(iLL1IL), iM6187IL, i);
                    } else {
                        iArrM5893ill[i5] = llI11I.m6293IL(i6, i2, iLL1IL);
                    }
                } else {
                    obj = obj;
                    obj2 = obj2;
                    iM6294IiL = iI1I;
                }
            }
        }
        int i7 = iLL1IL;
        m5895lliiI1(i2);
        llI(i, obj, obj2, iM6187IL, i7);
        this.f6565lliiI1 = i2;
        m5888L111();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.remove(obj);
        }
        Object objM5889LIll = m5889LIll(obj);
        if (objM5889LIll == f6558ILLIi) {
            return null;
        }
        return objM5889LIll;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.size();
        }
        return this.f6565lliiI1;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public void mo5825iILLl(int i, int i2) {
        Object objM5887L11 = m5887L11();
        int[] iArrM5893ill = m5893ill();
        Object[] objArrM5901 = m5901();
        Object[] objArrM5890LlIl = m5890LlIl();
        int size = size();
        int i3 = size - 1;
        if (i < i3) {
            Object obj = objArrM5901[i3];
            objArrM5901[i] = obj;
            objArrM5890LlIl[i] = objArrM5890LlIl[i3];
            objArrM5901[i3] = null;
            objArrM5890LlIl[i3] = null;
            iArrM5893ill[i] = iArrM5893ill[i3];
            iArrM5893ill[i3] = 0;
            int iM6187IL = AbstractC2016l11.m6187IL(obj) & i2;
            int iM6294IiL = llI11I.m6294IiL(objM5887L11, iM6187IL);
            if (iM6294IiL == size) {
                llI11I.m6295L11I(objM5887L11, iM6187IL, i + 1);
                return;
            }
            while (true) {
                int i4 = iM6294IiL - 1;
                int i5 = iArrM5893ill[i4];
                int iI1I = llI11I.I1I(i5, i2);
                if (iI1I == size) {
                    iArrM5893ill[i4] = llI11I.m6293IL(i5, i + 1, i2);
                    return;
                }
                iM6294IiL = iI1I;
            }
        } else {
            objArrM5901[i] = null;
            objArrM5890LlIl[i] = null;
            iArrM5893ill[i] = 0;
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final int m5898l(int i) {
        return m5893ill()[i];
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m5899LLlI1(Object obj) {
        if (m5886IIi()) {
            return -1;
        }
        int iM6187IL = AbstractC2016l11.m6187IL(obj);
        int iLL1IL = LL1IL();
        int iM6294IiL = llI11I.m6294IiL(m5887L11(), iM6187IL & iLL1IL);
        if (iM6294IiL == 0) {
            return -1;
        }
        int iILil = llI11I.ILil(iM6187IL, iLL1IL);
        do {
            int i = iM6294IiL - 1;
            int iM5898l = m5898l(i);
            if (llI11I.ILil(iM5898l, iLL1IL) == iILil && lIiI.IL1Iii(obj, m5894l1IIi1(i))) {
                return i;
            }
            iM6294IiL = llI11I.I1I(iM5898l, iLL1IL);
        } while (iM6294IiL != 0);
        return -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Iterator m59001() {
        Map mapLlliI = llliI();
        if (mapLlliI != null) {
            return mapLlliI.entrySet().iterator();
        }
        return new ILil();
    }
}
