package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Liil1L1l {
    private static final I1L11L EMPTY_REGISTRY = I1L11L.getEmptyRegistry();
    private ByteString delayedBytes;
    private I1L11L extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile iil1 value;

    public Liil1L1l(I1L11L i1l11l, ByteString byteString) {
        checkArguments(i1l11l, byteString);
        this.extensionRegistry = i1l11l;
        this.delayedBytes = byteString;
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    public int hashCode() {
        return 1;
    }

    private static void checkArguments(I1L11L i1l11l, ByteString byteString) {
        if (i1l11l == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if (byteString == null) {
            throw new NullPointerException("found null ByteString");
        }
    }

    public static Liil1L1l fromValue(iil1 iil1Var) {
        Liil1L1l liil1L1l = new Liil1L1l();
        liil1L1l.setValue(iil1Var);
        return liil1L1l;
    }

    public boolean containsDefaultInstance() {
        ByteString byteString = this.memoizedBytes;
        ByteString byteString2 = ByteString.EMPTY;
        if (byteString == byteString2) {
            return true;
        }
        if (this.value != null) {
            return false;
        }
        ByteString byteString3 = this.delayedBytes;
        return byteString3 == null || byteString3 == byteString2;
    }

    public void ensureInitialized(iil1 iil1Var) {
        if (this.value != null) {
            return;
        }
        synchronized (this) {
            if (this.value != null) {
                return;
            }
            try {
                if (this.delayedBytes != null) {
                    this.value = (iil1) iil1Var.getParserForType().parseFrom(this.delayedBytes, this.extensionRegistry);
                    this.memoizedBytes = this.delayedBytes;
                } else {
                    this.value = iil1Var;
                    this.memoizedBytes = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.value = iil1Var;
                this.memoizedBytes = ByteString.EMPTY;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Liil1L1l)) {
            return false;
        }
        Liil1L1l liil1L1l = (Liil1L1l) obj;
        iil1 iil1Var = this.value;
        iil1 iil1Var2 = liil1L1l.value;
        return (iil1Var == null && iil1Var2 == null) ? toByteString().equals(liil1L1l.toByteString()) : (iil1Var == null || iil1Var2 == null) ? iil1Var != null ? iil1Var.equals(liil1L1l.getValue(iil1Var.getDefaultInstanceForType())) : getValue(iil1Var2.getDefaultInstanceForType()).equals(iil1Var2) : iil1Var.equals(iil1Var2);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes.size();
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.value != null) {
            return this.value.getSerializedSize();
        }
        return 0;
    }

    public void set(Liil1L1l liil1L1l) {
        this.delayedBytes = liil1L1l.delayedBytes;
        this.value = liil1L1l.value;
        this.memoizedBytes = liil1L1l.memoizedBytes;
        I1L11L i1l11l = liil1L1l.extensionRegistry;
        if (i1l11l != null) {
            this.extensionRegistry = i1l11l;
        }
    }

    public iil1 setValue(iil1 iil1Var) {
        iil1 iil1Var2 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = iil1Var;
        return iil1Var2;
    }

    public ByteString toByteString() {
        if (this.memoizedBytes != null) {
            return this.memoizedBytes;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            try {
                if (this.memoizedBytes != null) {
                    return this.memoizedBytes;
                }
                if (this.value == null) {
                    this.memoizedBytes = ByteString.EMPTY;
                } else {
                    this.memoizedBytes = this.value.toByteString();
                }
                return this.memoizedBytes;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void writeTo(Writer writer, int i) throws IOException {
        if (this.memoizedBytes != null) {
            writer.writeBytes(i, this.memoizedBytes);
            return;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            writer.writeBytes(i, byteString);
        } else if (this.value != null) {
            writer.writeMessage(i, this.value);
        } else {
            writer.writeBytes(i, ByteString.EMPTY);
        }
    }

    private static iil1 mergeValueAndBytes(iil1 iil1Var, ByteString byteString, I1L11L i1l11l) {
        try {
            return iil1Var.toBuilder().mergeFrom(byteString, i1l11l).build();
        } catch (InvalidProtocolBufferException unused) {
            return iil1Var;
        }
    }

    public iil1 getValue(iil1 iil1Var) {
        ensureInitialized(iil1Var);
        return this.value;
    }

    public void merge(Liil1L1l liil1L1l) {
        ByteString byteString;
        if (liil1L1l.containsDefaultInstance()) {
            return;
        }
        if (containsDefaultInstance()) {
            set(liil1L1l);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = liil1L1l.extensionRegistry;
        }
        ByteString byteString2 = this.delayedBytes;
        if (byteString2 != null && (byteString = liil1L1l.delayedBytes) != null) {
            this.delayedBytes = byteString2.concat(byteString);
            return;
        }
        if (this.value == null && liil1L1l.value != null) {
            setValue(mergeValueAndBytes(liil1L1l.value, this.delayedBytes, this.extensionRegistry));
        } else if (this.value != null && liil1L1l.value == null) {
            setValue(mergeValueAndBytes(this.value, liil1L1l.delayedBytes, liil1L1l.extensionRegistry));
        } else {
            setValue(this.value.toBuilder().mergeFrom(liil1L1l.value).build());
        }
    }

    public void mergeFrom(AbstractC2082ILl abstractC2082ILl, I1L11L i1l11l) throws IOException {
        if (containsDefaultInstance()) {
            setByteString(abstractC2082ILl.readBytes(), i1l11l);
            return;
        }
        if (this.extensionRegistry == null) {
            this.extensionRegistry = i1l11l;
        }
        ByteString byteString = this.delayedBytes;
        if (byteString != null) {
            setByteString(byteString.concat(abstractC2082ILl.readBytes()), this.extensionRegistry);
        } else {
            try {
                setValue(this.value.toBuilder().mergeFrom(abstractC2082ILl, i1l11l).build());
            } catch (InvalidProtocolBufferException unused) {
            }
        }
    }

    public void setByteString(ByteString byteString, I1L11L i1l11l) {
        checkArguments(i1l11l, byteString);
        this.delayedBytes = byteString;
        this.extensionRegistry = i1l11l;
        this.value = null;
        this.memoizedBytes = null;
    }

    public Liil1L1l() {
    }
}
