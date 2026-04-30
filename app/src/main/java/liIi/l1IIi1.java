package liIi;

import Ilii.I1I;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.credentials.IL1Iii;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.lLi1LL;
import com.smartdigimkt.o1.b;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p104iLiliI.IiL;
import p104iLiliI.Ll1;
import p163li.InterfaceC3670il;

/* JADX INFO: renamed from: liIi.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class l1IIi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Rpc f31264I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f31265IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final LIll f31266ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final I1I f31267Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I1I f17090IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IiL f17091lLi1LL;

    public l1IIi1(lLi1LL lli1ll, LIll lIll, I1I i1i, I1I i1i2, IiL iiL) {
        this(lli1ll, lIll, new Rpc(lli1ll.m6751Ll1()), i1i, i1i2, iiL);
    }

    public static String ILil(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m13139IiL(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    public final Task I1I(Task task) {
        return task.continueWith(new IL1Iii(), new Continuation() { // from class: liIi.llI
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return l1IIi1.IL1Iii(this.f31275IL1Iii, task2);
            }
        });
    }

    public Task Ilil() {
        return this.f31264I1I.getProxiedNotificationData();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m13140IL() {
        try {
            return ILil(MessageDigest.getInstance("SHA-1").digest(this.f31265IL1Iii.Lil().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Task m13141Ll1(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return I1I(ILL(str, "/topics/" + str2, bundle));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m13142L11I(String str, String str2, Bundle bundle) {
        HeartBeatInfo.HeartBeat heartBeatIL1Iii;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f31265IL1Iii.LlLI1().I1I());
        bundle.putString("gmsv", Integer.toString(this.f31266ILil.m13103IL()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f31266ILil.IL1Iii());
        bundle.putString("app_ver_name", this.f31266ILil.ILil());
        bundle.putString("firebase-app-name-hash", m13140IL());
        try {
            String strILil = ((Ll1) Tasks.await(this.f17091lLi1LL.IL1Iii(false))).ILil();
            if (!TextUtils.isEmpty(strILil)) {
                bundle.putString("Goog-Firebase-Installations-Auth", strILil);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString("appid", (String) Tasks.await(this.f17091lLi1LL.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        HeartBeatInfo heartBeatInfo = (HeartBeatInfo) this.f31267Ilil.get();
        InterfaceC3670il interfaceC3670il = (InterfaceC3670il) this.f17090IL.get();
        if (heartBeatInfo == null || interfaceC3670il == null || (heartBeatIL1Iii = heartBeatInfo.IL1Iii("fire-iid")) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatIL1Iii.getCode()));
        bundle.putString("Firebase-Client", interfaceC3670il.getUserAgent());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m13143iILLL1(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        bundle.toString();
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Task m13144lIiI(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString(b.z0, "1");
        return I1I(ILL(str, "/topics/" + str2, bundle));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Task m13145lLi1LL() {
        return I1I(ILL(LIll.I1I(this.f31265IL1Iii), ProxyConfig.MATCH_ALL_SCHEMES, new Bundle()));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Task m13146il(boolean z) {
        return this.f31264I1I.setRetainProxiedNotifications(z);
    }

    public static /* synthetic */ String IL1Iii(l1IIi1 l1iii1, Task task) {
        l1iii1.getClass();
        return l1iii1.m13143iILLL1((Bundle) task.getResult(IOException.class));
    }

    public final Task ILL(String str, String str2, Bundle bundle) {
        try {
            m13142L11I(str, str2, bundle);
            return this.f31264I1I.send(bundle);
        } catch (InterruptedException | ExecutionException e) {
            return Tasks.forException(e);
        }
    }

    public l1IIi1(lLi1LL lli1ll, LIll lIll, Rpc rpc, I1I i1i, I1I i1i2, IiL iiL) {
        this.f31265IL1Iii = lli1ll;
        this.f31266ILil = lIll;
        this.f31264I1I = rpc;
        this.f17090IL = i1i;
        this.f31267Ilil = i1i2;
        this.f17091lLi1LL = iiL;
    }
}
