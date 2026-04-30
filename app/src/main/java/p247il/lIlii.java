package p247il;

import iIlLiL.I1I;
import iIlLiL.IL1Iii;
import java.util.Collections;

/* JADX INFO: renamed from: 丨il.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIlii extends IL1Iii {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object f19846L11I;

    public lIlii(I1I i1i) {
        this(i1i, null);
    }

    public lIlii(I1I i1i, Object obj) {
        super(Collections.EMPTY_LIST);
        m16389ILl(i1i);
        this.f19846L11I = obj;
    }

    @Override // p247il.IL1Iii
    public float I1I() {
        return 1.0f;
    }

    @Override // p247il.IL1Iii
    public void ILL() {
        if (this.f33613Ilil != null) {
            super.ILL();
        }
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public Object mo16391IiL() {
        I1I i1i = this.f33613Ilil;
        Object obj = this.f19846L11I;
        return i1i.ILil(0.0f, 0.0f, obj, obj, m16396lLi1LL(), m16396lLi1LL(), m16396lLi1LL());
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: lIi丨I */
    public void mo16395lIiI(float f) {
        this.f19826IL = f;
    }

    @Override // p247il.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public Object mo16393L11I(IL1Iii iL1Iii, float f) {
        return mo16391IiL();
    }
}
