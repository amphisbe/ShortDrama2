package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIlLiL.IL1Iii;
import java.util.ArrayList;
import java.util.List;
import p247il.C3804il;

/* JADX INFO: renamed from: ll丨L1ii.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static JsonReader.IL1Iii f31729IL1Iii = JsonReader.IL1Iii.IL1Iii("k");

    public static List IL1Iii(JsonReader jsonReader, L11I l11i, float f, L11 l112, boolean z) {
        JsonReader jsonReader2;
        L11I l11i2;
        float f2;
        L11 l113;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo3755lIlii() == JsonReader.Token.STRING) {
            l11i.IL1Iii("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo3744IL();
        while (jsonReader.mo3752iILLL1()) {
            if (jsonReader.iIlLiL(f31729IL1Iii) != 0) {
                jsonReader.mo3757l();
            } else if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.I1I();
                if (jsonReader.mo3755lIlii() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    L11I l11i3 = l11i;
                    float f3 = f;
                    L11 l114 = l112;
                    boolean z3 = z;
                    IL1Iii iL1IiiI1I = I11li1.I1I(jsonReader3, l11i3, f3, l114, false, z3);
                    jsonReader2 = jsonReader3;
                    l11i2 = l11i3;
                    f2 = f3;
                    l113 = l114;
                    z2 = z3;
                    arrayList.add(iL1IiiI1I);
                } else {
                    jsonReader2 = jsonReader;
                    l11i2 = l11i;
                    f2 = f;
                    l113 = l112;
                    z2 = z;
                    while (jsonReader2.mo3752iILLL1()) {
                        arrayList.add(I11li1.I1I(jsonReader2, l11i2, f2, l113, true, z2));
                    }
                }
                jsonReader2.Ilil();
                jsonReader = jsonReader2;
                l11i = l11i2;
                f = f2;
                l112 = l113;
                z = z2;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(I11li1.I1I(jsonReader4, l11i, f, l112, false, z));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.mo3756lLi1LL();
        ILil(arrayList);
        return arrayList;
    }

    public static void ILil(List list) {
        int i;
        Object obj;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            IL1Iii iL1Iii = (IL1Iii) list.get(i2);
            i2++;
            IL1Iii iL1Iii2 = (IL1Iii) list.get(i2);
            iL1Iii.f15265IiL = Float.valueOf(iL1Iii2.f15268iILLL1);
            if (iL1Iii.f30007I1I == null && (obj = iL1Iii2.f30010ILil) != null) {
                iL1Iii.f30007I1I = obj;
                if (iL1Iii instanceof C3804il) {
                    ((C3804il) iL1Iii).m16418L11I();
                }
            }
        }
        IL1Iii iL1Iii3 = (IL1Iii) list.get(i);
        if ((iL1Iii3.f30010ILil == null || iL1Iii3.f30007I1I == null) && list.size() > 1) {
            list.remove(iL1Iii3);
        }
    }
}
