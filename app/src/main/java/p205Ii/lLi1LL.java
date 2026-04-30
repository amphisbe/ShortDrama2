package p205Ii;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import top.zibin.luban.Checker;

/* JADX INFO: renamed from: 丨Ii.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL implements Handler.Callback {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Handler f19251I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public InterfaceC3765il f19252IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f19253L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public p205Ii.IL1Iii f33105LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f19254LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f19255iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f19256ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public IiL f19257lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f19258;

    /* JADX INFO: renamed from: 丨Ii.l丨Li1LL$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f19260ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ IL f19261;

        public IL1Iii(Context context, IL il2) {
            this.f19260ill = context;
            this.f19261 = il2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                lLi1LL.this.f19251I1L11L.sendMessage(lLi1LL.this.f19251I1L11L.obtainMessage(1));
                File fileM15626IL = lLi1LL.this.m15626IL(this.f19260ill, this.f19261);
                Message messageObtainMessage = lLi1LL.this.f19251I1L11L.obtainMessage(0);
                messageObtainMessage.arg1 = this.f19261.getIndex();
                messageObtainMessage.obj = fileM15626IL;
                Bundle bundle = new Bundle();
                bundle.putString(ShareConstants.FEED_SOURCE_PARAM, this.f19261.getPath());
                messageObtainMessage.setData(bundle);
                lLi1LL.this.f19251I1L11L.sendMessage(messageObtainMessage);
            } catch (Exception unused) {
                Message messageObtainMessage2 = lLi1LL.this.f19251I1L11L.obtainMessage(2);
                messageObtainMessage2.arg1 = this.f19261.getIndex();
                Bundle bundle2 = new Bundle();
                bundle2.putString(ShareConstants.FEED_SOURCE_PARAM, this.f19261.getPath());
                messageObtainMessage2.setData(bundle2);
                lLi1LL.this.f19251I1L11L.sendMessage(messageObtainMessage2);
            }
        }
    }

    /* JADX INFO: renamed from: 丨Ii.l丨Li1LL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f33106I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Context f33107IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f33108ILil;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public p205Ii.IL1Iii f19263IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public IiL f19265iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public InterfaceC3765il f19266lLi1LL;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f19262IL = true;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f33109Ilil = 100;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public List f19264L11I = new ArrayList();

        /* JADX INFO: renamed from: 丨Ii.l丨Li1LL$ILil$I1I */
        public class I1I extends p205Ii.I1I {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ Uri f33111IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ int f33112ILil;

            public I1I(Uri uri, int i) {
                this.f33111IL1Iii = uri;
                this.f33112ILil = i;
            }

            @Override // p205Ii.I1I
            public InputStream IL1Iii() {
                return ILil.this.f19262IL ? p079LilIi.ILil.m2829IL().Ilil(ILil.this.f33107IL1Iii.getContentResolver(), this.f33111IL1Iii) : ILil.this.f33107IL1Iii.getContentResolver().openInputStream(this.f33111IL1Iii);
            }

            @Override // p205Ii.IL
            public int getIndex() {
                return this.f33112ILil;
            }

            @Override // p205Ii.IL
            public String getPath() {
                return Checker.isContent(this.f33111IL1Iii.toString()) ? this.f33111IL1Iii.toString() : this.f33111IL1Iii.getPath();
            }
        }

        /* JADX INFO: renamed from: 丨Ii.l丨Li1LL$ILil$IL1Iii */
        public class IL1Iii extends p205Ii.I1I {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ File f33114IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ int f33115ILil;

            public IL1Iii(File file, int i) {
                this.f33114IL1Iii = file;
                this.f33115ILil = i;
            }

            @Override // p205Ii.IL
            public int getIndex() {
                return this.f33115ILil;
            }

            @Override // p205Ii.IL
            public String getPath() {
                return this.f33114IL1Iii.getAbsolutePath();
            }

            @Override // p205Ii.I1I
            public InputStream IL1Iii() {
                return p079LilIi.ILil.m2829IL().m2833lLi1LL(this.f33114IL1Iii.getAbsolutePath());
            }
        }

        /* JADX INFO: renamed from: 丨Ii.l丨Li1LL$ILil$ILil, reason: collision with other inner class name */
        public class C1131ILil extends p205Ii.I1I {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ String f33117IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ int f33118ILil;

            public C1131ILil(String str, int i) {
                this.f33117IL1Iii = str;
                this.f33118ILil = i;
            }

            @Override // p205Ii.IL
            public int getIndex() {
                return this.f33118ILil;
            }

            @Override // p205Ii.IL
            public String getPath() {
                return this.f33117IL1Iii;
            }

            @Override // p205Ii.I1I
            public InputStream IL1Iii() {
                return p079LilIi.ILil.m2829IL().m2833lLi1LL(this.f33117IL1Iii);
            }
        }

        public final lLi1LL ILL() {
            return new lLi1LL(this, null);
        }

        public final ILil Lil(Uri uri, int i) {
            this.f19264L11I.add(new I1I(uri, i));
            return this;
        }

        public final ILil LlLI1(File file, int i) {
            this.f19264L11I.add(new IL1Iii(file, i));
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public ILil m15638Ll1(p205Ii.IL1Iii iL1Iii) {
            this.f19263IiL = iL1Iii;
            return this;
        }

        public ILil iIi1(IiL iiL) {
            this.f19265iILLL1 = iiL;
            return this;
        }

        public ILil iIlLiL(InterfaceC3765il interfaceC3765il) {
            this.f19266lLi1LL = interfaceC3765il;
            return this;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public ILil m15639lIiI(int i) {
            this.f33109Ilil = i;
            return this;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final ILil m15641llL1ii(String str, int i) {
            this.f19264L11I.add(new C1131ILil(str, i));
            return this;
        }

        public ILil(Context context) {
            this.f33107IL1Iii = context;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static /* synthetic */ L11I m15632IiL(ILil iLil) {
            iLil.getClass();
            return null;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public void m15637ILl() {
            ILL().m15630il(this.f33107IL1Iii);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public ILil m15640lIlii(List list) {
            int i = -1;
            for (Object obj : list) {
                i++;
                if (obj instanceof String) {
                    m15641llL1ii((String) obj, i);
                } else if (obj instanceof File) {
                    LlLI1((File) obj, i);
                } else if (obj instanceof Uri) {
                    Lil((Uri) obj, i);
                } else {
                    throw new IllegalArgumentException("Incoming data type exception, it must be String, File, Uri or Bitmap");
                }
            }
            return this;
        }
    }

    public /* synthetic */ lLi1LL(ILil iLil, IL1Iii iL1Iii) {
        this(iLil);
    }

    public lLi1LL(ILil iLil) {
        this.f19256ill = iLil.f33108ILil;
        this.f19258 = iLil.f33106I1I;
        this.f19253L11 = iLil.f19262IL;
        this.f19252IIiI = iLil.f19266lLi1LL;
        this.f19255iI1iI = iLil.f19264L11I;
        this.f19257lliiI1 = iLil.f19265iILLL1;
        ILil.m15632IiL(iLil);
        this.f19254LlIl = iLil.f33109Ilil;
        this.f33105LLL = iLil.f19263IiL;
        this.f19251I1L11L = new Handler(Looper.getMainLooper(), this);
    }

    public static ILil ILL(Context context) {
        return new ILil(context);
    }

    public final File Ilil(Context context, IL il2) {
        Checker checker = Checker.SINGLE;
        File fileM15627IiL = m15627IiL(context, checker.extSuffix(il2));
        String strILil = Checker.isContent(il2.getPath()) ? iILLL1.ILil(context, Uri.parse(il2.getPath())) : il2.getPath();
        InterfaceC3765il interfaceC3765il = this.f19252IIiI;
        if (interfaceC3765il != null) {
            fileM15627IiL = m15628L11I(context, interfaceC3765il.IL1Iii(strILil));
        }
        p205Ii.IL1Iii iL1Iii = this.f33105LLL;
        return iL1Iii != null ? (iL1Iii.IL1Iii(strILil) && checker.needCompress(this.f19254LlIl, strILil)) ? new p205Ii.ILil(il2, fileM15627IiL, this.f19258).IL1Iii() : new File(strILil) : checker.needCompress(this.f19254LlIl, strILil) ? new p205Ii.ILil(il2, fileM15627IiL, this.f19258).IL1Iii() : new File(strILil);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final File m15627IiL(Context context, String str) {
        if (TextUtils.isEmpty(this.f19256ill)) {
            this.f19256ill = m15629lLi1LL(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19256ill);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = BrandSafetyUtils.a;
        }
        sb.append(str);
        return new File(sb.toString());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final File m15628L11I(Context context, String str) {
        if (TextUtils.isEmpty(this.f19256ill)) {
            this.f19256ill = m15629lLi1LL(context).getAbsolutePath();
        }
        return new File(this.f19256ill + "/" + str);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        IiL iiL;
        int i = message.what;
        if (i == 0) {
            IiL iiL2 = this.f19257lliiI1;
            if (iiL2 == null) {
                return false;
            }
            iiL2.IL1Iii(message.arg1, (File) message.obj);
            return false;
        }
        if (i != 1) {
            if (i != 2 || (iiL = this.f19257lliiI1) == null) {
                return false;
            }
            iiL.ILil(message.arg1, (Throwable) message.obj);
            return false;
        }
        IiL iiL3 = this.f19257lliiI1;
        if (iiL3 == null) {
            return false;
        }
        iiL3.onStart();
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final File m15629lLi1LL(Context context) {
        return m15625iILLL1(context, "luban_disk_cache");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m15630il(Context context) {
        List list = this.f19255iI1iI;
        if (list == null || list.size() == 0) {
            IiL iiL = this.f19257lliiI1;
            if (iiL != null) {
                iiL.ILil(-1, new NullPointerException("image file cannot be null"));
                return;
            }
            return;
        }
        Iterator it = this.f19255iI1iI.iterator();
        while (it.hasNext()) {
            AsyncTask.SERIAL_EXECUTOR.execute(new IL1Iii(context, (IL) it.next()));
            it.remove();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static File m15625iILLL1(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (!file.mkdirs() && (!file.exists() || !file.isDirectory())) {
                return null;
            }
            return file;
        }
        Log.isLoggable("Luban", 6);
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final File m15626IL(Context context, IL il2) {
        try {
            return Ilil(context, il2);
        } finally {
            il2.close();
        }
    }
}
