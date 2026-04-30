package p173llL1ii;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.AbstractC3359il;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p014ILl.C1166il;
import p070Ll1.IL1Iii;

/* JADX INFO: renamed from: ll丨L1ii.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class L1l implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final L1l f31703IL1Iii = new L1l();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31704ILil = JsonReader.IL1Iii.IL1Iii("c", "v", "i", "o");

    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public C1166il IL1Iii(JsonReader jsonReader, float f) {
        if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.I1I();
        }
        jsonReader.mo3744IL();
        List listM13688lLi1LL = null;
        List listM13688lLi1LL2 = null;
        List listM13688lLi1LL3 = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31704ILil);
            if (iIIlLiL != 0) {
                if (iIIlLiL != 1) {
                    if (iIIlLiL != 2) {
                        if (iIIlLiL != 3) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            listM13688lLi1LL3 = iIlLiL.m13688lLi1LL(jsonReader, f);
                        }
                    } else {
                        listM13688lLi1LL2 = iIlLiL.m13688lLi1LL(jsonReader, f);
                    }
                } else {
                    listM13688lLi1LL = iIlLiL.m13688lLi1LL(jsonReader, f);
                }
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        jsonReader.mo3756lLi1LL();
        if (jsonReader.mo3755lIlii() == JsonReader.Token.END_ARRAY) {
            jsonReader.Ilil();
        }
        if (listM13688lLi1LL != null && listM13688lLi1LL2 != null && listM13688lLi1LL3 != null) {
            if (listM13688lLi1LL.isEmpty()) {
                return new C1166il(new PointF(), false, Collections.EMPTY_LIST);
            }
            int size = listM13688lLi1LL.size();
            PointF pointF = (PointF) listM13688lLi1LL.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = (PointF) listM13688lLi1LL.get(i);
                int i2 = i - 1;
                arrayList.add(new IL1Iii(AbstractC3359il.IL1Iii((PointF) listM13688lLi1LL.get(i2), (PointF) listM13688lLi1LL3.get(i2)), AbstractC3359il.IL1Iii(pointF2, (PointF) listM13688lLi1LL2.get(i)), pointF2));
            }
            if (zMo3745IiL) {
                PointF pointF3 = (PointF) listM13688lLi1LL.get(0);
                int i3 = size - 1;
                arrayList.add(new IL1Iii(AbstractC3359il.IL1Iii((PointF) listM13688lLi1LL.get(i3), (PointF) listM13688lLi1LL3.get(i3)), AbstractC3359il.IL1Iii(pointF3, (PointF) listM13688lLi1LL2.get(0)), pointF3));
            }
            return new C1166il(pointF, zMo3745IiL, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
