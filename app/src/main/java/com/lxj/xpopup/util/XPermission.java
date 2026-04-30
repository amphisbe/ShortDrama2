package com.lxj.xpopup.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class XPermission {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static IL1Iii f27732ILL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static List f8251IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static XPermission f8252L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static IL1Iii f8253il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Set f27733I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f27734IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IL1Iii f27735ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public List f27736Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f8254IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List f8255iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f8256lLi1LL;

    public interface IL1Iii {
        void IL1Iii();

        void onGranted();
    }

    public interface ILil {
    }

    @RequiresApi(api = 23)
    public static class PermissionActivity extends Activity {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        @Override // android.app.Activity
        public void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (XPermission.f8253il == null) {
                    return;
                }
                if (XPermission.f8252L11I.iIi1()) {
                    XPermission.f8253il.onGranted();
                } else {
                    XPermission.f8253il.IL1Iii();
                }
                IL1Iii unused = XPermission.f8253il = null;
            } else if (i == 3) {
                if (XPermission.f27732ILL == null) {
                    return;
                }
                if (XPermission.f8252L11I.m7367lIlii()) {
                    XPermission.f27732ILL.onGranted();
                } else {
                    XPermission.f27732ILL.IL1Iii();
                }
                IL1Iii unused2 = XPermission.f27732ILL = null;
            }
            finish();
        }

        public static void IL1Iii(Context context, int i) {
            Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(CredentialProviderBaseController.TYPE_TAG, i);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onCreate(Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.TYPE_TAG, 1);
            if (intExtra == 1) {
                if (XPermission.f8252L11I == null) {
                    super.onCreate(bundle);
                    finish();
                    return;
                }
                XPermission.m7356IL(XPermission.f8252L11I);
                super.onCreate(bundle);
                if (XPermission.f8252L11I.llliI(this)) {
                    finish();
                    return;
                }
                if (XPermission.f8252L11I.f8254IL != null) {
                    int size = XPermission.f8252L11I.f8254IL.size();
                    if (size <= 0) {
                        finish();
                        return;
                    } else {
                        requestPermissions((String[]) XPermission.f8252L11I.f8254IL.toArray(new String[size]), 1);
                        return;
                    }
                }
                return;
            }
            if (intExtra == 2) {
                super.onCreate(bundle);
                XPermission.f8252L11I.LL1IL(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                XPermission.f8252L11I.m7365LlLLL(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
            XPermission.f8252L11I.m7369lL(this);
            finish();
        }
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final boolean llliI(Activity activity) {
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static XPermission m7360lIiI(Context context, String... strArr) {
        XPermission xPermission = f8252L11I;
        if (xPermission == null) {
            return new XPermission(context, strArr);
        }
        xPermission.f27734IL1Iii = context;
        xPermission.I11L(strArr);
        return f8252L11I;
    }

    public final void I11L(String... strArr) {
        this.f27733I1I = new LinkedHashSet();
        f8251IiL = m7363ILl();
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            for (String str2 : com.lxj.xpopup.util.ILil.IL1Iii(str)) {
                if (f8251IiL.contains(str2)) {
                    this.f27733I1I.add(str2);
                }
            }
        }
    }

    public void I11li1() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f27734IL1Iii.getPackageName()));
        if (iIlLiL(intent)) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.f27734IL1Iii, intent.addFlags(268435456));
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public List m7363ILl() {
        return Lil(this.f27734IL1Iii.getPackageName());
    }

    public final void LL1IL(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f27734IL1Iii.getPackageName()));
        if (iIlLiL(intent)) {
            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, i);
        } else {
            I11li1();
        }
    }

    public List Lil(String str) {
        try {
            String[] strArr = this.f27734IL1Iii.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.EMPTY_LIST : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }

    public final void LlLI1(Activity activity) {
        for (String str : this.f8254IL) {
            if (m7368llL1ii(str)) {
                this.f27736Ilil.add(str);
            } else {
                this.f8256lLi1LL.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f8255iILLL1.add(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public XPermission m7364Ll1(IL1Iii iL1Iii) {
        this.f27735ILil = iL1Iii;
        return this;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m7365LlLLL(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f27734IL1Iii.getPackageName()));
        if (iIlLiL(intent)) {
            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, i);
        } else {
            I11li1();
        }
    }

    public boolean iIi1() {
        return Settings.System.canWrite(this.f27734IL1Iii);
    }

    public final boolean iIlLiL(Intent intent) {
        return this.f27734IL1Iii.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m7366lIII() {
        this.f8256lLi1LL = new ArrayList();
        this.f8255iILLL1 = new ArrayList();
        PermissionActivity.IL1Iii(this.f27734IL1Iii, 1);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m7367lIlii() {
        return Settings.canDrawOverlays(this.f27734IL1Iii);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m7368llL1ii(String str) {
        return ContextCompat.checkSelfPermission(this.f27734IL1Iii, str) == 0;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m7370l() {
        this.f27736Ilil = new ArrayList();
        this.f8254IL = new ArrayList();
        for (String str : this.f27733I1I) {
            if (m7368llL1ii(str)) {
                this.f27736Ilil.add(str);
            } else {
                this.f8254IL.add(str);
            }
        }
        if (this.f8254IL.isEmpty()) {
            m73711();
        } else {
            m7366lIII();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m73711() {
        if (this.f27735ILil != null) {
            if (this.f8254IL.size() == 0 || this.f27733I1I.size() == this.f27736Ilil.size()) {
                this.f27735ILil.onGranted();
            } else if (!this.f8256lLi1LL.isEmpty()) {
                this.f27735ILil.IL1Iii();
            }
            this.f27735ILil = null;
        }
    }

    public XPermission(Context context, String... strArr) {
        f8252L11I = this;
        this.f27734IL1Iii = context;
        I11L(strArr);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ ILil m7356IL(XPermission xPermission) {
        xPermission.getClass();
        return null;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m7369lL(Activity activity) {
        LlLI1(activity);
        m73711();
    }
}
