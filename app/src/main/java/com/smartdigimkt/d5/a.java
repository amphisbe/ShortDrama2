package com.smartdigimkt.d5;

import android.net.Uri;
import androidx.browser.trusted.sharing.ShareTarget;
import com.smartdigimkt.i7.d;
import com.smartdigimkt.v3.g;
import com.smartdigimkt.w6.f;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    public static g a(com.smartdigimkt.v6.a aVar, f fVar, String str) throws Throwable {
        Throwable th;
        com.smartdigimkt.v6.a aVar2;
        f fVar2;
        String str2;
        HttpURLConnection httpURLConnection;
        int responseCode;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception e) {
            e = e;
            aVar2 = aVar;
            fVar2 = fVar;
            str2 = str;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
            } catch (Exception e2) {
                e = e2;
                aVar2 = aVar;
                fVar2 = fVar;
                str2 = str;
            }
            if (responseCode != 200) {
                aVar2 = aVar;
                fVar2 = fVar;
                str2 = str;
                try {
                    d.a(aVar2, fVar2, fVar.k(), str2, responseCode + "", "");
                    httpURLConnection.disconnect();
                } catch (Exception e3) {
                    e = e3;
                    d.a(aVar2, fVar2, fVar2.k(), str2, "", e.getMessage());
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(sb.toString()).optJSONObject("data");
            g gVar = new g(jSONObjectOptJSONObject.optString("dstlink"), "", jSONObjectOptJSONObject.optString("clickid"));
            bufferedReader.close();
            inputStreamReader.close();
            if (inputStream != null) {
                inputStream.close();
            }
            httpURLConnection.disconnect();
            return gVar;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 == null) {
                throw th;
            }
            httpURLConnection2.disconnect();
            throw th;
        }
    }

    public static String a(String str) {
        try {
            return Uri.parse(str).getQueryParameter("qz_gdt");
        } catch (Throwable unused) {
            return null;
        }
    }
}
