package p139il1Li;

import io.adjoe.core.net.x;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: i丨l1Li.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final x f30782I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f30783IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30784ILil;

    public final String I1I() {
        return this.f30784ILil;
    }

    public final int IL1Iii() {
        return this.f30783IL1Iii;
    }

    public final x ILil() {
        return this.f30782I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m11089IL() {
        int i = this.f30783IL1Iii;
        return i >= 200 && i < 300;
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("Result{code=");
        sbIL1Iii.append(this.f30783IL1Iii);
        sbIL1Iii.append(", response='");
        sbIL1Iii.append(this.f30784ILil);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", errorResponse=");
        sbIL1Iii.append(this.f30782I1I);
        sbIL1Iii.append(", headers=");
        sbIL1Iii.append((Object) null);
        sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
        return sbIL1Iii.toString();
    }

    public IIi(int i, String str, x xVar) {
        this.f30783IL1Iii = i;
        this.f30784ILil = str;
        this.f30782I1I = xVar;
    }
}
