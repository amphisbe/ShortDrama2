package p173llL1ii;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.o1.b;

/* JADX INFO: renamed from: ll丨L1ii.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3700il implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3700il f31727IL1Iii = new C3700il();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31728ILil = JsonReader.IL1Iii.IL1Iii("t", "f", CmcdData.STREAMING_FORMAT_SS, "j", "tr", "lh", "ls", "fc", b.f29305I1, "sw", "of");

    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public DocumentData IL1Iii(JsonReader jsonReader, float f) {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.mo3744IL();
        DocumentData.Justification justification2 = justification;
        String strLil = null;
        String strLil2 = null;
        float fILL = 0.0f;
        float fILL2 = 0.0f;
        float fILL3 = 0.0f;
        float fILL4 = 0.0f;
        int iMo3750Ll1 = 0;
        int iM13686IL = 0;
        int iM13686IL2 = 0;
        boolean zMo3745IiL = true;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31728ILil)) {
                case 0:
                    strLil = jsonReader.Lil();
                    break;
                case 1:
                    strLil2 = jsonReader.Lil();
                    break;
                case 2:
                    fILL = (float) jsonReader.ILL();
                    break;
                case 3:
                    int iMo3750Ll12 = jsonReader.mo3750Ll1();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iMo3750Ll12 <= justification2.ordinal() && iMo3750Ll12 >= 0) {
                        justification2 = DocumentData.Justification.values()[iMo3750Ll12];
                    }
                    break;
                case 4:
                    iMo3750Ll1 = jsonReader.mo3750Ll1();
                    break;
                case 5:
                    fILL2 = (float) jsonReader.ILL();
                    break;
                case 6:
                    fILL3 = (float) jsonReader.ILL();
                    break;
                case 7:
                    iM13686IL = iIlLiL.m13686IL(jsonReader);
                    break;
                case 8:
                    iM13686IL2 = iIlLiL.m13686IL(jsonReader);
                    break;
                case 9:
                    fILL4 = (float) jsonReader.ILL();
                    break;
                case 10:
                    zMo3745IiL = jsonReader.mo3745IiL();
                    break;
                default:
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                    break;
            }
        }
        jsonReader.mo3756lLi1LL();
        return new DocumentData(strLil, strLil2, fILL, justification2, iMo3750Ll1, fILL2, fILL3, iM13686IL, iM13686IL2, fILL4, zMo3745IiL);
    }
}
