package p233L1;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* JADX INFO: renamed from: 丨L丨1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ResourceBundle f33438IL1Iii = ResourceBundle.getBundle("org.greenrobot.eclipse.text.edits.Messages");

    public static String IL1Iii(String str) {
        try {
            return f33438IL1Iii.getString(str);
        } catch (MissingResourceException unused) {
            return String.valueOf('!') + str + '!';
        }
    }
}
