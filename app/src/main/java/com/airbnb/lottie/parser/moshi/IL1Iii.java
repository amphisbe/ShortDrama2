package com.airbnb.lottie.parser.moshi;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.tapjoy.TJAdUnitConstants;
import java.io.EOFException;
import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import p154lIlii.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL1Iii extends JsonReader {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final Buffer f3693I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f3694ILLIi = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f24670i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final BufferedSource f3695iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f24671iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f3696li11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final ByteString f3692ili11 = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final ByteString f3690LIl = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ByteString f24669iI = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final ByteString f3691LlLiLL = ByteString.encodeUtf8("\n\r");

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final ByteString f3689I = ByteString.encodeUtf8("*/");

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3694ILLIi = 0;
        this.f3702[0] = 8;
        this.f3700ill = 1;
        this.f3693I1L11L.clear();
        this.f3695iI1iI.close();
    }

    public final String llI(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.f3695iI1iI.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m3762LlLLL("Unterminated string");
            }
            if (this.f3693I1L11L.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.f3693I1L11L.readUtf8(jIndexOfElement);
                    this.f3693I1L11L.readByte();
                    return utf8;
                }
                sb.append(this.f3693I1L11L.readUtf8(jIndexOfElement));
                this.f3693I1L11L.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f3693I1L11L.readUtf8(jIndexOfElement));
            this.f3693I1L11L.readByte();
            sb.append(m3753ill());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f3693I1L11L.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f3695iI1iI.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m3754lIII();
        r3 = r6.f3693I1L11L.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f3693I1L11L.readByte();
        r6.f3693I1L11L.readByte();
        m3749LlIl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f3693I1L11L.readByte();
        r6.f3693I1L11L.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m3746L11() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw m3762LlLLL("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        m3754lIII();
        m3749LlIl();
     */
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m3758(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            okio.BufferedSource r2 = r6.f3695iI1iI
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            okio.Buffer r2 = r6.f3693I1L11L
            long r4 = (long) r1
            byte r2 = r2.getByte(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            okio.Buffer r3 = r6.f3693I1L11L
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            okio.BufferedSource r3 = r6.f3695iI1iI
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.m3754lIII()
            okio.Buffer r3 = r6.f3693I1L11L
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            okio.Buffer r1 = r6.f3693I1L11L
            r1.readByte()
            okio.Buffer r1 = r6.f3693I1L11L
            r1.readByte()
            r6.m3749LlIl()
            goto L1
        L5a:
            okio.Buffer r1 = r6.f3693I1L11L
            r1.readByte()
            okio.Buffer r1 = r6.f3693I1L11L
            r1.readByte()
            boolean r1 = r6.m3746L11()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            lI丨lii.ILil r7 = r6.m3762LlLLL(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.m3754lIII()
            r6.m3749LlIl()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.IL1Iii.m3758(boolean):int");
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void I11li1() throws IOException {
        if (this.f3701lliiI1) {
            throw new p154lIlii.IL1Iii("Cannot skip unexpected " + mo3755lIlii() + " at " + getPath());
        }
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 14) {
            m3741IIiI();
        } else if (iLL1IL == 13) {
            m3760(f3690LIl);
        } else if (iLL1IL == 12) {
            m3760(f3692ili11);
        } else if (iLL1IL != 15) {
            throw new p154lIlii.IL1Iii("Expected a name but was " + mo3755lIlii() + " at path " + getPath());
        }
        this.f3694ILLIi = 0;
        this.f3698L11[this.f3700ill - 1] = AbstractJsonLexerKt.NULL;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void I1I() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 3) {
            iIi1(1);
            this.f3699LlIl[this.f3700ill - 1] = 0;
            this.f3694ILLIi = 0;
        } else {
            throw new p154lIlii.IL1Iii("Expected BEGIN_ARRAY but was " + mo3755lIlii() + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m3741IIiI() throws IOException {
        long jIndexOfElement = this.f3695iI1iI.indexOfElement(f24669iI);
        Buffer buffer = this.f3693I1L11L;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double ILL() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 16) {
            this.f3694ILLIi = 0;
            int[] iArr = this.f3699LlIl;
            int i = this.f3700ill - 1;
            iArr[i] = iArr[i] + 1;
            return this.f3696li11;
        }
        if (iLL1IL == 17) {
            this.f24670i1 = this.f3693I1L11L.readUtf8(this.f24671iIilII1);
        } else if (iLL1IL == 9) {
            this.f24670i1 = llI(f3690LIl);
        } else if (iLL1IL == 8) {
            this.f24670i1 = llI(f3692ili11);
        } else if (iLL1IL == 10) {
            this.f24670i1 = m3751L1l();
        } else if (iLL1IL != 11) {
            throw new p154lIlii.IL1Iii("Expected a double but was " + mo3755lIlii() + " at path " + getPath());
        }
        this.f3694ILLIi = 11;
        try {
            double d = Double.parseDouble(this.f24670i1);
            if (this.f3697IIiI || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.f24670i1 = null;
                this.f3694ILLIi = 0;
                int[] iArr2 = this.f3699LlIl;
                int i2 = this.f3700ill - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new ILil("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new p154lIlii.IL1Iii("Expected a double but was " + this.f24670i1 + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String mo3742ILl() throws IOException {
        String strLlI;
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 14) {
            strLlI = m3751L1l();
        } else if (iLL1IL == 13) {
            strLlI = llI(f3690LIl);
        } else if (iLL1IL == 12) {
            strLlI = llI(f3692ili11);
        } else {
            if (iLL1IL != 15) {
                throw new p154lIlii.IL1Iii("Expected a name but was " + mo3755lIlii() + " at path " + getPath());
            }
            strLlI = this.f24670i1;
        }
        this.f3694ILLIi = 0;
        this.f3698L11[this.f3700ill - 1] = strLlI;
        return strLlI;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void Ilil() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL != 4) {
            throw new p154lIlii.IL1Iii("Expected END_ARRAY but was " + mo3755lIlii() + " at path " + getPath());
        }
        int i = this.f3700ill;
        this.f3700ill = i - 1;
        int[] iArr = this.f3699LlIl;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.f3694ILLIi = 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final int m3743IIi() throws EOFException {
        String str;
        String str2;
        int i;
        byte b = this.f3693I1L11L.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (b == 102 || b == 70) {
            str = TJAdUnitConstants.String.FALSE;
            str2 = "FALSE";
            i = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = AbstractJsonLexerKt.NULL;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.f3695iI1iI.request(i3)) {
                return 0;
            }
            byte b2 = this.f3693I1L11L.getByte(i2);
            if (b2 != str.charAt(i2) && b2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.f3695iI1iI.request(length + 1) && m3759LLlI1(this.f3693I1L11L.getByte(length))) {
            return 0;
        }
        this.f3693I1L11L.skip(length);
        this.f3694ILLIi = i;
        return i;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo3744IL() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 1) {
            iIi1(3);
            this.f3694ILLIi = 0;
            return;
        }
        throw new p154lIlii.IL1Iii("Expected BEGIN_OBJECT but was " + mo3755lIlii() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo3745IiL() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 5) {
            this.f3694ILLIi = 0;
            int[] iArr = this.f3699LlIl;
            int i = this.f3700ill - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iLL1IL == 6) {
            this.f3694ILLIi = 0;
            int[] iArr2 = this.f3699LlIl;
            int i2 = this.f3700ill - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new p154lIlii.IL1Iii("Expected a boolean but was " + mo3755lIlii() + " at path " + getPath());
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final boolean m3746L11() throws IOException {
        BufferedSource bufferedSource = this.f3695iI1iI;
        ByteString byteString = f3689I;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.f3693I1L11L;
        buffer.skip(z ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m3747L111(String str, JsonReader.IL1Iii iL1Iii) {
        int length = iL1Iii.f24673IL1Iii.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(iL1Iii.f24673IL1Iii[i])) {
                this.f3694ILLIi = 0;
                this.f3698L11[this.f3700ill - 1] = str;
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (m3759LLlI1(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        r19.f3696li11 = r8;
        r19.f3693I1L11L.skip(r5);
        r19.f3694ILLIi = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        r19.f24671iIilII1 = r5;
        r19.f3694ILLIi = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
    
        return 0;
     */
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m3748LIll() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.IL1Iii.m3748LIll():int");
    }

    public final int LL1IL() throws IOException {
        int[] iArr = this.f3702;
        int i = this.f3700ill;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iM3758 = m3758(true);
            this.f3693I1L11L.readByte();
            if (iM3758 != 44) {
                if (iM3758 != 59) {
                    if (iM3758 != 93) {
                        throw m3762LlLLL("Unterminated array");
                    }
                    this.f3694ILLIi = 4;
                    return 4;
                }
                m3754lIII();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iM37582 = m3758(true);
                    this.f3693I1L11L.readByte();
                    if (iM37582 != 44) {
                        if (iM37582 != 59) {
                            if (iM37582 != 125) {
                                throw m3762LlLLL("Unterminated object");
                            }
                            this.f3694ILLIi = 2;
                            return 2;
                        }
                        m3754lIII();
                    }
                }
                int iM37583 = m3758(true);
                if (iM37583 == 34) {
                    this.f3693I1L11L.readByte();
                    this.f3694ILLIi = 13;
                    return 13;
                }
                if (iM37583 == 39) {
                    this.f3693I1L11L.readByte();
                    m3754lIII();
                    this.f3694ILLIi = 12;
                    return 12;
                }
                if (iM37583 != 125) {
                    m3754lIII();
                    if (!m3759LLlI1((char) iM37583)) {
                        throw m3762LlLLL("Expected name");
                    }
                    this.f3694ILLIi = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw m3762LlLLL("Expected name");
                }
                this.f3693I1L11L.readByte();
                this.f3694ILLIi = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iM37584 = m3758(true);
                this.f3693I1L11L.readByte();
                if (iM37584 != 58) {
                    if (iM37584 != 61) {
                        throw m3762LlLLL("Expected ':'");
                    }
                    m3754lIII();
                    if (this.f3695iI1iI.request(1L) && this.f3693I1L11L.getByte(0L) == 62) {
                        this.f3693I1L11L.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (m3758(false) == -1) {
                    this.f3694ILLIi = 18;
                    return 18;
                }
                m3754lIII();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM37585 = m3758(true);
        if (iM37585 == 34) {
            this.f3693I1L11L.readByte();
            this.f3694ILLIi = 9;
            return 9;
        }
        if (iM37585 == 39) {
            m3754lIII();
            this.f3693I1L11L.readByte();
            this.f3694ILLIi = 8;
            return 8;
        }
        if (iM37585 != 44 && iM37585 != 59) {
            if (iM37585 == 91) {
                this.f3693I1L11L.readByte();
                this.f3694ILLIi = 3;
                return 3;
            }
            if (iM37585 != 93) {
                if (iM37585 == 123) {
                    this.f3693I1L11L.readByte();
                    this.f3694ILLIi = 1;
                    return 1;
                }
                int iM3743IIi = m3743IIi();
                if (iM3743IIi != 0) {
                    return iM3743IIi;
                }
                int iM3748LIll = m3748LIll();
                if (iM3748LIll != 0) {
                    return iM3748LIll;
                }
                if (!m3759LLlI1(this.f3693I1L11L.getByte(0L))) {
                    throw m3762LlLLL("Expected value");
                }
                m3754lIII();
                this.f3694ILLIi = 10;
                return 10;
            }
            if (i2 == 1) {
                this.f3693I1L11L.readByte();
                this.f3694ILLIi = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw m3762LlLLL("Unexpected value");
        }
        m3754lIII();
        this.f3694ILLIi = 7;
        return 7;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String Lil() throws IOException {
        String utf8;
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 10) {
            utf8 = m3751L1l();
        } else if (iLL1IL == 9) {
            utf8 = llI(f3690LIl);
        } else if (iLL1IL == 8) {
            utf8 = llI(f3692ili11);
        } else if (iLL1IL == 11) {
            utf8 = this.f24670i1;
            this.f24670i1 = null;
        } else if (iLL1IL == 16) {
            utf8 = Long.toString(this.f3696li11);
        } else {
            if (iLL1IL != 17) {
                throw new p154lIlii.IL1Iii("Expected a string but was " + mo3755lIlii() + " at path " + getPath());
            }
            utf8 = this.f3693I1L11L.readUtf8(this.f24671iIilII1);
        }
        this.f3694ILLIi = 0;
        int[] iArr = this.f3699LlIl;
        int i = this.f3700ill - 1;
        iArr[i] = iArr[i] + 1;
        return utf8;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m3749LlIl() throws IOException {
        long jIndexOfElement = this.f3695iI1iI.indexOfElement(f3691LlLiLL);
        Buffer buffer = this.f3693I1L11L;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int mo3750Ll1() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL == 16) {
            long j = this.f3696li11;
            int i = (int) j;
            if (j == i) {
                this.f3694ILLIi = 0;
                int[] iArr = this.f3699LlIl;
                int i2 = this.f3700ill - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new p154lIlii.IL1Iii("Expected an int but was " + this.f3696li11 + " at path " + getPath());
        }
        if (iLL1IL == 17) {
            this.f24670i1 = this.f3693I1L11L.readUtf8(this.f24671iIilII1);
        } else if (iLL1IL == 9 || iLL1IL == 8) {
            String strLlI = iLL1IL == 9 ? llI(f3690LIl) : llI(f3692ili11);
            this.f24670i1 = strLlI;
            try {
                int i3 = Integer.parseInt(strLlI);
                this.f3694ILLIi = 0;
                int[] iArr2 = this.f3699LlIl;
                int i4 = this.f3700ill - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iLL1IL != 11) {
            throw new p154lIlii.IL1Iii("Expected an int but was " + mo3755lIlii() + " at path " + getPath());
        }
        this.f3694ILLIi = 11;
        try {
            double d = Double.parseDouble(this.f24670i1);
            int i5 = (int) d;
            if (i5 == d) {
                this.f24670i1 = null;
                this.f3694ILLIi = 0;
                int[] iArr3 = this.f3699LlIl;
                int i6 = this.f3700ill - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new p154lIlii.IL1Iii("Expected an int but was " + this.f24670i1 + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new p154lIlii.IL1Iii("Expected an int but was " + this.f24670i1 + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final String m3751L1l() throws IOException {
        long jIndexOfElement = this.f3695iI1iI.indexOfElement(f24669iI);
        return jIndexOfElement != -1 ? this.f3693I1L11L.readUtf8(jIndexOfElement) : this.f3693I1L11L.readUtf8();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int iIlLiL(JsonReader.IL1Iii iL1Iii) throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL < 12 || iLL1IL > 15) {
            return -1;
        }
        if (iLL1IL == 15) {
            return m3747L111(this.f24670i1, iL1Iii);
        }
        int iSelect = this.f3695iI1iI.select(iL1Iii.f24674ILil);
        if (iSelect != -1) {
            this.f3694ILLIi = 0;
            this.f3698L11[this.f3700ill - 1] = iL1Iii.f24673IL1Iii[iSelect];
            return iSelect;
        }
        String str = this.f3698L11[this.f3700ill - 1];
        String strMo3742ILl = mo3742ILl();
        int iM3747L111 = m3747L111(strMo3742ILl, iL1Iii);
        if (iM3747L111 == -1) {
            this.f3694ILLIi = 15;
            this.f24670i1 = strMo3742ILl;
            this.f3698L11[this.f3700ill - 1] = str;
        }
        return iM3747L111;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo3752iILLL1() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        return (iLL1IL == 2 || iLL1IL == 4 || iLL1IL == 18) ? false : true;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final char m3753ill() throws ILil, EOFException {
        int i;
        if (!this.f3695iI1iI.request(1L)) {
            throw m3762LlLLL("Unterminated escape sequence");
        }
        byte b = this.f3693I1L11L.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.f3697IIiI) {
                return (char) b;
            }
            throw m3762LlLLL("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.f3695iI1iI.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b2 = this.f3693I1L11L.getByte(i2);
            char c2 = (char) (c << 4);
            if (b2 >= 48 && b2 <= 57) {
                i = b2 - 48;
            } else if (b2 >= 97 && b2 <= 102) {
                i = b2 - 87;
            } else {
                if (b2 < 65 || b2 > 70) {
                    throw m3762LlLLL("\\u" + this.f3693I1L11L.readUtf8(4L));
                }
                i = b2 - 55;
            }
            c = (char) (c2 + i);
        }
        this.f3693I1L11L.skip(4L);
        return c;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m3754lIII() throws ILil {
        if (!this.f3697IIiI) {
            throw m3762LlLLL("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public JsonReader.Token mo3755lIlii() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        switch (iLL1IL) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo3756lLi1LL() throws IOException {
        int iLL1IL = this.f3694ILLIi;
        if (iLL1IL == 0) {
            iLL1IL = LL1IL();
        }
        if (iLL1IL != 2) {
            throw new p154lIlii.IL1Iii("Expected END_OBJECT but was " + mo3755lIlii() + " at path " + getPath());
        }
        int i = this.f3700ill;
        int i2 = i - 1;
        this.f3700ill = i2;
        this.f3698L11[i2] = null;
        int[] iArr = this.f3699LlIl;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f3694ILLIi = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f3695iI1iI + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void mo3757l() throws IOException {
        if (this.f3701lliiI1) {
            throw new p154lIlii.IL1Iii("Cannot skip unexpected " + mo3755lIlii() + " at " + getPath());
        }
        int i = 0;
        do {
            int iLL1IL = this.f3694ILLIi;
            if (iLL1IL == 0) {
                iLL1IL = LL1IL();
            }
            if (iLL1IL == 3) {
                iIi1(1);
            } else if (iLL1IL == 1) {
                iIi1(3);
            } else {
                if (iLL1IL == 4) {
                    i--;
                    if (i < 0) {
                        throw new p154lIlii.IL1Iii("Expected a value but was " + mo3755lIlii() + " at path " + getPath());
                    }
                    this.f3700ill--;
                } else if (iLL1IL == 2) {
                    i--;
                    if (i < 0) {
                        throw new p154lIlii.IL1Iii("Expected a value but was " + mo3755lIlii() + " at path " + getPath());
                    }
                    this.f3700ill--;
                } else if (iLL1IL == 14 || iLL1IL == 10) {
                    m3741IIiI();
                } else if (iLL1IL == 9 || iLL1IL == 13) {
                    m3760(f3690LIl);
                } else if (iLL1IL == 8 || iLL1IL == 12) {
                    m3760(f3692ili11);
                } else if (iLL1IL == 17) {
                    this.f3693I1L11L.skip(this.f24671iIilII1);
                } else if (iLL1IL == 18) {
                    throw new p154lIlii.IL1Iii("Expected a value but was " + mo3755lIlii() + " at path " + getPath());
                }
                this.f3694ILLIi = 0;
            }
            i++;
            this.f3694ILLIi = 0;
        } while (i != 0);
        int[] iArr = this.f3699LlIl;
        int i2 = this.f3700ill;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f3698L11[i2 - 1] = AbstractJsonLexerKt.NULL;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m3759LLlI1(int i) throws ILil {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m3754lIII();
        return false;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m3760(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f3695iI1iI.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m3762LlLLL("Unterminated string");
            }
            if (this.f3693I1L11L.getByte(jIndexOfElement) != 92) {
                this.f3693I1L11L.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f3693I1L11L.skip(jIndexOfElement + 1);
                m3753ill();
            }
        }
    }

    public IL1Iii(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            this.f3695iI1iI = bufferedSource;
            this.f3693I1L11L = bufferedSource.getBufferField();
            iIi1(6);
            return;
        }
        throw new NullPointerException("source == null");
    }
}
