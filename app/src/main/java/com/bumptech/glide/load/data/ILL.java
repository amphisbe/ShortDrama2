package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.IL;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p048LIl.iILLL1;
import p049LIll.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILL implements IL {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final ILil f24891LLL = new IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public InputStream f4523IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ILil f4524L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public HttpURLConnection f4525LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final L11I f4526ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public volatile boolean f4527lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f4528;

    public interface ILil {
        HttpURLConnection IL1Iii(URL url) throws IOException;
    }

    public ILL(L11I l11i, int i) {
        this(l11i, i, f24891LLL);
    }

    public final HttpURLConnection Ilil(URL url, Map map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionIL1Iii = this.f4524L11.IL1Iii(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionIL1Iii.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionIL1Iii.setConnectTimeout(this.f4528);
            httpURLConnectionIL1Iii.setReadTimeout(this.f4528);
            httpURLConnectionIL1Iii.setUseCaches(false);
            httpURLConnectionIL1Iii.setDoInput(true);
            httpURLConnectionIL1Iii.setInstanceFollowRedirects(false);
            return httpURLConnectionIL1Iii;
        } catch (IOException e) {
            throw new HttpException("URL.openConnection threw", 0, e);
        }
    }

    @Override // com.bumptech.glide.load.data.IL
    public void cancel() {
        this.f4527lliiI1 = true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final InputStream m4238il(URL url, int i, URL url2, Map map) throws HttpException {
        if (i >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionIlil = Ilil(url, map);
        this.f4525LlIl = httpURLConnectionIlil;
        try {
            httpURLConnectionIlil.connect();
            this.f4523IIiI = this.f4525LlIl.getInputStream();
            if (this.f4527lliiI1) {
                return null;
            }
            int iM4236lLi1LL = m4236lLi1LL(this.f4525LlIl);
            if (m4234IiL(iM4236lLi1LL)) {
                return m4237iILLL1(this.f4525LlIl);
            }
            if (!m4235L11I(iM4236lLi1LL)) {
                if (iM4236lLi1LL == -1) {
                    throw new HttpException(iM4236lLi1LL);
                }
                try {
                    throw new HttpException(this.f4525LlIl.getResponseMessage(), iM4236lLi1LL);
                } catch (IOException e) {
                    throw new HttpException("Failed to get a response message", iM4236lLi1LL, e);
                }
            }
            String headerField = this.f4525LlIl.getHeaderField(RtspHeaders.LOCATION);
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM4236lLi1LL);
            }
            try {
                URL url3 = new URL(url, headerField);
                ILil();
                return m4238il(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new HttpException("Bad redirect url: " + headerField, iM4236lLi1LL, e2);
            }
        } catch (IOException e3) {
            throw new HttpException("Failed to connect or obtain data", m4236lLi1LL(this.f4525LlIl), e3);
        }
    }

    public static class IL1Iii implements ILil {
        @Override // com.bumptech.glide.load.data.ILL.ILil
        public HttpURLConnection IL1Iii(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public ILL(L11I l11i, int i, ILil iLil) {
        this.f4526ill = l11i;
        this.f4528 = i;
        this.f4524L11 = iLil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m4234IiL(int i) {
        return i / 100 == 2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m4235L11I(int i) {
        return i / 100 == 3;
    }

    @Override // com.bumptech.glide.load.data.IL
    public DataSource I1I() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.IL
    public Class IL1Iii() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.IL
    public void ILil() {
        InputStream inputStream = this.f4523IIiI;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f4525LlIl;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f4525LlIl = null;
    }

    @Override // com.bumptech.glide.load.data.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
        long jILil = iILLL1.ILil();
        try {
            try {
                iL1Iii.Ilil(m4238il(this.f4526ill.m2090IiL(), 0, null, this.f4526ill.Ilil()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    iILLL1.IL1Iii(jILil);
                }
            } catch (IOException e) {
                Log.isLoggable("HttpUrlFetcher", 3);
                iL1Iii.mo2105lLi1LL(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    iILLL1.IL1Iii(jILil);
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                iILLL1.IL1Iii(jILil);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m4236lLi1LL(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable("HttpUrlFetcher", 3);
            return -1;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final InputStream m4237iILLL1(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f4523IIiI = p048LIl.ILil.I1I(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    httpURLConnection.getContentEncoding();
                }
                this.f4523IIiI = httpURLConnection.getInputStream();
            }
            return this.f4523IIiI;
        } catch (IOException e) {
            throw new HttpException("Failed to obtain InputStream", m4236lLi1LL(httpURLConnection), e);
        }
    }
}
