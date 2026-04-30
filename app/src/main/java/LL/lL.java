package ll;

import java.util.ArrayList;
import java.util.List;
import p2841.AbstractC3824IiL;

/* JADX INFO: renamed from: ll.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lL extends l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f31454IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f31455ILil;

    @Override // ll.l
    public boolean Ilil() {
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public l m13388L11I(AbstractC3824IiL abstractC3824IiL) {
        return m13391il(abstractC3824IiL, null);
    }

    @Override // ll.l
    public int IL1Iii() {
        if (this.f31455ILil != null) {
            for (int i = 0; i < this.f31455ILil.size(); i++) {
                if (((l) this.f31455ILil.get(i)).IL1Iii() != 0) {
                    return 8;
                }
            }
        }
        return 0;
    }

    @Override // ll.l
    /* JADX INFO: renamed from: I丨L */
    public Object mo13324IL() {
        return this.f31454IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public l m13387IiL(AbstractC3824IiL abstractC3824IiL, int i) {
        llliI lllii = new llliI(null, abstractC3824IiL);
        if (i != -1) {
            m13390lLi1LL().add(i, lllii);
            return lllii;
        }
        m13390lLi1LL().add(lllii);
        return lllii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List m13390lLi1LL() {
        if (this.f31455ILil == null) {
            int size = this.f31454IL1Iii.size();
            this.f31455ILil = new ArrayList(size * 2);
            for (int i = 0; i < size; i++) {
                AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) this.f31454IL1Iii.get(i);
                this.f31455ILil.add(new llliI(abstractC3824IiL, abstractC3824IiL));
            }
        }
        return this.f31455ILil;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(" [list change\n\t");
        l[] lVarArrILil = ILil();
        for (int i = 0; i < lVarArrILil.length; i++) {
            if (i != 0) {
                stringBuffer.append("\n\t");
            }
            stringBuffer.append(lVarArrILil[i]);
        }
        stringBuffer.append("\n]");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public l m13391il(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2) {
        if (abstractC3824IiL == null) {
            throw new IllegalArgumentException();
        }
        List listM13390lLi1LL = m13390lLi1LL();
        int size = listM13390lLi1LL.size();
        for (int i = 0; i < size; i++) {
            llliI lllii = (llliI) listM13390lLi1LL.get(i);
            if (lllii.mo13324IL() == abstractC3824IiL || lllii.I1I() == abstractC3824IiL) {
                lllii.m13325lLi1LL(abstractC3824IiL2);
                if (lllii.I1I() != null || lllii.mo13324IL() != null) {
                    return lllii;
                }
                listM13390lLi1LL.remove(i);
                return null;
            }
        }
        return null;
    }

    public lL(List list) {
        this.f31454IL1Iii = new ArrayList(list);
    }

    @Override // ll.l
    public Object I1I() {
        List listM13390lLi1LL = m13390lLi1LL();
        ArrayList arrayList = new ArrayList(listM13390lLi1LL.size());
        for (int i = 0; i < listM13390lLi1LL.size(); i++) {
            Object objI1I = ((l) listM13390lLi1LL.get(i)).I1I();
            if (objI1I != null) {
                arrayList.add(objI1I);
            }
        }
        return arrayList;
    }

    @Override // ll.l
    public l[] ILil() {
        List listM13390lLi1LL = m13390lLi1LL();
        return (l[]) listM13390lLi1LL.toArray(new l[listM13390lLi1LL.size()]);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m13389iILLL1(AbstractC3824IiL abstractC3824IiL, int i) {
        List listM13390lLi1LL = m13390lLi1LL();
        for (int size = listM13390lLi1LL.size() - 1; size >= 0; size--) {
            l lVar = (l) listM13390lLi1LL.get(size);
            if (((i & 2) != 0 && lVar.mo13324IL() == abstractC3824IiL) || ((i & 1) != 0 && lVar.I1I() == abstractC3824IiL)) {
                return size;
            }
        }
        return -1;
    }
}
