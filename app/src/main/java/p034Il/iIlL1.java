package p034Il;

import android.content.Context;
import android.util.Log;
import com.smartdigimkt.q0.b;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.llI;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import p139il1Li.InterfaceC3512il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIlL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicReference f21962IL1Iii = new AtomicReference();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static File f21963ILil;

    public static void ILil(String str) {
        m1225IL("p", "Adjoe", str, null);
        Log.isLoggable("Adjoe", 4);
    }

    public static void I1I(String str, String str2) {
        m1225IL("d", str, str2, null);
    }

    public static void IL1Iii(Context context) {
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (((Boolean) llI.f30634ILil.IL1Iii(applicationContext).m10913IL(b.h0, Boolean.class, Boolean.FALSE)).booleanValue()) {
                f21963ILil = new File(applicationContext.getNoBackupFilesDir(), "pt_verbose_logs");
            }
        } catch (Exception unused) {
            m1227Ll1(Playtime.TAG, "Uncaught Exception while configuring logs");
        }
    }

    public static void ILL(String str, String str2) {
        m1225IL("v", str, str2, null);
    }

    public static void Ilil(String str, String str2, Throwable th) {
        m1225IL("d", str, str2, th);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m1225IL(String str, String str2, String str3, Throwable th) {
        FileWriter fileWriter;
        if (f21963ILil == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss.sss").format(new Date()));
            sb.append(" - ");
            sb.append(str);
            sb.append("/");
            sb.append(str2);
            if (str3 != null) {
                sb.append(": ");
                sb.append(str3);
            }
            if (th != null) {
                sb.append(" - ");
                sb.append(th.toString());
            }
            sb.append('\n');
            String string = sb.toString();
            if (string == null) {
                return;
            }
            synchronized (iIlL1.class) {
                FileWriter fileWriter2 = null;
                try {
                    try {
                        fileWriter = new FileWriter(f21963ILil, true);
                    } catch (Exception unused) {
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        fileWriter.write(string);
                        fileWriter.close();
                    } catch (Exception unused2) {
                        fileWriter2 = fileWriter;
                        if (fileWriter2 != null) {
                            fileWriter2.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileWriter2 = fileWriter;
                        if (fileWriter2 != null) {
                            try {
                                fileWriter2.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused4) {
                }
            }
        } catch (Exception unused5) {
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m1226IiL(String str, String str2, Throwable th) {
        m1225IL("e", str, str2, th);
        InterfaceC3512il interfaceC3512il = (InterfaceC3512il) f21962IL1Iii.get();
        if (interfaceC3512il != null) {
            interfaceC3512il.I1I(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m1227Ll1(String str, String str2) {
        m1225IL("w", str, str2, null);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m1228L11I(String str, String str2) {
        m1225IL("i", str, str2, null);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1229iILLL1(String str, String str2) {
        m1225IL("e", str, str2, null);
        InterfaceC3512il interfaceC3512il = (InterfaceC3512il) f21962IL1Iii.get();
        if (interfaceC3512il != null) {
            interfaceC3512il.a(str, str2);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m1230lLi1LL(String str, Throwable th) {
        m1225IL("w", str, null, th);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m1231il(String str, String str2, Throwable th) {
        m1225IL("w", str, str2, th);
    }
}
