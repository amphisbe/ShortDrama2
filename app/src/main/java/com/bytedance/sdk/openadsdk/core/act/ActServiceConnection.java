package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ActServiceConnection extends CustomTabsServiceConnection {
    private pFY mConnectionCallback;

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull CustomTabsClient customTabsClient) {
        pFY pfy = this.mConnectionCallback;
        if (pfy != null) {
            pfy.gb(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        pFY pfy = this.mConnectionCallback;
        if (pfy != null) {
            pfy.gb();
        }
    }

    public ActServiceConnection(pFY pfy) {
        this.mConnectionCallback = pfy;
    }
}
