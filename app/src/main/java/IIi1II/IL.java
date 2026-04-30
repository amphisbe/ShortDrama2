package IIi1II;

import IIi1II.IL;
import L1li1.AbstractC1233il;
import L1li1.L11I;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.EncodingException;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.smartdigimkt.o0.b;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p009IL11L.Ll1;
import p009IL11L.lLi1LL;
import p235i.I11li1;
import p235i.LlLI1;
import p235i.iILLL1;
import p235i.iIi1;
import p235i.iIlLiL;
import p235i.lIlii;
import p235i.lL;
import p235i.llL1ii;

/* JADX INFO: renamed from: IIi1II.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL implements Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Context f21210I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LiiLI.IL1Iii f21211IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ConnectivityManager f21212ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p133iLI.IL1Iii f21213Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final URL f173IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f174iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p133iLI.IL1Iii f175lLi1LL;

    /* JADX INFO: renamed from: IIi1II.I丨L$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f21214I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final URL f21215IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final LlLI1 f21216ILil;

        public IL1Iii IL1Iii(URL url) {
            return new IL1Iii(url, this.f21216ILil, this.f21214I1I);
        }

        public IL1Iii(URL url, LlLI1 llLI1, String str) {
            this.f21215IL1Iii = url;
            this.f21216ILil = llLI1;
            this.f21214I1I = str;
        }
    }

    public IL(Context context, p133iLI.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2, int i) {
        this.f21211IL1Iii = LlLI1.ILil();
        this.f21210I1I = context;
        this.f21212ILil = (ConnectivityManager) context.getSystemService("connectivity");
        this.f173IL = m230ILl(IIi1II.IL1Iii.f21205I1I);
        this.f21213Ilil = iL1Iii2;
        this.f175lLi1LL = iL1Iii;
        this.f174iILLL1 = i;
    }

    /* JADX INFO: renamed from: IIi1II.I丨L$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f21217I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f21218IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final URL f21219ILil;

        public ILil(int i, URL url, long j) {
            this.f21218IL1Iii = i;
            this.f21219ILil = url;
            this.f21217I1I = j;
        }
    }

    public static TelephonyManager ILL(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static URL m230ILl(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ IL1Iii m231IL(IL1Iii iL1Iii, ILil iLil) {
        URL url = iLil.f21219ILil;
        if (url == null) {
            return null;
        }
        p260llI11I.IL1Iii.ILil("CctTransportBackend", "Following redirect to: %s", url);
        return iL1Iii.IL1Iii(iLil.f21219ILil);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m232IiL(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m235iILLL1(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static InputStream m236lIiI(InputStream inputStream, String str) {
        return b.d.equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    @Override // p009IL11L.Ll1
    public AbstractC1233il IL1Iii(AbstractC1233il abstractC1233il) {
        NetworkInfo activeNetworkInfo = this.f21212ILil.getActiveNetworkInfo();
        return abstractC1233il.LlLI1().IL1Iii("sdk-version", Build.VERSION.SDK_INT).I1I("model", Build.MODEL).I1I("hardware", Build.HARDWARE).I1I(DeviceRequestsHelper.DEVICE_INFO_DEVICE, Build.DEVICE).I1I(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT).I1I("os-uild", Build.ID).I1I("manufacturer", Build.MANUFACTURER).I1I(FileUploadManager.c, Build.FINGERPRINT).ILil("tz-offset", m233Ll1()).IL1Iii("net-type", m232IiL(activeNetworkInfo)).IL1Iii("mobile-subtype", m235iILLL1(activeNetworkInfo)).I1I("country", Locale.getDefault().getCountry()).I1I("locale", Locale.getDefault().getLanguage()).I1I("mcc_mnc", m237lLi1LL(this.f21210I1I)).I1I("application_build", Integer.toString(m234L11I(this.f21210I1I))).mo1658IL();
    }

    public final ILil Ilil(IL1Iii iL1Iii) throws IOException {
        p260llI11I.IL1Iii.m16947lLi1LL("CctTransportBackend", "Making request to: %s", iL1Iii.f21215IL1Iii);
        HttpURLConnection httpURLConnection = (HttpURLConnection) iL1Iii.f21215IL1Iii.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f174iILLL1);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty(RtspHeaders.CONTENT_ENCODING, b.d);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", b.d);
        String str = iL1Iii.f21214I1I;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f21211IL1Iii.IL1Iii(iL1Iii.f21216ILil, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    p260llI11I.IL1Iii.m16947lLi1LL("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    p260llI11I.IL1Iii.ILil("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    p260llI11I.IL1Iii.ILil("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField(RtspHeaders.CONTENT_ENCODING));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new ILil(responseCode, new URL(httpURLConnection.getHeaderField(RtspHeaders.LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new ILil(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM236lIiI = m236lIiI(inputStream, httpURLConnection.getHeaderField(RtspHeaders.CONTENT_ENCODING));
                        try {
                            ILil iLil = new ILil(responseCode, null, lL.ILil(new BufferedReader(new InputStreamReader(inputStreamM236lIiI))).I1I());
                            if (inputStreamM236lIiI != null) {
                                inputStreamM236lIiI.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return iLil;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException e) {
            e = e;
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ILil(400, null, 0L);
        } catch (ConnectException e2) {
            e = e2;
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ILil(500, null, 0L);
        } catch (UnknownHostException e3) {
            e = e3;
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new ILil(500, null, 0L);
        } catch (IOException e4) {
            e = e4;
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new ILil(400, null, 0L);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final LlLI1 m238il(lLi1LL lli1ll) {
        iIlLiL.IL1Iii iL1IiiM16300Ll1;
        HashMap map = new HashMap();
        for (AbstractC1233il abstractC1233il : lli1ll.ILil()) {
            String strMo1650ILl = abstractC1233il.mo1650ILl();
            if (map.containsKey(strMo1650ILl)) {
                ((List) map.get(strMo1650ILl)).add(abstractC1233il);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC1233il);
                map.put(strMo1650ILl, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC1233il abstractC1233il2 = (AbstractC1233il) ((List) entry.getValue()).get(0);
            I11li1.IL1Iii iL1IiiILil = I11li1.IL1Iii().mo16282lLi1LL(QosTier.DEFAULT).mo16281iILLL1(this.f175lLi1LL.IL1Iii()).mo16279IiL(this.f21213Ilil.IL1Iii()).ILil(ClientInfo.IL1Iii().I1I(ClientInfo.ClientType.ANDROID_FIREBASE).ILil(iILLL1.IL1Iii().mo16297lIiI(Integer.valueOf(abstractC1233il2.m1672L11I("sdk-version"))).mo16299il(abstractC1233il2.ILil("model")).mo16298lLi1LL(abstractC1233il2.ILil("hardware")).mo16292IL(abstractC1233il2.ILil(DeviceRequestsHelper.DEVICE_INFO_DEVICE)).mo16294Ll1(abstractC1233il2.ILil(AppLovinEventTypes.USER_VIEWED_PRODUCT)).ILL(abstractC1233il2.ILil("os-uild")).mo16293IiL(abstractC1233il2.ILil("manufacturer")).Ilil(abstractC1233il2.ILil(FileUploadManager.c)).I1I(abstractC1233il2.ILil("country")).mo16296iILLL1(abstractC1233il2.ILil("locale")).mo16295L11I(abstractC1233il2.ILil("mcc_mnc")).ILil(abstractC1233il2.ILil("application_build")).IL1Iii()).IL1Iii());
            try {
                iL1IiiILil.m16280L11I(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                iL1IiiILil.m16283il((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC1233il abstractC1233il3 : (List) entry.getValue()) {
                L11I l11iIlil = abstractC1233il3.Ilil();
                p123iliiL.I1I i1iILil = l11iIlil.ILil();
                if (i1iILil.equals(p123iliiL.I1I.ILil("proto"))) {
                    iL1IiiM16300Ll1 = iIlLiL.m16300Ll1(l11iIlil.IL1Iii());
                } else if (i1iILil.equals(p123iliiL.I1I.ILil("json"))) {
                    iL1IiiM16300Ll1 = iIlLiL.ILL(new String(l11iIlil.IL1Iii(), Charset.forName("UTF-8")));
                } else {
                    p260llI11I.IL1Iii.m16946iILLL1("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", i1iILil);
                }
                iL1IiiM16300Ll1.mo16307IL(abstractC1233il3.mo1656lLi1LL()).Ilil(abstractC1233il3.Lil()).mo16312il(abstractC1233il3.m1673il("tz-offset")).mo16310iILLL1(NetworkConnectionInfo.IL1Iii().I1I(NetworkConnectionInfo.NetworkType.forNumber(abstractC1233il3.m1672L11I("net-type"))).ILil(NetworkConnectionInfo.MobileSubtype.forNumber(abstractC1233il3.m1672L11I("mobile-subtype"))).IL1Iii());
                if (abstractC1233il3.mo1651IL() != null) {
                    iL1IiiM16300Ll1.I1I(abstractC1233il3.mo1651IL());
                }
                if (abstractC1233il3.mo1653Ll1() != null) {
                    iL1IiiM16300Ll1.ILil(ComplianceData.IL1Iii().ILil(iIi1.IL1Iii().ILil(lIlii.IL1Iii().ILil(abstractC1233il3.mo1653Ll1()).IL1Iii()).IL1Iii()).I1I(ComplianceData.ProductIdOrigin.EVENT_OVERRIDE).IL1Iii());
                }
                if (abstractC1233il3.mo1654iILLL1() != null || abstractC1233il3.mo1652IiL() != null) {
                    llL1ii.IL1Iii IL1Iii2 = llL1ii.IL1Iii();
                    if (abstractC1233il3.mo1654iILLL1() != null) {
                        IL1Iii2.ILil(abstractC1233il3.mo1654iILLL1());
                    }
                    if (abstractC1233il3.mo1652IiL() != null) {
                        IL1Iii2.I1I(abstractC1233il3.mo1652IiL());
                    }
                    iL1IiiM16300Ll1.mo16311lLi1LL(IL1Iii2.IL1Iii());
                }
                arrayList3.add(iL1IiiM16300Ll1.IL1Iii());
            }
            iL1IiiILil.I1I(arrayList3);
            arrayList2.add(iL1IiiILil.IL1Iii());
        }
        return LlLI1.IL1Iii(arrayList2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static long m233Ll1() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m234L11I(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m237lLi1LL(Context context) {
        String simOperator = ILL(context).getSimOperator();
        if (simOperator != null) {
            return simOperator;
        }
        return "";
    }

    @Override // p009IL11L.Ll1
    public BackendResponse ILil(lLi1LL lli1ll) {
        LlLI1 llLI1M238il = m238il(lli1ll);
        URL urlM230ILl = this.f173IL;
        String strM229IL = null;
        if (lli1ll.I1I() != null) {
            try {
                IIi1II.IL1Iii iL1IiiI1I = IIi1II.IL1Iii.I1I(lli1ll.I1I());
                if (iL1IiiI1I.m229IL() != null) {
                    strM229IL = iL1IiiI1I.m229IL();
                }
                if (iL1IiiI1I.Ilil() != null) {
                    urlM230ILl = m230ILl(iL1IiiI1I.Ilil());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.IL1Iii();
            }
        }
        try {
            ILil iLil = (ILil) p000I11IIi.ILil.IL1Iii(5, new IL1Iii(urlM230ILl, llLI1M238il, strM229IL), new p000I11IIi.IL1Iii() { // from class: IIi1II.ILil
                @Override // p000I11IIi.IL1Iii
                public final Object apply(Object obj) {
                    return this.f21209IL1Iii.Ilil((IL.IL1Iii) obj);
                }
            }, new p000I11IIi.I1I() { // from class: IIi1II.I1I
                @Override // p000I11IIi.I1I
                public final Object IL1Iii(Object obj, Object obj2) {
                    return IL.m231IL((IL.IL1Iii) obj, (IL.ILil) obj2);
                }
            });
            int i = iLil.f21218IL1Iii;
            if (i == 200) {
                return BackendResponse.Ilil(iLil.f21217I1I);
            }
            if (i < 500 && i != 404) {
                if (i == 400) {
                    return BackendResponse.m4521IL();
                }
                return BackendResponse.IL1Iii();
            }
            return BackendResponse.m4522lLi1LL();
        } catch (IOException e) {
            p260llI11I.IL1Iii.m16945IL("CctTransportBackend", "Could not make request to the backend", e);
            return BackendResponse.m4522lLi1LL();
        }
    }

    public IL(Context context, p133iLI.IL1Iii iL1Iii, p133iLI.IL1Iii iL1Iii2) {
        this(context, iL1Iii, iL1Iii2, 130000);
    }
}
