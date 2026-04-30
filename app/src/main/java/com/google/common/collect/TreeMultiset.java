package com.google.common.collect;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import com.smartdigimkt.x.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class TreeMultiset<E> extends LlLI1 implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient iILLL1 header;
    private final transient iIli1 range;
    private final transient IiL rootReference;

    public class I1I implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public iILLL1 f6881ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public il1L.IL1Iii f6882 = null;

        public I1I() {
            this.f6881ill = TreeMultiset.this.lastNode();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f6881ill == null) {
                return false;
            }
            if (!TreeMultiset.this.range.m6282lIiI(this.f6881ill.llliI())) {
                return true;
            }
            this.f6881ill = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(this.f6882 != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f6882.getElement(), 0);
            this.f6882 = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii next() {
            if (hasNext()) {
                Objects.requireNonNull(this.f6881ill);
                il1L.IL1Iii iL1IiiWrapEntry = TreeMultiset.this.wrapEntry(this.f6881ill);
                this.f6882 = iL1IiiWrapEntry;
                if (this.f6881ill.m61441() == TreeMultiset.this.header) {
                    this.f6881ill = null;
                    return iL1IiiWrapEntry;
                }
                this.f6881ill = this.f6881ill.m61441();
                return iL1IiiWrapEntry;
            }
            throw new NoSuchElementException();
        }
    }

    public class IL1Iii extends LI1l.ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ iILLL1 f6883ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ TreeMultiset f6884;

        public IL1Iii(TreeMultiset treeMultiset, iILLL1 iilll1) {
            this.f6883ill = iilll1;
            this.f6884 = treeMultiset;
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public int getCount() {
            int iI11L = this.f6883ill.I11L();
            return iI11L == 0 ? this.f6884.count(getElement()) : iI11L;
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public Object getElement() {
            return this.f6883ill.llliI();
        }
    }

    public class ILil implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public iILLL1 f6886ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public il1L.IL1Iii f6887;

        public ILil() {
            this.f6886ill = TreeMultiset.this.firstNode();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f6886ill == null) {
                return false;
            }
            if (!TreeMultiset.this.range.m6279Ll1(this.f6886ill.llliI())) {
                return true;
            }
            this.f6886ill = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(this.f6887 != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f6887.getElement(), 0);
            this.f6887 = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii next() {
            if (hasNext()) {
                TreeMultiset treeMultiset = TreeMultiset.this;
                iILLL1 iilll1 = this.f6886ill;
                Objects.requireNonNull(iilll1);
                il1L.IL1Iii iL1IiiWrapEntry = treeMultiset.wrapEntry(iilll1);
                this.f6887 = iL1IiiWrapEntry;
                if (this.f6886ill.m6133LIll() == TreeMultiset.this.header) {
                    this.f6886ill = null;
                    return iL1IiiWrapEntry;
                }
                this.f6886ill = this.f6886ill.m6133LIll();
                return iL1IiiWrapEntry;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f26585IL1Iii;

        public IiL() {
        }

        public void ILil() {
            this.f26585IL1Iii = null;
        }

        public /* synthetic */ IiL(IL1Iii iL1Iii) {
            this();
        }

        public Object I1I() {
            return this.f26585IL1Iii;
        }

        public void IL1Iii(Object obj, Object obj2) {
            if (this.f26585IL1Iii != obj) {
                throw new ConcurrentModificationException();
            }
            this.f26585IL1Iii = obj2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26586I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f26587IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26588ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f26589Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f6888IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public iILLL1 f6889IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public iILLL1 f6890L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public iILLL1 f6891iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public iILLL1 f6892lLi1LL;

        public iILLL1(Object obj, int i) {
            p016IiL.LlLI1.m409IL(i > 0);
            this.f26587IL1Iii = obj;
            this.f26588ILil = i;
            this.f6888IL = i;
            this.f26586I1I = 1;
            this.f26589Ilil = 1;
            this.f6892lLi1LL = null;
            this.f6891iILLL1 = null;
        }

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static long m6126ill(iILLL1 iilll1) {
            if (iilll1 == null) {
                return 0L;
            }
            return iilll1.f6888IL;
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public static int m6130l(iILLL1 iilll1) {
            if (iilll1 == null) {
                return 0;
            }
            return iilll1.f26589Ilil;
        }

        public int I11L() {
            return this.f26588ILil;
        }

        public final iILLL1 I11li1() {
            int i = this.f26588ILil;
            this.f26588ILil = 0;
            TreeMultiset.successor(m61441(), m6133LIll());
            iILLL1 iilll1 = this.f6892lLi1LL;
            if (iilll1 == null) {
                return this.f6891iILLL1;
            }
            iILLL1 iilll12 = this.f6891iILLL1;
            if (iilll12 == null) {
                return iilll1;
            }
            if (iilll1.f26589Ilil >= iilll12.f26589Ilil) {
                iILLL1 iilll1M61441 = m61441();
                iilll1M61441.f6892lLi1LL = this.f6892lLi1LL.m6142(iilll1M61441);
                iilll1M61441.f6891iILLL1 = this.f6891iILLL1;
                iilll1M61441.f26586I1I = this.f26586I1I - 1;
                iilll1M61441.f6888IL = this.f6888IL - ((long) i);
                return iilll1M61441.m6135LlLLL();
            }
            iILLL1 iilll1M6133LIll = m6133LIll();
            iilll1M6133LIll.f6891iILLL1 = this.f6891iILLL1.llI(iilll1M6133LIll);
            iilll1M6133LIll.f6892lLi1LL = this.f6892lLi1LL;
            iilll1M6133LIll.f26586I1I = this.f26586I1I - 1;
            iilll1M6133LIll.f6888IL = this.f6888IL - ((long) i);
            return iilll1M6133LIll.m6135LlLLL();
        }

        /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
        public final void m6132L111() {
            this.f26586I1I = TreeMultiset.distinctElements(this.f6892lLi1LL) + 1 + TreeMultiset.distinctElements(this.f6891iILLL1);
            this.f6888IL = ((long) this.f26588ILil) + m6126ill(this.f6892lLi1LL) + m6126ill(this.f6891iILLL1);
        }

        /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
        public final iILLL1 m6133LIll() {
            iILLL1 iilll1 = this.f6890L11I;
            Objects.requireNonNull(iilll1);
            return iilll1;
        }

        public final void LL1IL() {
            this.f26589Ilil = Math.max(m6130l(this.f6892lLi1LL), m6130l(this.f6891iILLL1)) + 1;
        }

        public final iILLL1 LlLI1(Object obj, int i) {
            this.f6892lLi1LL = new iILLL1(obj, i);
            TreeMultiset.successor(m61441(), this.f6892lLi1LL, this);
            this.f26589Ilil = Math.max(2, this.f26589Ilil);
            this.f26586I1I++;
            this.f6888IL += (long) i;
            return this;
        }

        /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
        public final iILLL1 m6134L1l() {
            p016IiL.LlLI1.m419lL(this.f6892lLi1LL != null);
            iILLL1 iilll1 = this.f6892lLi1LL;
            this.f6892lLi1LL = iilll1.f6891iILLL1;
            iilll1.f6891iILLL1 = this;
            iilll1.f6888IL = this.f6888IL;
            iilll1.f26586I1I = this.f26586I1I;
            m6137lIII();
            iilll1.LL1IL();
            return iilll1;
        }

        /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
        public final iILLL1 m6136l1IIi1() {
            p016IiL.LlLI1.m419lL(this.f6891iILLL1 != null);
            iILLL1 iilll1 = this.f6891iILLL1;
            this.f6891iILLL1 = iilll1.f6892lLi1LL;
            iilll1.f6892lLi1LL = this;
            iilll1.f6888IL = this.f6888IL;
            iilll1.f26586I1I = this.f26586I1I;
            m6137lIII();
            iilll1.LL1IL();
            return iilll1;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final int m6138lIlii() {
            return m6130l(this.f6892lLi1LL) - m6130l(this.f6891iILLL1);
        }

        public final iILLL1 llI(iILLL1 iilll1) {
            iILLL1 iilll12 = this.f6892lLi1LL;
            if (iilll12 == null) {
                return this.f6891iILLL1;
            }
            this.f6892lLi1LL = iilll12.llI(iilll1);
            this.f26586I1I--;
            this.f6888IL -= (long) iilll1.f26588ILil;
            return m6135LlLLL();
        }

        public Object llliI() {
            return AbstractC2033L1l.IL1Iii(this.f26587IL1Iii);
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final iILLL1 m6139llL1ii(Object obj, int i) {
            iILLL1 iilll1 = new iILLL1(obj, i);
            this.f6891iILLL1 = iilll1;
            TreeMultiset.successor(this, iilll1, m6133LIll());
            this.f26589Ilil = Math.max(2, this.f26589Ilil);
            this.f26586I1I++;
            this.f6888IL += (long) i;
            return this;
        }

        /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
        public final iILLL1 m6142(iILLL1 iilll1) {
            iILLL1 iilll12 = this.f6891iILLL1;
            if (iilll12 == null) {
                return this.f6892lLi1LL;
            }
            this.f6891iILLL1 = iilll12.m6142(iilll1);
            this.f26586I1I--;
            this.f6888IL -= (long) iilll1.f26588ILil;
            return m6135LlLLL();
        }

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public final iILLL1 m61441() {
            iILLL1 iilll1 = this.f6889IiL;
            Objects.requireNonNull(iilll1);
            return iilll1;
        }

        /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
        public iILLL1 m6131IIi(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 == null) {
                    iArr[0] = 0;
                    if (i > 0) {
                        return LlLI1(obj, i);
                    }
                } else {
                    this.f6892lLi1LL = iilll1.m6131IIi(comparator, obj, i, iArr);
                    if (i == 0 && iArr[0] != 0) {
                        this.f26586I1I--;
                    } else if (i > 0 && iArr[0] == 0) {
                        this.f26586I1I++;
                    }
                    this.f6888IL += (long) (i - iArr[0]);
                    return m6135LlLLL();
                }
            } else if (iCompare > 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    iArr[0] = 0;
                    if (i > 0) {
                        return m6139llL1ii(obj, i);
                    }
                } else {
                    this.f6891iILLL1 = iilll12.m6131IIi(comparator, obj, i, iArr);
                    if (i == 0 && iArr[0] != 0) {
                        this.f26586I1I--;
                    } else if (i > 0 && iArr[0] == 0) {
                        this.f26586I1I++;
                    }
                    this.f6888IL += (long) (i - iArr[0]);
                    return m6135LlLLL();
                }
            } else {
                int i2 = this.f26588ILil;
                iArr[0] = i2;
                if (i == 0) {
                    return I11li1();
                }
                this.f6888IL += (long) (i - i2);
                this.f26588ILil = i;
                return this;
            }
            return this;
        }

        public iILLL1 Lil(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, llliI());
            boolean z = true;
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 == null) {
                    iArr[0] = 0;
                    return LlLI1(obj, i);
                }
                int i2 = iilll1.f26589Ilil;
                iILLL1 iilll1Lil = iilll1.Lil(comparator, obj, i, iArr);
                this.f6892lLi1LL = iilll1Lil;
                if (iArr[0] == 0) {
                    this.f26586I1I++;
                }
                this.f6888IL += (long) i;
                if (iilll1Lil.f26589Ilil != i2) {
                    return m6135LlLLL();
                }
            } else if (iCompare > 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    iArr[0] = 0;
                    return m6139llL1ii(obj, i);
                }
                int i3 = iilll12.f26589Ilil;
                iILLL1 iilll1Lil2 = iilll12.Lil(comparator, obj, i, iArr);
                this.f6891iILLL1 = iilll1Lil2;
                if (iArr[0] == 0) {
                    this.f26586I1I++;
                }
                this.f6888IL += (long) i;
                if (iilll1Lil2.f26589Ilil != i3) {
                    return m6135LlLLL();
                }
            } else {
                int i4 = this.f26588ILil;
                iArr[0] = i4;
                long j = i;
                if (((long) i4) + j > 2147483647L) {
                    z = false;
                }
                p016IiL.LlLI1.m409IL(z);
                this.f26588ILil += i;
                this.f6888IL += j;
                return this;
            }
            return this;
        }

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public final iILLL1 m6135LlLLL() {
            int iM6138lIlii = m6138lIlii();
            if (iM6138lIlii != -2) {
                if (iM6138lIlii != 2) {
                    LL1IL();
                    return this;
                }
                Objects.requireNonNull(this.f6892lLi1LL);
                if (this.f6892lLi1LL.m6138lIlii() < 0) {
                    this.f6892lLi1LL = this.f6892lLi1LL.m6136l1IIi1();
                }
                return m6134L1l();
            }
            Objects.requireNonNull(this.f6891iILLL1);
            if (this.f6891iILLL1.m6138lIlii() > 0) {
                this.f6891iILLL1 = this.f6891iILLL1.m6134L1l();
            }
            return m6136l1IIi1();
        }

        public final iILLL1 iIi1(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 != null) {
                    return (iILLL1) p016IiL.ILL.IL1Iii(iilll1.iIi1(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    return null;
                }
                return iilll12.iIi1(comparator, obj);
            }
            return this;
        }

        public int iIlLiL(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 == null) {
                    return 0;
                }
                return iilll1.iIlLiL(comparator, obj);
            }
            if (iCompare > 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    return 0;
                }
                return iilll12.iIlLiL(comparator, obj);
            }
            return this.f26588ILil;
        }

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public final void m6137lIII() {
            m6132L111();
            LL1IL();
        }

        public String toString() {
            return LI1l.m6044iILLL1(llliI(), I11L()).toString();
        }

        /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
        public iILLL1 m6140iILLl(Comparator comparator, Object obj, int i, int i2, int[] iArr) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        return LlLI1(obj, i2);
                    }
                } else {
                    this.f6892lLi1LL = iilll1.m6140iILLl(comparator, obj, i, i2, iArr);
                    int i3 = iArr[0];
                    if (i3 == i) {
                        if (i2 == 0 && i3 != 0) {
                            this.f26586I1I--;
                        } else if (i2 > 0 && i3 == 0) {
                            this.f26586I1I++;
                        }
                        this.f6888IL += (long) (i2 - i3);
                    }
                    return m6135LlLLL();
                }
            } else if (iCompare > 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        return m6139llL1ii(obj, i2);
                    }
                } else {
                    this.f6891iILLL1 = iilll12.m6140iILLl(comparator, obj, i, i2, iArr);
                    int i4 = iArr[0];
                    if (i4 == i) {
                        if (i2 == 0 && i4 != 0) {
                            this.f26586I1I--;
                        } else if (i2 > 0 && i4 == 0) {
                            this.f26586I1I++;
                        }
                        this.f6888IL += (long) (i2 - i4);
                    }
                    return m6135LlLLL();
                }
            } else {
                int i5 = this.f26588ILil;
                iArr[0] = i5;
                if (i == i5) {
                    if (i2 == 0) {
                        return I11li1();
                    }
                    this.f6888IL += (long) (i2 - i5);
                    this.f26588ILil = i2;
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public final iILLL1 m6141lL(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare > 0) {
                iILLL1 iilll1 = this.f6891iILLL1;
                if (iilll1 != null) {
                    return (iILLL1) p016IiL.ILL.IL1Iii(iilll1.m6141lL(comparator, obj), this);
                }
            } else if (iCompare != 0) {
                iILLL1 iilll12 = this.f6892lLi1LL;
                if (iilll12 == null) {
                    return null;
                }
                return iilll12.m6141lL(comparator, obj);
            }
            return this;
        }

        /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public iILLL1 m6143LLlI1(Comparator comparator, Object obj, int i, int[] iArr) {
            int iCompare = comparator.compare(obj, llliI());
            if (iCompare < 0) {
                iILLL1 iilll1 = this.f6892lLi1LL;
                if (iilll1 == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f6892lLi1LL = iilll1.m6143LLlI1(comparator, obj, i, iArr);
                int i2 = iArr[0];
                if (i2 > 0) {
                    if (i >= i2) {
                        this.f26586I1I--;
                        this.f6888IL -= (long) i2;
                    } else {
                        this.f6888IL -= (long) i;
                    }
                }
                if (i2 == 0) {
                    return this;
                }
                return m6135LlLLL();
            }
            if (iCompare > 0) {
                iILLL1 iilll12 = this.f6891iILLL1;
                if (iilll12 == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f6891iILLL1 = iilll12.m6143LLlI1(comparator, obj, i, iArr);
                int i3 = iArr[0];
                if (i3 > 0) {
                    if (i >= i3) {
                        this.f26586I1I--;
                        this.f6888IL -= (long) i3;
                    } else {
                        this.f6888IL -= (long) i;
                    }
                }
                return m6135LlLLL();
            }
            int i4 = this.f26588ILil;
            iArr[0] = i4;
            if (i >= i4) {
                return I11li1();
            }
            this.f26588ILil = i4 - i;
            this.f6888IL -= (long) i;
            return this;
        }

        public iILLL1() {
            this.f26587IL1Iii = null;
            this.f26588ILil = 1;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL {
        public static final lLi1LL SIZE = new IL1Iii("SIZE", 0);
        public static final lLi1LL DISTINCT = new ILil("DISTINCT", 1);
        private static final /* synthetic */ lLi1LL[] $VALUES = IL1Iii();

        /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$l丨Li1LL$IL1Iii */
        public enum IL1Iii extends lLi1LL {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.TreeMultiset.lLi1LL
            public long I1I(iILLL1 iilll1) {
                if (iilll1 == null) {
                    return 0L;
                }
                return iilll1.f6888IL;
            }

            @Override // com.google.common.collect.TreeMultiset.lLi1LL
            public int ILil(iILLL1 iilll1) {
                return iilll1.f26588ILil;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$l丨Li1LL$ILil */
        public enum ILil extends lLi1LL {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.TreeMultiset.lLi1LL
            public int ILil(iILLL1 iilll1) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.lLi1LL
            public long I1I(iILLL1 iilll1) {
                if (iilll1 == null) {
                    return 0L;
                }
                return iilll1.f26586I1I;
            }
        }

        public lLi1LL(String str, int i) {
        }

        public static /* synthetic */ lLi1LL[] IL1Iii() {
            return new lLi1LL[]{SIZE, DISTINCT};
        }

        public abstract long I1I(iILLL1 iilll1);

        public abstract int ILil(iILLL1 iilll1);

        public /* synthetic */ lLi1LL(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static lLi1LL valueOf(String str) {
            return (lLi1LL) Enum.valueOf(lLi1LL.class, str);
        }

        public static lLi1LL[] values() {
            return (lLi1LL[]) $VALUES.clone();
        }
    }

    public TreeMultiset(IiL iiL, iIli1 iili1, iILLL1 iilll1) {
        super(iili1.ILil());
        this.rootReference = iiL;
        this.range = iili1;
        this.header = iilll1;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(AbstractC2026llL1.m6249lLi1LL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(iILLL1 iilll1, iILLL1 iilll12) {
        iilll1.f6890L11I = iilll12;
        iilll12.f6889IiL = iilll1;
    }

    @Override // com.google.common.collect.il1L
    public int count(Object obj) {
        try {
            iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
            if (this.range.I1I(obj) && iilll1 != null) {
                return iilll1.iIlLiL(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.AbstractC2035il
    public int distinctElements() {
        return L11I.Lil(aggregateForEntries(lLi1LL.DISTINCT));
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int setCount(E e, int i) {
        AbstractC2034i.ILil(i, "count");
        if (!this.range.I1I(e)) {
            p016IiL.LlLI1.m409IL(i == 0);
            return 0;
        }
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        if (iilll1 == null) {
            if (i > 0) {
                add(e, i);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.IL1Iii(iilll1, iilll1.m6131IIi(comparator(), e, i, iArr));
        return iArr[0];
    }

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$I丨L, reason: invalid class name */
    public static /* synthetic */ class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26584IL1Iii;

        static {
            int[] iArr = new int[BoundType.values().length];
            f26584IL1Iii = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26584IL1Iii[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private long aggregateAboveRange(lLi1LL lli1ll, iILLL1 iilll1) {
        long jI1I;
        long jAggregateAboveRange;
        if (iilll1 == null) {
            return 0L;
        }
        int iCompare = comparator().compare(AbstractC2033L1l.IL1Iii(this.range.m6278IiL()), iilll1.llliI());
        if (iCompare > 0) {
            return aggregateAboveRange(lli1ll, iilll1.f6891iILLL1);
        }
        if (iCompare == 0) {
            int i = IL.f26584IL1Iii[this.range.m6281iILLL1().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return lli1ll.I1I(iilll1.f6891iILLL1);
                }
                throw new AssertionError();
            }
            jI1I = lli1ll.ILil(iilll1);
            jAggregateAboveRange = lli1ll.I1I(iilll1.f6891iILLL1);
        } else {
            jI1I = lli1ll.I1I(iilll1.f6891iILLL1) + ((long) lli1ll.ILil(iilll1));
            jAggregateAboveRange = aggregateAboveRange(lli1ll, iilll1.f6892lLi1LL);
        }
        return jI1I + jAggregateAboveRange;
    }

    private long aggregateBelowRange(lLi1LL lli1ll, iILLL1 iilll1) {
        long jI1I;
        long jAggregateBelowRange;
        if (iilll1 == null) {
            return 0L;
        }
        int iCompare = comparator().compare(AbstractC2033L1l.IL1Iii(this.range.m6283lLi1LL()), iilll1.llliI());
        if (iCompare < 0) {
            return aggregateBelowRange(lli1ll, iilll1.f6892lLi1LL);
        }
        if (iCompare == 0) {
            int i = IL.f26584IL1Iii[this.range.Ilil().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return lli1ll.I1I(iilll1.f6892lLi1LL);
                }
                throw new AssertionError();
            }
            jI1I = lli1ll.ILil(iilll1);
            jAggregateBelowRange = lli1ll.I1I(iilll1.f6892lLi1LL);
        } else {
            jI1I = lli1ll.I1I(iilll1.f6892lLi1LL) + ((long) lli1ll.ILil(iilll1));
            jAggregateBelowRange = aggregateBelowRange(lli1ll, iilll1.f6891iILLL1);
        }
        return jI1I + jAggregateBelowRange;
    }

    private long aggregateForEntries(lLi1LL lli1ll) {
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        long jI1I = lli1ll.I1I(iilll1);
        if (this.range.m6280L11I()) {
            jI1I -= aggregateBelowRange(lli1ll, iilll1);
        }
        return this.range.m6284il() ? jI1I - aggregateAboveRange(lli1ll, iilll1) : jI1I;
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(AbstractC2026llL1.m6249lLi1LL()) : new TreeMultiset<>(comparator);
    }

    public static int distinctElements(iILLL1 iilll1) {
        if (iilll1 == null) {
            return 0;
        }
        return iilll1.f26586I1I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public iILLL1 firstNode() {
        iILLL1 iilll1M6133LIll;
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        if (iilll1 == null) {
            return null;
        }
        if (this.range.m6280L11I()) {
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.range.m6283lLi1LL());
            iilll1M6133LIll = iilll1.iIi1(comparator(), objIL1Iii);
            if (iilll1M6133LIll == null) {
                return null;
            }
            if (this.range.Ilil() == BoundType.OPEN && comparator().compare(objIL1Iii, iilll1M6133LIll.llliI()) == 0) {
                iilll1M6133LIll = iilll1M6133LIll.m6133LIll();
            }
        } else {
            iilll1M6133LIll = this.header.m6133LIll();
        }
        if (iilll1M6133LIll == this.header || !this.range.I1I(iilll1M6133LIll.llliI())) {
            return null;
        }
        return iilll1M6133LIll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public iILLL1 lastNode() {
        iILLL1 iilll1M61441;
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        if (iilll1 == null) {
            return null;
        }
        if (this.range.m6284il()) {
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.range.m6278IiL());
            iilll1M61441 = iilll1.m6141lL(comparator(), objIL1Iii);
            if (iilll1M61441 == null) {
                return null;
            }
            if (this.range.m6281iILLL1() == BoundType.OPEN && comparator().compare(objIL1Iii, iilll1M61441.llliI()) == 0) {
                iilll1M61441 = iilll1M61441.m61441();
            }
        } else {
            iilll1M61441 = this.header.m61441();
        }
        if (iilll1M61441 == this.header || !this.range.I1I(iilll1M61441.llliI())) {
            return null;
        }
        return iilll1M61441;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public il1L.IL1Iii wrapEntry(iILLL1 iilll1) {
        return new IL1Iii(this, iilll1);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int add(E e, int i) {
        AbstractC2034i.ILil(i, "occurrences");
        if (i == 0) {
            return count(e);
        }
        p016IiL.LlLI1.m409IL(this.range.I1I(e));
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        if (iilll1 != null) {
            int[] iArr = new int[1];
            this.rootReference.IL1Iii(iilll1, iilll1.Lil(comparator(), e, i, iArr));
            return iArr[0];
        }
        comparator().compare(e, e);
        iILLL1 iilll12 = new iILLL1(e, i);
        iILLL1 iilll13 = this.header;
        successor(iilll13, iilll12, iilll13);
        this.rootReference.IL1Iii(iilll1, iilll12);
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.m6280L11I() || this.range.m6284il()) {
            lILIlI.m6190IL(entryIterator());
            return;
        }
        iILLL1 iilll1M6133LIll = this.header.m6133LIll();
        while (true) {
            iILLL1 iilll1 = this.header;
            if (iilll1M6133LIll == iilll1) {
                successor(iilll1, iilll1);
                this.rootReference.ILil();
                return;
            }
            iILLL1 iilll1M6133LIll2 = iilll1M6133LIll.m6133LIll();
            iilll1M6133LIll.f26588ILil = 0;
            iilll1M6133LIll.f6892lLi1LL = null;
            iilll1M6133LIll.f6891iILLL1 = null;
            iilll1M6133LIll.f6889IiL = null;
            iilll1M6133LIll.f6890L11I = null;
            iilll1M6133LIll = iilll1M6133LIll2;
        }
    }

    @Override // com.google.common.collect.LlLI1
    public Iterator<il1L.IL1Iii> descendingEntryIterator() {
        return new I1I();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<il1L.IL1Iii> entryIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI headMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.ILL(iIli1.m6276ILl(comparator(), e, boundType)), this.header);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int remove(Object obj, int i) {
        AbstractC2034i.ILil(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        int[] iArr = new int[1];
        try {
            if (this.range.I1I(obj) && iilll1 != null) {
                this.rootReference.IL1Iii(iilll1, iilll1.m6143LLlI1(comparator(), obj, i, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        return L11I.Lil(aggregateForEntries(lLi1LL.SIZE));
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI tailMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.ILL(iIli1.m6277IL(comparator(), e, boundType)), this.header);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        ll1l.IL1Iii(LlLI1.class, "comparator").ILil(this, comparator);
        ll1l.IL1Iii(TreeMultiset.class, SessionDescription.ATTR_RANGE).ILil(this, iIli1.IL1Iii(comparator));
        ll1l.IL1Iii(TreeMultiset.class, "rootReference").ILil(this, new IiL(null));
        iILLL1 iilll1 = new iILLL1();
        ll1l.IL1Iii(TreeMultiset.class, g.B).ILil(this, iilll1);
        successor(iilll1, iilll1);
        ll1l.m6247lLi1LL(this, objectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(iILLL1 iilll1, iILLL1 iilll12, iILLL1 iilll13) {
        successor(iilll1, iilll12);
        successor(iilll12, iilll13);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        ll1l.ILL(this, objectOutputStream);
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI, com.google.common.collect.InterfaceC2022li
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ Ii1I1LlI descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<E> elementIterator() {
        return LI1l.Ilil(entryIterator());
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ il1L.IL1Iii firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return LI1l.m6043L11I(this);
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ il1L.IL1Iii lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ il1L.IL1Iii pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ il1L.IL1Iii pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.LlLI1, com.google.common.collect.Ii1I1LlI
    public /* bridge */ /* synthetic */ Ii1I1LlI subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        LllL.IL1Iii(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = iIli1.IL1Iii(comparator);
        iILLL1 iilll1 = new iILLL1();
        this.header = iilll1;
        successor(iilll1, iilll1);
        this.rootReference = new IiL(null);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public boolean setCount(E e, int i, int i2) {
        AbstractC2034i.ILil(i2, "newCount");
        AbstractC2034i.ILil(i, "oldCount");
        p016IiL.LlLI1.m409IL(this.range.I1I(e));
        iILLL1 iilll1 = (iILLL1) this.rootReference.I1I();
        if (iilll1 != null) {
            int[] iArr = new int[1];
            this.rootReference.IL1Iii(iilll1, iilll1.m6140iILLl(comparator(), e, i, i2, iArr));
            return iArr[0] == i;
        }
        if (i != 0) {
            return false;
        }
        if (i2 > 0) {
            add(e, i2);
        }
        return true;
    }
}
