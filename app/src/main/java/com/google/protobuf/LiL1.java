package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LiL1 extends Liil1L1l {
    private final iil1 defaultInstance;

    public static class I1I implements Iterator {
        private Iterator<Map.Entry<Object, Object>> iterator;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            Map.Entry<Object, Object> next = this.iterator.next();
            return next.getValue() instanceof LiL1 ? new ILil(next) : next;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }

        public I1I(Iterator<Map.Entry<Object, Object>> it) {
            this.iterator = it;
        }
    }

    public static class ILil implements Map.Entry {
        private Map.Entry<Object, LiL1> entry;

        private ILil(Map.Entry<Object, LiL1> entry) {
            this.entry = entry;
        }

        public LiL1 getField() {
            return this.entry.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.entry.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LiL1 value = this.entry.getValue();
            if (value == null) {
                return null;
            }
            return value.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof iil1) {
                return this.entry.getValue().setValue((iil1) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
    }

    public iil1 getValue() {
        return getValue(this.defaultInstance);
    }

    public LiL1(iil1 iil1Var, I1L11L i1l11l, ByteString byteString) {
        super(i1l11l, byteString);
        this.defaultInstance = iil1Var;
    }

    @Override // com.google.protobuf.Liil1L1l
    public boolean containsDefaultInstance() {
        if (!super.containsDefaultInstance() && this.value != this.defaultInstance) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.Liil1L1l
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    @Override // com.google.protobuf.Liil1L1l
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
