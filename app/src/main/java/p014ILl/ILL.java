package p014ILl;

import android.graphics.Path;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.model.layer.IL1Iii;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p075L11I.I1I;
import p075L11I.IiL;
import p152lIiI.L11I;
import p152lIiI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILL implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f21373I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f21374IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Path.FillType f21375ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final L11I f21376Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lLi1LL f248IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f249lLi1LL;

    public Path.FillType I1I() {
        return this.f21375ILil;
    }

    @Override // p014ILl.I1I
    public I1I IL1Iii(C1750LLlI1 c1750LLlI1, IL1Iii iL1Iii) {
        return new IiL(c1750LLlI1, iL1Iii, this);
    }

    public lLi1LL ILil() {
        return this.f248IL;
    }

    public L11I Ilil() {
        return this.f21376Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m341IL() {
        return this.f21373I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m342lLi1LL() {
        return this.f249lLi1LL;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f21374IL1Iii + AbstractJsonLexerKt.END_OBJ;
    }

    public ILL(String str, boolean z, Path.FillType fillType, lLi1LL lli1ll, L11I l11i, boolean z2) {
        this.f21373I1I = str;
        this.f21374IL1Iii = z;
        this.f21375ILil = fillType;
        this.f248IL = lli1ll;
        this.f21376Ilil = l11i;
        this.f249lLi1LL = z2;
    }
}
