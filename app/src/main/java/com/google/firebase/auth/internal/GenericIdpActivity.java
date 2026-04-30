package com.google.firebase.auth.internal;

import Ilii.I1I;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsService;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p086firebaseauthapi.zzadj;
import com.google.android.gms.internal.p086firebaseauthapi.zzadk;
import com.google.android.gms.internal.p086firebaseauthapi.zzadl;
import com.google.android.gms.internal.p086firebaseauthapi.zzafb;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;
import com.google.android.gms.internal.p086firebaseauthapi.zzb;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.lLi1LL;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p017IiLi.AbstractC1170Lil;
import p017IiLi.L1iI1;
import p017IiLi.LL1IL;
import p017IiLi.i11i;
import p017IiLi.iI1iI;
import p017IiLi.l1Lll;
import p017IiLi.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@KeepName
public class GenericIdpActivity extends FragmentActivity implements zzadl {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final iI1iI f7273L11 = iI1iI.m464IL();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static long f7274;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f7275ill = false;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(ModuleDescriptor.MODULE_ID, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            m6509ILl();
            return;
        }
        long jCurrentTimeMillis = DefaultClock.getInstance().currentTimeMillis();
        if (jCurrentTimeMillis - f7274 < 30000) {
            return;
        }
        f7274 = jCurrentTimeMillis;
        if (bundle != null) {
            this.f7275ill = bundle.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final Context zza() {
        return getApplicationContext();
    }

    public static String ILL(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put(str, string);
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m6509ILl() {
        f7274 = 0L;
        this.f7275ill = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (m6511lIiI(intent)) {
            f7273L11.IL1Iii(this);
        } else {
            LL1IL.ILil(this, AbstractC1170Lil.IL1Iii("WEB_CONTEXT_CANCELED"));
        }
        finish();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m6510Ll1(Status status) {
        f7274 = 0L;
        this.f7275ill = false;
        Intent intent = new Intent();
        lliiI1.I1I(intent, status);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (m6511lIiI(intent)) {
            f7273L11.IL1Iii(this);
        } else {
            LL1IL.ILil(getApplicationContext(), status);
        }
        finish();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final Uri.Builder zza(Intent intent, String str, String str2) {
        return m6512il(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Uri.Builder m6512il(Uri.Builder builder, Intent intent, String str, String str2) {
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.KEY_PROVIDER_ID");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.KEY_TENANT_ID");
        String stringExtra4 = intent.getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
        String strJoin = (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) ? null : TextUtils.join(",", stringArrayListExtra);
        String strILL = ILL(intent.getBundleExtra("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS"));
        String string = UUID.randomUUID().toString();
        String strZza = zzadk.zza(this, UUID.randomUUID().toString());
        String action = intent.getAction();
        String stringExtra5 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        L1iI1.ILil().Ilil(getApplicationContext(), str, string, strZza, action, stringExtra2, stringExtra3, stringExtra4);
        String strILil = l1Lll.IL1Iii(getApplicationContext(), lLi1LL.m6746ILl(stringExtra4).m6755llL1ii()).ILil();
        if (TextUtils.isEmpty(strILil)) {
            m6510Ll1(AbstractC1170Lil.IL1Iii("Failed to generate/retrieve public encryption key for Generic IDP flow."));
            return null;
        }
        if (strZza == null) {
            return null;
        }
        builder.appendQueryParameter("eid", "p").appendQueryParameter("v", "X" + stringExtra5).appendQueryParameter("authType", "signInWithRedirect").appendQueryParameter("apiKey", stringExtra).appendQueryParameter("providerId", stringExtra2).appendQueryParameter("sessionId", strZza).appendQueryParameter("eventId", string).appendQueryParameter("apn", str).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", strILil);
        if (!TextUtils.isEmpty(strJoin)) {
            builder.appendQueryParameter("scopes", strJoin);
        }
        if (!TextUtils.isEmpty(strILL)) {
            builder.appendQueryParameter("customParameters", strILL);
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            builder.appendQueryParameter("tid", stringExtra3);
        }
        return builder;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m6511lIiI(Intent intent) {
        return LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        GenericIdpActivity genericIdpActivity;
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                m6510Ll1(lliiI1.ILil(intent.getStringExtra("firebaseError")));
                return;
            }
            if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                String stringExtra2 = intent.getStringExtra("eventId");
                String packageName = getPackageName();
                boolean booleanExtra = intent.getBooleanExtra("encryptionEnabled", true);
                i11i i11iVarIL1Iii = L1iI1.ILil().IL1Iii(this, packageName, stringExtra2);
                if (i11iVarIL1Iii == null) {
                    m6509ILl();
                }
                if (booleanExtra) {
                    stringExtra = l1Lll.IL1Iii(getApplicationContext(), lLi1LL.m6746ILl(i11iVarIL1Iii.IL1Iii()).m6755llL1ii()).I1I(stringExtra);
                }
                zzahr zzahrVar = new zzahr(i11iVarIL1Iii, stringExtra);
                String strIlil = i11iVarIL1Iii.Ilil();
                String strILil = i11iVarIL1Iii.ILil();
                zzahrVar.zzb(strIlil);
                if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(strILil) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(strILil) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(strILil)) {
                    m6509ILl();
                    return;
                }
                f7274 = 0L;
                this.f7275ill = false;
                Intent intent2 = new Intent();
                SafeParcelableSerializer.serializeToIntentExtra(zzahrVar, intent2, "com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST");
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", strILil);
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!m6511lIiI(intent2)) {
                    LL1IL.I1I(getApplicationContext(), zzahrVar, strILil, strIlil);
                } else {
                    f7273L11.IL1Iii(this);
                }
                finish();
                return;
            }
            m6509ILl();
            return;
        }
        if (!this.f7275ill) {
            String packageName2 = getPackageName();
            try {
                String lowerCase = Hex.bytesToStringUppercase(AndroidUtilsLight.getPackageCertificateHashBytes(this, packageName2)).toLowerCase(Locale.US);
                lLi1LL lli1llM6746ILl = lLi1LL.m6746ILl(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(lli1llM6746ILl);
                if (!zzafb.zza(lli1llM6746ILl)) {
                    genericIdpActivity = this;
                    new zzadj(packageName2, lowerCase, getIntent(), lli1llM6746ILl, genericIdpActivity).executeOnExecutor(firebaseAuth.m6463LlIl(), new Void[0]);
                } else {
                    genericIdpActivity = this;
                    zza(m6512il(Uri.parse(zzafb.zza(lli1llM6746ILl.LlLI1().ILil())).buildUpon(), getIntent(), packageName2, lowerCase).build(), packageName2, firebaseAuth.m6473iILLl());
                }
            } catch (PackageManager.NameNotFoundException e) {
                genericIdpActivity = this;
                String.valueOf(e);
                zzadk.zzb(this, packageName2);
            }
            genericIdpActivity.f7275ill = true;
            return;
        }
        m6509ILl();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f7275ill);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final String zza(String str) {
        return zzafb.zzb(str);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final HttpURLConnection zza(URL url) {
        try {
            return (HttpURLConnection) zzb.zza().zza(url, "client-firebase-auth-api");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final void zza(String str, Status status) {
        if (status == null) {
            m6509ILl();
        } else {
            m6510Ll1(status);
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final void zza(Uri uri, final String str, I1I i1i) {
        IL1Iii.IL1Iii(i1i.get());
        Tasks.forResult(uri).addOnCompleteListener(new OnCompleteListener() { // from class: Ii丨丨Li.llliI
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            public static void safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(CustomTabsIntent p0, Context p1, Uri p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
                if (p2 == null) {
                    return;
                }
                p0.launchUrl(p1, p2);
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                GenericIdpActivity genericIdpActivity = this.f21517IL1Iii;
                String str2 = str;
                if (genericIdpActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
                    zzadk.zzb(genericIdpActivity, str2);
                    return;
                }
                List<ResolveInfo> listQueryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 0);
                if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
                    safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(new CustomTabsIntent.Builder().build(), genericIdpActivity, (Uri) task.getResult());
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                intent.putExtra("com.android.browser.application_id", str2);
                intent.addFlags(1073741824);
                intent.addFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(genericIdpActivity, intent);
            }
        });
    }
}
