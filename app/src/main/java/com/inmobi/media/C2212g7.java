package com.inmobi.media;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2212g7 extends N9 {
    public final Y6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2212g7(String url, Y6 data) {
        super("POST", url, (C2442ue) null, true, (InterfaceC2513z5) null, "application/json", 64);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(data, "data");
        this.y = data;
    }

    public static String a(String str) {
        BufferedReader bufferedReader;
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
        } catch (IOException e) {
            e.printStackTrace();
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            sb.append('\n');
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        bufferedReader.close();
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // com.inmobi.media.N9
    public final void f() {
        super.f();
        this.t = false;
        this.u = false;
        this.x = false;
        try {
            this.l = new JSONObject(a(this.y.a));
        } catch (FileNotFoundException unused) {
            String str = "File - " + this.y.a + " not found";
            P9 response = new P9();
            response.d = new I9(EnumC2337o4.s, str);
            Intrinsics.checkNotNullParameter(response, "response");
            this.n = response;
        } catch (IOException unused2) {
            String str2 = "IOException while reading file - " + this.y.a;
            P9 response2 = new P9();
            response2.d = new I9(EnumC2337o4.s, str2);
            Intrinsics.checkNotNullParameter(response2, "response");
            this.n = response2;
        } catch (JSONException unused3) {
            String str3 = "JSON exception while parsing file - " + this.y.a;
            P9 response3 = new P9();
            response3.d = new I9(EnumC2337o4.s, str3);
            Intrinsics.checkNotNullParameter(response3, "response");
            this.n = response3;
        }
    }
}
