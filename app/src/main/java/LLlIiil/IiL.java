package LLlIiil;

import java.util.Map;

/* JADX INFO: renamed from: LLlIiil.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f22842IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f22843ILil;

    public Map IL1Iii() {
        return this.f22843ILil;
    }

    public String ILil() {
        Map map = (Map) this.f22843ILil.get("firebase");
        if (map != null) {
            return (String) map.get("sign_in_provider");
        }
        return null;
    }

    public IiL(String str, Map map) {
        this.f22842IL1Iii = str;
        this.f22843ILil = map;
    }
}
