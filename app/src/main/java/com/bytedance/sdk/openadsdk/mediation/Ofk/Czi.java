package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.gms.common.util.Base64Utils;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi {
    private static volatile Czi gb;
    private Cipher ax;
    private Key pFY;

    public static Czi gb() {
        if (gb == null) {
            synchronized (Czi.class) {
                try {
                    if (gb == null) {
                        gb = new Czi();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private Czi() {
        try {
            this.pFY = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64Utils.decode(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ChH())));
            this.ax = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        } catch (Exception unused) {
        }
    }

    public String gb(byte[] bArr) throws Exception {
        byte[] bArrDoFinal;
        if (bArr == null) {
            return null;
        }
        if (this.ax == null) {
            this.pFY = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64Utils.decode(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ChH())));
            this.ax = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        this.ax.init(1, this.pFY);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    bArrDoFinal = this.ax.doFinal(bArr, i, 117);
                } else {
                    bArrDoFinal = this.ax.doFinal(bArr, i, i3);
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    public String gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar == null || PAGMConst.ADN_NAME_PANGLE.equals(axVar.BPf())) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(axVar.xQf())) {
                jSONObject.putOpt("t", axVar.xQf());
            }
            if (!TextUtils.isEmpty(axVar.HMo())) {
                jSONObject.putOpt("d", axVar.HMo());
            }
            jSONObject.putOpt("e", String.valueOf(axVar.ixo()));
            if (!TextUtils.isEmpty(axVar.lK())) {
                jSONObject.putOpt("an", axVar.lK());
            }
            if (!TextUtils.isEmpty(axVar.rpe())) {
                jSONObject.putOpt("aun", axVar.rpe());
            }
        } catch (JSONException unused) {
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        try {
            return gb(jSONObject.toString().getBytes());
        } catch (Exception unused2) {
            return null;
        }
    }
}
