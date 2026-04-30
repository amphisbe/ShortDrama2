package org.jdom2;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import org.jdom2.filter.Filter;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface Parent extends Cloneable, iILLL1, Serializable {
    Parent addContent(int i, Collection<? extends Content> collection);

    Parent addContent(int i, Content content);

    Parent addContent(Collection<? extends Content> collection);

    Parent addContent(Content content);

    void canContainContent(Content content, int i, boolean z) throws IllegalAddException;

    Object clone();

    List<Content> cloneContent();

    List<Content> getContent();

    <E extends Content> List<E> getContent(Filter<E> filter);

    Content getContent(int i);

    int getContentSize();

    p212Ii1.IL1Iii getDescendants();

    <E extends Content> p212Ii1.IL1Iii getDescendants(Filter<E> filter);

    Document getDocument();

    @Override // org.jdom2.iILLL1
    /* synthetic */ List getNamespacesInScope();

    /* synthetic */ List getNamespacesInherited();

    /* synthetic */ List getNamespacesIntroduced();

    Parent getParent();

    int indexOf(Content content);

    List<Content> removeContent();

    <E extends Content> List<E> removeContent(Filter<E> filter);

    Content removeContent(int i);

    boolean removeContent(Content content);
}
