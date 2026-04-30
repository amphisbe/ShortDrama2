package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class SsManifestParser implements ParsingLoadable.Parser<SsManifest> {
    private final XmlPullParserFactory xmlParserFactory;

    public static class I1I extends IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Format f26095Ilil;

        public I1I(IL1Iii iL1Iii, String str) {
            super(iL1Iii, str, SsManifestParser.QualityLevelParser.TAG);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public static String m5264lIlii(String str) {
            if (str.equalsIgnoreCase(RtpPayloadFormat.RTP_MEDIA_H264) || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public static List m5265llL1ii(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bytesFromHexString = Util.getBytesFromHexString(str);
                byte[][] bArrSplitNalUnits = CodecSpecificDataUtil.splitNalUnits(bytesFromHexString);
                if (bArrSplitNalUnits == null) {
                    arrayList.add(bytesFromHexString);
                    return arrayList;
                }
                Collections.addAll(arrayList, bArrSplitNalUnits);
            }
            return arrayList;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public Object ILil() {
            return this.f26095Ilil;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo5266ILl(org.xmlpull.v1.XmlPullParser r9) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instruction units count: 243
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.I1I.mo5266ILl(org.xmlpull.v1.XmlPullParser):void");
        }
    }

    public static abstract class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final IL1Iii f26096I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f26097IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f26098ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final List f5837IL = new LinkedList();

        public final Object I1I(String str) {
            for (int i = 0; i < this.f5837IL.size(); i++) {
                Pair pair = (Pair) this.f5837IL.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            IL1Iii iL1Iii = this.f26096I1I;
            if (iL1Iii == null) {
                return null;
            }
            return iL1Iii.I1I(str);
        }

        public void IL1Iii(Object obj) {
        }

        public final int ILL(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new MissingFieldException(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(null, e);
            }
        }

        public abstract Object ILil();

        /* JADX INFO: renamed from: IL丨丨l */
        public abstract void mo5266ILl(XmlPullParser xmlPullParser);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean mo5267IL(String str) {
            return false;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void mo5268IiL(XmlPullParser xmlPullParser) {
        }

        public void Lil(XmlPullParser xmlPullParser) {
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final long m5269Ll1(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new MissingFieldException(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(null, e);
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final int m5270L11I(XmlPullParser xmlPullParser, String str, int i) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(null, e);
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final boolean m5271iILLL1(XmlPullParser xmlPullParser, String str, boolean z) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final String m5272lIiI(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Object m5273lLi1LL(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f26098ILil.equals(name)) {
                        mo5266ILl(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (mo5267IL(name)) {
                            mo5266ILl(xmlPullParser);
                        } else {
                            IL1Iii iL1IiiIlil = Ilil(this, name, this.f26097IL1Iii);
                            if (iL1IiiIlil == null) {
                                i = 1;
                            } else {
                                IL1Iii(iL1IiiIlil.m5273lLi1LL(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        Lil(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo5268IiL(xmlPullParser);
                    if (!mo5267IL(name2)) {
                        return ILil();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final long m5274il(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(null, e);
            }
        }

        public final IL1Iii Ilil(IL1Iii iL1Iii, String str, String str2) {
            if (SsManifestParser.QualityLevelParser.TAG.equals(str)) {
                return new I1I(iL1Iii, str2);
            }
            if (SsManifestParser.ProtectionParser.TAG.equals(str)) {
                return new ILil(iL1Iii, str2);
            }
            if (SsManifestParser.StreamIndexParser.TAG.equals(str)) {
                return new lLi1LL(iL1Iii, str2);
            }
            return null;
        }

        public final void LlLI1(String str, Object obj) {
            this.f5837IL.add(Pair.create(str, obj));
        }

        public IL1Iii(IL1Iii iL1Iii, String str, String str2) {
            this.f26096I1I = iL1Iii;
            this.f26097IL1Iii = str;
            this.f26098ILil = str2;
        }
    }

    public static class ILil extends IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f26099Ilil;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public byte[] f5838iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public UUID f5839lLi1LL;

        public static String iIi1(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        public ILil(IL1Iii iL1Iii, String str) {
            super(iL1Iii, str, SsManifestParser.ProtectionParser.TAG);
        }

        public static void iIlLiL(byte[] bArr, int i, int i2) {
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public static byte[] m5275lIlii(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            iIlLiL(bArrDecode, 0, 3);
            iIlLiL(bArrDecode, 1, 2);
            iIlLiL(bArrDecode, 4, 5);
            iIlLiL(bArrDecode, 6, 7);
            return bArrDecode;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public static TrackEncryptionBox[] m5276llL1ii(byte[] bArr) {
            return new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m5275lIlii(bArr), 0, 0, null)};
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public Object ILil() {
            UUID uuid = this.f5839lLi1LL;
            return new SsManifest.ProtectionElement(uuid, PsshAtomUtil.buildPsshAtom(uuid, this.f5838iILLL1), m5276llL1ii(this.f5838iILLL1));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public boolean mo5267IL(String str) {
            return SsManifestParser.ProtectionParser.TAG_PROTECTION_HEADER.equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: I丨iL */
        public void mo5268IiL(XmlPullParser xmlPullParser) {
            if (SsManifestParser.ProtectionParser.TAG_PROTECTION_HEADER.equals(xmlPullParser.getName())) {
                this.f26099Ilil = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public void Lil(XmlPullParser xmlPullParser) {
            if (this.f26099Ilil) {
                this.f5838iILLL1 = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: IL丨丨l */
        public void mo5266ILl(XmlPullParser xmlPullParser) {
            if (SsManifestParser.ProtectionParser.TAG_PROTECTION_HEADER.equals(xmlPullParser.getName())) {
                this.f26099Ilil = true;
                this.f5839lLi1LL = UUID.fromString(iIi1(xmlPullParser.getAttributeValue(null, SsManifestParser.ProtectionParser.KEY_SYSTEM_ID)));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$I丨L, reason: invalid class name */
    public static class IL extends IL1Iii {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f26100ILL;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final List f26101Ilil;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public long f5840IiL;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public boolean f5841Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public long f5842L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5843iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public SsManifest.ProtectionElement f5844lIiI;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f5845lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public long f5846il;

        public IL(IL1Iii iL1Iii, String str) {
            super(iL1Iii, str, SsManifestParser.SmoothStreamingMediaParser.TAG);
            this.f26100ILL = -1;
            this.f5844lIiI = null;
            this.f26101Ilil = new LinkedList();
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public void IL1Iii(Object obj) {
            if (obj instanceof SsManifest.StreamElement) {
                this.f26101Ilil.add((SsManifest.StreamElement) obj);
            } else if (obj instanceof SsManifest.ProtectionElement) {
                Assertions.checkState(this.f5844lIiI == null);
                this.f5844lIiI = (SsManifest.ProtectionElement) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public Object ILil() {
            int size = this.f26101Ilil.size();
            SsManifest.StreamElement[] streamElementArr = new SsManifest.StreamElement[size];
            this.f26101Ilil.toArray(streamElementArr);
            if (this.f5844lIiI != null) {
                SsManifest.ProtectionElement protectionElement = this.f5844lIiI;
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(protectionElement.uuid, "video/mp4", protectionElement.data));
                for (int i = 0; i < size; i++) {
                    SsManifest.StreamElement streamElement = streamElementArr[i];
                    int i2 = streamElement.type;
                    if (i2 == 2 || i2 == 1) {
                        Format[] formatArr = streamElement.formats;
                        for (int i3 = 0; i3 < formatArr.length; i3++) {
                            formatArr[i3] = formatArr[i3].buildUpon().setDrmInitData(drmInitData).build();
                        }
                    }
                }
            }
            return new SsManifest(this.f5845lLi1LL, this.f5843iILLL1, this.f5840IiL, this.f5842L11I, this.f5846il, this.f26100ILL, this.f5841Ll1, this.f5844lIiI, streamElementArr);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: IL丨丨l */
        public void mo5266ILl(XmlPullParser xmlPullParser) {
            this.f5845lLi1LL = ILL(xmlPullParser, "MajorVersion");
            this.f5843iILLL1 = ILL(xmlPullParser, "MinorVersion");
            this.f5840IiL = m5274il(xmlPullParser, "TimeScale", 10000000L);
            this.f5842L11I = m5269Ll1(xmlPullParser, "Duration");
            this.f5846il = m5274il(xmlPullParser, "DVRWindowLength", 0L);
            this.f26100ILL = m5270L11I(xmlPullParser, "LookaheadCount", -1);
            this.f5841Ll1 = m5271iILLL1(xmlPullParser, "IsLive", false);
            LlLI1("TimeScale", Long.valueOf(this.f5840IiL));
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends IL1Iii {

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public String f26102ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f5847ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final String f26103Ilil;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f5848IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public int f26104Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public String f26105LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int f5849Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public long f5850L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5851iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int f5852lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public long f5853lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public ArrayList f5854llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final List f5855lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public String f5856il;

        public final int iIi1(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new MissingFieldException("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            StringBuilder sb = new StringBuilder(attributeValue.length() + 19);
            sb.append("Invalid key value[");
            sb.append(attributeValue);
            sb.append("]");
            throw ParserException.createForMalformedManifest(sb.toString(), null);
        }

        public lLi1LL(IL1Iii iL1Iii, String str) {
            super(iL1Iii, str, SsManifestParser.StreamIndexParser.TAG);
            this.f26103Ilil = str;
            this.f5855lLi1LL = new LinkedList();
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public void IL1Iii(Object obj) {
            if (obj instanceof Format) {
                this.f5855lLi1LL.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        public Object ILil() {
            Format[] formatArr = new Format[this.f5855lLi1LL.size()];
            this.f5855lLi1LL.toArray(formatArr);
            return new SsManifest.StreamElement(this.f26103Ilil, this.f26102ILL, this.f5851iILLL1, this.f5848IiL, this.f5850L11I, this.f5856il, this.f5849Ll1, this.f5852lIiI, this.f5847ILl, this.f26104Lil, this.f26105LlLI1, formatArr, this.f5854llL1ii, this.f5853lIlii);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: I丨L */
        public boolean mo5267IL(String str) {
            return "c".equals(str);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void m5277lIlii(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f5854llL1ii.size();
            long jM5274il = m5274il(xmlPullParser, "t", -9223372036854775807L);
            int i = 1;
            if (jM5274il == -9223372036854775807L) {
                if (size == 0) {
                    jM5274il = 0;
                } else {
                    if (this.f5853lIlii == -1) {
                        throw ParserException.createForMalformedManifest("Unable to infer start time", null);
                    }
                    jM5274il = this.f5853lIlii + ((Long) this.f5854llL1ii.get(size - 1)).longValue();
                }
            }
            this.f5854llL1ii.add(Long.valueOf(jM5274il));
            this.f5853lIlii = m5274il(xmlPullParser, "d", -9223372036854775807L);
            long jM5274il2 = m5274il(xmlPullParser, "r", 1L);
            if (jM5274il2 > 1 && this.f5853lIlii == -9223372036854775807L) {
                throw ParserException.createForMalformedManifest("Repeated chunk with unspecified duration", null);
            }
            while (true) {
                long j = i;
                if (j >= jM5274il2) {
                    return;
                }
                this.f5854llL1ii.add(Long.valueOf((this.f5853lIlii * j) + jM5274il));
                i++;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.IL1Iii
        /* JADX INFO: renamed from: IL丨丨l */
        public void mo5266ILl(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                m5277lIlii(xmlPullParser);
            } else {
                m5278llL1ii(xmlPullParser);
            }
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void m5278llL1ii(XmlPullParser xmlPullParser) throws ParserException {
            int iIIi1 = iIi1(xmlPullParser);
            this.f5851iILLL1 = iIIi1;
            LlLI1("Type", Integer.valueOf(iIIi1));
            if (this.f5851iILLL1 == 3) {
                this.f5848IiL = m5272lIiI(xmlPullParser, "Subtype");
            } else {
                this.f5848IiL = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            LlLI1("Subtype", this.f5848IiL);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.f5856il = attributeValue;
            LlLI1("Name", attributeValue);
            this.f26102ILL = m5272lIiI(xmlPullParser, "Url");
            this.f5849Ll1 = m5270L11I(xmlPullParser, "MaxWidth", -1);
            this.f5852lIiI = m5270L11I(xmlPullParser, "MaxHeight", -1);
            this.f5847ILl = m5270L11I(xmlPullParser, "DisplayWidth", -1);
            this.f26104Lil = m5270L11I(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.f26105LlLI1 = attributeValue2;
            LlLI1("Language", attributeValue2);
            long jM5270L11I = m5270L11I(xmlPullParser, "TimeScale", -1);
            this.f5850L11I = jM5270L11I;
            if (jM5270L11I == -1) {
                this.f5850L11I = ((Long) I1I("TimeScale")).longValue();
            }
            this.f5854llL1ii = new ArrayList();
        }
    }

    public static class MissingFieldException extends ParserException {
        /* JADX WARN: Illegal instructions before constructor call */
        public MissingFieldException(String str) {
            String str2;
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                str2 = "Missing required field: ".concat(strValueOf);
            } else {
                str2 = new String("Missing required field: ");
            }
            super(str2, null, true, 4);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public SsManifest parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.xmlParserFactory.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (SsManifest) new IL(null, uri.toString()).m5273lLi1LL(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    public SsManifestParser() {
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }
}
