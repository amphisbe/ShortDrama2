package p079LilIi;

import android.content.ContentResolver;
import android.net.Uri;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil f2415IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HashSet f23480IL1Iii = new HashSet();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ConcurrentHashMap f23481ILil = new ConcurrentHashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final L11I f23479I1I = new L11I(4194304);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL m2830IiL(ContentResolver contentResolver, Uri uri) {
        IL il2 = null;
        try {
            IL il3 = new IL(contentResolver.openInputStream(uri));
            try {
                int iAvailable = il3.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                il3.mark(iAvailable);
                this.f23481ILil.put(uri.toString(), il3);
                this.f23480IL1Iii.add(uri.toString());
                return il3;
            } catch (Exception e) {
                e = e;
                il2 = il3;
                e.printStackTrace();
                return il2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final IL m2831L11I(String str) {
        IL il2 = null;
        try {
            IL il3 = new IL(new FileInputStream(str));
            try {
                int iAvailable = il3.available();
                if (iAvailable <= 0) {
                    iAvailable = 8388608;
                }
                il3.mark(iAvailable);
                this.f23481ILil.put(str, il3);
                this.f23480IL1Iii.add(str);
                return il3;
            } catch (Exception e) {
                e = e;
                il2 = il3;
                e.printStackTrace();
                return il2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void ILil(Closeable closeable) {
        if (closeable instanceof Closeable) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m2829IL() {
        if (f2415IL == null) {
            synchronized (ILil.class) {
                try {
                    if (f2415IL == null) {
                        f2415IL = new ILil();
                    }
                } finally {
                }
            }
        }
        return f2415IL;
    }

    public byte[] I1I(int i) {
        return (byte[]) this.f23479I1I.Ilil(i, byte[].class);
    }

    public void IL1Iii() {
        for (String str : this.f23480IL1Iii) {
            ILil((IL) this.f23481ILil.get(str));
            this.f23481ILil.remove(str);
        }
        this.f23480IL1Iii.clear();
        this.f23479I1I.IL1Iii();
    }

    public InputStream Ilil(ContentResolver contentResolver, Uri uri) {
        try {
            try {
                IL il2 = (IL) this.f23481ILil.get(uri.toString());
                if (il2 == null) {
                    return m2830IiL(contentResolver, uri);
                }
                il2.reset();
                return il2;
            } catch (Exception unused) {
                return contentResolver.openInputStream(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return m2830IiL(contentResolver, uri);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2832iILLL1(byte[] bArr) {
        this.f23479I1I.m2835ILl(bArr);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public InputStream m2833lLi1LL(String str) {
        try {
            IL il2 = (IL) this.f23481ILil.get(str);
            if (il2 == null) {
                return m2831L11I(str);
            }
            il2.reset();
            return il2;
        } catch (Exception unused) {
            return m2831L11I(str);
        }
    }
}
