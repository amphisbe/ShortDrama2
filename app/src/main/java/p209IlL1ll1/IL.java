package p209IlL1ll1;

import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.IL1Iii;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: renamed from: 丨IlL1ll1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f33148IL1Iii = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    public static void ILL(int i, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i == 1 && gaplessInfoHolder.hasGaplessInfo()) {
            builder.setEncoderDelay(gaplessInfoHolder.encoderDelay).setEncoderPadding(gaplessInfoHolder.encoderPadding);
        }
    }

    public static Id3Frame Ilil(ParsableByteArray parsableByteArray, int i) {
        String nullTerminatedString = null;
        String nullTerminatedString2 = null;
        int i2 = -1;
        int i3 = -1;
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i4 = parsableByteArray.readInt();
            int i5 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            if (i5 == 1835360622) {
                nullTerminatedString = parsableByteArray.readNullTerminatedString(i4 - 12);
            } else if (i5 == 1851878757) {
                nullTerminatedString2 = parsableByteArray.readNullTerminatedString(i4 - 12);
            } else {
                if (i5 == 1684108385) {
                    i2 = position;
                    i3 = i4;
                }
                parsableByteArray.skipBytes(i4 - 12);
            }
        }
        if (nullTerminatedString == null || nullTerminatedString2 == null || i2 == -1) {
            return null;
        }
        parsableByteArray.setPosition(i2);
        parsableByteArray.skipBytes(16);
        return new InternalFrame(nullTerminatedString, nullTerminatedString2, parsableByteArray.readNullTerminatedString(i3 - 16));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m15657il(ParsableByteArray parsableByteArray) {
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            return parsableByteArray.readUnsignedByte();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m15653Ll1(int r5, com.google.android.exoplayer2.metadata.Metadata r6, com.google.android.exoplayer2.metadata.Metadata r7, com.google.android.exoplayer2.Format.Builder r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3b
            goto L3c
        Le:
            r6 = 2
            if (r5 != r6) goto L3b
            if (r7 == 0) goto L3b
            r5 = r1
        L14:
            int r6 = r7.length()
            if (r5 >= r6) goto L3b
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.get(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = r6.key
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3c
        L39:
            int r5 = r5 + r2
            goto L14
        L3b:
            r6 = r0
        L3c:
            int r5 = r9.length
        L3d:
            if (r1 >= r5) goto L47
            r7 = r9[r1]
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.copyWithAppendedEntriesFrom(r7)
            int r1 = r1 + r2
            goto L3d
        L47:
            int r5 = r6.length()
            if (r5 <= 0) goto L50
            r8.setMetadata(r6)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p209IlL1ll1.IL.m15653Ll1(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.Format$Builder, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }

    public static Metadata.Entry I1I(ParsableByteArray parsableByteArray) {
        String str;
        int position = parsableByteArray.getPosition() + parsableByteArray.readInt();
        int i = parsableByteArray.readInt();
        int i2 = (i >> 24) & 255;
        try {
            if (i2 != 169 && i2 != 253) {
                if (i == 1735291493) {
                    return m15655iILLL1(parsableByteArray);
                }
                if (i == 1684632427) {
                    return m15651IL(i, "TPOS", parsableByteArray);
                }
                if (i == 1953655662) {
                    return m15651IL(i, "TRCK", parsableByteArray);
                }
                if (i == 1953329263) {
                    return m15654L11I(i, "TBPM", parsableByteArray, true, false);
                }
                if (i == 1668311404) {
                    return m15654L11I(i, "TCMP", parsableByteArray, true, true);
                }
                if (i == 1668249202) {
                    return ILil(parsableByteArray);
                }
                if (i == 1631670868) {
                    return m15652IiL(i, "TPE2", parsableByteArray);
                }
                if (i == 1936682605) {
                    return m15652IiL(i, "TSOT", parsableByteArray);
                }
                if (i == 1936679276) {
                    return m15652IiL(i, "TSO2", parsableByteArray);
                }
                if (i == 1936679282) {
                    return m15652IiL(i, "TSOA", parsableByteArray);
                }
                if (i == 1936679265) {
                    return m15652IiL(i, "TSOP", parsableByteArray);
                }
                if (i == 1936679791) {
                    return m15652IiL(i, "TSOC", parsableByteArray);
                }
                if (i == 1920233063) {
                    return m15654L11I(i, "ITUNESADVISORY", parsableByteArray, false, false);
                }
                if (i == 1885823344) {
                    return m15654L11I(i, "ITUNESGAPLESS", parsableByteArray, false, true);
                }
                if (i == 1936683886) {
                    return m15652IiL(i, "TVSHOWSORT", parsableByteArray);
                }
                if (i == 1953919848) {
                    return m15652IiL(i, "TVSHOW", parsableByteArray);
                }
                if (i == 757935405) {
                    return Ilil(parsableByteArray, position);
                }
            } else {
                int i3 = 16777215 & i;
                if (i3 == 6516084) {
                    return IL1Iii(i, parsableByteArray);
                }
                if (i3 != 7233901 && i3 != 7631467) {
                    if (i3 != 6516589 && i3 != 7828084) {
                        if (i3 == 6578553) {
                            return m15652IiL(i, "TDRC", parsableByteArray);
                        }
                        if (i3 == 4280916) {
                            return m15652IiL(i, "TPE1", parsableByteArray);
                        }
                        if (i3 == 7630703) {
                            return m15652IiL(i, "TSSE", parsableByteArray);
                        }
                        if (i3 == 6384738) {
                            return m15652IiL(i, "TALB", parsableByteArray);
                        }
                        if (i3 == 7108978) {
                            return m15652IiL(i, "USLT", parsableByteArray);
                        }
                        if (i3 == 6776174) {
                            return m15652IiL(i, "TCON", parsableByteArray);
                        }
                        if (i3 == 6779504) {
                            return m15652IiL(i, "TIT1", parsableByteArray);
                        }
                    } else {
                        return m15652IiL(i, "TCOM", parsableByteArray);
                    }
                } else {
                    return m15652IiL(i, "TIT2", parsableByteArray);
                }
            }
            String strValueOf = String.valueOf(IL1Iii.IL1Iii(i));
            if (strValueOf.length() != 0) {
                str = "Skipped unknown metadata entry: ".concat(strValueOf);
            } else {
                str = new String("Skipped unknown metadata entry: ");
            }
            Log.d("MetadataUtil", str);
            parsableByteArray.setPosition(position);
            return null;
        } finally {
            parsableByteArray.setPosition(position);
        }
    }

    public static CommentFrame IL1Iii(int i, ParsableByteArray parsableByteArray) {
        String str;
        int i2 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            String nullTerminatedString = parsableByteArray.readNullTerminatedString(i2 - 16);
            return new CommentFrame("und", nullTerminatedString, nullTerminatedString);
        }
        String strValueOf = String.valueOf(IL1Iii.IL1Iii(i));
        if (strValueOf.length() != 0) {
            str = "Failed to parse comment attribute: ".concat(strValueOf);
        } else {
            str = new String("Failed to parse comment attribute: ");
        }
        Log.w("MetadataUtil", str);
        return null;
    }

    public static ApicFrame ILil(ParsableByteArray parsableByteArray) {
        String str;
        int i = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            int iILil = IL1Iii.ILil(parsableByteArray.readInt());
            if (iILil == 13) {
                str = "image/jpeg";
            } else if (iILil == 14) {
                str = MimeTypes.IMAGE_PNG;
            } else {
                str = null;
            }
            if (str == null) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Unrecognized cover art flags: ");
                sb.append(iILil);
                Log.w("MetadataUtil", sb.toString());
                return null;
            }
            parsableByteArray.skipBytes(4);
            int i2 = i - 16;
            byte[] bArr = new byte[i2];
            parsableByteArray.readBytes(bArr, 0, i2);
            return new ApicFrame(str, null, 3, bArr);
        }
        Log.w("MetadataUtil", "Failed to parse cover art attribute");
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static TextInformationFrame m15651IL(int i, String str, ParsableByteArray parsableByteArray) {
        String str2;
        int i2 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385 && i2 >= 22) {
            parsableByteArray.skipBytes(10);
            int unsignedShort = parsableByteArray.readUnsignedShort();
            if (unsignedShort > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(unsignedShort);
                String string = sb.toString();
                int unsignedShort2 = parsableByteArray.readUnsignedShort();
                if (unsignedShort2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(unsignedShort2);
                    string = sb2.toString();
                }
                return new TextInformationFrame(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(IL1Iii.IL1Iii(i));
        if (strValueOf2.length() != 0) {
            str2 = "Failed to parse index/count attribute: ".concat(strValueOf2);
        } else {
            str2 = new String("Failed to parse index/count attribute: ");
        }
        Log.w("MetadataUtil", str2);
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static TextInformationFrame m15652IiL(int i, String str, ParsableByteArray parsableByteArray) {
        String str2;
        int i2 = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            return new TextInformationFrame(str, null, parsableByteArray.readNullTerminatedString(i2 - 16));
        }
        String strValueOf = String.valueOf(IL1Iii.IL1Iii(i));
        if (strValueOf.length() != 0) {
            str2 = "Failed to parse text attribute: ".concat(strValueOf);
        } else {
            str2 = new String("Failed to parse text attribute: ");
        }
        Log.w("MetadataUtil", str2);
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Id3Frame m15654L11I(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        String str2;
        int iM15657il = m15657il(parsableByteArray);
        if (z2) {
            iM15657il = Math.min(1, iM15657il);
        }
        if (iM15657il >= 0) {
            if (z) {
                return new TextInformationFrame(str, null, Integer.toString(iM15657il));
            }
            return new CommentFrame("und", str, Integer.toString(iM15657il));
        }
        String strValueOf = String.valueOf(IL1Iii.IL1Iii(i));
        if (strValueOf.length() != 0) {
            str2 = "Failed to parse uint8 attribute: ".concat(strValueOf);
        } else {
            str2 = new String("Failed to parse uint8 attribute: ");
        }
        Log.w("MetadataUtil", str2);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m15655iILLL1(com.google.android.exoplayer2.util.ParsableByteArray r3) {
        /*
            int r3 = m15657il(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = p209IlL1ll1.IL.f33148IL1Iii
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.google.android.exoplayer2.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p209IlL1ll1.IL.m15655iILLL1(com.google.android.exoplayer2.util.ParsableByteArray):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static MdtaMetadataEntry m15656lLi1LL(ParsableByteArray parsableByteArray, int i, String str) {
        while (true) {
            int position = parsableByteArray.getPosition();
            if (position < i) {
                int i2 = parsableByteArray.readInt();
                if (parsableByteArray.readInt() == 1684108385) {
                    int i3 = parsableByteArray.readInt();
                    int i4 = parsableByteArray.readInt();
                    int i5 = i2 - 16;
                    byte[] bArr = new byte[i5];
                    parsableByteArray.readBytes(bArr, 0, i5);
                    return new MdtaMetadataEntry(str, bArr, i4, i3);
                }
                parsableByteArray.setPosition(position + i2);
            } else {
                return null;
            }
        }
    }
}
