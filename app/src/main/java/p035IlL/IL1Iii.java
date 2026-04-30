package p035IlL;

import com.novelah.App;
import java.io.FileNotFoundException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Hashtable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Hashtable f21983IL1Iii = new Hashtable();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f21984ILil = "";

    public static boolean IL1Iii(String str) {
        return App.instance.getFileStreamPath(str).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Serializable ILil(String str) throws Throwable {
        ?? Equals;
        ObjectInputStream objectInputStream;
        ?? r2 = 0;
        r2 = 0;
        if (!IL1Iii(str)) {
            return null;
        }
        while (true) {
            Equals = f21984ILil.equals(str);
            if (Equals == 0) {
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        f21984ILil = str;
        try {
            try {
                try {
                    Equals = App.instance.openFileInput(str);
                    try {
                        objectInputStream = new ObjectInputStream(Equals);
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        objectInputStream = null;
                    } catch (Exception e3) {
                        e = e3;
                        objectInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            r2.close();
                            Equals.close();
                            f21984ILil = "";
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            f21984ILil = "";
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                    Equals = 0;
                    objectInputStream = null;
                } catch (Exception e6) {
                    e = e6;
                    Equals = 0;
                    objectInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    Equals = 0;
                }
                try {
                    Serializable serializable = (Serializable) objectInputStream.readObject();
                    try {
                        objectInputStream.close();
                        Equals.close();
                        f21984ILil = "";
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        f21984ILil = "";
                    }
                    return serializable;
                } catch (FileNotFoundException e8) {
                    e = e8;
                    e.printStackTrace();
                    objectInputStream.close();
                    Equals.close();
                    f21984ILil = "";
                    return null;
                } catch (Exception e9) {
                    e = e9;
                    e.printStackTrace();
                    if (e instanceof InvalidClassException) {
                        App.instance.getFileStreamPath(str).delete();
                    }
                    objectInputStream.close();
                    Equals.close();
                    f21984ILil = "";
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                r2 = 100;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            f21984ILil = "";
        }
    }
}
