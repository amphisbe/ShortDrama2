package com.novelah.page.h5;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.novelah.page.h5.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class llL1ii extends WebChromeClient {
    private static final int FILECHOOSER_RESULTCODE = 2;
    public static final int INPUT_FILE_REQUEST_CODE = 1;
    private final Activity activity;
    private IL1Iii eventInterface;
    private String mCameraPhotoPath;
    private ValueCallback<Uri[]> mFilePathCallback;
    private ValueCallback<Uri> mUploadMessage;

    /* JADX INFO: renamed from: com.novelah.page.h5.ll丨L1ii$IL1Iii */
    public interface IL1Iii {
        void onOpenFileChooser();

        void onReceivedTitle(WebView webView, String str);
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            r0 = 2
            r1 = -1
            r2 = 0
            if (r4 != r0) goto L40
            android.webkit.ValueCallback<android.net.Uri> r4 = r3.mUploadMessage
            if (r4 != 0) goto La
            goto L70
        La:
            if (r6 == 0) goto L14
            if (r5 == r1) goto Lf
            goto L14
        Lf:
            android.net.Uri r4 = r6.getData()
            goto L15
        L14:
            r4 = r2
        L15:
            if (r4 == 0) goto L38
            android.app.Activity r5 = r3.activity
            java.lang.String r5 = com.novelah.page.h5.FileUtil.ILil(r5, r4)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L38
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "file:///"
            r4.append(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.net.Uri r4 = android.net.Uri.parse(r4)
        L38:
            android.webkit.ValueCallback<android.net.Uri> r5 = r3.mUploadMessage
            r5.onReceiveValue(r4)
            r3.mUploadMessage = r2
            return
        L40:
            r0 = 1
            if (r4 != r0) goto L70
            android.webkit.ValueCallback<android.net.Uri[]> r4 = r3.mFilePathCallback
            if (r4 == 0) goto L70
            if (r5 != r1) goto L68
            r4 = 0
            if (r6 != 0) goto L59
            java.lang.String r5 = r3.mCameraPhotoPath
            if (r5 == 0) goto L68
            android.net.Uri[] r6 = new android.net.Uri[r0]
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r6[r4] = r5
            goto L69
        L59:
            java.lang.String r5 = r6.getDataString()
            if (r5 == 0) goto L68
            android.net.Uri[] r6 = new android.net.Uri[r0]
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r6[r4] = r5
            goto L69
        L68:
            r6 = r2
        L69:
            android.webkit.ValueCallback<android.net.Uri[]> r4 = r3.mFilePathCallback
            r4.onReceiveValue(r6)
            r3.mFilePathCallback = r2
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.h5.llL1ii.onActivityResult(int, int, android.content.Intent):void");
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        this.mUploadMessage = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        IL1Iii iL1Iii = this.eventInterface;
        if (iL1Iii != null) {
            iL1Iii.onOpenFileChooser();
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, Intent.createChooser(intent, "Image Chooser"), 2);
    }

    public final File IL1Iii() {
        File file = new File(this.activity.getExternalFilesDir(null).toString() + "/", "tmp.png");
        this.mCameraPhotoPath = file.getAbsolutePath();
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        File fileIL1Iii;
        Intent[] intentArr;
        ValueCallback<Uri[]> valueCallback2 = this.mFilePathCallback;
        Intent intent = null;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        this.mFilePathCallback = valueCallback;
        Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent2.resolveActivity(this.activity.getPackageManager()) != null) {
            try {
                fileIL1Iii = IL1Iii();
                try {
                    intent2.putExtra("PhotoPath", this.mCameraPhotoPath);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                fileIL1Iii = null;
            }
            if (fileIL1Iii != null) {
                this.mCameraPhotoPath = "file:" + fileIL1Iii.getAbsolutePath();
                intent2.putExtra("output", FileProvider.getUriForFile(this.activity, this.activity.getPackageName() + ".luckProvider", fileIL1Iii));
                System.out.println(this.mCameraPhotoPath);
                intent = intent2;
            }
        } else {
            intent = intent2;
        }
        Intent intent3 = new Intent("android.intent.action.GET_CONTENT");
        intent3.addCategory("android.intent.category.OPENABLE");
        intent3.setType("image/*");
        if (intent != null) {
            intentArr = new Intent[]{intent};
            System.out.println(intent);
        } else {
            intentArr = new Intent[0];
        }
        Intent intent4 = new Intent("android.intent.action.CHOOSER");
        intent4.putExtra("android.intent.extra.INTENT", intent3);
        intent4.putExtra("android.intent.extra.TITLE", "Image Chooser");
        intent4.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        IL1Iii iL1Iii = this.eventInterface;
        if (iL1Iii != null) {
            iL1Iii.onOpenFileChooser();
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, intent4, 1);
        if (ContextCompat.checkSelfPermission(this.activity, "android.permission.CAMERA") != 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.CAMERA");
            if (arrayList.size() > 0) {
                ActivityCompat.requestPermissions(this.activity, (String[]) arrayList.toArray(new String[arrayList.size()]), 3);
            }
        }
        return true;
    }

    public llL1ii(Activity activity, IL1Iii iL1Iii) {
        this.activity = activity;
        this.eventInterface = iL1Iii;
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        this.eventInterface.onReceivedTitle(webView, str);
    }

    public void openFileChooser(ValueCallback valueCallback, String str) {
        this.mUploadMessage = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        IL1Iii iL1Iii = this.eventInterface;
        if (iL1Iii != null) {
            iL1Iii.onOpenFileChooser();
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, Intent.createChooser(intent, "Image Chooser"), 2);
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        this.mUploadMessage = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        IL1Iii iL1Iii = this.eventInterface;
        if (iL1Iii != null) {
            iL1Iii.onOpenFileChooser();
        }
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(this.activity, Intent.createChooser(intent, "Image Chooser"), 2);
    }
}
