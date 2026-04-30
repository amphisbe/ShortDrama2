package p173llL1ii;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.IL1Iii;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.y4.g;
import java.util.ArrayList;
import java.util.Collections;
import p152lIiI.ILL;
import p152lIiI.IiL;
import p152lIiI.iILLL1;

/* JADX INFO: renamed from: ll丨L1ii.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lIlii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31716IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", g.p, "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31717ILil = JsonReader.IL1Iii.IL1Iii("p", "k");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31715I1I = JsonReader.IL1Iii.IL1Iii("n", "v");

    public static IL1Iii IL1Iii(JsonReader jsonReader, L11I l11i) {
        GradientType gradientType;
        p152lIiI.L11I l11i2;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType2 = null;
        String strLil = null;
        IiL iiLM13681iILLL1 = null;
        ILL illM13680L11I = null;
        ILL illM13680L11I2 = null;
        iILLL1 iilll1Ilil = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        iILLL1 iilll1 = null;
        float fILL = 0.0f;
        boolean zMo3745IiL = false;
        p152lIiI.L11I l11iM13679IiL = null;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31716IL1Iii)) {
                case 0:
                    strLil = jsonReader.Lil();
                    break;
                case 1:
                    gradientType = gradientType2;
                    l11i2 = l11iM13679IiL;
                    jsonReader.mo3744IL();
                    int iMo3750Ll1 = -1;
                    while (jsonReader.mo3752iILLL1()) {
                        int iIIlLiL = jsonReader.iIlLiL(f31717ILil);
                        if (iIIlLiL == 0) {
                            iMo3750Ll1 = jsonReader.mo3750Ll1();
                        } else if (iIIlLiL != 1) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            iiLM13681iILLL1 = IL.m13681iILLL1(jsonReader, l11i, iMo3750Ll1);
                        }
                    }
                    jsonReader.mo3756lLi1LL();
                    l11iM13679IiL = l11i2;
                    gradientType2 = gradientType;
                    break;
                case 2:
                    l11iM13679IiL = IL.m13679IiL(jsonReader, l11i);
                    break;
                case 3:
                    p152lIiI.L11I l11i3 = l11iM13679IiL;
                    gradientType2 = jsonReader.mo3750Ll1() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    l11iM13679IiL = l11i3;
                    break;
                case 4:
                    illM13680L11I = IL.m13680L11I(jsonReader, l11i);
                    break;
                case 5:
                    illM13680L11I2 = IL.m13680L11I(jsonReader, l11i);
                    break;
                case 6:
                    iilll1Ilil = IL.Ilil(jsonReader, l11i);
                    break;
                case 7:
                    gradientType = gradientType2;
                    l11i2 = l11iM13679IiL;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo3750Ll1() - 1];
                    l11iM13679IiL = l11i2;
                    gradientType2 = gradientType;
                    break;
                case 8:
                    gradientType = gradientType2;
                    l11i2 = l11iM13679IiL;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo3750Ll1() - 1];
                    l11iM13679IiL = l11i2;
                    gradientType2 = gradientType;
                    break;
                case 9:
                    gradientType = gradientType2;
                    l11i2 = l11iM13679IiL;
                    fILL = (float) jsonReader.ILL();
                    l11iM13679IiL = l11i2;
                    gradientType2 = gradientType;
                    break;
                case 10:
                    gradientType = gradientType2;
                    zMo3745IiL = jsonReader.mo3745IiL();
                    gradientType2 = gradientType;
                    break;
                case 11:
                    jsonReader.I1I();
                    while (jsonReader.mo3752iILLL1()) {
                        jsonReader.mo3744IL();
                        String strLil2 = null;
                        iILLL1 iilll1Ilil2 = null;
                        while (jsonReader.mo3752iILLL1()) {
                            int iIIlLiL2 = jsonReader.iIlLiL(f31715I1I);
                            if (iIIlLiL2 != 0) {
                                GradientType gradientType3 = gradientType2;
                                if (iIIlLiL2 != 1) {
                                    jsonReader.I11li1();
                                    jsonReader.mo3757l();
                                } else {
                                    iilll1Ilil2 = IL.Ilil(jsonReader, l11i);
                                }
                                gradientType2 = gradientType3;
                            } else {
                                strLil2 = jsonReader.Lil();
                            }
                        }
                        GradientType gradientType4 = gradientType2;
                        jsonReader.mo3756lLi1LL();
                        if (strLil2.equals("o")) {
                            iilll1 = iilll1Ilil2;
                        } else {
                            if (strLil2.equals("d") || strLil2.equals(g.p)) {
                                l11i.I11li1(true);
                                arrayList.add(iilll1Ilil2);
                            }
                            gradientType2 = gradientType4;
                        }
                        gradientType2 = gradientType4;
                    }
                    gradientType = gradientType2;
                    jsonReader.Ilil();
                    if (arrayList.size() == 1) {
                        arrayList.add((iILLL1) arrayList.get(0));
                    }
                    gradientType2 = gradientType;
                    break;
                default:
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                    break;
            }
        }
        GradientType gradientType5 = gradientType2;
        p152lIiI.L11I l11i4 = l11iM13679IiL;
        if (l11i4 == null) {
            l11i4 = new p152lIiI.L11I(Collections.singletonList(new iIlLiL.IL1Iii(100)));
        }
        return new IL1Iii(strLil, gradientType5, iiLM13681iILLL1, l11i4, illM13680L11I, illM13680L11I2, iilll1Ilil, lineCapType, lineJoinType, fILL, arrayList, iilll1, zMo3745IiL);
    }
}
