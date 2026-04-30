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
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p086firebaseauthapi.zzadj;
import com.google.android.gms.internal.p086firebaseauthapi.zzadk;
import com.google.android.gms.internal.p086firebaseauthapi.zzadl;
import com.google.android.gms.internal.p086firebaseauthapi.zzadx;
import com.google.android.gms.internal.p086firebaseauthapi.zzafb;
import com.google.android.gms.internal.p086firebaseauthapi.zzb;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.lLi1LL;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p017IiLi.AbstractC1170Lil;
import p017IiLi.L1iI1;
import p017IiLi.LL1IL;
import p017IiLi.iI1iI;
import p017IiLi.l1Lll;
import p017IiLi.lliiI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class RecaptchaActivity extends FragmentActivity implements zzadl {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final iI1iI f7276L11 = iI1iI.m464IL();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static long f7277;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f7278ill = false;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, ModuleDescriptor.MODULE_ID);
        p0.startActivity(p1);
    }

    public static void safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, ModuleDescriptor.MODULE_ID);
        p0.launchUrl(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(ModuleDescriptor.MODULE_ID, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            m6513ILl();
            return;
        }
        long jCurrentTimeMillis = DefaultClock.getInstance().currentTimeMillis();
        if (jCurrentTimeMillis - f7277 < 30000) {
            return;
        }
        f7277 = jCurrentTimeMillis;
        if (bundle != null) {
            this.f7278ill = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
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

    private final void ILL(Status status) {
        f7277 = 0L;
        this.f7278ill = false;
        Intent intent = new Intent();
        lliiI1.I1I(intent, status);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        m6514lIiI(intent);
        f7276L11.IL1Iii(this);
        finish();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    private final void m6513ILl() {
        f7277 = 0L;
        this.f7278ill = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        m6514lIiI(intent);
        f7276L11.IL1Iii(this);
        finish();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    private final Uri.Builder m6515il(Uri.Builder builder, Intent intent, String str, String str2) {
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String string = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        lLi1LL lli1llM6746ILl = lLi1LL.m6746ILl(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(lli1llM6746ILl);
        L1iI1.ILil().m451IL(getApplicationContext(), str, string, "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA", stringExtra3);
        String strILil = l1Lll.IL1Iii(getApplicationContext(), lli1llM6746ILl.m6755llL1ii()).ILil();
        if (TextUtils.isEmpty(strILil)) {
            ILL(AbstractC1170Lil.IL1Iii("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        builder.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter(b.O, !TextUtils.isEmpty(firebaseAuth.m6467iILLL1()) ? firebaseAuth.m6467iILLL1() : zzadx.zza()).appendQueryParameter("eventId", string).appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", "p").appendQueryParameter("appName", stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", strILil);
        return builder;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final /* synthetic */ void m6516Ll1(String str, Task task) {
        if (getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
            zzadk.zzb(this, str);
            return;
        }
        List<ResolveInfo> listQueryIntentServices = getPackageManager().queryIntentServices(new Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
            customTabsIntentBuild.intent.addFlags(1073741824);
            customTabsIntentBuild.intent.addFlags(268435456);
            safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(customTabsIntentBuild, this, (Uri) task.getResult());
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
        intent.putExtra("com.android.browser.application_id", str);
        intent.addFlags(1073741824);
        intent.addFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, intent);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final Uri.Builder zza(Intent intent, String str, String str2) {
        return m6515il(new Uri.Builder().scheme("https").appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    private final boolean m6514lIiI(Intent intent) {
        return LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        RecaptchaActivity recaptchaActivity;
        super.onResume();
        if ("android.intent.action.VIEW".equals(getIntent().getAction())) {
            Intent intent = getIntent();
            if (intent.hasExtra("firebaseError")) {
                ILL(lliiI1.ILil(intent.getStringExtra("firebaseError")));
                return;
            }
            if (intent.hasExtra("link") && intent.hasExtra("eventId")) {
                String stringExtra = intent.getStringExtra("link");
                String strM452iILLL1 = L1iI1.ILil().m452iILLL1(getApplicationContext(), getPackageName(), intent.getStringExtra("eventId"));
                if (TextUtils.isEmpty(strM452iILLL1)) {
                    ILL(AbstractC1170Lil.IL1Iii("Failed to find registration for this reCAPTCHA event"));
                }
                if (intent.getBooleanExtra("encryptionEnabled", true)) {
                    stringExtra = l1Lll.IL1Iii(getApplicationContext(), lLi1LL.m6746ILl(strM452iILLL1).m6755llL1ii()).I1I(stringExtra);
                }
                String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
                f7277 = 0L;
                this.f7278ill = false;
                Intent intent2 = new Intent();
                intent2.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
                intent2.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
                if (!m6514lIiI(intent2)) {
                    LL1IL.Ilil(getApplicationContext(), queryParameter, "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
                } else {
                    f7276L11.IL1Iii(this);
                }
                finish();
                return;
            }
            m6513ILl();
            return;
        }
        if (!this.f7278ill) {
            Intent intent3 = getIntent();
            String packageName = getPackageName();
            try {
                String lowerCase = Hex.bytesToStringUppercase(AndroidUtilsLight.getPackageCertificateHashBytes(this, packageName)).toLowerCase(Locale.US);
                lLi1LL lli1llM6746ILl = lLi1LL.m6746ILl(intent3.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(lli1llM6746ILl);
                if (!zzafb.zza(lli1llM6746ILl)) {
                    recaptchaActivity = this;
                    new zzadj(packageName, lowerCase, intent3, lli1llM6746ILl, recaptchaActivity).executeOnExecutor(firebaseAuth.m6463LlIl(), new Void[0]);
                } else {
                    recaptchaActivity = this;
                    zza(m6515il(Uri.parse(zzafb.zza(lli1llM6746ILl.LlLI1().ILil())).buildUpon(), getIntent(), packageName, lowerCase).build(), packageName, firebaseAuth.m6473iILLl());
                }
            } catch (PackageManager.NameNotFoundException e) {
                recaptchaActivity = this;
                String.valueOf(e);
                zzadk.zzb(this, packageName);
            }
            recaptchaActivity.f7278ill = true;
            return;
        }
        m6513ILl();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f7278ill);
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
            zzadl.zza.e("Error generating connection", new Object[0]);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final void zza(String str, Status status) {
        if (status == null) {
            m6513ILl();
        } else {
            ILL(status);
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadl
    public final void zza(Uri uri, final String str, I1I i1i) {
        IL1Iii.IL1Iii(i1i.get());
        Tasks.forResult(uri).addOnCompleteListener(new OnCompleteListener() { // from class: Ii丨丨Li.L11丨丨丨1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f21475IL1Iii.m6516Ll1(str, task);
            }
        });
    }
}
