package p014ILl;

import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.model.layer.IL1Iii;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p075L11I.I1I;
import p075L11I.IL;

/* JADX INFO: renamed from: IL丨丨l.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Ll1 implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f21387I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21388IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f21389ILil;

    public String I1I() {
        return this.f21388IL1Iii;
    }

    @Override // p014ILl.I1I
    public I1I IL1Iii(C1750LLlI1 c1750LLlI1, IL1Iii iL1Iii) {
        return new IL(c1750LLlI1, iL1Iii, this);
    }

    public List ILil() {
        return this.f21389ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m348IL() {
        return this.f21387I1I;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f21388IL1Iii + "' Shapes: " + Arrays.toString(this.f21389ILil.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }

    public Ll1(String str, List list, boolean z) {
        this.f21388IL1Iii = str;
        this.f21389ILil = list;
        this.f21387I1I = z;
    }
}
