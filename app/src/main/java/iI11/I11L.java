package iI11;

import com.safedk.android.analytics.brandsafety.m;
import com.thinkup.core.common.n.mo;
import iI11.ILil;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.eclipse.jface.text.BadLocationException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I11L implements InterfaceC3353ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f29859IL1Iii;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f29860I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f29861IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f29862ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public IL1Iii f29863Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f15152IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public byte f15153IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii f15154iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii f15155lLi1LL;

        public int IL1Iii() {
            return this.f29860I1I - this.f15152IL.length();
        }

        public final String toString() {
            byte b = this.f15153IiL;
            return "[" + this.f29862ILil + "+" + IL1Iii() + "+" + this.f15152IL.length() + "|" + this.f29861IL1Iii + "|" + (b != -2 ? b != -1 ? b != 0 ? b != 1 ? b != 2 ? Byte.toString(b) : "++" : "+" : m.ae : "-" : "--") + "]";
        }

        public IL1Iii(int i, String str) {
            this.f29860I1I = i;
            this.f15152IL = str;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m10003LIll(IL1Iii iL1Iii, int i, int i2) {
        m10009ill(iL1Iii, null, i, i2);
    }

    public abstract ILil.I1I LlLI1(String str, int i);

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final LlLI1 mo10008iILLL1(int i) throws BadLocationException {
        try {
            IL1Iii iL1Iii = this.f29859IL1Iii;
            int i2 = i;
            int i3 = 0;
            while (true) {
                if (iL1Iii == null) {
                    ILL(i);
                }
                int i4 = iL1Iii.f29861IL1Iii;
                if (i2 == i4) {
                    return new I11li1(i3 + iL1Iii.f29862ILil, iL1Iii.IL1Iii());
                }
                if (i2 < i4) {
                    iL1Iii = iL1Iii.f15155lLi1LL;
                } else {
                    i2 -= i4 + 1;
                    i3 += iL1Iii.f29862ILil + iL1Iii.f29860I1I;
                    iL1Iii = iL1Iii.f15154iILLL1;
                }
            }
        } catch (BadLocationException e) {
            if (i > 0 && i == mo10001IiL()) {
                int i5 = i - 1;
                IL1Iii iL1Iii2 = this.f29859IL1Iii;
                int i6 = i5;
                int i7 = 0;
                while (true) {
                    if (iL1Iii2 == null) {
                        ILL(i5);
                    }
                    int i8 = iL1Iii2.f29861IL1Iii;
                    if (i6 == i8) {
                        break;
                    }
                    if (i6 < i8) {
                        iL1Iii2 = iL1Iii2.f15155lLi1LL;
                    } else {
                        i6 -= i8 + 1;
                        i7 += iL1Iii2.f29862ILil + iL1Iii2.f29860I1I;
                        iL1Iii2 = iL1Iii2.f15154iILLL1;
                    }
                }
                int i9 = i7 + iL1Iii2.f29862ILil;
                int i10 = iL1Iii2.f29860I1I;
                if (i10 > 0) {
                    return new I11li1(i9 + i10, 0);
                }
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m10018l(IL1Iii iL1Iii, String str, int i, int i2) {
        ILil.I1I i1iLlLI1 = str == null ? null : LlLI1(str, 0);
        if (i1iLlLI1 == null || i1iLlLI1.f29883I1I == null) {
            m10005L1l(iL1Iii, (str != null ? str.length() : 0) - i);
            return;
        }
        int i3 = i2 - i;
        String str2 = iL1Iii.f15152IL;
        int i4 = i1iLlLI1.f29884IL1Iii + i1iLlLI1.f29885ILil;
        m10005L1l(iL1Iii, i4 - i2);
        iL1Iii.f15152IL = i1iLlLI1.f29883I1I;
        ILil.I1I i1iLlLI12 = LlLI1(str, i4);
        while (i1iLlLI12 != null) {
            int i5 = (i1iLlLI12.f29884IL1Iii - i4) + i1iLlLI12.f29885ILil;
            iL1Iii = m10004Ll1(iL1Iii, i5, i1iLlLI12.f29883I1I);
            i4 += i5;
            i1iLlLI12 = LlLI1(str, i4);
        }
        m10004Ll1(iL1Iii, (i3 + str.length()) - i4, str2);
    }

    public final void I11L(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        byte b = iL1Iii.f15153IiL;
        if (b == 1) {
            m10002L111(iL1Iii, iL1Iii2);
        } else if (b == -1) {
            m100211(iL1Iii, iL1Iii2);
        }
    }

    public final boolean I11li1(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        byte b = iL1Iii.f15153IiL;
        if (b == -1) {
            m10020LLlI1(iL1Iii, iL1Iii2);
            return false;
        }
        if (b == 1) {
            m9998ILl(iL1Iii, iL1Iii2);
            return false;
        }
        if (b == 0) {
            m10012lIII(iL1Iii2);
            iL1Iii.f15153IiL = (byte) 1;
            iL1Iii2.f15153IiL = (byte) -1;
        }
        return true;
    }

    @Override // iI11.InterfaceC3353ILl
    public final void IL1Iii(int i, int i2, String str) throws BadLocationException {
        int i3;
        int i4;
        IL1Iii iL1Iii = this.f29859IL1Iii;
        int i5 = i;
        while (true) {
            if (iL1Iii == null) {
                ILL(i);
            }
            int i6 = iL1Iii.f29862ILil;
            if (i5 < i6) {
                iL1Iii = iL1Iii.f15155lLi1LL;
            } else {
                i3 = i5 - i6;
                i4 = iL1Iii.f29860I1I;
                if (i3 < i4 || (i3 == i4 && iL1Iii.f15154iILLL1 == null)) {
                    break;
                }
                i5 = i3 - i4;
                iL1Iii = iL1Iii.f15154iILLL1;
            }
        }
        int i7 = i - i3;
        int i8 = i + i2;
        IL1Iii iL1IiiM10013lIlii = i8 < i4 + i7 ? iL1Iii : m10013lIlii(i8);
        int i9 = (i7 + iL1Iii.f29860I1I) - i;
        if (iL1Iii == iL1IiiM10013lIlii) {
            m10018l(iL1Iii, str, i2, i9);
        } else {
            llliI(iL1Iii, iL1IiiM10013lIlii, str, i2, i9);
        }
    }

    public final void ILL(int i) throws BadLocationException {
        throw new BadLocationException();
    }

    public final byte ILil(IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            return (byte) 0;
        }
        return (byte) (Math.max((int) ILil(iL1Iii.f15155lLi1LL), (int) ILil(iL1Iii.f15154iILLL1)) + 1);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m9998ILl(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        IL1Iii iL1Iii3 = iL1Iii.f15154iILLL1;
        m10007LlLLL(iL1Iii);
        m10012lIII(iL1Iii2);
        byte b = iL1Iii3.f15153IiL;
        if (b == -1) {
            iL1Iii.f15153IiL = (byte) 0;
            iL1Iii2.f15153IiL = (byte) 1;
            iL1Iii3.f15153IiL = (byte) 0;
        } else if (b == 0) {
            iL1Iii.f15153IiL = (byte) 0;
            iL1Iii2.f15153IiL = (byte) 0;
        } else if (b == 1) {
            iL1Iii.f15153IiL = (byte) -1;
            iL1Iii2.f15153IiL = (byte) 0;
            iL1Iii3.f15153IiL = (byte) 0;
        }
    }

    @Override // iI11.InterfaceC3353ILl
    public final void Ilil(String str) {
        this.f29859IL1Iii = new IL1Iii(0, "");
        try {
            IL1Iii(0, 0, str);
        } catch (BadLocationException unused) {
            throw new InternalError();
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m9999IIi(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        while (true) {
            IL1Iii iL1Iii3 = iL1Iii2;
            IL1Iii iL1Iii4 = iL1Iii;
            iL1Iii = iL1Iii3;
            if (iL1Iii == null) {
                return;
            }
            if (iL1Iii4 == iL1Iii.f15155lLi1LL) {
                iL1Iii.f15153IiL = (byte) (iL1Iii.f15153IiL - 1);
            } else {
                iL1Iii.f15153IiL = (byte) (iL1Iii.f15153IiL + 1);
            }
            byte b = iL1Iii.f15153IiL;
            if (b == -2) {
                m10017lL(iL1Iii4);
                return;
            } else {
                if (b != -1 && b != 1) {
                    if (b != 2) {
                        return;
                    }
                    I11L(iL1Iii4);
                    return;
                }
                iL1Iii2 = iL1Iii.f29863Ilil;
            }
        }
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int mo10001IiL() {
        int i = 0;
        for (IL1Iii iL1Iii = this.f29859IL1Iii; iL1Iii != null; iL1Iii = iL1Iii.f15154iILLL1) {
            i += iL1Iii.f29861IL1Iii + 1;
        }
        return i;
    }

    public final void LL1IL(IL1Iii iL1Iii, IL1Iii iL1Iii2, boolean z) {
        if (iL1Iii == null) {
            if (iL1Iii2 == null) {
                this.f29859IL1Iii = new IL1Iii(0, "");
            } else {
                this.f29859IL1Iii = iL1Iii2;
            }
        } else if (z) {
            iL1Iii.f15155lLi1LL = iL1Iii2;
        } else {
            iL1Iii.f15154iILLL1 = iL1Iii2;
        }
        if (iL1Iii2 != null) {
            iL1Iii2.f29863Ilil = iL1Iii;
        }
    }

    public final int Lil(int i) throws BadLocationException {
        int i2;
        IL1Iii iL1Iii = this.f29859IL1Iii;
        int i3 = 0;
        int i4 = i;
        while (true) {
            if (iL1Iii == null) {
                ILL(i);
            }
            int i5 = iL1Iii.f29862ILil;
            if (i4 < i5) {
                iL1Iii = iL1Iii.f15155lLi1LL;
            } else {
                int i6 = i4 - i5;
                i2 = i3 + iL1Iii.f29861IL1Iii;
                int i7 = iL1Iii.f29860I1I;
                if (i6 < i7 || (i6 == i7 && iL1Iii.f15154iILLL1 == null)) {
                    break;
                }
                i4 = i6 - i7;
                i3 = i2 + 1;
                iL1Iii = iL1Iii.f15154iILLL1;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final IL1Iii m10004Ll1(IL1Iii iL1Iii, int i, String str) {
        IL1Iii iL1Iii2 = new IL1Iii(i, str);
        IL1Iii iL1Iii3 = iL1Iii.f15154iILLL1;
        if (iL1Iii3 == null) {
            LL1IL(iL1Iii, iL1Iii2, false);
        } else {
            LL1IL(llI(iL1Iii3), iL1Iii2, true);
        }
        m10003LIll(iL1Iii2, i, 1);
        m9999IIi(iL1Iii2);
        return iL1Iii2;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m10005L1l(IL1Iii iL1Iii, int i) {
        int i2 = iL1Iii.f29860I1I + i;
        iL1Iii.f29860I1I = i2;
        boolean z = i2 == 0 && iL1Iii.f15152IL != "";
        int i3 = z ? -1 : 0;
        if (i != 0 || i3 != 0) {
            m10003LIll(iL1Iii, i, i3);
        }
        if (z) {
            m10016il(iL1Iii);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m10007LlLLL(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f15154iILLL1;
        IL1Iii iL1Iii3 = iL1Iii.f29863Ilil;
        LL1IL(iL1Iii3, iL1Iii2, iL1Iii3 == null || iL1Iii == iL1Iii3.f15155lLi1LL);
        LL1IL(iL1Iii, iL1Iii2.f15155lLi1LL, false);
        LL1IL(iL1Iii2, iL1Iii, true);
        iL1Iii2.f29861IL1Iii += iL1Iii.f29861IL1Iii + 1;
        iL1Iii2.f29862ILil += iL1Iii.f29862ILil + iL1Iii.f29860I1I;
    }

    public final int iIi1(int i) throws BadLocationException {
        IL1Iii iL1Iii = this.f29859IL1Iii;
        int i2 = 0;
        int i3 = i;
        while (true) {
            if (iL1Iii == null) {
                ILL(i);
            }
            int i4 = iL1Iii.f29861IL1Iii;
            if (i3 == i4) {
                return i2 + iL1Iii.f29862ILil;
            }
            if (i3 < i4) {
                iL1Iii = iL1Iii.f15155lLi1LL;
            } else {
                i3 -= i4 + 1;
                i2 += iL1Iii.f29862ILil + iL1Iii.f29860I1I;
                iL1Iii = iL1Iii.f15154iILLL1;
            }
        }
    }

    public final boolean iIlLiL(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        byte b = iL1Iii.f15153IiL;
        if (b == 1) {
            m10002L111(iL1Iii, iL1Iii2);
            return false;
        }
        if (b == -1) {
            m100211(iL1Iii, iL1Iii2);
            return false;
        }
        if (b == 0) {
            m10007LlLLL(iL1Iii2);
            iL1Iii.f15153IiL = (byte) -1;
            iL1Iii2.f15153IiL = (byte) 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m10009ill(IL1Iii iL1Iii, IL1Iii iL1Iii2, int i, int i2) {
        IL1Iii iL1Iii3 = iL1Iii.f29863Ilil;
        while (true) {
            IL1Iii iL1Iii4 = iL1Iii3;
            IL1Iii iL1Iii5 = iL1Iii;
            iL1Iii = iL1Iii4;
            if (iL1Iii == iL1Iii2) {
                return;
            }
            if (iL1Iii5 == iL1Iii.f15155lLi1LL) {
                iL1Iii.f29862ILil += i;
                iL1Iii.f29861IL1Iii += i2;
            }
            iL1Iii3 = iL1Iii.f29863Ilil;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final IL1Iii m10010l1IIi1(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        while (true) {
            IL1Iii iL1Iii3 = iL1Iii2;
            IL1Iii iL1Iii4 = iL1Iii;
            iL1Iii = iL1Iii3;
            if (iL1Iii == null) {
                return null;
            }
            if (iL1Iii4 == iL1Iii.f15155lLi1LL) {
                return iL1Iii;
            }
            iL1Iii2 = iL1Iii.f29863Ilil;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m10011lIiI(IL1Iii iL1Iii, IL1Iii iL1Iii2, int i) {
        int i2 = iL1Iii.f29860I1I;
        m10005L1l(iL1Iii, -i2);
        m10005L1l(iL1Iii2, i2 + i);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m10012lIII(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f15155lLi1LL;
        IL1Iii iL1Iii3 = iL1Iii.f29863Ilil;
        LL1IL(iL1Iii3, iL1Iii2, iL1Iii3 == null || iL1Iii == iL1Iii3.f15155lLi1LL);
        LL1IL(iL1Iii, iL1Iii2.f15154iILLL1, true);
        LL1IL(iL1Iii2, iL1Iii, false);
        iL1Iii.f29861IL1Iii -= iL1Iii2.f29861IL1Iii + 1;
        iL1Iii.f29862ILil -= iL1Iii2.f29862ILil + iL1Iii2.f29860I1I;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final IL1Iii m10013lIlii(int i) throws BadLocationException {
        IL1Iii iL1Iii = this.f29859IL1Iii;
        int i2 = i;
        while (true) {
            if (iL1Iii == null) {
                ILL(i);
            }
            int i3 = iL1Iii.f29862ILil;
            if (i2 < i3) {
                iL1Iii = iL1Iii.f15155lLi1LL;
            } else {
                int i4 = i2 - i3;
                int i5 = iL1Iii.f29860I1I;
                if (i4 < i5 || (i4 == i5 && iL1Iii.f15154iILLL1 == null)) {
                    break;
                }
                i2 = i4 - i5;
                iL1Iii = iL1Iii.f15154iILLL1;
            }
        }
        return iL1Iii;
    }

    public final IL1Iii llI(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f15155lLi1LL;
        while (true) {
            IL1Iii iL1Iii3 = iL1Iii2;
            IL1Iii iL1Iii4 = iL1Iii;
            iL1Iii = iL1Iii3;
            if (iL1Iii == null) {
                return iL1Iii4;
            }
            iL1Iii2 = iL1Iii.f15155lLi1LL;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final IL1Iii m10014llL1ii(int i) throws BadLocationException {
        IL1Iii iL1Iii = this.f29859IL1Iii;
        int i2 = i;
        while (true) {
            if (iL1Iii == null) {
                ILL(i);
            }
            int i3 = iL1Iii.f29861IL1Iii;
            if (i2 == i3) {
                return iL1Iii;
            }
            if (i2 < i3) {
                iL1Iii = iL1Iii.f15155lLi1LL;
            } else {
                i2 -= i3 + 1;
                iL1Iii = iL1Iii.f15154iILLL1;
            }
        }
    }

    public String toString() {
        String string;
        byte bILil = ILil(this.f29859IL1Iii);
        int iPow = (int) Math.pow(2.0d, bILil - 1);
        int i = iPow * 30;
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.f29859IL1Iii);
        StringBuilder sb = new StringBuilder((i + 1) * bILil);
        char[] cArr = new char[i / 2];
        Arrays.fill(cArr, ' ');
        for (int i2 = 0; i2 < bILil; i2++) {
            iPow /= 2;
            int iMax = Math.max(0, (iPow * 30) - 15);
            ListIterator listIterator = linkedList.listIterator();
            while (listIterator.hasNext()) {
                sb.append(cArr, 0, iMax);
                IL1Iii iL1Iii = (IL1Iii) listIterator.next();
                if (iL1Iii == null) {
                    listIterator.add(null);
                    string = mo.ono;
                } else {
                    listIterator.set(iL1Iii.f15155lLi1LL);
                    listIterator.add(iL1Iii.f15154iILLL1);
                    string = iL1Iii.toString();
                }
                int length = (31 - string.length()) / 2;
                int length2 = (30 - string.length()) - length;
                sb.append(cArr, 0, length);
                sb.append(string);
                sb.append(cArr, 0, length2);
                sb.append(cArr, 0, iMax);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m10015iILLl(IL1Iii iL1Iii, boolean z) {
        while (iL1Iii != null) {
            if (z) {
                iL1Iii.f15153IiL = (byte) (iL1Iii.f15153IiL + 1);
            } else {
                iL1Iii.f15153IiL = (byte) (iL1Iii.f15153IiL - 1);
            }
            IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
            if (iL1Iii2 != null) {
                z = iL1Iii == iL1Iii2.f15155lLi1LL;
            }
            byte b = iL1Iii.f15153IiL;
            if (b != -2) {
                if (b == -1 || b == 1) {
                    return;
                }
                if (b == 2 && iIlLiL(iL1Iii.f15154iILLL1)) {
                    return;
                }
            } else if (I11li1(iL1Iii.f15155lLi1LL)) {
                return;
            }
            iL1Iii = iL1Iii2;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10016il(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2;
        IL1Iii iL1Iii3 = iL1Iii.f29863Ilil;
        boolean z = false;
        boolean z2 = iL1Iii3 == null || iL1Iii == iL1Iii3.f15155lLi1LL;
        IL1Iii iL1Iii4 = iL1Iii.f15155lLi1LL;
        if (iL1Iii4 == null || (iL1Iii2 = iL1Iii.f15154iILLL1) == null) {
            if (iL1Iii4 == null) {
                iL1Iii4 = iL1Iii.f15154iILLL1;
            }
            LL1IL(iL1Iii3, iL1Iii4, z2);
            z = z2;
        } else {
            if (iL1Iii2.f15155lLi1LL == null) {
                LL1IL(iL1Iii3, iL1Iii2, z2);
                LL1IL(iL1Iii2, iL1Iii.f15155lLi1LL, true);
                iL1Iii2.f29861IL1Iii = iL1Iii.f29861IL1Iii;
                iL1Iii2.f29862ILil = iL1Iii.f29862ILil;
                iL1Iii2.f15153IiL = iL1Iii.f15153IiL;
            } else {
                IL1Iii iL1IiiM10019 = m10019(iL1Iii);
                iL1Iii2 = iL1IiiM10019.f29863Ilil;
                m10009ill(iL1IiiM10019, iL1Iii, -iL1IiiM10019.f29860I1I, -1);
                LL1IL(iL1Iii2, iL1IiiM10019.f15154iILLL1, true);
                LL1IL(iL1IiiM10019, iL1Iii.f15154iILLL1, false);
                LL1IL(iL1IiiM10019, iL1Iii.f15155lLi1LL, true);
                LL1IL(iL1Iii3, iL1IiiM10019, z2);
                iL1IiiM10019.f29861IL1Iii = iL1Iii.f29861IL1Iii;
                iL1IiiM10019.f29862ILil = iL1Iii.f29862ILil;
                iL1IiiM10019.f15153IiL = iL1Iii.f15153IiL;
                z = true;
            }
            iL1Iii3 = iL1Iii2;
        }
        m10015iILLl(iL1Iii3, z);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m10017lL(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f29863Ilil;
        byte b = iL1Iii.f15153IiL;
        if (b == -1) {
            m10020LLlI1(iL1Iii, iL1Iii2);
        } else if (b == 1) {
            m9998ILl(iL1Iii, iL1Iii2);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final IL1Iii m10019(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = iL1Iii.f15154iILLL1;
        return iL1Iii2 != null ? llI(iL1Iii2) : m10010l1IIi1(iL1Iii);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m100211(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        IL1Iii iL1Iii3 = iL1Iii.f15155lLi1LL;
        m10012lIII(iL1Iii);
        m10007LlLLL(iL1Iii2);
        byte b = iL1Iii3.f15153IiL;
        if (b == 1) {
            iL1Iii.f15153IiL = (byte) 0;
            iL1Iii2.f15153IiL = (byte) -1;
            iL1Iii3.f15153IiL = (byte) 0;
        } else if (b == 0) {
            iL1Iii.f15153IiL = (byte) 0;
            iL1Iii2.f15153IiL = (byte) 0;
        } else if (b == -1) {
            iL1Iii.f15153IiL = (byte) 1;
            iL1Iii2.f15153IiL = (byte) 0;
            iL1Iii3.f15153IiL = (byte) 0;
        }
    }

    public I11L(iIi1 iii1) {
        this.f29859IL1Iii = new IL1Iii(0, "");
        List listILL = iii1.ILL();
        int size = listILL.size();
        if (size != 0) {
            lIlii lilii = (lIlii) listILL.get(0);
            String str = lilii.f29903I1I;
            IL1Iii iL1Iii = new IL1Iii(lilii.f29905ILil, str == null ? "" : str);
            this.f29859IL1Iii = iL1Iii;
            for (int i = 1; i < size; i++) {
                lIlii lilii2 = (lIlii) listILL.get(i);
                String str2 = lilii2.f29903I1I;
                if (str2 == null) {
                    str2 = "";
                }
                iL1Iii = m10004Ll1(iL1Iii, lilii2.f29905ILil, str2);
            }
            if (iL1Iii.f15152IL != "") {
                m10004Ll1(iL1Iii, 0, "");
            }
        }
    }

    @Override // iI11.InterfaceC3353ILl
    public final int I1I(int i) {
        return iIi1(i);
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String mo10000IL(int i) {
        String str = m10014llL1ii(i).f15152IL;
        if (str == "") {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m10002L111(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        m10007LlLLL(iL1Iii2);
        iL1Iii.f15153IiL = (byte) 0;
        iL1Iii2.f15153IiL = (byte) 0;
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int mo10006L11I(int i) {
        return Lil(i);
    }

    public final void llliI(IL1Iii iL1Iii, IL1Iii iL1Iii2, String str, int i, int i2) {
        ILil.I1I i1iLlLI1;
        IL1Iii iL1IiiM10019 = m10019(iL1Iii);
        while (iL1IiiM10019 != iL1Iii2) {
            i -= iL1IiiM10019.f29860I1I;
            IL1Iii iL1IiiM100192 = m10019(iL1IiiM10019);
            m10005L1l(iL1IiiM10019, -iL1IiiM10019.f29860I1I);
            iL1IiiM10019 = iL1IiiM100192;
        }
        int length = 0;
        if (str == null) {
            i1iLlLI1 = null;
        } else {
            i1iLlLI1 = LlLI1(str, 0);
        }
        if (i1iLlLI1 != null && i1iLlLI1.f29883I1I != null) {
            int i3 = i1iLlLI1.f29884IL1Iii + i1iLlLI1.f29885ILil;
            m10005L1l(iL1Iii, i3 - i2);
            iL1Iii.f15152IL = i1iLlLI1.f29883I1I;
            int i4 = i - i2;
            ILil.I1I i1iLlLI12 = LlLI1(str, i3);
            while (i1iLlLI12 != null) {
                int i5 = (i1iLlLI12.f29884IL1Iii - i3) + i1iLlLI12.f29885ILil;
                iL1Iii = m10004Ll1(iL1Iii, i5, i1iLlLI12.f29883I1I);
                i3 += i5;
                i1iLlLI12 = LlLI1(str, i3);
            }
            m10005L1l(iL1Iii2, (str.length() - i3) - i4);
            return;
        }
        if (str != null) {
            length = str.length();
        }
        m10011lIiI(iL1Iii, iL1Iii2, length - i);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m10020LLlI1(IL1Iii iL1Iii, IL1Iii iL1Iii2) {
        m10012lIII(iL1Iii2);
        iL1Iii.f15153IiL = (byte) 0;
        iL1Iii2.f15153IiL = (byte) 0;
    }
}
