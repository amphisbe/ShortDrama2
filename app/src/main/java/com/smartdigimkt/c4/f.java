package com.smartdigimkt.c4;

import androidx.media3.common.MimeTypes;
import com.smartdigimkt.e4.a;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.s;
import com.thinkup.core.common.oo.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class f {
    private static final String F = "und";
    private static final String a = "MetadataUtil";
    private static final int b = f0.d("nam");
    private static final int c = f0.d("trk");
    private static final int d = f0.d("cmt");
    private static final int e = f0.d(o.C0953o.mn);
    private static final int f = f0.d("ART");
    private static final int g = f0.d("too");
    private static final int h = f0.d("alb");
    private static final int i = f0.d("com");
    private static final int j = f0.d("wrt");
    private static final int k = f0.d("lyr");
    private static final int l = f0.d("gen");
    private static final int m = f0.d("covr");
    private static final int n = f0.d("gnre");
    private static final int o = f0.d("grp");
    private static final int p = f0.d("disk");
    private static final int q = f0.d("trkn");
    private static final int r = f0.d("tmpo");
    private static final int s = f0.d("cpil");
    private static final int t = f0.d("aART");
    private static final int u = f0.d("sonm");
    private static final int v = f0.d("soal");
    private static final int w = f0.d("soar");
    private static final int x = f0.d("soaa");
    private static final int y = f0.d("soco");
    private static final int z = f0.d("rtng");
    private static final int A = f0.d("pgap");
    private static final int B = f0.d("sosn");
    private static final int C = f0.d("tvsh");
    private static final int D = f0.d("----");
    private static final String[] E = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private static com.smartdigimkt.g4.e a(int i2, s sVar) {
        int i3 = sVar.i();
        if (sVar.i() != a.L0) {
            a.a(i2);
            return null;
        }
        sVar.f(8);
        String strA = sVar.a(i3 - 16);
        return new com.smartdigimkt.g4.e("und", strA, strA);
    }

    public static a.b b(s sVar) {
        int iC = sVar.c() + sVar.i();
        int i2 = sVar.i();
        int i3 = (i2 >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 65533) {
                int i4 = 16777215 & i2;
                if (i4 == d) {
                    return a(i2, sVar);
                }
                if (i4 != b && i4 != c) {
                    if (i4 != i && i4 != j) {
                        if (i4 == e) {
                            return b(i2, "TDRC", sVar);
                        }
                        if (i4 == f) {
                            return b(i2, "TPE1", sVar);
                        }
                        if (i4 == g) {
                            return b(i2, "TSSE", sVar);
                        }
                        if (i4 == h) {
                            return b(i2, "TALB", sVar);
                        }
                        if (i4 == k) {
                            return b(i2, "USLT", sVar);
                        }
                        if (i4 == l) {
                            return b(i2, "TCON", sVar);
                        }
                        if (i4 == o) {
                            return b(i2, "TIT1", sVar);
                        }
                    }
                    return b(i2, "TCOM", sVar);
                }
                return b(i2, "TIT2", sVar);
            }
            if (i2 == n) {
                return c(sVar);
            }
            if (i2 == p) {
                return a(i2, "TPOS", sVar);
            }
            if (i2 == q) {
                return a(i2, "TRCK", sVar);
            }
            if (i2 == r) {
                return a(i2, "TBPM", sVar, true, false);
            }
            if (i2 == s) {
                return a(i2, "TCMP", sVar, true, true);
            }
            if (i2 == m) {
                return a(sVar);
            }
            if (i2 == t) {
                return b(i2, "TPE2", sVar);
            }
            if (i2 == u) {
                return b(i2, "TSOT", sVar);
            }
            if (i2 == v) {
                return b(i2, "TSO2", sVar);
            }
            if (i2 == w) {
                return b(i2, "TSOA", sVar);
            }
            if (i2 == x) {
                return b(i2, "TSOP", sVar);
            }
            if (i2 == y) {
                return b(i2, "TSOC", sVar);
            }
            if (i2 == z) {
                return a(i2, "ITUNESADVISORY", sVar, false, false);
            }
            if (i2 == A) {
                return a(i2, "ITUNESGAPLESS", sVar, false, true);
            }
            if (i2 == B) {
                return b(i2, "TVSHOWSORT", sVar);
            }
            if (i2 == C) {
                return b(i2, "TVSHOW", sVar);
            }
            if (i2 == D) {
                return a(sVar, iC);
            }
            a.a(i2);
            sVar.e(iC);
            return null;
        } finally {
            sVar.e(iC);
        }
    }

    private static int d(s sVar) {
        sVar.f(4);
        if (sVar.i() != a.L0) {
            return -1;
        }
        sVar.f(8);
        return sVar.x();
    }

    private f() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.smartdigimkt.g4.k c(com.smartdigimkt.p4.s r3) {
        /*
            int r3 = d(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.smartdigimkt.c4.f.E
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.smartdigimkt.g4.k r1 = new com.smartdigimkt.g4.k
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c4.f.c(com.smartdigimkt.p4.s):com.smartdigimkt.g4.k");
    }

    private static com.smartdigimkt.g4.h a(int i2, String str, s sVar, boolean z2, boolean z3) {
        int iD = d(sVar);
        if (z3) {
            iD = Math.min(1, iD);
        }
        if (iD < 0) {
            a.a(i2);
            return null;
        }
        if (z2) {
            return new com.smartdigimkt.g4.k(str, null, Integer.toString(iD));
        }
        return new com.smartdigimkt.g4.e("und", str, Integer.toString(iD));
    }

    private static com.smartdigimkt.g4.k a(int i2, String str, s sVar) {
        int i3 = sVar.i();
        if (sVar.i() == a.L0 && i3 >= 22) {
            sVar.f(10);
            int iD = sVar.D();
            if (iD > 0) {
                String str2 = "" + iD;
                int iD2 = sVar.D();
                if (iD2 > 0) {
                    str2 = str2 + "/" + iD2;
                }
                return new com.smartdigimkt.g4.k(str, null, str2);
            }
        }
        a.a(i2);
        return null;
    }

    private static com.smartdigimkt.g4.a a(s sVar) {
        String str;
        int i2 = sVar.i();
        if (sVar.i() != a.L0) {
            return null;
        }
        int iB = a.b(sVar.i());
        if (iB == 13) {
            str = "image/jpeg";
        } else {
            str = iB == 14 ? MimeTypes.IMAGE_PNG : null;
        }
        if (str == null) {
            return null;
        }
        sVar.f(4);
        int i3 = i2 - 16;
        byte[] bArr = new byte[i3];
        sVar.a(bArr, 0, i3);
        return new com.smartdigimkt.g4.a(str, null, 3, bArr);
    }

    private static com.smartdigimkt.g4.h a(s sVar, int i2) {
        String strA = null;
        String strA2 = null;
        int i3 = -1;
        int i4 = -1;
        while (sVar.c() < i2) {
            int iC = sVar.c();
            int i5 = sVar.i();
            int i6 = sVar.i();
            sVar.f(4);
            if (i6 == a.J0) {
                strA = sVar.a(i5 - 12);
            } else if (i6 == a.K0) {
                strA2 = sVar.a(i5 - 12);
            } else {
                if (i6 == a.L0) {
                    i3 = iC;
                    i4 = i5;
                }
                sVar.f(i5 - 12);
            }
        }
        if (strA == null || strA2 == null || i3 == -1) {
            return null;
        }
        sVar.e(i3);
        sVar.f(16);
        return new com.smartdigimkt.g4.i(strA, strA2, sVar.a(i4 - 16));
    }

    private static com.smartdigimkt.g4.k b(int i2, String str, s sVar) {
        int i3 = sVar.i();
        if (sVar.i() == a.L0) {
            sVar.f(8);
            return new com.smartdigimkt.g4.k(str, null, sVar.a(i3 - 16));
        }
        a.a(i2);
        return null;
    }
}
