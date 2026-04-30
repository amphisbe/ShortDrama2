package I1i;

import lILi1lLl.iILLL1;
import org.json.JSONObject;
import p116il1L.InterfaceC1060;

/* JADX INFO: renamed from: I1i.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1160il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InterfaceC1060 f21171IL1Iii;

    public static ILL IL1Iii(int i) {
        if (i == 3) {
            return new Lil();
        }
        iILLL1.m12885lLi1LL().m12886IL("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new I1I();
    }

    public lLi1LL ILil(JSONObject jSONObject) {
        return IL1Iii(jSONObject.getInt("settings_version")).IL1Iii(this.f21171IL1Iii, jSONObject);
    }

    public C1160il(InterfaceC1060 interfaceC1060) {
        this.f21171IL1Iii = interfaceC1060;
    }
}
