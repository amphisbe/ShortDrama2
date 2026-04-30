package p109iLl11I;

import com.smartdigimkt.q0.b;
import io.grpc.Status;
import p016IiL.ILL;
import p016IiL.LlLI1;
import p016IiL.lIiI;

/* JADX INFO: renamed from: iL丨丨l11I.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Status f30164IL1Iii = null;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f30165ILil;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IL.class == obj.getClass()) {
            IL il2 = (IL) obj;
            if (lIiI.IL1Iii(this.f30164IL1Iii, il2.f30164IL1Iii) && lIiI.IL1Iii(this.f30165ILil, il2.f30165ILil)) {
                return true;
            }
        }
        return false;
    }

    public static IL IL1Iii(Object obj) {
        return new IL(obj);
    }

    public int hashCode() {
        return lIiI.ILil(this.f30164IL1Iii, this.f30165ILil);
    }

    public String toString() {
        return this.f30165ILil != null ? ILL.ILil(this).m395IL(b.i0, this.f30165ILil).toString() : ILL.ILil(this).m395IL("error", this.f30164IL1Iii).toString();
    }

    public IL(Object obj) {
        this.f30165ILil = LlLI1.m415lIlii(obj, b.i0);
    }
}
