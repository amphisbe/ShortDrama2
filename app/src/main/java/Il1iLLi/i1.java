package Il1iLLi;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class i1 extends BinaryTypeBinding {
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public int mo605lIlii() {
        return 1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨IiIi */
    public void mo587IiIi(ILil[] iLilArr, boolean z) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: L丨1l */
    public List mo575L1l(List list) {
        if (list == null) {
            list = new ArrayList(5);
        } else if (list.contains(this)) {
            return list;
        }
        list.add(this);
        return list;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding
    public String toString() {
        return "[MISSING:" + new String(p046LIIi.ILil.Lil(this.f32435l1, FilenameUtils.EXTENSION_SEPARATOR)) + "]";
    }

    /* JADX INFO: renamed from: 丨Li, reason: contains not printable characters */
    public void m723Li(AbstractC3741ILl abstractC3741ILl) {
        this.f18352IIL = abstractC3741ILl;
    }

    public i1(LiL1 liL1, char[][] cArr, C3742il c3742il) {
        this.f32435l1 = cArr;
        LLii1I();
        this.f18424ILlLl |= 131264;
        this.f18357LL1L11 = c3742il;
        this.f18399lll = liL1;
        this.f18397i1lil = p046LIIi.ILil.Lil(cArr, IOUtils.DIR_SEPARATOR_UNIX);
        this.f32434iIL = cArr[cArr.length - 1];
        this.f18398iLLILi = 1;
        this.f18352IIL = null;
        this.f18359Lilil = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18366iI1II;
        this.f18361lilli = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i;
        this.f18355LLil1iI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32402LIL;
        this.f18358LLi1 = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32405ii1IlLLL;
        this.f32396LIIL = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18362I1l;
    }
}
