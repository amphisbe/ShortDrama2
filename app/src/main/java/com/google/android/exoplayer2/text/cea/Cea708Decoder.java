package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;
import p101iL11ll.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Cea708Decoder extends p101iL11ll.I1I {
    private static final int CC_VALID_FLAG = 4;
    private static final int CHARACTER_BIG_CARONS = 42;
    private static final int CHARACTER_BIG_OE = 44;
    private static final int CHARACTER_BOLD_BULLET = 53;
    private static final int CHARACTER_CLOSE_DOUBLE_QUOTE = 52;
    private static final int CHARACTER_CLOSE_SINGLE_QUOTE = 50;
    private static final int CHARACTER_DIAERESIS_Y = 63;
    private static final int CHARACTER_ELLIPSIS = 37;
    private static final int CHARACTER_FIVE_EIGHTHS = 120;
    private static final int CHARACTER_HORIZONTAL_BORDER = 125;
    private static final int CHARACTER_LOWER_LEFT_BORDER = 124;
    private static final int CHARACTER_LOWER_RIGHT_BORDER = 126;
    private static final int CHARACTER_MN = 127;
    private static final int CHARACTER_NBTSP = 33;
    private static final int CHARACTER_ONE_EIGHTH = 118;
    private static final int CHARACTER_OPEN_DOUBLE_QUOTE = 51;
    private static final int CHARACTER_OPEN_SINGLE_QUOTE = 49;
    private static final int CHARACTER_SEVEN_EIGHTHS = 121;
    private static final int CHARACTER_SM = 61;
    private static final int CHARACTER_SMALL_CARONS = 58;
    private static final int CHARACTER_SMALL_OE = 60;
    private static final int CHARACTER_SOLID_BLOCK = 48;
    private static final int CHARACTER_THREE_EIGHTHS = 119;
    private static final int CHARACTER_TM = 57;
    private static final int CHARACTER_TSP = 32;
    private static final int CHARACTER_UPPER_LEFT_BORDER = 127;
    private static final int CHARACTER_UPPER_RIGHT_BORDER = 123;
    private static final int CHARACTER_VERTICAL_BORDER = 122;
    private static final int COMMAND_BS = 8;
    private static final int COMMAND_CLW = 136;
    private static final int COMMAND_CR = 13;
    private static final int COMMAND_CW0 = 128;
    private static final int COMMAND_CW1 = 129;
    private static final int COMMAND_CW2 = 130;
    private static final int COMMAND_CW3 = 131;
    private static final int COMMAND_CW4 = 132;
    private static final int COMMAND_CW5 = 133;
    private static final int COMMAND_CW6 = 134;
    private static final int COMMAND_CW7 = 135;
    private static final int COMMAND_DF0 = 152;
    private static final int COMMAND_DF1 = 153;
    private static final int COMMAND_DF2 = 154;
    private static final int COMMAND_DF3 = 155;
    private static final int COMMAND_DF4 = 156;
    private static final int COMMAND_DF5 = 157;
    private static final int COMMAND_DF6 = 158;
    private static final int COMMAND_DF7 = 159;
    private static final int COMMAND_DLC = 142;
    private static final int COMMAND_DLW = 140;
    private static final int COMMAND_DLY = 141;
    private static final int COMMAND_DSW = 137;
    private static final int COMMAND_ETX = 3;
    private static final int COMMAND_EXT1 = 16;
    private static final int COMMAND_EXT1_END = 23;
    private static final int COMMAND_EXT1_START = 17;
    private static final int COMMAND_FF = 12;
    private static final int COMMAND_HCR = 14;
    private static final int COMMAND_HDW = 138;
    private static final int COMMAND_NUL = 0;
    private static final int COMMAND_P16_END = 31;
    private static final int COMMAND_P16_START = 24;
    private static final int COMMAND_RST = 143;
    private static final int COMMAND_SPA = 144;
    private static final int COMMAND_SPC = 145;
    private static final int COMMAND_SPL = 146;
    private static final int COMMAND_SWA = 151;
    private static final int COMMAND_TGW = 139;
    private static final int DTVCC_PACKET_DATA = 2;
    private static final int DTVCC_PACKET_START = 3;
    private static final int GROUP_C0_END = 31;
    private static final int GROUP_C1_END = 159;
    private static final int GROUP_C2_END = 31;
    private static final int GROUP_C3_END = 159;
    private static final int GROUP_G0_END = 127;
    private static final int GROUP_G1_END = 255;
    private static final int GROUP_G2_END = 127;
    private static final int GROUP_G3_END = 255;
    private static final int NUM_WINDOWS = 8;
    private static final String TAG = "Cea708Decoder";
    private final ILil[] cueInfoBuilders;

    @Nullable
    private List<Cue> cues;
    private ILil currentCueInfoBuilder;

    @Nullable
    private I1I currentDtvCcPacket;
    private int currentWindow;
    private final boolean isWideAspectRatio;

    @Nullable
    private List<Cue> lastCues;
    private final int selectedServiceNumber;
    private final ParsableByteArray ccData = new ParsableByteArray();
    private final ParsableBitArray serviceBlockPacket = new ParsableBitArray();
    private int previousSequenceNumber = -1;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final Comparator f26152I1I = new Comparator() { // from class: iL1丨1ll.IL1Iii
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((Cea708Decoder.IL1Iii) obj2).f26154ILil, ((Cea708Decoder.IL1Iii) obj).f26154ILil);
            }
        };

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Cue f26153IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26154ILil;

        public IL1Iii(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            Cue.Builder size = new Cue.Builder().setText(charSequence).setTextAlignment(alignment).setLine(f, i).setLineAnchor(i2).setPosition(f2).setPositionAnchor(i3).setSize(f3);
            if (z) {
                size.setWindowColor(i4);
            }
            this.f26153IL1Iii = size.build();
            this.f26154ILil = i5;
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: I11L, reason: collision with root package name */
        public static final int f26155I11L = m5320IiL(2, 2, 2, 0);

        /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
        public static final int[] f5919L111;

        /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
        public static final boolean[] f26156LL1IL;

        /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
        public static final int[] f5920LlLLL;

        /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
        public static final int[] f5921lIII;

        /* JADX INFO: renamed from: llI, reason: collision with root package name */
        public static final int[] f26157llI;

        /* JADX INFO: renamed from: llliI, reason: collision with root package name */
        public static final int f26158llliI;

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public static final int f5922l;

        /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
        public static final int[] f5923;

        /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
        public static final int[] f5924LLlI1;

        /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
        public static final int[] f59251;

        /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
        public int f26159I11li1;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26160I1I;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public boolean f26162ILL;

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public int f5926ILl;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f26164Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f5927IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5928IiL;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public int f26165Lil;

        /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
        public int f26166LlLI1;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public int f5929Ll1;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5930L11I;

        /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
        public int f26167iIi1;

        /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
        public int f26168iIlLiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5931iILLL1;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public int f5932lIiI;

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public int f5933lIlii;

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public int f5934llL1ii;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f5935lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int f5936il;

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public int f5937lL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26161IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final SpannableStringBuilder f26163ILil = new SpannableStringBuilder();

        static {
            int iM5320IiL = m5320IiL(0, 0, 0, 0);
            f26158llliI = iM5320IiL;
            int iM5320IiL2 = m5320IiL(0, 0, 0, 3);
            f5922l = iM5320IiL2;
            f59251 = new int[]{0, 0, 0, 0, 0, 2, 0};
            f5920LlLLL = new int[]{0, 0, 0, 0, 0, 0, 2};
            f5921lIII = new int[]{3, 3, 3, 3, 3, 3, 1};
            f26156LL1IL = new boolean[]{false, false, false, true, true, true, false};
            f5919L111 = new int[]{iM5320IiL, iM5320IiL2, iM5320IiL, iM5320IiL, iM5320IiL2, iM5320IiL, iM5320IiL};
            f5924LLlI1 = new int[]{0, 1, 2, 3, 4, 3, 4};
            f5923 = new int[]{0, 0, 0, 0, 0, 3, 3};
            f26157llI = new int[]{iM5320IiL, iM5320IiL, iM5320IiL, iM5320IiL, iM5320IiL, iM5320IiL2, iM5320IiL2};
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m5320IiL(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                com.google.android.exoplayer2.util.Assertions.checkIndex(r4, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r5, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r6, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L1f
                r3 = 3
                if (r7 == r3) goto L1d
            L1b:
                r7 = r2
                goto L21
            L1d:
                r7 = r0
                goto L21
            L1f:
                r7 = 127(0x7f, float:1.78E-43)
            L21:
                if (r4 <= r1) goto L25
                r4 = r2
                goto L26
            L25:
                r4 = r0
            L26:
                if (r5 <= r1) goto L2a
                r5 = r2
                goto L2b
            L2a:
                r5 = r0
            L2b:
                if (r6 <= r1) goto L2e
                r0 = r2
            L2e:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea708Decoder.ILil.m5320IiL(int, int, int, int):int");
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static int m5321iILLL1(int i, int i2, int i3) {
            return m5320IiL(i, i2, i3, 0);
        }

        public void IL1Iii(char c) {
            if (c != '\n') {
                this.f26163ILil.append(c);
                return;
            }
            this.f26161IL1Iii.add(m5323IL());
            this.f26163ILil.clear();
            if (this.f26166LlLI1 != -1) {
                this.f26166LlLI1 = 0;
            }
            if (this.f5934llL1ii != -1) {
                this.f5934llL1ii = 0;
            }
            if (this.f5933lIlii != -1) {
                this.f5933lIlii = 0;
            }
            if (this.f26168iIlLiL != -1) {
                this.f26168iIlLiL = 0;
            }
            while (true) {
                if ((!this.f26162ILL || this.f26161IL1Iii.size() < this.f5936il) && this.f26161IL1Iii.size() < 15) {
                    return;
                } else {
                    this.f26161IL1Iii.remove(0);
                }
            }
        }

        public boolean ILL() {
            return this.f5927IL;
        }

        public void ILil() {
            int length = this.f26163ILil.length();
            if (length > 0) {
                this.f26163ILil.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public void m5322ILl(int i, int i2, int i3) {
            if (this.f5933lIlii != -1 && this.f26167iIi1 != i) {
                this.f26163ILil.setSpan(new ForegroundColorSpan(this.f26167iIi1), this.f5933lIlii, this.f26163ILil.length(), 33);
            }
            if (i != f26155I11L) {
                this.f5933lIlii = this.f26163ILil.length();
                this.f26167iIi1 = i;
            }
            if (this.f26168iIlLiL != -1 && this.f26159I11li1 != i2) {
                this.f26163ILil.setSpan(new BackgroundColorSpan(this.f26159I11li1), this.f26168iIlLiL, this.f26163ILil.length(), 33);
            }
            if (i2 != f26158llliI) {
                this.f26168iIlLiL = this.f26163ILil.length();
                this.f26159I11li1 = i2;
            }
        }

        public void Ilil() {
            this.f26161IL1Iii.clear();
            this.f26163ILil.clear();
            this.f26166LlLI1 = -1;
            this.f5934llL1ii = -1;
            this.f5933lIlii = -1;
            this.f26168iIlLiL = -1;
            this.f5937lL = 0;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public SpannableString m5323IL() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f26163ILil);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f26166LlLI1 != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f26166LlLI1, length, 33);
                }
                if (this.f5934llL1ii != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f5934llL1ii, length, 33);
                }
                if (this.f5933lIlii != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f26167iIi1), this.f5933lIlii, length, 33);
                }
                if (this.f26168iIlLiL != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f26159I11li1), this.f26168iIlLiL, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void Lil(int i, int i2) {
            if (this.f5937lL != i) {
                IL1Iii('\n');
            }
            this.f5937lL = i;
        }

        public void LlLI1(boolean z) {
            this.f5927IL = z;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public boolean m5325L11I() {
            return this.f26160I1I;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public void m5326lIiI(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f26166LlLI1 != -1) {
                if (!z) {
                    this.f26163ILil.setSpan(new StyleSpan(2), this.f26166LlLI1, this.f26163ILil.length(), 33);
                    this.f26166LlLI1 = -1;
                }
            } else if (z) {
                this.f26166LlLI1 = this.f26163ILil.length();
            }
            if (this.f5934llL1ii == -1) {
                if (z2) {
                    this.f5934llL1ii = this.f26163ILil.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.f26163ILil.setSpan(new UnderlineSpan(), this.f5934llL1ii, this.f26163ILil.length(), 33);
                this.f5934llL1ii = -1;
            }
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public void m5327llL1ii(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f26165Lil = i;
            this.f5929Ll1 = i6;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m5328lLi1LL(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f26160I1I = true;
            this.f5927IL = z;
            this.f26162ILL = z2;
            this.f26164Ilil = i;
            this.f5935lLi1LL = z4;
            this.f5931iILLL1 = i2;
            this.f5928IiL = i3;
            this.f5930L11I = i6;
            int i9 = i4 + 1;
            if (this.f5936il != i9) {
                this.f5936il = i9;
                while (true) {
                    if ((!z2 || this.f26161IL1Iii.size() < this.f5936il) && this.f26161IL1Iii.size() < 15) {
                        break;
                    } else {
                        this.f26161IL1Iii.remove(0);
                    }
                }
            }
            if (i7 != 0 && this.f5932lIiI != i7) {
                this.f5932lIiI = i7;
                int i10 = i7 - 1;
                m5327llL1ii(f5919L111[i10], f5922l, f26156LL1IL[i10], 0, f5920LlLLL[i10], f5921lIII[i10], f59251[i10]);
            }
            if (i8 == 0 || this.f5926ILl == i8) {
                return;
            }
            this.f5926ILl = i8;
            int i11 = i8 - 1;
            m5326lIiI(0, 1, 1, false, false, f5923[i11], f5924LLlI1[i11]);
            m5322ILl(f26155I11L, f26157llI[i11], f26158llliI);
        }

        public ILil() {
            m5324Ll1();
        }

        public IL1Iii I1I() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            float f3;
            int i2;
            boolean z;
            if (m5329il()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i3 = 0; i3 < this.f26161IL1Iii.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f26161IL1Iii.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m5323IL());
            int i4 = this.f5929Ll1;
            int i5 = 2;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            int i6 = this.f5929Ll1;
                            StringBuilder sb = new StringBuilder(43);
                            sb.append("Unexpected justification value: ");
                            sb.append(i6);
                            throw new IllegalArgumentException(sb.toString());
                        }
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                } else {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            if (this.f5935lLi1LL) {
                f = this.f5928IiL / 99.0f;
                f2 = this.f5931iILLL1 / 99.0f;
            } else {
                f = this.f5928IiL / 209.0f;
                f2 = this.f5931iILLL1 / 74.0f;
            }
            float f4 = (f * 0.9f) + 0.05f;
            float f5 = (f2 * 0.9f) + 0.05f;
            int i7 = this.f5930L11I;
            if (i7 / 3 == 0) {
                i = i7;
                f3 = f4;
                i2 = 0;
            } else if (i7 / 3 == 1) {
                i = i7;
                f3 = f4;
                i2 = 1;
            } else {
                i = i7;
                f3 = f4;
                i2 = 2;
            }
            if (i % 3 == 0) {
                i5 = 0;
            } else if (i % 3 == 1) {
                i5 = 1;
            }
            if (this.f26165Lil != f26158llliI) {
                z = true;
            } else {
                z = false;
            }
            return new IL1Iii(spannableStringBuilder, alignment, f5, 0, i2, f3, i5, -3.4028235E38f, z, this.f26165Lil, this.f26164Ilil);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public void m5324Ll1() {
            Ilil();
            this.f26160I1I = false;
            this.f5927IL = false;
            this.f26164Ilil = 4;
            this.f5935lLi1LL = false;
            this.f5931iILLL1 = 0;
            this.f5928IiL = 0;
            this.f5930L11I = 0;
            this.f5936il = 15;
            this.f26162ILL = true;
            this.f5929Ll1 = 0;
            this.f5932lIiI = 0;
            this.f5926ILl = 0;
            int i = f26158llliI;
            this.f26165Lil = i;
            this.f26167iIi1 = f26155I11L;
            this.f26159I11li1 = i;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean m5329il() {
            if (m5325L11I()) {
                if (!this.f26161IL1Iii.isEmpty() || this.f26163ILil.length() != 0) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    private void handleC2Command(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.serviceBlockPacket.skipBits(8);
        } else if (i <= 23) {
            this.serviceBlockPacket.skipBits(16);
        } else if (i <= 31) {
            this.serviceBlockPacket.skipBits(24);
        }
    }

    private void resetCueBuilders() {
        for (int i = 0; i < 8; i++) {
            this.cueInfoBuilders[i].m5324Ll1();
        }
    }

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f26149I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26150IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26151ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5918IL = 0;

        public I1I(int i, int i2) {
            this.f26150IL1Iii = i;
            this.f26151ILil = i2;
            this.f26149I1I = new byte[(i2 * 2) - 1];
        }
    }

    private void finalizeCurrentPacket() {
        if (this.currentDtvCcPacket == null) {
            return;
        }
        processCurrentPacket();
        this.currentDtvCcPacket = null;
    }

    private List<Cue> getDisplayCues() {
        IL1Iii iL1IiiI1I;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.cueInfoBuilders[i].m5329il() && this.cueInfoBuilders[i].ILL() && (iL1IiiI1I = this.cueInfoBuilders[i].I1I()) != null) {
                arrayList.add(iL1IiiI1I);
            }
        }
        Collections.sort(arrayList, IL1Iii.f26152I1I);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((IL1Iii) arrayList.get(i2)).f26153IL1Iii);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void handleC0Command(int i) {
        if (i != 0) {
            if (i == 3) {
                this.cues = getDisplayCues();
                return;
            }
            if (i == 8) {
                this.currentCueInfoBuilder.ILil();
                return;
            }
            switch (i) {
                case 12:
                    resetCueBuilders();
                    break;
                case 13:
                    this.currentCueInfoBuilder.IL1Iii('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i);
                        Log.w(TAG, sb.toString());
                        this.serviceBlockPacket.skipBits(8);
                    } else if (i >= 24 && i <= 31) {
                        StringBuilder sb2 = new StringBuilder(54);
                        sb2.append("Currently unsupported COMMAND_P16 Command: ");
                        sb2.append(i);
                        Log.w(TAG, sb2.toString());
                        this.serviceBlockPacket.skipBits(16);
                    } else {
                        StringBuilder sb3 = new StringBuilder(31);
                        sb3.append("Invalid C0 command: ");
                        sb3.append(i);
                        Log.w(TAG, sb3.toString());
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void handleC1Command(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.currentWindow != i3) {
                    this.currentWindow = i3;
                    this.currentCueInfoBuilder = this.cueInfoBuilders[i3];
                }
                break;
            case 136:
                while (i2 <= 8) {
                    if (this.serviceBlockPacket.readBit()) {
                        this.cueInfoBuilders[8 - i2].Ilil();
                    }
                    i2++;
                }
                break;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.serviceBlockPacket.readBit()) {
                        this.cueInfoBuilders[8 - i4].LlLI1(true);
                    }
                }
                break;
            case 138:
                while (i2 <= 8) {
                    if (this.serviceBlockPacket.readBit()) {
                        this.cueInfoBuilders[8 - i2].LlLI1(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.serviceBlockPacket.readBit()) {
                        this.cueInfoBuilders[8 - i5].LlLI1(!r0.ILL());
                    }
                }
                break;
            case COMMAND_DLW /* 140 */:
                while (i2 <= 8) {
                    if (this.serviceBlockPacket.readBit()) {
                        this.cueInfoBuilders[8 - i2].m5324Ll1();
                    }
                    i2++;
                }
                break;
            case COMMAND_DLY /* 141 */:
                this.serviceBlockPacket.skipBits(8);
                break;
            case COMMAND_DLC /* 142 */:
                break;
            case COMMAND_RST /* 143 */:
                resetCueBuilders();
                break;
            case COMMAND_SPA /* 144 */:
                if (this.currentCueInfoBuilder.m5325L11I()) {
                    handleSetPenAttributes();
                } else {
                    this.serviceBlockPacket.skipBits(16);
                }
                break;
            case COMMAND_SPC /* 145 */:
                if (this.currentCueInfoBuilder.m5325L11I()) {
                    handleSetPenColor();
                } else {
                    this.serviceBlockPacket.skipBits(24);
                }
                break;
            case COMMAND_SPL /* 146 */:
                if (this.currentCueInfoBuilder.m5325L11I()) {
                    handleSetPenLocation();
                } else {
                    this.serviceBlockPacket.skipBits(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i);
                Log.w(TAG, sb.toString());
                break;
            case COMMAND_SWA /* 151 */:
                if (this.currentCueInfoBuilder.m5325L11I()) {
                    handleSetWindowAttributes();
                } else {
                    this.serviceBlockPacket.skipBits(32);
                }
                break;
            case COMMAND_DF0 /* 152 */:
            case COMMAND_DF1 /* 153 */:
            case COMMAND_DF2 /* 154 */:
            case COMMAND_DF3 /* 155 */:
            case COMMAND_DF4 /* 156 */:
            case COMMAND_DF5 /* 157 */:
            case COMMAND_DF6 /* 158 */:
            case 159:
                int i6 = i - 152;
                handleDefineWindow(i6);
                if (this.currentWindow != i6) {
                    this.currentWindow = i6;
                    this.currentCueInfoBuilder = this.cueInfoBuilders[i6];
                }
                break;
        }
    }

    private void handleC3Command(int i) {
        if (i <= 135) {
            this.serviceBlockPacket.skipBits(32);
            return;
        }
        if (i <= COMMAND_RST) {
            this.serviceBlockPacket.skipBits(40);
        } else if (i <= 159) {
            this.serviceBlockPacket.skipBits(2);
            this.serviceBlockPacket.skipBits(this.serviceBlockPacket.readBits(6) * 8);
        }
    }

    private void handleDefineWindow(int i) {
        ILil iLil = this.cueInfoBuilders[i];
        this.serviceBlockPacket.skipBits(2);
        boolean bit = this.serviceBlockPacket.readBit();
        boolean bit2 = this.serviceBlockPacket.readBit();
        boolean bit3 = this.serviceBlockPacket.readBit();
        int bits = this.serviceBlockPacket.readBits(3);
        boolean bit4 = this.serviceBlockPacket.readBit();
        int bits2 = this.serviceBlockPacket.readBits(7);
        int bits3 = this.serviceBlockPacket.readBits(8);
        int bits4 = this.serviceBlockPacket.readBits(4);
        int bits5 = this.serviceBlockPacket.readBits(4);
        this.serviceBlockPacket.skipBits(2);
        int bits6 = this.serviceBlockPacket.readBits(6);
        this.serviceBlockPacket.skipBits(2);
        iLil.m5328lLi1LL(bit, bit2, bit3, bits, bit4, bits2, bits3, bits5, bits6, bits4, this.serviceBlockPacket.readBits(3), this.serviceBlockPacket.readBits(3));
    }

    private void handleG0Character(int i) {
        if (i == 127) {
            this.currentCueInfoBuilder.IL1Iii((char) 9835);
        } else {
            this.currentCueInfoBuilder.IL1Iii((char) (i & 255));
        }
    }

    private void handleG1Character(int i) {
        this.currentCueInfoBuilder.IL1Iii((char) (i & 255));
    }

    private void handleG2Character(int i) {
        if (i == 32) {
            this.currentCueInfoBuilder.IL1Iii(' ');
            return;
        }
        if (i == 33) {
            this.currentCueInfoBuilder.IL1Iii(Typography.nbsp);
            return;
        }
        if (i == 37) {
            this.currentCueInfoBuilder.IL1Iii(Typography.ellipsis);
            return;
        }
        if (i == 42) {
            this.currentCueInfoBuilder.IL1Iii((char) 352);
            return;
        }
        if (i == 44) {
            this.currentCueInfoBuilder.IL1Iii((char) 338);
            return;
        }
        if (i == 63) {
            this.currentCueInfoBuilder.IL1Iii((char) 376);
            return;
        }
        if (i == 57) {
            this.currentCueInfoBuilder.IL1Iii(Typography.tm);
            return;
        }
        if (i == 58) {
            this.currentCueInfoBuilder.IL1Iii((char) 353);
            return;
        }
        if (i == 60) {
            this.currentCueInfoBuilder.IL1Iii((char) 339);
            return;
        }
        if (i == 61) {
            this.currentCueInfoBuilder.IL1Iii((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.currentCueInfoBuilder.IL1Iii((char) 9608);
                break;
            case 49:
                this.currentCueInfoBuilder.IL1Iii(Typography.leftSingleQuote);
                break;
            case 50:
                this.currentCueInfoBuilder.IL1Iii(Typography.rightSingleQuote);
                break;
            case 51:
                this.currentCueInfoBuilder.IL1Iii(Typography.leftDoubleQuote);
                break;
            case 52:
                this.currentCueInfoBuilder.IL1Iii(Typography.rightDoubleQuote);
                break;
            case 53:
                this.currentCueInfoBuilder.IL1Iii(Typography.bullet);
                break;
            default:
                switch (i) {
                    case 118:
                        this.currentCueInfoBuilder.IL1Iii((char) 8539);
                        break;
                    case 119:
                        this.currentCueInfoBuilder.IL1Iii((char) 8540);
                        break;
                    case 120:
                        this.currentCueInfoBuilder.IL1Iii((char) 8541);
                        break;
                    case 121:
                        this.currentCueInfoBuilder.IL1Iii((char) 8542);
                        break;
                    case 122:
                        this.currentCueInfoBuilder.IL1Iii((char) 9474);
                        break;
                    case 123:
                        this.currentCueInfoBuilder.IL1Iii((char) 9488);
                        break;
                    case 124:
                        this.currentCueInfoBuilder.IL1Iii((char) 9492);
                        break;
                    case 125:
                        this.currentCueInfoBuilder.IL1Iii((char) 9472);
                        break;
                    case 126:
                        this.currentCueInfoBuilder.IL1Iii((char) 9496);
                        break;
                    case 127:
                        this.currentCueInfoBuilder.IL1Iii((char) 9484);
                        break;
                    default:
                        StringBuilder sb = new StringBuilder(33);
                        sb.append("Invalid G2 character: ");
                        sb.append(i);
                        Log.w(TAG, sb.toString());
                        break;
                }
                break;
        }
    }

    private void handleG3Character(int i) {
        if (i == 160) {
            this.currentCueInfoBuilder.IL1Iii((char) 13252);
            return;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid G3 character: ");
        sb.append(i);
        Log.w(TAG, sb.toString());
        this.currentCueInfoBuilder.IL1Iii('_');
    }

    private void handleSetPenAttributes() {
        this.currentCueInfoBuilder.m5326lIiI(this.serviceBlockPacket.readBits(4), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBit(), this.serviceBlockPacket.readBit(), this.serviceBlockPacket.readBits(3), this.serviceBlockPacket.readBits(3));
    }

    private void handleSetPenColor() {
        int iM5320IiL = ILil.m5320IiL(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        int iM5320IiL2 = ILil.m5320IiL(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        this.serviceBlockPacket.skipBits(2);
        this.currentCueInfoBuilder.m5322ILl(iM5320IiL, iM5320IiL2, ILil.m5321iILLL1(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2)));
    }

    private void handleSetPenLocation() {
        this.serviceBlockPacket.skipBits(4);
        int bits = this.serviceBlockPacket.readBits(4);
        this.serviceBlockPacket.skipBits(2);
        this.currentCueInfoBuilder.Lil(bits, this.serviceBlockPacket.readBits(6));
    }

    private void handleSetWindowAttributes() {
        int iM5320IiL = ILil.m5320IiL(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        int bits = this.serviceBlockPacket.readBits(2);
        int iM5321iILLL1 = ILil.m5321iILLL1(this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2));
        if (this.serviceBlockPacket.readBit()) {
            bits |= 4;
        }
        boolean bit = this.serviceBlockPacket.readBit();
        int bits2 = this.serviceBlockPacket.readBits(2);
        int bits3 = this.serviceBlockPacket.readBits(2);
        int bits4 = this.serviceBlockPacket.readBits(2);
        this.serviceBlockPacket.skipBits(8);
        this.currentCueInfoBuilder.m5327llL1ii(iM5320IiL, iM5321iILLL1, bit, bits, bits2, bits3, bits4);
    }

    private void processCurrentPacket() {
        I1I i1i = this.currentDtvCcPacket;
        int i = i1i.f5918IL;
        int i2 = i1i.f26151ILil;
        if (i != (i2 * 2) - 1) {
            int i3 = i1i.f26150IL1Iii;
            StringBuilder sb = new StringBuilder(115);
            sb.append("DtvCcPacket ended prematurely; size is ");
            sb.append((i2 * 2) - 1);
            sb.append(", but current index is ");
            sb.append(i);
            sb.append(" (sequence number ");
            sb.append(i3);
            sb.append(");");
            Log.d(TAG, sb.toString());
        }
        ParsableBitArray parsableBitArray = this.serviceBlockPacket;
        I1I i1i2 = this.currentDtvCcPacket;
        parsableBitArray.reset(i1i2.f26149I1I, i1i2.f5918IL);
        int bits = this.serviceBlockPacket.readBits(3);
        int bits2 = this.serviceBlockPacket.readBits(5);
        if (bits == 7) {
            this.serviceBlockPacket.skipBits(2);
            bits = this.serviceBlockPacket.readBits(6);
            if (bits < 7) {
                StringBuilder sb2 = new StringBuilder(44);
                sb2.append("Invalid extended service number: ");
                sb2.append(bits);
                Log.w(TAG, sb2.toString());
            }
        }
        if (bits2 == 0) {
            if (bits != 0) {
                StringBuilder sb3 = new StringBuilder(59);
                sb3.append("serviceNumber is non-zero (");
                sb3.append(bits);
                sb3.append(") when blockSize is 0");
                Log.w(TAG, sb3.toString());
                return;
            }
            return;
        }
        if (bits != this.selectedServiceNumber) {
            return;
        }
        boolean z = false;
        while (this.serviceBlockPacket.bitsLeft() > 0) {
            int bits3 = this.serviceBlockPacket.readBits(8);
            if (bits3 == 16) {
                int bits4 = this.serviceBlockPacket.readBits(8);
                if (bits4 <= 31) {
                    handleC2Command(bits4);
                } else {
                    if (bits4 <= 127) {
                        handleG2Character(bits4);
                    } else if (bits4 <= 159) {
                        handleC3Command(bits4);
                    } else if (bits4 <= 255) {
                        handleG3Character(bits4);
                    } else {
                        StringBuilder sb4 = new StringBuilder(37);
                        sb4.append("Invalid extended command: ");
                        sb4.append(bits4);
                        Log.w(TAG, sb4.toString());
                    }
                    z = true;
                }
            } else if (bits3 <= 31) {
                handleC0Command(bits3);
            } else {
                if (bits3 <= 127) {
                    handleG0Character(bits3);
                } else if (bits3 <= 159) {
                    handleC1Command(bits3);
                } else if (bits3 <= 255) {
                    handleG1Character(bits3);
                } else {
                    StringBuilder sb5 = new StringBuilder(33);
                    sb5.append("Invalid base command: ");
                    sb5.append(bits3);
                    Log.w(TAG, sb5.toString());
                }
                z = true;
            }
        }
        if (z) {
            this.cues = getDisplayCues();
        }
    }

    @Override // p101iL11ll.I1I
    public Subtitle createSubtitle() {
        List<Cue> list = this.cues;
        this.lastCues = list;
        return new IL((List) Assertions.checkNotNull(list));
    }

    @Override // p101iL11ll.I1I
    public void decode(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(subtitleInputBuffer.data);
        this.ccData.reset(byteBuffer.array(), byteBuffer.limit());
        while (this.ccData.bytesLeft() >= 3) {
            int unsignedByte = this.ccData.readUnsignedByte();
            int i = unsignedByte & 3;
            boolean z = (unsignedByte & 4) == 4;
            byte unsignedByte2 = (byte) this.ccData.readUnsignedByte();
            byte unsignedByte3 = (byte) this.ccData.readUnsignedByte();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        finalizeCurrentPacket();
                        int i2 = (unsignedByte2 & 192) >> 6;
                        int i3 = this.previousSequenceNumber;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            resetCueBuilders();
                            int i4 = this.previousSequenceNumber;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i4);
                            sb.append(" current=");
                            sb.append(i2);
                            Log.w(TAG, sb.toString());
                        }
                        this.previousSequenceNumber = i2;
                        int i5 = unsignedByte2 & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        I1I i1i = new I1I(i2, i5);
                        this.currentDtvCcPacket = i1i;
                        byte[] bArr = i1i.f26149I1I;
                        int i6 = i1i.f5918IL;
                        i1i.f5918IL = i6 + 1;
                        bArr[i6] = unsignedByte3;
                    } else {
                        Assertions.checkArgument(i == 2);
                        I1I i1i2 = this.currentDtvCcPacket;
                        if (i1i2 == null) {
                            Log.e(TAG, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = i1i2.f26149I1I;
                            int i7 = i1i2.f5918IL;
                            int i8 = i7 + 1;
                            i1i2.f5918IL = i8;
                            bArr2[i7] = unsignedByte2;
                            i1i2.f5918IL = i7 + 2;
                            bArr2[i8] = unsignedByte3;
                        }
                    }
                    I1I i1i3 = this.currentDtvCcPacket;
                    if (i1i3.f5918IL == (i1i3.f26151ILil * 2) - 1) {
                        finalizeCurrentPacket();
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return TAG;
    }

    @Override // p101iL11ll.I1I
    public boolean isNewSubtitleDataAvailable() {
        return this.cues != this.lastCues;
    }

    public Cea708Decoder(int i, @Nullable List<byte[]> list) {
        this.selectedServiceNumber = i == -1 ? 1 : i;
        this.isWideAspectRatio = list != null && CodecSpecificDataUtil.parseCea708InitializationData(list);
        this.cueInfoBuilders = new ILil[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.cueInfoBuilders[i2] = new ILil();
        }
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
    }

    @Override // p101iL11ll.I1I, com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        return super.dequeueInputBuffer();
    }

    @Override // p101iL11ll.I1I, com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        return super.dequeueOutputBuffer();
    }

    @Override // p101iL11ll.I1I, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        this.currentWindow = 0;
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
        resetCueBuilders();
        this.currentDtvCcPacket = null;
    }

    @Override // p101iL11ll.I1I
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.queueInputBuffer(subtitleInputBuffer);
    }

    @Override // p101iL11ll.I1I, com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // p101iL11ll.I1I, com.google.android.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }
}
