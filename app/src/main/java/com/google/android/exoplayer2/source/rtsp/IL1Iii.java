package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspMessageUtil;
import com.google.android.exoplayer2.util.Util;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f26025I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26026IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26027ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f5749IL;

    public final String I1I(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i) throws ParserException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strIIi1 = RtspMessageUtil.iIi1(i);
            String str = rtspAuthUserInfo.username;
            String str2 = this.f26027ILil;
            String str3 = rtspAuthUserInfo.password;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length() + String.valueOf(str3).length());
            sb.append(str);
            sb.append(":");
            sb.append(str2);
            sb.append(":");
            sb.append(str3);
            String hexString = Util.toHexString(messageDigest.digest(RtspMessageUtil.I1I(sb.toString())));
            String strValueOf = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strIIi1).length() + 1 + strValueOf.length());
            sb2.append(strIIi1);
            sb2.append(":");
            sb2.append(strValueOf);
            String hexString2 = Util.toHexString(messageDigest.digest(RtspMessageUtil.I1I(sb2.toString())));
            String str4 = this.f26025I1I;
            StringBuilder sb3 = new StringBuilder(String.valueOf(hexString).length() + 2 + String.valueOf(str4).length() + String.valueOf(hexString2).length());
            sb3.append(hexString);
            sb3.append(":");
            sb3.append(str4);
            sb3.append(":");
            sb3.append(hexString2);
            String hexString3 = Util.toHexString(messageDigest.digest(RtspMessageUtil.I1I(sb3.toString())));
            return this.f5749IL.isEmpty() ? Util.formatInvariant("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", rtspAuthUserInfo.username, this.f26027ILil, this.f26025I1I, uri, hexString3) : Util.formatInvariant("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", rtspAuthUserInfo.username, this.f26027ILil, this.f26025I1I, uri, hexString3, this.f5749IL);
        } catch (NoSuchAlgorithmException e) {
            throw ParserException.createForManifestWithUnsupportedFeature(null, e);
        }
    }

    public String IL1Iii(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i) throws ParserException {
        int i2 = this.f26026IL1Iii;
        if (i2 == 1) {
            return ILil(rtspAuthUserInfo);
        }
        if (i2 == 2) {
            return I1I(rtspAuthUserInfo, uri, i);
        }
        throw ParserException.createForManifestWithUnsupportedFeature(null, new UnsupportedOperationException());
    }

    public final String ILil(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo) {
        String str = rtspAuthUserInfo.username;
        String str2 = rtspAuthUserInfo.password;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return Base64.encodeToString(RtspMessageUtil.I1I(sb.toString()), 0);
    }

    public IL1Iii(int i, String str, String str2, String str3) {
        this.f26026IL1Iii = i;
        this.f26027ILil = str;
        this.f26025I1I = str2;
        this.f5749IL = str3;
    }
}
