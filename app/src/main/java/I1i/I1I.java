package I1i;

import I1i.lLi1LL;
import com.smartdigimkt.o1.b;
import org.json.JSONObject;
import p116il1L.InterfaceC1060;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I implements ILL {
    public static lLi1LL ILil(InterfaceC1060 interfaceC1060) {
        return new lLi1LL(interfaceC1060.IL1Iii() + ((long) 3600000), new lLi1LL.ILil(8, 4), new lLi1LL.IL1Iii(true, false, false), 0, b.l2, 10.0d, 1.2d, 60);
    }

    @Override // I1i.ILL
    public lLi1LL IL1Iii(InterfaceC1060 interfaceC1060, JSONObject jSONObject) {
        return ILil(interfaceC1060);
    }
}
