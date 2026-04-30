package iiiL;

import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eclipse.jdt.core.IiL;
import p172ll1lLI.IiL;

/* JADX INFO: renamed from: iiiL.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3381il extends LiL1 {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ThreadLocal f15654ILLIi;

    public C3381il(int i) {
        super(i);
        this.f15654ILLIi = new ThreadLocal();
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m10497IIi() {
        List list = (List) this.f15654ILLIi.get();
        if (list == null) {
            return;
        }
        this.f15654ILLIi.set(null);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((IiL) list.get(i)).close();
        }
    }

    @Override // iiiL.LiL1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public p172ll1lLI.IiL mo10381L111(int i, int i2) {
        return new C3381il(i, i2);
    }

    @Override // iiiL.LiL1
    public boolean llliI(IiL.IL1Iii iL1Iii) {
        org.greenrobot.eclipse.jdt.core.IiL iiL = (org.greenrobot.eclipse.jdt.core.IiL) iL1Iii.f31622ILil;
        if (!((iIl1il) iiL.ILL()).mo10461IiIi(iiL)) {
            return false;
        }
        List arrayList = (List) this.f15654ILLIi.get();
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f15654ILLIi.set(arrayList);
        }
        arrayList.add(iiL);
        return true;
    }

    public C3381il(int i, int i2) {
        super(i, i2);
        this.f15654ILLIi = new ThreadLocal();
    }
}
