package p1961iIl;

import LII.C1251il;
import android.content.Context;
import android.util.Log;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p1961iIl.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil.IL1Iii f33027I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f33028IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil.InterfaceC1130ILil f33029ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f33030Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f19187IL;

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ String f19188L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f19190ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ String f19191;

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                丨1丨iIl.I1I r1 = p1961iIl.I1I.this     // Catch: com.getkeepsafe.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.f19190ill     // Catch: com.getkeepsafe.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.f19191     // Catch: com.getkeepsafe.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.f19188L11     // Catch: com.getkeepsafe.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                p1961iIl.I1I.IL1Iii(r1, r2, r3, r4)     // Catch: com.getkeepsafe.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: 丨1丨iIl.I1I.IL1Iii.run():void");
        }

        public IL1Iii(Context context, String str, String str2, ILil.I1I i1i) {
            this.f19190ill = context;
            this.f19191 = str;
            this.f19188L11 = str2;
        }
    }

    public class ILil implements FilenameFilter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ String f19192ill;

        public ILil(String str) {
            this.f19192ill = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f19192ill);
        }
    }

    public I1I() {
        this(new IL(), new p1961iIl.IL1Iii());
    }

    public void Ilil(Context context, String str) {
        m15611lLi1LL(context, str, null, null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15608IiL(String str) {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m15610iILLL1(Context context, String str, String str2) throws Throwable {
        I1I i1i;
        Context context2;
        C1251il c1251il;
        if (this.f33028IL1Iii.contains(str) && !this.f19187IL) {
            m15609L11I("%s already loaded previously!", str);
            return;
        }
        try {
            this.f33029ILil.IL1Iii(str);
            this.f33028IL1Iii.add(str);
            m15609L11I("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            m15609L11I("Loading the library normally failed: %s", Log.getStackTraceString(e));
            m15609L11I("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileM15607IL = m15607IL(context, str, str2);
            if (!fileM15607IL.exists() || this.f19187IL) {
                if (this.f19187IL) {
                    m15609L11I("Forcing a re-link of %s (%s)...", str, str2);
                }
                ILil(context, str, str2);
                i1i = this;
                context2 = context;
                this.f33027I1I.IL1Iii(context2, this.f33029ILil.I1I(), this.f33029ILil.Ilil(str), fileM15607IL, i1i);
            } else {
                i1i = this;
                context2 = context;
            }
            try {
                if (i1i.f33030Ilil) {
                    try {
                        c1251il = new C1251il(fileM15607IL);
                    } catch (Throwable th) {
                        th = th;
                        c1251il = null;
                    }
                    try {
                        List listM1872IL = c1251il.m1872IL();
                        c1251il.close();
                        Iterator it = listM1872IL.iterator();
                        while (it.hasNext()) {
                            Ilil(context2, i1i.f33029ILil.ILil((String) it.next()));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        c1251il.close();
                        throw th3;
                    }
                }
            } catch (IOException unused) {
            }
            i1i.f33029ILil.mo15613IL(fileM15607IL.getAbsolutePath());
            i1i.f33028IL1Iii.add(str);
            m15609L11I("%s (%s) was re-linked!", str, str2);
        }
    }

    public I1I(ILil.InterfaceC1130ILil interfaceC1130ILil, ILil.IL1Iii iL1Iii) {
        this.f33028IL1Iii = new HashSet();
        if (interfaceC1130ILil == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (iL1Iii == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f33029ILil = interfaceC1130ILil;
        this.f33027I1I = iL1Iii;
    }

    public File I1I(Context context) {
        return context.getDir("lib", 0);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public File m15607IL(Context context, String str, String str2) {
        String strIlil = this.f33029ILil.Ilil(str);
        if (lLi1LL.IL1Iii(str2)) {
            return new File(I1I(context), strIlil);
        }
        return new File(I1I(context), strIlil + mo.ono + str2);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15609L11I(String str, Object... objArr) {
        m15608IiL(String.format(Locale.US, str, objArr));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15611lLi1LL(Context context, String str, String str2, ILil.I1I i1i) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (lLi1LL.IL1Iii(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        m15609L11I("Beginning load of %s...", str);
        if (i1i == null) {
            m15610iILLL1(context, str, str2);
        } else {
            new Thread(new IL1Iii(context, str, str2, i1i)).start();
        }
    }

    public void ILil(Context context, String str, String str2) {
        File fileI1I = I1I(context);
        File fileM15607IL = m15607IL(context, str, str2);
        File[] fileArrListFiles = fileI1I.listFiles(new ILil(this.f33029ILil.Ilil(str)));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (this.f19187IL || !file.getAbsolutePath().equals(fileM15607IL.getAbsolutePath())) {
                    file.delete();
                }
            }
        }
    }
}
