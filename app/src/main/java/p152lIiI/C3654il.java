package p152lIiI;

import java.util.List;
import p247il.IL1Iii;
import p247il.ILL;
import p247il.Ll1;

/* JADX INFO: renamed from: lIi丨I.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C3654il implements lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f31089IL1Iii;

    @Override // p152lIiI.lIlii
    public IL1Iii IL1Iii() {
        return ((iIlLiL.IL1Iii) this.f31089IL1Iii.get(0)).m10159IiL() ? new Ll1(this.f31089IL1Iii) : new ILL(this.f31089IL1Iii);
    }

    @Override // p152lIiI.lIlii
    public List ILil() {
        return this.f31089IL1Iii;
    }

    @Override // p152lIiI.lIlii
    public boolean isStatic() {
        return this.f31089IL1Iii.size() == 1 && ((iIlLiL.IL1Iii) this.f31089IL1Iii.get(0)).m10159IiL();
    }

    public C3654il(List list) {
        this.f31089IL1Iii = list;
    }
}
