package p014ILl;

import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.model.layer.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p075L11I.I1I;
import p075L11I.iIi1;

/* JADX INFO: renamed from: IL丨丨l.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lIiI implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p152lIiI.lIiI f21396I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21397IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f21398ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f253IL;

    public p152lIiI.lIiI I1I() {
        return this.f21396I1I;
    }

    @Override // p014ILl.I1I
    public I1I IL1Iii(C1750LLlI1 c1750LLlI1, IL1Iii iL1Iii) {
        return new iIi1(c1750LLlI1, iL1Iii, this);
    }

    public String ILil() {
        return this.f21397IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m351IL() {
        return this.f253IL;
    }

    public String toString() {
        return "ShapePath{name=" + this.f21397IL1Iii + ", index=" + this.f21398ILil + AbstractJsonLexerKt.END_OBJ;
    }

    public lIiI(String str, int i, p152lIiI.lIiI liii, boolean z) {
        this.f21397IL1Iii = str;
        this.f21398ILil = i;
        this.f21396I1I = liii;
        this.f253IL = z;
    }
}
