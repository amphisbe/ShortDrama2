package I1I1LL1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f21031IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f21032ILil;

    public I1I() {
        this(new ArrayList());
    }

    public I1I(List list) {
        this.f21031IL1Iii = list;
        this.f21032ILil = new ArrayList();
    }

    public List I1I() {
        return this.f21032ILil;
    }

    public void IL1Iii(ILil iLil) {
        this.f21032ILil.add(iLil);
    }

    public void ILil(IL il2) {
        this.f21031IL1Iii.add(il2);
    }

    public final String Ilil(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((IL) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List m58IL() {
        return this.f21031IL1Iii;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Ilil(this.f21031IL1Iii) + " {\n");
        Iterator it = this.f21032ILil.iterator();
        while (it.hasNext()) {
            sb.append("\t" + ((ILil) it.next()) + ";\n");
        }
        sb.append("}\n");
        return sb.toString();
    }
}
