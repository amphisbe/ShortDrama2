package com.smartdigimkt.g5;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a implements Handler.Callback {
    Context X;
    MraidBaseWebView Z;
    protected Pattern e0;
    protected String f0;
    List<String> g0 = new ArrayList(Arrays.asList("open", "close", "unload", "useCustomClose", "expand"));
    Handler Y = new Handler(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: com.smartdigimkt.g5.a$a, reason: collision with other inner class name */
    public class C0760a {
        public Object a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;

        public C0760a() {
        }
    }

    public void a(Pattern pattern) {
        this.e0 = pattern;
    }

    public C0760a b(String str) {
        if (str == null) {
            return null;
        }
        C0760a c0760a = new C0760a();
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains("mraid")) {
            return null;
        }
        String host = uri.getHost();
        c0760a.c = host;
        if (!this.g0.contains(host) && this.Z != null) {
            com.smartdigimkt.s4.a.a().b(this.Z, host);
            com.smartdigimkt.s4.a.a().a(this.Z, host, "Specified command is not implemented");
            return null;
        }
        Set<String> setA = a(uri);
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str2 : setA) {
                jSONObject.put(str2, uri.getQueryParameter(str2));
            }
            c0760a.d = jSONObject.toString();
            return c0760a;
        } catch (Exception e) {
            e.printStackTrace();
            return c0760a;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        return false;
    }

    public void a(MraidBaseWebView mraidBaseWebView) {
        this.Z = mraidBaseWebView;
    }

    public void d(String str) {
        this.f0 = str;
    }

    public a(Context context) {
        this.X = context;
    }

    public String a() {
        return this.f0;
    }

    public boolean c(String str) {
        if (com.smartdigimkt.v4.d.f(str)) {
            a(com.smartdigimkt.v4.d.c(str));
            d(str);
            return true;
        }
        return false;
    }

    public void a(String str) {
        C0760a c0760aB;
        if (TextUtils.isEmpty(str) || (c0760aB = b(str)) == null) {
            return;
        }
        a(c0760aB);
    }

    private static Set<String> a(Uri uri) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        do {
            int iIndexOf = encodedQuery.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = encodedQuery.length();
            }
            int iIndexOf2 = encodedQuery.indexOf(61, i);
            if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
            i = iIndexOf + 1;
        } while (i < encodedQuery.length());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.smartdigimkt.g5.a.C0760a r8) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g5.a.a(com.smartdigimkt.g5.a$a):void");
    }
}
