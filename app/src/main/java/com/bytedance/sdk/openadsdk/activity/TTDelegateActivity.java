package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.kf;
import com.bytedance.sdk.openadsdk.core.OR;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ax.Czi;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class TTDelegateActivity extends TTBaseActivity {
    private static final Map<String, Czi.gb> gq = Collections.synchronizedMap(new HashMap());
    private OR ax;
    bwT gb = null;
    private Intent pFY;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!pn.jK()) {
            finish();
            return;
        }
        gq();
        this.pFY = getIntent();
        if (ZMn.gb() == null) {
            ZMn.pFY(this);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (ZMn.gb() == null) {
            ZMn.pFY(this);
        }
        setIntent(intent);
        this.pFY = intent;
    }

    private void jK() {
        String strIi;
        String strGb;
        String stringExtra;
        int intExtra = this.pFY.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra != 6) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                strIi = this.pFY.getStringExtra("ext_info");
                strGb = this.pFY.getStringExtra("filter_words");
                stringExtra = this.pFY.getStringExtra("creative_info");
            } else {
                if (this.gb == null) {
                    this.gb = ixo.gb().gb(ixo.gb(this.pFY));
                }
                bwT bwt = this.gb;
                if (bwt == null) {
                    finish();
                    return;
                } else {
                    strIi = bwt.Ii();
                    strGb = com.bytedance.sdk.openadsdk.tool.gb.gb(this.gb.lka());
                    stringExtra = "";
                }
            }
            gb(strIi, strGb, this.pFY.getStringExtra("closed_listener_key"), stringExtra, this.gb);
        }
    }

    public static void gb(bwT bwt, String str, Czi.gb gbVar) {
        if (bwt == null) {
            return;
        }
        Intent intent = new Intent(ZMn.gb(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("closed_listener_key", str);
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            intent.putExtra("ext_info", bwt.Ii());
            intent.putExtra("filter_words", com.bytedance.sdk.openadsdk.tool.gb.gb(bwt.lka()));
            intent.putExtra("creative_info", bwt.pp().toString());
        } else {
            intent.putExtra("meta_index", ixo.gb().gb(bwt));
        }
        if (gbVar != null) {
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                com.bytedance.sdk.openadsdk.core.id.pFY().gb(str, gbVar);
            } else {
                gq.put(str, gbVar);
            }
        }
        com.bytedance.sdk.component.utils.pFY.gb(ZMn.gb(), intent, null);
    }

    private void gq() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OR or = this.ax;
        if (or != null) {
            or.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        OR or = this.ax;
        if ((or == null || ((com.bytedance.sdk.openadsdk.ax.ax) or).gb == null || !((com.bytedance.sdk.openadsdk.ax.ax) or).gb.isShowing()) && this.pFY != null) {
            jK();
        }
    }

    public static void gb(bwT bwt, String str) {
        gb(bwt, str, null);
    }

    private void gb(String str, String str2, final String str3, String str4, bwT bwt) {
        TTDelegateActivity tTDelegateActivity;
        if (str2 == null || str == null || this.ax != null) {
            tTDelegateActivity = this;
        } else {
            tTDelegateActivity = this;
            com.bytedance.sdk.openadsdk.ax.ax axVar = new com.bytedance.sdk.openadsdk.ax.ax(tTDelegateActivity, str, com.bytedance.sdk.openadsdk.tool.gb.gb(str2), str4, bwt);
            tTDelegateActivity.ax = axVar;
            axVar.gb(str3);
            tTDelegateActivity.ax.gb(new OR.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.OR.gb
                public void gb(int i, String str5) {
                    Czi.gb gbVarJK;
                    if (TTDelegateActivity.gq != null && TTDelegateActivity.gq.size() > 0 && !TextUtils.isEmpty(str3) && !com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                        Czi.gb gbVar = (Czi.gb) TTDelegateActivity.gq.get(str3);
                        if (gbVar != null) {
                            gbVar.gb();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (gbVarJK = com.bytedance.sdk.openadsdk.core.id.pFY().jK(str3)) != null) {
                        gbVarJK.gb();
                        com.bytedance.sdk.openadsdk.core.id.pFY().cHk(str3);
                    }
                    TTDelegateActivity.this.gb(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.OR.gb
                public void gb() {
                    if (!((com.bytedance.sdk.openadsdk.ax.ax) TTDelegateActivity.this.ax).ax()) {
                        TTDelegateActivity.this.gb(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((com.bytedance.sdk.openadsdk.ax.ax) TTDelegateActivity.this.ax).gb(false);
                }
            });
        }
        OR or = tTDelegateActivity.ax;
        if (or != null) {
            or.gb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str) {
        Map<String, Czi.gb> map = gq;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (kf.gq()) {
            map.size();
        }
    }
}
