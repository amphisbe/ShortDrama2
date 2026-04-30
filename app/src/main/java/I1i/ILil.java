package I1i;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import lILi1lLl.iILLL1;
import org.json.JSONObject;
import p116il1L.AbstractC3393il;
import p270I11.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f21148IL1Iii;

    public void I1I(long j, JSONObject jSONObject) throws Throwable {
        iILLL1.m12885lLi1LL().m12889L11I("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j);
                FileWriter fileWriter2 = new FileWriter(IL1Iii());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    AbstractC3393il.m10663lLi1LL(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    iILLL1.m12885lLi1LL().Ilil("Failed to cache settings", e);
                    AbstractC3393il.m10663lLi1LL(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    AbstractC3393il.m10663lLi1LL(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final File IL1Iii() {
        return this.f21148IL1Iii;
    }

    public JSONObject ILil() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        iILLL1.m12885lLi1LL().ILil("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileIL1Iii = IL1Iii();
                if (fileIL1Iii.exists()) {
                    fileInputStream = new FileInputStream(fileIL1Iii);
                    try {
                        jSONObject = new JSONObject(AbstractC3393il.m10658LlLLL(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        iILLL1.m12885lLi1LL().Ilil("Failed to fetch cached settings", e);
                        AbstractC3393il.m10663lLi1LL(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    iILLL1.m12885lLi1LL().m12889L11I("Settings file does not exist.");
                    jSONObject = null;
                }
                AbstractC3393il.m10663lLi1LL(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                AbstractC3393il.m10663lLi1LL(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            AbstractC3393il.m10663lLi1LL(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public ILil(IiL iiL) {
        this.f21148IL1Iii = iiL.m17030iILLL1("com.crashlytics.settings.json");
    }
}
