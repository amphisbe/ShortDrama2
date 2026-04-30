package p152lIiI;

import iIlLiL.IL1Iii;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iIi1 implements lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f31084IL1Iii;

    @Override // p152lIiI.lIlii
    public List ILil() {
        return this.f31084IL1Iii;
    }

    @Override // p152lIiI.lIlii
    public boolean isStatic() {
        return this.f31084IL1Iii.isEmpty() || (this.f31084IL1Iii.size() == 1 && ((IL1Iii) this.f31084IL1Iii.get(0)).m10159IiL());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f31084IL1Iii.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f31084IL1Iii.toArray()));
        }
        return sb.toString();
    }

    public iIi1(List list) {
        this.f31084IL1Iii = list;
    }
}
