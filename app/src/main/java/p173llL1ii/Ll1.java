package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p152lIiI.iILLL1;
import p152lIiI.lLi1LL;

/* JADX INFO: renamed from: ll丨L1ii.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public iILLL1 f31699I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lLi1LL f31700IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iILLL1 f31701ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public iILLL1 f31702Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iILLL1 f17522IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final JsonReader.IL1Iii f17521lLi1LL = JsonReader.IL1Iii.IL1Iii("ef");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final JsonReader.IL1Iii f17520iILLL1 = JsonReader.IL1Iii.IL1Iii("nm", "v");

    public final void IL1Iii(JsonReader jsonReader, L11I l11i) {
        jsonReader.mo3744IL();
        String strLil = "";
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f17520iILLL1);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                strLil.getClass();
                switch (strLil) {
                    case "Distance":
                        this.f17522IL = IL.Ilil(jsonReader, l11i);
                        break;
                    case "Opacity":
                        this.f31701ILil = IL.m13682lLi1LL(jsonReader, l11i, false);
                        break;
                    case "Direction":
                        this.f31699I1I = IL.m13682lLi1LL(jsonReader, l11i, false);
                        break;
                    case "Shadow Color":
                        this.f31700IL1Iii = IL.I1I(jsonReader, l11i);
                        break;
                    case "Softness":
                        this.f31702Ilil = IL.Ilil(jsonReader, l11i);
                        break;
                    default:
                        jsonReader.mo3757l();
                        break;
                }
            } else {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            }
        }
        jsonReader.mo3756lLi1LL();
    }

    public ILL ILil(JsonReader jsonReader, L11I l11i) {
        iILLL1 iilll1;
        iILLL1 iilll12;
        iILLL1 iilll13;
        iILLL1 iilll14;
        while (jsonReader.mo3752iILLL1()) {
            if (jsonReader.iIlLiL(f17521lLi1LL) != 0) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                jsonReader.I1I();
                while (jsonReader.mo3752iILLL1()) {
                    IL1Iii(jsonReader, l11i);
                }
                jsonReader.Ilil();
            }
        }
        lLi1LL lli1ll = this.f31700IL1Iii;
        if (lli1ll != null && (iilll1 = this.f31701ILil) != null && (iilll12 = this.f31699I1I) != null && (iilll13 = this.f17522IL) != null && (iilll14 = this.f31702Ilil) != null) {
            return new ILL(lli1ll, iilll1, iilll12, iilll13, iilll14);
        }
        return null;
    }
}
