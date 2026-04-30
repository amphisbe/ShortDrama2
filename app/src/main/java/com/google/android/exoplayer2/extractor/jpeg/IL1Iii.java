package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.jpeg.MotionPhotoDescription;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f25665IL1Iii = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f25666ILil = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f25664I1I = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static ImmutableList I1I(XmlPullParser xmlPullParser) {
        for (String str : f25664I1I) {
            String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return ImmutableList.of(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem("video/mp4", "MotionPhoto", Long.parseLong(attributeValue), 0L));
            }
        }
        return ImmutableList.of();
    }

    public static long Ilil(XmlPullParser xmlPullParser) {
        for (String str : f25666ILil) {
            String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                long j = Long.parseLong(attributeValue);
                if (j == -1) {
                    return -9223372036854775807L;
                }
                return j;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m4899IL(XmlPullParser xmlPullParser) {
        for (String str : f25665IL1Iii) {
            String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return Integer.parseInt(attributeValue) == 1;
            }
        }
        return false;
    }

    public static MotionPhotoDescription IL1Iii(String str) {
        try {
            return ILil(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    public static MotionPhotoDescription ILil(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (XmlPullParserUtil.isStartTag(xmlPullParserNewPullParser, "x:xmpmeta")) {
            ImmutableList immutableListOf = ImmutableList.of();
            long jIlil = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (XmlPullParserUtil.isStartTag(xmlPullParserNewPullParser, "rdf:Description")) {
                    if (!m4899IL(xmlPullParserNewPullParser)) {
                        return null;
                    }
                    jIlil = Ilil(xmlPullParserNewPullParser);
                    immutableListOf = I1I(xmlPullParserNewPullParser);
                } else if (XmlPullParserUtil.isStartTag(xmlPullParserNewPullParser, "Container:Directory")) {
                    immutableListOf = m4900lLi1LL(xmlPullParserNewPullParser, "Container", "Item");
                } else if (XmlPullParserUtil.isStartTag(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    immutableListOf = m4900lLi1LL(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!XmlPullParserUtil.isEndTag(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (immutableListOf.isEmpty()) {
                return null;
            }
            return new MotionPhotoDescription(jIlil, immutableListOf);
        }
        throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ImmutableList m4900lLi1LL(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        long j;
        ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
        String strConcat = String.valueOf(str).concat(":Item");
        String strConcat2 = String.valueOf(str).concat(":Directory");
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, strConcat)) {
                String strConcat3 = String.valueOf(str2).concat(":Mime");
                String strConcat4 = String.valueOf(str2).concat(":Semantic");
                String strConcat5 = String.valueOf(str2).concat(":Length");
                String strConcat6 = String.valueOf(str2).concat(":Padding");
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat3);
                String attributeValue2 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat4);
                String attributeValue3 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat5);
                String attributeValue4 = XmlPullParserUtil.getAttributeValue(xmlPullParser, strConcat6);
                if (attributeValue != null && attributeValue2 != null) {
                    long j2 = 0;
                    if (attributeValue3 != null) {
                        j = Long.parseLong(attributeValue3);
                    } else {
                        j = 0;
                    }
                    if (attributeValue4 != null) {
                        j2 = Long.parseLong(attributeValue4);
                    }
                    iL1IiiBuilder.IL1Iii(new MotionPhotoDescription.ContainerItem(attributeValue, attributeValue2, j, j2));
                } else {
                    return ImmutableList.of();
                }
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, strConcat2));
        return iL1IiiBuilder.Ilil();
    }
}
