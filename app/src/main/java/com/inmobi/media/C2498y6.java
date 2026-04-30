package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.y6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2498y6 extends N9 {
    public final AdQualityResult y;
    public final AdConfig.AdQualityConfig z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2498y6(AdQualityResult result, C2442ue uidMap, AdConfig.AdQualityConfig config) {
        super("POST", result.getBeaconUrl(), uidMap, false, (InterfaceC2513z5) null, "application/json", 64);
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(uidMap, "uidMap");
        Intrinsics.checkNotNullParameter(config, "config");
        this.y = result;
        this.z = config;
    }

    @Override // com.inmobi.media.N9
    public final void f() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("preparing beacon request", "message");
        this.t = false;
        this.u = false;
        this.x = false;
        this.v = false;
        super.f();
        Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("getScreenshot", "message");
        if (this.y.getImageLocation().length() > 0) {
            Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("screen shot image found in DB", "message");
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.y.getImageLocation());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (bitmapDecodeFile != null) {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                if (byteArray.length != 0 && (jSONObject2 = this.l) != null) {
                    jSONObject2.put("screenshotImageByte", Base64.encodeToString(byteArray, 0));
                }
            } catch (FileNotFoundException unused) {
                Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("image file not found...", "message");
                Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("result produced no screenshot", "message");
            }
        } else {
            Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("result produced no screenshot", "message");
        }
        Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("getExtras", "message");
        try {
        } catch (JSONException unused2) {
            Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("error while adding extras", "message");
        }
        if (B2.a(this.y.getExtras())) {
            String extras = this.y.getExtras();
            if (extras != null && (jSONObject = this.l) != null) {
                jSONObject.put("templateInfo", new JSONObject(extras));
            }
        } else {
            Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("result has no extras", "message");
        }
        Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("getExtras", "message");
        if (!B2.a(this.y.getSdkModelResult())) {
            Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("result has no model info", "message");
        } else {
            JSONObject jSONObject3 = this.l;
            if (jSONObject3 != null) {
                jSONObject3.put("sdkModelInfo", this.y.getSdkModelResult());
            }
        }
    }
}
