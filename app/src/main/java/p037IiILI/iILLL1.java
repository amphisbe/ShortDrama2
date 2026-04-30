package p037IiILI;

import android.content.res.AssetManager;
import com.safedk.android.utils.j;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p092iIL.ILil;

/* JADX INFO: renamed from: I丨丨iILI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f22001IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public XmlPullParser f22002ILil;

    public final long IL1Iii() throws XmlPullParserException, IOException {
        if (this.f22002ILil == null) {
            throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
        }
        while (true) {
            int next = this.f22002ILil.next();
            if (next != 2) {
                if (next == 1) {
                    break;
                }
            } else if (this.f22002ILil.getName().equals("manifest")) {
                String attributeValue = this.f22002ILil.getAttributeValue("http://schemas.android.com/apk/res/android", j.h);
                String attributeValue2 = this.f22002ILil.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
                if (attributeValue == null) {
                    throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
                }
                try {
                    int i = Integer.parseInt(attributeValue);
                    if (attributeValue2 == null) {
                        return i;
                    }
                    try {
                        return (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i) & 4294967295L);
                    } catch (NumberFormatException e) {
                        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", e.getMessage()));
                    }
                } catch (NumberFormatException e2) {
                    throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", e2.getMessage()));
                }
            }
        }
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    }

    public iILLL1(ILil iLil) {
        this.f22001IL1Iii = iLil;
    }

    public final void ILil(AssetManager assetManager, File file) {
        this.f22002ILil = assetManager.openXmlResourceParser(ILil.ILil(assetManager, file), "AndroidManifest.xml");
    }
}
