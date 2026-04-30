package com.novelah.page.error;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.iILLL1;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.safedk.android.utils.Logger;
import p2691lIii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class SystemUpgradeActivity extends FragmentActivity {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m7539Ll1(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) SystemUpgradeActivity.class);
        intent.putExtra("updateMsg", str);
        intent.putExtra("updateTime", str2);
        intent.setFlags(268435456);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ILL(View view) {
        finish();
        IL1Iii.IL1Iii("close_all_process").I1I("");
        Process.killProcess(Process.myPid());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(iILLL1.IL1Iii(context, IiL.I1I()));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_dialog_system_update_layout);
        TextView textView = (TextView) findViewById(R$id.tv_update_msg);
        TextView textView2 = (TextView) findViewById(R$id.tv_update_time);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_ok_finsh);
        String stringExtra = getIntent().getStringExtra("updateMsg");
        String stringExtra2 = getIntent().getStringExtra("updateTime");
        if (!TextUtils.isEmpty(stringExtra)) {
            textView.setText(Html.fromHtml(stringExtra));
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            textView2.setText(stringExtra2);
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: 丨Lii.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19689ill.ILL(view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
