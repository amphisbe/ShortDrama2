package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.丨IlL1ll1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IlL1ll1 {

    /* JADX INFO: renamed from: com.google.protobuf.丨IlL1ll1$I1I */
    public interface I1I {
        byte byteAt(int i);

        int size();
    }

    /* JADX INFO: renamed from: com.google.protobuf.丨IlL1ll1$IL1Iii */
    public class IL1Iii implements I1I {
        final /* synthetic */ ByteString val$input;

        public IL1Iii(ByteString byteString) {
            this.val$input = byteString;
        }

        @Override // com.google.protobuf.IlL1ll1.I1I
        public byte byteAt(int i) {
            return this.val$input.byteAt(i);
        }

        @Override // com.google.protobuf.IlL1ll1.I1I
        public int size() {
            return this.val$input.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.丨IlL1ll1$ILil */
    public class ILil implements I1I {
        final /* synthetic */ byte[] val$input;

        public ILil(byte[] bArr) {
            this.val$input = bArr;
        }

        @Override // com.google.protobuf.IlL1ll1.I1I
        public byte byteAt(int i) {
            return this.val$input[i];
        }

        @Override // com.google.protobuf.IlL1ll1.I1I
        public int size() {
            return this.val$input.length;
        }
    }

    public static String escapeBytes(I1I i1i) {
        StringBuilder sb = new StringBuilder(i1i.size());
        for (int i = 0; i < i1i.size(); i++) {
            byte bByteAt = i1i.byteAt(i);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String escapeDoubleQuotesAndBackslashes(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private IlL1ll1() {
    }

    public static String escapeText(String str) {
        return escapeBytes(ByteString.copyFromUtf8(str));
    }

    public static String escapeBytes(ByteString byteString) {
        return escapeBytes(new IL1Iii(byteString));
    }

    public static String escapeBytes(byte[] bArr) {
        return escapeBytes(new ILil(bArr));
    }
}
