package p173llL1ii;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p014ILl.ILil;
import p152lIiI.ILL;
import p152lIiI.lIlii;

/* JADX INFO: renamed from: ll丨L1ii.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31709IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "p", CmcdData.STREAMING_FORMAT_SS, "hd", "d");

    public static ILil IL1Iii(JsonReader jsonReader, L11I l11i, int i) {
        boolean z = i == 3;
        boolean zMo3745IiL = false;
        String strLil = null;
        lIlii liliiILil = null;
        ILL illM13680L11I = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31709IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                liliiILil = IL1Iii.ILil(jsonReader, l11i);
            } else if (iIIlLiL == 2) {
                illM13680L11I = IL.m13680L11I(jsonReader, l11i);
            } else if (iIIlLiL == 3) {
                zMo3745IiL = jsonReader.mo3745IiL();
            } else if (iIIlLiL != 4) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                z = jsonReader.mo3750Ll1() == 3;
            }
        }
        return new ILil(strLil, liliiILil, illM13680L11I, z, zMo3745IiL);
    }
}
