package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f27091IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Protobuf.IntEncoding f27092ILil = Protobuf.IntEncoding.DEFAULT;

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0456IL1Iii implements Protobuf {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f27093IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Protobuf.IntEncoding f27094ILil;

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.f27093IL1Iii == protobuf.tag() && this.f27094ILil.equals(protobuf.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return Protobuf.class;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f27094ILil;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f27093IL1Iii;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f27093IL1Iii + "intEncoding=" + this.f27094ILil + ')';
        }

        public C0456IL1Iii(int i, Protobuf.IntEncoding intEncoding) {
            this.f27093IL1Iii = i;
            this.f27094ILil = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f27093IL1Iii) + (this.f27094ILil.hashCode() ^ 2041407134);
        }
    }

    public static IL1Iii ILil() {
        return new IL1Iii();
    }

    public IL1Iii I1I(int i) {
        this.f27091IL1Iii = i;
        return this;
    }

    public Protobuf IL1Iii() {
        return new C0456IL1Iii(this.f27091IL1Iii, this.f27092ILil);
    }
}
