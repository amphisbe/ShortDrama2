package iI11;

import iI11.ILil;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jface.text.BadLocationException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iIi1 implements InterfaceC3353ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f29898IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29899ILil;

    public final int ILil(String str, int i, int i2) {
        int i3 = 0;
        ILil.I1I i1iMo10050Ll1 = mo10050Ll1(str, 0);
        int i4 = 0;
        while (i1iMo10050Ll1 != null) {
            int i5 = i1iMo10050Ll1.f29884IL1Iii;
            if (i5 <= -1) {
                break;
            }
            int i6 = i5 + (i1iMo10050Ll1.f29885ILil - 1);
            int i7 = i + i3;
            if (i7 >= this.f29898IL1Iii.size()) {
                this.f29898IL1Iii.add(new lIlii(i4 + i2, i2 + i6, i1iMo10050Ll1.f29883I1I));
            } else {
                this.f29898IL1Iii.add(i7, new lIlii(i4 + i2, i2 + i6, i1iMo10050Ll1.f29883I1I));
            }
            i3++;
            i4 = i6 + 1;
            i1iMo10050Ll1 = mo10050Ll1(str, i4);
        }
        if (i4 >= str.length()) {
            return i3;
        }
        int i8 = i + i3;
        if (i8 >= this.f29898IL1Iii.size()) {
            this.f29898IL1Iii.add(new lIlii(i4 + i2, (i2 + str.length()) - 1, null));
            return i3 + 1;
        }
        lIlii lilii = (lIlii) this.f29898IL1Iii.get(i8);
        int length = str.length() - i4;
        lilii.f29904IL1Iii -= length;
        lilii.f29905ILil += length;
        return i3;
    }

    /* JADX INFO: renamed from: Ll丨1 */
    public abstract ILil.I1I mo10050Ll1(String str, int i);

    @Override // iI11.InterfaceC3353ILl
    public final int I1I(int i) throws BadLocationException {
        int size = this.f29898IL1Iii.size();
        if (i < 0 || i > size) {
            throw new BadLocationException();
        }
        if (size == 0) {
            return 0;
        }
        if (i != size) {
            return ((lIlii) this.f29898IL1Iii.get(i)).f29904IL1Iii;
        }
        lIlii lilii = (lIlii) this.f29898IL1Iii.get(i - 1);
        if (lilii.f29903I1I != null) {
            return lilii.f29904IL1Iii + lilii.f29905ILil;
        }
        throw new BadLocationException();
    }

    @Override // iI11.InterfaceC3353ILl
    public final void IL1Iii(int i, int i2, String str) {
        throw new UnsupportedOperationException();
    }

    public final List ILL() {
        return this.f29898IL1Iii;
    }

    @Override // iI11.InterfaceC3353ILl
    public final void Ilil(String str) {
        this.f29898IL1Iii.clear();
        if (str == null) {
            this.f29899ILil = 0;
        } else {
            this.f29899ILil = str.length();
            ILil(str, 0, 0);
        }
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨L */
    public final String mo10000IL(int i) throws BadLocationException {
        int size = this.f29898IL1Iii.size();
        if (i < 0 || i > size) {
            throw new BadLocationException();
        }
        if (size == 0 || i == size) {
            return null;
        }
        return ((lIlii) this.f29898IL1Iii.get(i)).f29903I1I;
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: I丨iL */
    public final int mo10001IiL() {
        int size = this.f29898IL1Iii.size();
        if (size == 0) {
            return 1;
        }
        return ((lIlii) this.f29898IL1Iii.get(size + (-1))).f29903I1I != null ? size + 1 : size;
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public final int mo10006L11I(int i) throws BadLocationException {
        if (i < 0) {
            throw new BadLocationException("Negative offset : " + i);
        }
        int i2 = this.f29899ILil;
        if (i > i2) {
            throw new BadLocationException("Offset > length: " + i + " > " + this.f29899ILil);
        }
        if (i != i2) {
            return m10053il(i);
        }
        int size = this.f29898IL1Iii.size();
        int i3 = size - 1;
        if (i3 < 0) {
            return 0;
        }
        return ((lIlii) this.f29898IL1Iii.get(i3)).f29903I1I != null ? size : i3;
    }

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: iI丨LLL1 */
    public final LlLI1 mo10008iILLL1(int i) throws BadLocationException {
        int size = this.f29898IL1Iii.size();
        if (i < 0 || i > size) {
            throw new BadLocationException();
        }
        if (size == 0) {
            return new lIlii(0, 0);
        }
        if (i == size) {
            lIlii lilii = (lIlii) this.f29898IL1Iii.get(i - 1);
            return new lIlii(lilii.f29904IL1Iii + lilii.f29905ILil, 0);
        }
        lIlii lilii2 = (lIlii) this.f29898IL1Iii.get(i);
        String str = lilii2.f29903I1I;
        return str != null ? new lIlii(lilii2.f29904IL1Iii, lilii2.f29905ILil - str.length()) : lilii2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m10053il(int i) {
        if (this.f29898IL1Iii.isEmpty()) {
            return -1;
        }
        int size = this.f29898IL1Iii.size() - 1;
        int i2 = 0;
        while (i2 < size) {
            int i3 = (i2 + size) / 2;
            int i4 = ((lIlii) this.f29898IL1Iii.get(i3)).f29904IL1Iii;
            if (i < i4) {
                size = i2 == i3 ? i2 : i3 - 1;
            } else if (i > i4) {
                i2 = size == i3 ? size : i3 + 1;
            } else if (i == i4) {
                i2 = i3;
            }
        }
        return ((lIlii) this.f29898IL1Iii.get(i2)).f29904IL1Iii > i ? i2 - 1 : i2;
    }
}
